/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Omar Hassane
 ******************************************************************************/
package ca.magic.processenactment.discoverer.activitydiagram;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.IWorkspaceRoot;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.IPath;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.uml2.uml.Activity;
import org.eclipse.uml2.uml.ActivityEdge;
import org.eclipse.uml2.uml.ActivityNode;
import org.eclipse.uml2.uml.ActivityParameterNode;
import org.eclipse.uml2.uml.Behavior;
import org.eclipse.uml2.uml.CallBehaviorAction;
import org.eclipse.uml2.uml.InputPin;
import org.eclipse.uml2.uml.NamedElement;
import org.eclipse.uml2.uml.ObjectFlow;
import org.eclipse.uml2.uml.ObjectNode;
import org.eclipse.uml2.uml.OpaqueAction;
import org.eclipse.uml2.uml.OutputPin;
import org.eclipse.uml2.uml.ParameterDirectionKind;
import org.eclipse.uml2.uml.Pin;

import ca.magic.processenactment.MgM.Direction;
import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.ProcessModel;
import ca.magic.processenactment.MgM.Profile;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.MgM.Timestamp;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.MgM.TransformationInOut;
import ca.magic.processenactment.discoverer.AbstractLoggableDiscoverer;
import ca.magic.processenactment.discoverer.DiscovererFactory;
import ca.magic.processenactment.discoverer.IProcessModelDiscoverer;
import ca.magic.processenactment.discoverer.activitydiagram.pmVisualizer.PMIntentVisualizer;
import ca.magic.processenactment.discoverer.activitydiagram.ui.DisambiguationDialog;
import ca.magic.processenactment.discoverer.error.BadConfigurationDiscoveryException;
import ca.magic.processenactment.discoverer.error.DiscoveryException;
import ca.magic.processenactment.discoverer.error.LoadingDiscoveryException;
import ca.magic.processenactment.discoverer.error.MissingConfigurationDiscoveryException;
import ca.magic.processenactment.discoverer.error.MissingMetaModelDiscoveryException;
import ca.magic.processenactment.discoverer.error.MissingResourceDiscoveryException;
import ca.magic.processenactment.discoverer.error.SyntaxErrorDiscoveryException;
import ca.magic.processenactment.discoverer.error.UnexpectedElementDiscoveryException;
import ca.magic.processenactment.loaders.IModelLoader;
import ca.magic.processenactment.loaders.ITransformationLoader;
import ca.magic.processenactment.loaders.ModelLoaderException;
import ca.magic.processenactment.loaders.uml.UMLModelLoader;
import ca.magic.processenactment.weave.IWeaver;
import ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.ElementMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping;

/**
 * Read a process model under the form of a UML 2 activity diagram and add it to the megamodel.
 * Also yield a weave that does the mapping between the process model and the resources of the
 * megamodel.
 * 
 * A process model that can be read by this discoverer must abide by the following rules:
 * <ul>
 *   <li>Every label must be of the form <i>model name</i>:<i>meta-model name</i></li>
 *   <li>For pins, the model name may be empty (it is mandatory for activity parameter nodes)</li>
 * </ul>
 * 
 * @see ca.magic.processmodelenactment.weave.activitydiagram.Weave.MgMMapping
 */
public class ProcessModelDiscoverer  extends AbstractLoggableDiscoverer implements IProcessModelDiscoverer {
	/**
	 * Attributes
	 */
	// Indicate if the discoverer is done
	private boolean done = false;
	
	// Generated weave
	private MgMMapping weave;
	
	// Process model as a megamodel resource
	private ProcessModel processModel;
	
	// UML meta-model
	private MetaModel umlMetaModel = null;
	
	// Set of visited object nodes
	private Set<ObjectNode> visitedObjectNodes = new HashSet<>();
	
	// Megamodel
	private MgMManager manager;
	
	// Intent <--> Action Map
	
	private static HashMap<OpaqueAction, String> intentActionMap = new HashMap<OpaqueAction, String>();
	
	// Intent <--> Activity Map
	
		private static HashMap<Activity, String> intentActivityMap = new HashMap<Activity, String>();

	/**
	 * Cstr. Must be unary (because of the way discoverers are instantiated).
	 */
	public ProcessModelDiscoverer() {
	}
	
	/**
	 * Get the UML meta-model (as a megamodel resource).
	 * @return the UML meta-model
	 */
	public MetaModel umlMetaModel() {
		if (umlMetaModel == null)
			umlMetaModel = (MetaModel) manager.get(UMLModelLoader.UML_METAMODEL_NAME);
		return umlMetaModel;
	}
	
	/**
	 * Initialize the discoverer.
	 * @param f discoverer factory
	 */
	@Override
	public void initialize(DiscovererFactory f) {
		super.initialize(f);
	}

	/**
	 * Determine if the discovery is done.
	 * @return true if the discovery is complete
	 */
	@Override
	public boolean done() {
		return done;
	}
	
	/**
	 * Get the resource that has been discovered.
	 * @return the resource
	 */
	@Override
	public ProcessModel getResource() {
		return processModel;
	}
	
	/**
	 * Get the weave generated during the discovery.
	 * @return the weave
	 */
	@Override
	public IWeaver getWeave() {
		return weave;
	}

	/**
	 * Discover the process model contained in an execution event and record everything there is to record
	 * inside the megamodel and the corresponding weave.
	 * @param resources selected resource from which to extract the process model
	 * @param monitor a progress monitor to inform the user of the advancement of the algorithm 
	 */
	@Override
	public void discover(MgMManager manager, ExecutionEvent resources, IProgressMonitor monitor) throws DiscoveryException {
		done = false;
		this.manager = manager;
		
		// Prepare the algorithm
		visitedObjectNodes.clear();
		Activity activity = ProcessModelMatcher.normalize(resources);
		weave = MgMMapping.make(manager.getMegaModel(), activity);
		
		// Do the discovery
		discoverActivity(activity, null);
		
		// Register the process model in megamodel
		URI uri = EcoreUtil.getURI(activity.getModel());
		uri = uri.trimFragment();
		
		Timestamp ts;
		try {
			ts = Timestamp.fromURI(uri);
		} catch (IOException e) {
			ts = Timestamp.zero();
		}
		processModel = manager.registerProcessModel(activity.getName(), uri, manager.discoveredOrigin(), manager.makeMetaData(null, ts), umlMetaModel());
		
		// End

	

		

		
		PMIntentVisualizer dot = new PMIntentVisualizer();
		String dotresult = dot.build();
		IPath wproot = ResourcesPlugin.getWorkspace().getRoot().getLocation().makeAbsolute();
		System.out.println("DOTRESULT ----------> : " +dotresult);
		try {
			Files.write(wproot.append("PMIntents.dot").toFile().toPath(),Arrays.asList(dotresult.split("\n")), Charset.forName("UTF-8"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		done = true;
	}
	
	public static Map<OpaqueAction, String> getIntentActionMap(){
		return intentActionMap ;
	}
	
	public static Map<Activity, String> getIntentActivityMap(){
		return intentActivityMap ;
	}
	
	/**
	 * Discover a part of the process model as an UML activity.
	 * 
	 * This is done in three major steps: visit every ObjectNode (namely, parameter nodes and pins),
	 * then visit every OpaqueAction (that must be holding the transformation), and eventually visit
	 * every CallBehaviorAction (that must be holding nested activities).
	 * 
	 * After that, harmonize the result ({@link ca.magic.processenactment.discoverer.activitydiagram.ProcessModelDiscoverer#harmonize()})
	 * @param activity activity to visit
	 * @param pinMapping a mapping between the parameter nodes and the pins of the parent action node (for nested activities)
	 * @throws DiscoveryException throw a DiscoveryException in case of problem
	 */
	private void discoverActivity(Activity activity, Map<ActivityParameterNode,Pin> pinMapping) throws DiscoveryException {
		Collection<ActivityNode> nodes = activity.getNodes();
		
		// Step 1: Discover every object node
		for (ActivityNode node : nodes) {
			if (node instanceof ObjectNode) {
				discoverObjectNode((ObjectNode)node, pinMapping);
			}
		}
		
		// Step 2: Discover opaque actions (ie: transformations)
		for (ActivityNode node : nodes) {
			if (node instanceof OpaqueAction) {
				discoverOpaqueAction((OpaqueAction)node, pinMapping);
			}
		}
		
		// Step 3: Discover nested activities
		for (ActivityNode node : nodes) {
			if (node instanceof CallBehaviorAction) {
				discoverCallBehaviorAction((CallBehaviorAction)node);
			}
		}
		intentActivityMap.put(activity, getActivityIntent(activity));
		
		// Step 4 : Harmonize weave
		harmonize();
	}
	
	/**
	 * Visit an ObjectNode, typically a Pin or a ActivityParameterNode
	 * The mapping realized in this case consists in mapping a set of object flows all belonging to the same
	 * target to some configuration, namely model (determined afterward during the "harmonize" phase), meta-model
	 * and profiles.
	 * @param node the object node to visit
	 * @param pinMapping the mapping between parameter nodes and pins of the parent action
	 * @throws DiscoveryException
	 */
	private void discoverObjectNode(ObjectNode node, Map<ActivityParameterNode,Pin> pinMapping) throws DiscoveryException {
		// This nodes has already been visited
		if (visitedObjectNodes.contains(node)) {
			return;
		}
		
		// Retrieve object flow going out/in the node
		Collection<ObjectFlow> incomings = new HashSet<>(), outgoings = new HashSet<>();
		
		for (ActivityEdge edge : node.getIncomings())
			if (edge instanceof ObjectFlow)
				incomings.add((ObjectFlow)edge);
		for (ActivityEdge edge : node.getOutgoings())
			if (edge instanceof ObjectFlow)
				outgoings.add((ObjectFlow)edge);
		
		// Get metamodel/profile
		Profile profile = null;
		MetaModel metamodel = umlMetaModel();
		
		String mmname = getMetaModelName(node.getName());
		Resource r = manager.get(mmname);
		if (r == null || !(r instanceof MetaModel))
			throw new MissingMetaModelDiscoveryException("Metamodel name '" + mmname + "' does not correspond to any of the meta-models registered in the megamodel.");
		
		if (r instanceof Profile)
			profile = (Profile)r;
		else
			metamodel = (MetaModel)r;
		
		// Create the mapping
		if (incomings.isEmpty() && outgoings.isEmpty()) {
			// Special case: isolated node
			if (!(node instanceof Pin)) {
				logWarning("Object node " + node.getQualifiedName() + " is not connected to anything and is not a pin.");
				return;
			}
			
			// Create the mapping
			ObjectNode source = null;
			List<ObjectNode> targets = new ArrayList<>();
			if (node instanceof InputPin)
				targets.add(node);
			else
				source = node;
			
			weave.appendMapping(source, targets, null, metamodel, profile);
			
			// Mark the node as visited
			visitedObjectNodes.add(node);
		} else {
			// General case: a source node connected to several target nodes
			ObjectNode source = node;
			if (pinMapping != null) { // This node may in fact be linked to a pin on a higher level
				if (node instanceof ActivityParameterNode && pinMapping.containsKey(node))
					source = pinMapping.get(source);
			}
			
			// Determine target
			List<ObjectNode> targets = new ArrayList<>();
			for (ObjectFlow of : outgoings) {
				if (!(of.getTarget() instanceof ObjectNode))
					continue;
				
				ObjectNode target = (ObjectNode)of.getTarget();
				
				if (pinMapping != null) {
					if (target instanceof ActivityParameterNode && pinMapping.containsKey(target))
						target = pinMapping.get(target);
				}
				
				targets.add(target);
			}
			
			if (!targets.isEmpty())
				weave.appendMapping(source, targets, null, metamodel, profile);
			
			// Mark the node as visited
			visitedObjectNodes.add(node);
			
			// Visit the nodes that are potentially sources
			for (ObjectFlow of : incomings) {
				if (of.getSource() instanceof ObjectNode)
					discoverObjectNode((ObjectNode) of.getSource(), pinMapping);
			}
		}
	}

	/**
	 * Discover an OpaqueAction, mapping it to a transformation.
	 * @param action action to discover
	 * @param pinMapping pin mapping
	 * @throws DiscoveryException
	 */
	private void discoverOpaqueAction(OpaqueAction action, Map<ActivityParameterNode,Pin> pinMapping) throws DiscoveryException {
		// Discover pins (which are part of the *action*, not the activity)		
		for (ActivityNode node : action.getInputs()) {
			if (node instanceof ObjectNode) {
				discoverObjectNode((ObjectNode)node, pinMapping);
			}
		}
		
		for (ActivityNode node : action.getOutputs()) {
			if (node instanceof ObjectNode) {
				discoverObjectNode((ObjectNode)node, pinMapping);
			}
		}
		
		// Discover the transformation
		Transformation trans = null;
		
		// Get the resource of the transformation
		URI body = getBody(action);
		
		intentActionMap.put(action, getActionIntent(action));
		
		if (body != null) { // If the body is not null, we will try to load its content
			IModelLoader language = getLanguage(action, body);
			if (language == null)
				throw new MissingConfigurationDiscoveryException(
					"Cannot access nor guess the language for opaque action " + action.getQualifiedName() + "."
				);
			
			if (!(language instanceof ITransformationLoader))
				throw new BadConfigurationDiscoveryException(
					"The language specified for opaque action " + action.getQualifiedName() + " (ie: " + language.getName() + ") does not correspond to a transformation language."
				);
			
			Resource r = manager.getByURI(body);
			if (r == null || !(r instanceof Transformation)) {
				try {
					trans = (Transformation)language.doRegister(manager, body); // Actual register
				} catch (ModelLoaderException e) {
					throw new LoadingDiscoveryException("Cannot load transformation " + body.toString() + ": " + e.getMessage(), e);
				}
			} else {
				trans = (Transformation)r;
			}
		} else { // If it is null, we will try to retrieve the resource via its name
			Resource r = manager.get(action.getName());
			if (r != null && r instanceof Transformation)
				trans = (Transformation)r;
		}
		
		// Ensure we have the resource
		if (trans == null)
			throw new MissingConfigurationDiscoveryException(
				"Opaque action " + action.getQualifiedName() + " cannot be associated with any resource."
			);
		
		ActionMapping actionMapping = weave.appendMapping(trans, action);
		
		// We want to map every pin of the action to exactly one configuration of the transformation
		// That is: the transformation is made of inputs and outputs, and we want to have a bijection
		// between each of this in/out and every pins of the action
		Map<Pin,Set<TransformationInOut>> mapping = new HashMap<>();
		Set<TransformationInOut> mapped = new HashSet<>();
		
		//  1. Separate inputs and outputs
		Set<TransformationInOut> tinputs = new HashSet<>();
		Set<TransformationInOut> toutputs = new HashSet<>();
		
		for (TransformationInOut inout : trans.getInouts()) {
			if (inout.getDirection() == Direction.IN)
				tinputs.add(inout);
			else
				toutputs.add(inout);
		}
		
		//  2. Browse through inputs and retrieve corresponding mappings
		for (Pin pin : action.getInputs()) {
			Set<TransformationInOut> inoutset = new HashSet<>();
			
			// Find mapping in the weave such that pin is in the targets of that mapping
			ObjectNodeMapping onm = null;
			for (ElementMapping em : weave.getMappings()) {
				if (em instanceof ObjectNodeMapping) {
					ObjectNodeMapping candidate = (ObjectNodeMapping)em;
					if (MgMMapping.contains(candidate.getTargets(), pin)) {
						onm = candidate;
						break;
					}
				}
			}
			
			if (onm == null) {
				throw new DiscoveryException("Pin '" + pin.getQualifiedName() + "' (of action " + action.getQualifiedName() + ") has not been correctly mapped.");
			}
			
			// For each transformation input, verify that the mapping correspond to it
			// (see match() for more details)
			
			for (TransformationInOut tio : tinputs) {
								
				if (match(onm, tio)) {
					inoutset.add(tio);
					mapped.add(tio);
				}
			}
			
			mapping.put(pin, inoutset);
		}
		
		//  2. (bis) Do the same thing with outputs
		for (Pin pin : action.getOutputs()) {
			Set<TransformationInOut> inoutset = new HashSet<>();
			
			ObjectNodeMapping onm = null;
			
			for (ElementMapping em : weave.getMappings()) {
				if (em instanceof ObjectNodeMapping) {
					ObjectNodeMapping candidate = (ObjectNodeMapping)em;
					if (EcoreUtil.equals(candidate.getSource(), pin)) {
						onm = candidate;
						break;
					}
				}
			}
			
			if (onm == null) {
				throw new DiscoveryException("Pin '" + pin.getQualifiedName() + "' (of action " + action.getQualifiedName() + ") has not been correctly mapped.");
			}
			
			for (TransformationInOut tio : toutputs) {
				if (match(onm, tio)) {
					inoutset.add(tio);
					mapped.add(tio);
				}
			}
			
			mapping.put(pin, inoutset);
		}
		
		// The number of mapped configuration *should* be equal to the number of configuration.
		// It is however possible that it is lower, which means that some configuration has not been mapped.
		if (mapped.size() < trans.getInouts().size()) {
			List<TransformationInOut> inouts = new ArrayList<>();
			inouts.addAll(trans.getInouts());
			inouts.removeAll(mapped);
			String list = "";
			for (TransformationInOut tio : inouts)
				list += tio.getReference() + " (" + tio.getMetamodelReference() + "), ";
			throw new MissingConfigurationDiscoveryException(
				"Opaque action " + action.getQualifiedName() + " does not map every elements of the configuration of the transformation to which it is mapped, " + trans.getName() + ": configuration elements " + list + "are not mapped."
			);
		}
		
		//  3. At this point, we have a dictionary of the form { pin -> Set(InOut) }. Therefore, three cases to consider:
		//   (a) In the best case, the set is a singleton, meaning that the pin is mapped to exactly one inout
		//   (b) In an erroneous case, the pin is mapped to the empty set, meaning that it could not be mapped
		//   (c) In a not erroneous yet pretty not cool case, the cardinality of the set is greater than 1, meaning that there is an ambiguity
		for (Pin pin : mapping.keySet()) {
			Set<TransformationInOut> inouts = mapping.get(pin);
			if (inouts.isEmpty()) { // 3.b => Error
				throw new BadConfigurationDiscoveryException(
					"Pin " + pin.getQualifiedName() + " cannot be mapped to any of the configurations of the transformation."
				);
			} else if (inouts.size() == 1) { // 3.a => Straight forward mapping
				TransformationInOut inout = inouts.iterator().next();
				weave.appendMapping(actionMapping, retrieve(pin), inout);
			} else { // 3.c => Need to get rid of ambiguity (thanks to the user via a dialog)
				TransformationInOut tio = DisambiguationDialog.dialog(null, pin, inouts);
				if (tio == null)
					throw new DiscoveryException("Discovery aborted.");
				
				weave.appendMapping(actionMapping, retrieve(pin), tio);
				
				// we remove the selected transformation inout of every other pin 
				// (because it can only be mapped to 1 pin)
				// This will avoid unnecessary questions and errors
				for (Pin pin2 : mapping.keySet()) { 
					if (pin != pin2)
						mapping.get(pin2).remove(tio);
				}
			}
		}
	}
	
	/**
	 * Determine if the object node mapping (ONM) and the transformation in/out (TIO) are coherently corresponding.
	 * An ONM and a TIO maps when if and only if:
	 * <ol>
	 *    <li>They have the same meta-model</li>
	 *    <li>They have the same profiles</li>
	 * </ol>
	 * @param mapping mapping to test
	 * @param tio transformation in out
	 * @return true if the mapping and transformation in out correspond
	 */
	private boolean match(ObjectNodeMapping mapping, TransformationInOut tio) {
		if (EcoreUtil.equals(mapping.getMetamodel(), tio.getMetamodel()) && mapping.getProfiles().size() == tio.getProfiles().size()) {
			Set<Profile> mappingProfiles = new HashSet<>();
			mappingProfiles.addAll(mapping.getProfiles());
			for (Profile tiop : tio.getProfiles()) {
				Profile p = null;
				for (Profile mapp : mappingProfiles) {
					if (EcoreUtil.equals(tiop, mapp)) {
						p = mapp;
						break;
					}
				}
				if (p == null)
					return false;
				else
					mappingProfiles.remove(p);
			}
			
			return mappingProfiles.isEmpty();
		}
		return false;
	}

	/**
	 * Visit a CallBehvaiorAction, which is, in this case, an action node containing an Activity (other Behavior are not
	 * supported).
	 * This will try to map every pin of the action to the activity parameter nodes in the activity and create
	 * the (famous) pin mapping, then will visit the activity using discoverActivity.
	 * @param action action to visit
	 * @throws DiscoveryException
	 */
	private void discoverCallBehaviorAction(CallBehaviorAction action) throws DiscoveryException {
		Behavior behavior = action.getBehavior();
		
		if (!(behavior instanceof Activity)) {
			throw new UnexpectedElementDiscoveryException("CallBehaviorAction '" + action.getQualifiedName() + "' does not refer to an activity.");
		}
		
		Activity activity = (Activity)behavior;
		
		// Try to map activity parameter node to pins
		Map<ActivityParameterNode,Pin> pinMapping = new HashMap<>();
		Set<Pin> pins = new HashSet<>();
		pins.addAll(action.getInputs());
		pins.addAll(action.getOutputs());
		
		for (ActivityNode node : activity.getNodes()) {
			if (node instanceof ActivityParameterNode) {
				ActivityParameterNode paramNode = (ActivityParameterNode)node;
				Pin corresponding = null;
				
				for (Pin pin : pins) {
					if (paramNode.getParameter().getDirection() == ParameterDirectionKind.IN_LITERAL  && pin instanceof InputPin ||
						paramNode.getParameter().getDirection() == ParameterDirectionKind.OUT_LITERAL && pin instanceof OutputPin) {
						if (EcoreUtil.equals(pin.getType(),paramNode.getType()) && pin.getName().equals(paramNode.getName())) {
							corresponding = pin;
							break;
						}
					}
				}
				
				if (corresponding == null) {
					logWarning(action, "Cannot map activity parameter node '" + node.getQualifiedName() + "' to any pin of the action.");
				} else {
					pins.remove(corresponding);
					pinMapping.put(paramNode, corresponding);
				}
			}
		}
		
		if (!pins.isEmpty()) {
			List<String> pinNames = new ArrayList<>();
			for (Pin pin : pins)
				pinNames.add(pin.getName());
			logWarning(action, "The following pins could not be mapped to any parameter of the activity: " + String.join(", ", pinNames));
		}
		
		discoverActivity(activity, pinMapping);
	}
	
	/**
	 * Harmonize the weaving, trying to establish the model to put in each mapping.
	 * In the case where a node is in several mapping, it is clear that we can attribute the
	 * same model to all of them.
	 * @throws DiscoveryException
	 */
	private void harmonize() throws DiscoveryException {
		// Filter object node mappings (ONM) from the weave
		Set<ObjectNodeMapping> mappings = new HashSet<>();
		
		for (ElementMapping map : weave.getMappings())
			if (map instanceof ObjectNodeMapping)
				mappings.add((ObjectNodeMapping)map);
		
		// Create aggregates of ONM, that is, a set of every ONM that has a not empty meet with each other
		// ie: Agg (aggregate) is such that \forall onm1, onm2 \in Agg : onm1 /\ onm2 /= {}
		Set<Set<ObjectNodeMapping>> aggregates = new HashSet<>();
		Set<ObjectNodeMapping> mappings2 = new HashSet<>();
		mappings2.addAll(mappings);
		
		for (ObjectNodeMapping onm : mappings) {
			if (!mappings2.contains(onm))
				continue;
			
			Set<ObjectNodeMapping> agg = new HashSet<>();
			agg.add(onm);
			mappings2.remove(onm);
			
			for (ObjectNodeMapping onm2 : mappings2) {
				if (nonEmptyMeet(onm, onm2)) {
					agg.add(onm2);
				}
			}
			mappings2.removeAll(agg);
			aggregates.add(agg);
		}
		
		// For each aggregate, assign a model
		for (Set<ObjectNodeMapping> agg : aggregates) {
			Set<ObjectNode> allNodes = new HashSet<>();
			for (ObjectNodeMapping onm : agg)
				allNodes.addAll(content(onm));
			
			ObjectNodeMapping oneMap = agg.iterator().next();
			Model model = establishModel(allNodes, oneMap.getMetamodel(), oneMap.getProfiles());
			
			for (ObjectNodeMapping onm : agg)
				onm.setModel(model);
		}
	}
	
	/**
	 * Establish a model corresponding to a set of nodes.
	 * @param nodes the nodes for which to establish the model
	 * @param metamodel the meta-model for the model
	 * @param profiles the profiles for the model
	 * @return a model
	 * @throws DiscoveryException
	 */
	private Model establishModel(Set<ObjectNode> nodes, MetaModel metamodel, Collection<Profile> profiles) throws DiscoveryException {
		Model model = null;
		
		// Determine a name for the model based on an eventual activity parameter node
		// (activity parameter nodes have the priority)
		String modelName = null;
		boolean hasParameter = false;
		for (ObjectNode node : nodes) {
			if (node instanceof ActivityParameterNode) {
				modelName = getModelName(node.getName());
				hasParameter = true;
				if (modelName != null)
					break;
			}
		}
		
		// If no name could be found, try to get the name from any node instead
		if (modelName == null) {
			for (ObjectNode node : nodes) {
				modelName = getModelName(node.getName());
				if (modelName != null)
					break;
			}
		}
		
		// If the name already correspond to an existing model, return it
		// Also, if it has already been registered but is not a model, fail
		if (modelName != null) {
			Resource r = manager.get(modelName);
			if (r != null) {
				if (r instanceof Model)
					return (Model)r;
				else
					throw new BadConfigurationDiscoveryException("Model name '" + modelName + "' already exists but does not correspond to a model.");
			}
		}
		
		if (modelName != null) { // First case: we have a name
			// We create a (UML) model with the corresponding name and an empty URI (that will be configured by the user when
			// enacting the process model)
			if (metamodel == umlMetaModel)
				model = manager.registerUMLModel(modelName, null, null, null, metamodel, profiles);
			else
				model = manager.registerModel(modelName, null, null, null, metamodel);
		} else { // Second case: we have no name
			// An activity parameter node *should* be named
			if (hasParameter)
				throw new BadConfigurationDiscoveryException("Unnamed parameter node detected.");
			
			// We create a *place holder* that is automatically configured and for which the user have not access
			if (metamodel == umlMetaModel)
				model = manager.registerUMLPlaceHolder(null, null, metamodel, profiles);
			else
				model = manager.registerPlaceHolder(this.getModelLoaderFactory().getCorrespondingExtension(metamodel), null, null, metamodel);
		}
		
		return model;
	}
	
	/**
	 * Returns every nodes involved in an object node mapping ({source} \/ targets).
	 * @param onm the mapping
	 * @return every nodes involved in the object node mapping
	 */
	private static Set<ObjectNode> content(ObjectNodeMapping onm) {
		Set<ObjectNode> result = new HashSet<>();
		result.add(onm.getSource());
		result.addAll(onm.getTargets());
		return result;
	}
	
	/**
	 * Determine if a node is present among the nodes of an object node mapping.
	 * @param element element to test
	 * @param onm mapping to test in
	 * @return true if element = onm.source || element \in onm.targets
	 */
	private static boolean contains(ObjectNode element, ObjectNodeMapping onm) {
		/*if (element.equals(onm.getSource()) || onm.getTargets().contains(element))
			return true;
		if (EcoreUtil.equals(element, onm.getSource()))
			return true;
		for (ObjectNode o : onm.getTargets())
			if (EcoreUtil.equals(element, o))
				return true;
		return false;*/
		if (equals(element, onm.getSource()))
			return true;
		for (ObjectNode o : onm.getTargets())
			if (equals(element, o))
				return true;
		return false;
	}
	
	private static boolean equals(EObject eo1, EObject eo2) {
		return EcoreUtil.getURI(eo1).equals(EcoreUtil.getURI(eo2));
	}
	
	/**
	 * Determine if the two mappings have a common element (or a non-empty meet).
	 * @param onm1,onm2 elements to test
	 * @return true if onm1 /\ onm2 /= {}
	 */
	private static boolean nonEmptyMeet(ObjectNodeMapping onm1, ObjectNodeMapping onm2) {
		for (ObjectNode on : content(onm1))
			if (contains(on, onm2))
				return true;
		return false;
	}
	
	/**
	 * Retrieve the language of an OpaqueAction, either by reading its "Language" property
	 * or by guessing it based on its body.
	 * @param act action from which to determine the language
	 * @param body body of the action (as an URI, typically returned by the getBody() method)
	 * @return the model loader able to load content of designated language
	 * @throws DiscoveryException
	 */
	private IModelLoader getLanguage(OpaqueAction act, URI body) throws DiscoveryException {
		IModelLoader language = null;
		List<String> languages = act.getLanguages();
		
		if (languages.size() == 0) { // No language specified => try to guess the model loader
			if (body != null)
				language = getModelLoaderFactory().guessModelLoader(body);
		} else { // Language specified => it should correspond to a model loader
			String languageName = languages.get(0).trim();
			if (!languageName.isEmpty()) {
				language = getModelLoaderFactory().getModelLoaderByName(languageName);
			}
		}
		
		return language;
	}
	
	
	private String getActionIntent(OpaqueAction action){
		return action.getOwnedComments().get(0).getBody();
	}
	
	private String getActivityIntent(Activity activity){
		return activity.getOwnedComments().get(0).getBody();
	}

	/**
	 * Get the body of an action based on its "Body" property
	 * @param act action to retrieve the body from
	 * @return the body of the action as an URI
	 * @throws DiscoveryException
	 */
	
	
	private URI getBody(OpaqueAction act) throws DiscoveryException {
		String bodyString = null;
		List<String> bodies = act.getBodies();
		if (bodies.size() > 0) {
			bodyString = bodies.get(0).trim();
			String[] parts = bodyString.split("\n#");
			bodyString = parts[0] ;
			//intent = parts[1] ;
		}
		
		
		
		URI body = null;
		if (bodyString != null && !bodyString.isEmpty()) {
			if (bodyString.startsWith("platform:")) {
				bodyString.replace("platform:", "");
			}
			
			if (bodyString.startsWith("/")) {
				// The file is in the workspace. We need to resolve it.
				IWorkspaceRoot root = ResourcesPlugin.getWorkspace().getRoot();
				IResource res = root.findMember(bodyString);
				if (res == null)
					throw new MissingResourceDiscoveryException("Resource '" + bodyString + "' cannot be located in the workspace.");
				body = URI.createFileURI(res.getRawLocation().toString());
			} else {
				// The file is elsewhere (either pointed by an URI or a file location)
				try {
					body = URI.createURI(bodyString);
				} catch (IllegalArgumentException e) {
					throw new BadConfigurationDiscoveryException("Body of opaque action '" + act.getQualifiedName() + "' is not a well-formed URI nor a '/'-starting path.");
				}
			}
		}
		
		return body;
	}
	
	/**
	 * Retrieve the first object node mapping containing the given element
	 * @param element element to test
	 * @return corresponding ONM
	 */
	private ObjectNodeMapping retrieve(ObjectNode element) {
		if (element == null)
			return null;
		
		for (ElementMapping em : weave.getMappings()) {
			if (em instanceof ObjectNodeMapping) {
				ObjectNodeMapping onm = (ObjectNodeMapping)em;
				if (contains(element, onm))
					return onm;
			}
		}
		return null;
	}
	
	/**
	 * Get the meta-model name from a "standardized" name.
	 * @param pinname name
	 * @return corresponding meta-model name
	 * @throws DiscoveryException
	 */
	private static String getMetaModelName(String pinname) throws DiscoveryException {
		if (pinname.indexOf(':') < 0)
			throw new SyntaxErrorDiscoveryException("Pin '" + pinname + "' does not respect the convention '<reference>:<meta-model name>'.");
		return pinname.substring(pinname.indexOf(':')+1).trim();
	}
	
	/**
	 * Get the model name from a "standardized" name.
	 * @param pinname name
	 * @return corresponding model name
	 * @throws DiscoveryException
	 */
	private static String getModelName(String pinname) throws DiscoveryException {
		if (pinname.indexOf(':') < 0)
			throw new SyntaxErrorDiscoveryException("Pin '" + pinname + "' does not respect the convention '<reference>:<meta-model name>'.");
		String result = pinname.substring(0, pinname.indexOf(':')).trim();
		return (result.isEmpty() ? null : result);
	}
	
	/**
	 * Log a warning message regarding the given element.
	 * The actual message will look like:
	 * &lt;[element name]&gt; [msg]
	 * @param elt element for which to log a warning
	 * @param msg message to log
	 */
	private void logWarning(NamedElement elt, String msg) {
		logWarning(" <" + elt.getQualifiedName() + "> " + msg);
	}
	
	/**
	 * Log an error message regarding the given element.
	 * The actual message will look like:
	 * &lt;[element name]&gt; [msg]
	 * @param elt element for which to log an error
	 * @param msg message to log
	 */
	@SuppressWarnings("unused")
	private void logError(NamedElement elt, String msg) {
		logError(" <" + elt.getQualifiedName() + "> " + msg);
	}

}
