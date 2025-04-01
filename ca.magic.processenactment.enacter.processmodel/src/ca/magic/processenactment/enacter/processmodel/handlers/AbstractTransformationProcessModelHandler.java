/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter.processmodel.handlers;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.emf.common.util.URI;

import ca.magic.processenactment.MgM.Direction;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Profile;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.MgM.TransformationExecution;
import ca.magic.processenactment.MgM.TransformationInOut;
import ca.magic.processenactment.enacter.errors.ParameterEnactmentException;
import ca.magic.processenactment.loaders.uml.UMLModelLoader;

/**
 * Convenient partial implementation of the process model handler for dealing with transformations.
 * It basically holds some options and most of all do a proper initialization to fetch every resource
 * needed for the execution.
 */
public abstract class AbstractTransformationProcessModelHandler implements IProcessModelHandler {
	/**
	 * The megamodel (as a manager)
	 */
	
	private MgMManager manager;
	
	/**
	 * The transformation being executed
	 */
	private Transformation transformation;
	
	/**
	 * The execution of that transformation (NOT FULLY IMPLEMENTED)
	 */
	private TransformationExecution execution;
	
	/**
	 * A flag indicating if profiles should be used as meta-models or not.
	 * If set to false, in transformations involving profiles, those profiles will be
	 * considered as extra input models, and the transformation in/out will look like:
	 * <pre>
	 * {@code
	 * In1 : MyProfile1 -> UML
	 * In2 : MyProfile2 -> UML
	 * Out : MyProfile1 -> UML
	 * ----- (extra profiles) -----
	 * MyProfile1 : profile
	 * MyProfile2 : profile
	 * }
	 * </pre>
	 * 
	 * On execution, the profile will be provided to the extra inputs
	 */
	private boolean profilesAsMetamodel = false;
	
	/**
	 * Name of the profile meta-model alias in the transformation.
	 * If profilesAsMetamodel is true, profiles should be references as extra inputs, with
	 * the profile name as model alias and PROFILE_REF as meta-model alias.
	 */
	private static final String PROFILE_REF = "profile";
	
	/**
	 * Helper class representing a full transformation in-out configuration.
	 * It is composed of:
	 * <ul>
	 *   <li>The URI of the model</li>
	 *   <li>The URI of the meta-model</li>
	 *   <li>The alias (or reference) of the model in the transformation</li>
	 *   <li>The alias (or reference) of the meta-model in the transformation</li>
	 *   <li>The direction (either in or out)</li>
	 * </ul>
	 */
	public static class InOut {
		public URI modelUri, metamodelUri;
		public String modelReference, metamodelReference;
		public Direction direction;
	}
	
	/**
	 * In and outs of the transformation, correctly configured.
	 * This list is composed during initialization time and holds every information
	 * needed to execute the transformation.
	 */
	private Collection<InOut> inouts;
	
	/**
	 * Cstr.
	 * @param profilesAsMetamodel set the attribute profilesAsMetamodel
	 */
	public AbstractTransformationProcessModelHandler(boolean profilesAsMetamodel) {
		this.profilesAsMetamodel = profilesAsMetamodel;
	}
	
	/**
	 * Get the megamodel of this handler (as a manager)
	 * @return the megamodel manager used for this handler
	 */
	protected MgMManager manager() {
		return manager;
	}

	/**
	 * Get the transformation being executed by the handler
	 * @return the transformation being executed (as a megamodel resource)
	 */
	protected Transformation transformation() {
		return transformation;
	}
	
	/**
	 * Get every ins/outs configurations computed by initialized
	 * @return a collection of the ins/outs of the transformation
	 */
	protected Collection<InOut> getInOuts() {
		return inouts;
	}
	
	/**
	 * The transformation execution (NOT FULLY IMPLEMENTED YET)
	 * @return the transformation execution
	 */
	protected TransformationExecution execution() {
		return execution;
	}
	
	public void printLog(){
		System.out.println( "MEGAMODEL NAME: --------YYYYYYYYY-" +manager().getMegaModel());
		 
	}

	/**
	 * Initialize the handler with every information needed to be executed.
	 * This allows to carry on the initialization during the initialization phase of the enactment
	 * so that the execution is as smooth as possible.
	 * In this specific partial implementation, ins and outs are extracted and given a proper
	 * configuration. The parameters are expected to be of the form: [transformation alias] => [resource],
	 * resource being either an URI or a direct megamodel resource.
	 * @param manager the megamodel (as a manager) from which resources are taken
	 * @param resource the main resource to enact (typically, a transformation)
	 * @param parameters parameters to enact the resource (content is implementation dependent)
	 * @throws Exception
	 */
	@Override
	public void initialize(MgMManager manager, Resource resource, Map<String, Object> parameters) throws Exception {
		// Grab the manager for future use
		this.manager = manager;
		System.out.println( "MEGAMODEL NAME: --------XXXXXX-" +manager().getMegaModel());
		// Verify validity of resource that is being enacted
		if (!(resource instanceof Transformation))
			throw new ParameterEnactmentException("The resource '" + resource.getName() + "' is not a transformation.");
		
		// Determine every in/out
		transformation = (Transformation)resource;
		inouts = new ArrayList<>();
		
		Set<Profile> profiles = new HashSet<>();
		execution = manager.makeBaseExecution(transformation);
		
		for (TransformationInOut inout : transformation.getInouts()) {
			profiles.addAll(inout.getProfiles());
			
			// Retrieve model URI
			Object modelObj = parameters.get(inout.getReference());
			
			if (modelObj == null)
				throw new ParameterEnactmentException("Missing resource for transformation configuration referred by '" + inout.getReference() + "'.");
			
			URI modelUri = null;
			if (modelObj instanceof URI) {
				modelUri = (URI)modelObj;
			} else if (modelObj instanceof String) {
				modelUri = URI.createURI((String)modelObj);
			} else if (modelObj instanceof Resource) {
				modelUri = ((Resource)modelObj).getUri();
			} else {
				throw new ParameterEnactmentException("Invalid resource format for transformation configuration referred by '" + inout.getReference() + "'.");
			}
			
			// Make in-out
			InOut io = new InOut();
			io.metamodelReference = inout.getMetamodelReference();
			io.modelReference = inout.getReference();
			io.modelUri = modelUri;
			io.direction = inout.getDirection();
			
			if (profilesAsMetamodel && inout.getProfiles().size() > 0) {
				io.metamodelUri = inout.getProfiles().get(0).getUri();
			} else {
				io.metamodelUri = inout.getMetamodel().getUri();
			}
			
			inouts.add(io);
			
			// Prepare ins and outs
			File file = new File(modelUri.toFileString());
			
			if (!file.exists()) {
				if (inout.getDirection() == Direction.OUT) {
					file.setLastModified(System.currentTimeMillis());
				}
			}
		}
		
		// Also add profiles
		if (!profilesAsMetamodel) {
			for (Profile p : profiles) {
				InOut io = new InOut();
				io.metamodelReference = PROFILE_REF;
				io.modelReference = p.getName();
				io.metamodelUri = URI.createURI(UMLModelLoader.UML_METAMODEL_URI);
				io.modelUri = p.getUri();
				io.direction = Direction.IN;
				inouts.add(io);
			}
		}
	}

	/**
	 * Execute the handler (occur only if handler has been properly initialized).
	 * @param monitor progress monitor to notify the user
	 * @throws Exception
	 */
	@Override
	public abstract void execute(IProgressMonitor monitor) throws Exception;
	
	/**
	 * Set the "profilesAsMetamodel" property.
	 * @param a the new value
	 */
	protected void setProfilesAsMetamodel(boolean a) {
		this.profilesAsMetamodel = a;
	}
	
	/**
	 * Get the "profilesAsMetamodel" property.
	 * @return the value
	 */
	protected boolean getProfilesAsMetamodel() {
		return this.profilesAsMetamodel;
	}

}
