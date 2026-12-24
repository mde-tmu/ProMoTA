/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.MgM;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Random;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import ca.magic.processenactment.MgM.impl.MgMPackageImpl;

public class MgMManager {
	public static final String MGM_FILE_EXTENSION = "mgm";
	
	private MgMFactory factory;
	private MegaModel megamodel;
	private String placeHolderPath = "";
	
	/**
	 * Cstr. Initialize the megamodel as well as its factory.
	 */
	public MgMManager() {
		MgMPackageImpl.init();
		factory = MgMFactory.eINSTANCE;
		megamodel = factory.createMegaModel();
	}
	
	/**
	 * Cstr. Initialize the manager from an already existing megamodel.
	 */
	public MgMManager(MgMFactory fact, MegaModel mgm) {
		factory = fact;
		megamodel = mgm;
	}
	
	/**
	 * Retrieve the megamodel managed by this manager.
	 * @return the megamodel
	 */
	public MegaModel getMegaModel() {
		return megamodel;
	}
	
	/**
	 * Retrieve the factory for this manager.
	 * @return the factory
	 */
	public MgMFactory getFactory() {
		return factory;
	}
	
	/**
	 * Set the current megamodel managed by this manager.
	 * @param fact factory for the megamodel
	 * @param mgm megamodel
	 */
	public void setMegaModel(MgMFactory fact, MegaModel mgm) {
		factory = fact;
		megamodel = mgm;
	}
	
	/**
	 * Reset the current megamodel, recreating one with the given factory (or the default one if
	 * no factory supplied).
	 * @param fact factory with which to create the megamodel or null if using default factory
	 */
	public void reset(MgMFactory fact) {
		factory = (fact == null ? MgMFactory.eINSTANCE : fact);
		megamodel = factory.createMegaModel();
	}
	
	/**
	 * Serialize the megamodel to given file.
	 * @param file output file
	 * @throws IOException in case something goes wrong when saving
	 */
	public void serialize(File file) throws IOException {
		org.eclipse.emf.ecore.resource.Resource.Factory.Registry reg = org.eclipse.emf.ecore.resource.Resource.Factory.Registry.INSTANCE;
        Map<String, Object> m = reg.getExtensionToFactoryMap();
        m.put(MGM_FILE_EXTENSION, new XMIResourceFactoryImpl());
        
        ResourceSet resourceSet = new ResourceSetImpl();
        
		/*if (file.exists())
			file.delete();*/
		
        URI uri = URI.createFileURI(file.getAbsolutePath());
		org.eclipse.emf.ecore.resource.Resource rsc = resourceSet.createResource(uri);
		rsc.getContents().add(megamodel);
		rsc.save(Collections.EMPTY_MAP);
	}
	
	/**
	 * Get a megamodel (managed by a manager) from a file.
	 * @param file file to get the megamodel form. Must be of extension ".mgm"
	 * @return the created manager
	 * @throws IOException raised if problems while reading the file
	 */
	public static MgMManager fromFile(File file) throws IOException {
		org.eclipse.emf.ecore.resource.Resource.Factory.Registry reg = org.eclipse.emf.ecore.resource.Resource.Factory.Registry.INSTANCE;
        Map<String, Object> m = reg.getExtensionToFactoryMap();
        m.put(MGM_FILE_EXTENSION, new XMIResourceFactoryImpl());
        
        ResourceSet resourceSet = new ResourceSetImpl();
        org.eclipse.emf.ecore.resource.Resource rsc = resourceSet.getResource(URI.createFileURI(file.getAbsolutePath()), true);
        MegaModel mgm = (MegaModel)rsc.getContents().get(0);
        return new MgMManager(MgMFactory.eINSTANCE, mgm);
	}
	
	/**
	 * Set the value of the place holder path (to put place holders in).
	 * @param p new path
	 */
	public void setPlaceHolderPath(String p) {
		placeHolderPath = p;
	}
	
	// Manipulate direct resources
	/**
	 * Proxy method for retrieving a resource based on its name.
	 * @param name the name of the resource
	 * @return the resource with the corresponding name. Note that the latest is always returned.
	 */
	public Resource get(String name) {
		return megamodel.get(name, null, true);
	}
	
	/**
	 * Returns the requested resource with the specified URI (or null if it does not exists).
	 * The latest resource is returned.
	 * @param uri uri of the requested resource
	 * @return corresponding resource
	 */
	public Resource getByURI(URI uri) {
		
		    System.out.println("GetResource : " +megamodel.getResources());
		for (Resource r : megamodel.getResources()) {
			
			    System.out.println("RESOURCE MGM :" +r);
			if (r.getUri()!=null && r.getUri().equals(uri)) {    // � modifier 
				return r.getHistory().latest(false);  
			}
		}
		return null;
	}
	
	/**
	 * Get the resource of type T matching the given parameters
	 * @param name name of the resource to retrieve
	 * @param u URI that the resource must match (if null, ignore this criterion)
	 * @param m meta data that the resource must match (if null, get the latest)
	 * @param clazz type of resource we are looking for
	 * @return the resource with relevant type corresponding to the criterion or null if nothing found
	 */
	@SuppressWarnings("unchecked")
	public <T extends Resource> T get(String name, URI u, MetaData m, java.lang.Class<T> clazz) {
		Resource original = megamodel.get(name, m, false);
		if (original != null && original.getClass().equals(clazz)) {
			if (u == null || original.getUri().equals(u))
				return (T) original;
		}
		return null;
	}
	
	/**
	 * Register a resource with the given URI, origin and metadata.
	 * This will append the resource to the megamodel and manage its history.
	 * @param r the resource
	 * @param n the name of the resource. Resources with the same name share the same history.
	 * @param u the URI of the resource
	 * @param o the origin of the resource. This argument can be set to "null", in which case the origin will be set to "Unknown"
	 * @param m the metadata of the resource. This argument can be set to "null", in which case the metadata will be empty (@see {@link #emptyMetaData()})
	 * @return the resource passed as input, except it has been modified according to the parameters and the state of the manager.
	 */
	public Resource registerResource(Resource r, String name, URI u, Origin o, MetaData m) {
		if (name == null) {
			throw new RuntimeException("Name is null !");
		}
		
		Resource original = megamodel.get(name, m, false);
		if (original != null && original.getClass().isInstance(r) && original.getUri().equals(u)) {
			return original;
		}
		
		History h = null;
		original = megamodel.get(name, null, false);
		if (original != null)
			h = original.getHistory();
		else
			h = factory.createHistory();
		r.setName(name);
		r.setUri(u);
		r.setHistory(h);
		r.setOrigin(  o == null ? factory.createUnknown() : o);
		r.setMetadata(m == null ? emptyMetaData() : m);
		r.setExists(true);
		
		r.setMegamodel(megamodel);
		
		//System.out.print("Registering " + printResource(r));
		return r;
	}
	
	@SuppressWarnings("unused")
	private static String printResource(Resource r) {
		StringBuilder builder = new StringBuilder();
		builder.append(r.getName());
		builder.append("<");
		builder.append(r.eClass().getName());
		builder.append(">");
		builder.append("(");
		builder.append(r.getUri().toString());
		builder.append(",");
		builder.append(r.getOrigin().toDebugString());
		builder.append(",");
		builder.append(r.getMetadata().toDebugString());
		builder.append(")");
		return builder.toString();
	}
	
	/**
	 * Create a copy of the given resource with new origin, metadata and existence, and appends it to the mega model.
	 * The timestamp of the resource will be overwritten to put "now" inside.
	 * @param r the resource to clone
	 * @param o the new origin of the clone. If set to "null", the old one will be kept.
	 * @param m the new metadata of the clone. If set to "null", the old one will be kept. In every case, the timestamp will be set to "now".
	 * @param exists whether the resource actually exists or not.
	 * @return the clone of the resource
	 */
	public Resource cloneResource(Resource r, Origin o, MetaData m, boolean exists) { // timestamp will be overwritten
		MetaData newM = factory.createMetaData();
		
		if (m == null)
			MetaData.copy(r.getMetadata(), newM);
		else
			MetaData.copy(m, newM);
		
		newM.setTimestamp(Timestamp.now());
		
		Resource clone = r.clone();
		if (o != null) clone.setOrigin(o);
		clone.setMetadata(newM);
		clone.setExists(exists);
		clone.setMegamodel(megamodel);
		
		return clone;
	}
	
	// Adding metamodels
	/**
	 * Register a metamodel in the megamodel. This method is intended for registering meta-metamodels (hence the absence of conformance parameter).
	 * @param name the name of the metamodel
	 * @param uri the uri of the metamodel
	 * @param o the origin of the metamodel (feed "null" for unknown origin)
	 * @param m the metadata of the metamodel (feed "null" for empty metadata)
	 * @return the newly created metamodel
	 */
	public MetaModel registerMetaModel(String name, URI uri, Origin o, MetaData m) {
		MetaModel mm = get(name, uri, m, MetaModel.class);
		if (mm == null) {
			mm = (MetaModel)registerResource(factory.createMetaModel(), name, uri, o, m);
		}
		return mm;
	}
	
	/**
	 * Register a metamodel in the megamodel
	 * @param name the name of the metamodel
	 * @param uri the uri of the metamodel
	 * @param o the origin of the metamodel (feed "null" for unknown origin)
	 * @param m the metadata of the metamodel (feed "null" for empty metadata)
	 * @pqrqm metametamodel the meta-meta-model of the metamodel
	 * @return the newly created metamodel
	 */
	public MetaModel registerMetaModel(String name, URI uri, Origin o, MetaData m, MetaModel metametamodel) {
		MetaModel mm = registerMetaModel(name, uri, o, m);
		mm.setConformsTo(metametamodel);
		return mm;
	}
	
	// Adding profiles
	/**
	 * Register a profile in the megamodel.
	 * @param name name of the profile
	 * @param uri uri of the profile
	 * @param o the origin of the metamodel (feed "null" for unknown origin)
	 * @param md the metadata of the metamodel (feed "null" for empty metadata)
	 * @param profileMetaModel the metamodel of the profiles (e.g.: http://www.eclipse.org/uml2/5.0.0/UML/Profile)
	 * @return the newly created profile
	 */
	public Profile registerProfile(String name, URI uri, Origin o, MetaData md, MetaModel profileMetaModel) {
		Profile profile = get(name, uri, md, Profile.class);
		if (profile == null) {
			profile = (Profile)registerResource(factory.createProfile(), name, uri, o, md);
			profile.setConformsTo(profileMetaModel);
		}
		return profile;
	}
	
	// Adding models
	/**
	 * Register a model in the megamodel.
	 * @param name name of the model
	 * @param uri uri of the model
	 * @param o origin of the model (feed "null" for unknown origin)
	 * @param md metadata of the model (feed "null" for empty metadata)
	 * @param mm metamodel of the model
	 * @return the newly created model
	 */
	public Model registerModel(String name, URI uri, Origin o, MetaData md, MetaModel mm) {
		Model model = get(name, uri, md, Model.class);
		if (model == null) {
			model = (Model)registerResource(factory.createModel(), name, uri, o, md);
			model.setConformsTo(mm);
		}
		return model;
	}
	
	/**
	 * Register a UML model in the megamodel.
	 * @param name name of the model
	 * @param uri uri of the model
	 * @param o origin of the model (feed "null" for unknown origin)
	 * @param md metadata of the model (feed "null" for empty metadata)
	 * @param umlMetaModel the meta model corresponding to UML (e.g.: http://www.eclipse.org/uml2/5.0.0/UML)
	 * @param profiles list of profiles the model abides by
	 * @return the newly created model
	 */
	public UMLModel registerUMLModel(String name, URI uri, Origin o, MetaData md, MetaModel umlMetaModel, Collection<Profile> profiles) {
		UMLModel model = get(name, uri, md, UMLModel.class);
		if (model == null) {
			model = (UMLModel)registerResource(factory.createUMLModel(), name, uri, o, md);
			model.setConformsTo(umlMetaModel);
			
			if (profiles != null)
				model.getProfiles().addAll(profiles);
		}
		return model;
	}
	
	/**
	 * Register a weaving model in the megamodel.
	 * @param name name of the model
	 * @param uri uri of the model
	 * @param o origin of the model (feed "null" for unknown origin)
	 * @param md metadata of the model (feed "null" for empty metadata)
	 * @param metamodel metamodel for the weaving model
	 * @return the newly created model
	 */
	public WeavingModel registerWeavingModel(String name, URI uri, Origin o, MetaData md, MetaModel metamodel) {
		/*WeavingModel model = get(name, uri, md, WeavingModel.class);
		if (model == null) {
			model = (WeavingModel)registerResource(factory.createWeavingModel(), name, uri, o, md);
			model.setConformsTo(metamodel);
		}*/
		WeavingModel model = (WeavingModel)registerResource(factory.createWeavingModel(), name, uri, o, md);
		model.setConformsTo(metamodel);
		return model;
	}
	
	/**
	 * Register a process model in the megamodel.
	 * @param name name of the model
	 * @param uri uri of the model
	 * @param o origin of the model (feed "null" for unknown origin)
	 * @param md metadata of the model (feed "null" for empty metadata)
	 * @param metamodel metamodel for the process model
	 * @return the newly created model
	 */
	public ProcessModel registerProcessModel(String name, URI uri, Origin o, MetaData md, MetaModel metamodel) {
		ProcessModel pm = get(name, uri, md, ProcessModel.class);
		if (pm == null) {
			pm = (ProcessModel)registerResource(factory.createProcessModel(), name, uri, o, md);
			pm.setConformsTo(metamodel);
		}
		return pm;
	}
	
	/**
	 * Register a place holder model in the megamodel. A placeholder is an empty resource that will be filled later
	 * (e.g.: the output of a transformation).
	 * @param name the name of the place holder. If fed "null", a name will be generated.
	 * @param uri the URI of the place holder. If fed "null", an URI will be generated.
	 * @param mm the meta-model of the place holder
	 * @return the newly generated (empty) model
	 */
	public Model registerPlaceHolder(String extension, String name, URI uri, MetaModel mm) {
		if (name == null)
			name = generatePlaceHolderName(mm, null);
		
		if (uri == null)
			uri = generateURI(placeHolderPath, name, extension);
		
		Model model = factory.createModel();
		model.setConformsTo(mm);
		model = (Model)registerResource(model, name, uri, null, makeMetaData("", Timestamp.now()));
		model.setExists(false);
		return model;
	}
	
	/**
	 * Register a place holder UML model in the megamodel. A placeholder is an empty resource that will be filled later
	 * (e.g.: the output of a transformation).
	 * @param name the name of the place holder. If fed "null", a name will be generated.
	 * @param uri the URI of the place holder. If fed "null", an URI will be generated.
	 * @param umlMetaModel the metamodel corresponding to UML
	 * @param profiles the list of profiles the model must abide by
	 * @return the newly generated (empty) model
	 */
	public UMLModel registerUMLPlaceHolder(String name, URI uri, MetaModel umlMetaModel, Collection<Profile> profiles) {
		if (name == null)
			name = generatePlaceHolderName(umlMetaModel, profiles);
		
		if (uri == null)
			uri = generateURI(placeHolderPath, name, "uml");
		
		UMLModel model = factory.createUMLModel();
		model.setConformsTo(umlMetaModel);
		if (profiles != null) model.getProfiles().addAll(profiles);
		model = (UMLModel)registerResource(model, name, uri, null, makeMetaData("", Timestamp.now()));
		model.setExists(false);
		return model;
	}
	
	// Adding transformations
	/**
	 * Register a transformation in the megamodel.
	 * @param name name of the transformation
	 * @param uri URI of the transformation
	 * @param o origin of the model (feed "null" for unknown origin)
	 * @param md metadata of the model (feed "null" for empty metadata)
	 * @param conformsto metamodel (language/technology) the transformation conforms to. E.g.: ATL, QVTo, Epsilon...
	 * @return the newly created transformation
	 */
	public Transformation registerTransformation(String name, URI uri, Origin o, MetaData md, MetaModel conformsto) {
		Transformation transfo = get(name, uri, md, Transformation.class);
		if (transfo == null) {
			transfo = (Transformation)registerResource(factory.createTransformation(), name, uri, userProvidedOrigin(), emptyMetaData());
			transfo.setConformsTo(conformsto);
		}
		return transfo;
	}
	
	/**
	 * Register an input/output for the transformation.
	 * @param transfo transformation in which to register the entry
	 * @param ref reference of the entry in the transformation, ie: the label used to reference the entry in the code (like "IN1", "OUT2", etc.)
	 * @param mmref reference of the entry meta-model in the transformation (ie: if the configuration is of form "Foo: Bar", the meta-model reference is 'Bar')
	 * @param dir direction of the entry (either IN or OUT)
	 * @param mm the metamodel the entry conforms to
	 * @return the newly created inout
	 */
	public TransformationInOut registerInOut(Transformation transfo, String ref, String mmref, Direction dir, MetaModel mm) {
		TransformationInOut tio = factory.createTransformationInOut();
		tio.setReference(ref);
		tio.setMetamodelReference(mmref);
		tio.setDirection(dir);
		tio.setMetamodel(mm);
		transfo.addInOut(tio);
		return tio;
	}
	
	/**
	 * Register a profile as input for the transformation (typically used when one of the entry is a UML model with profiles).
	 * @param transfo transformation in which to register the entry
	 * @param ref ref reference of the entry in the transformation, ie: the label used to reference the entry in the code (like "NSDPROFILE", "SMPROFILE", etc.)
	 * @param profile profile to register
	 * @return the newly created inout
	 */
	/*public TransformationInOut registerInOutProfile(Transformation transfo, String ref, Profile profile) {
		TransformationInOut tio = factory.createTransformationInOut();
		tio.setReference(ref);
		tio.setDirection(Direction.IN);
		tio.setMetamodel(profile);
		tio.setMetamodelReference("Profile");
		transfo.addInOut(tio);
		return tio;
	}*/
	
	/**
	 * Register a UML input/output as well as every UML profiles involved in it.
	 * Ensure there is no duplicates in inputs for the profiles.
	 * @param transfo transformation in which to register the entries
	 * @param ref reference of the entry in the transformation, ie: the label used to reference the entry in the code (like "IN1", "OUT2", etc.)
	 * @param mmref reference of the entry meta-model in the transformation (ie: if the configuration is of form "Foo: Bar", the meta-model reference is 'Bar')
	 * @param dir direction of the entry (either IN or OUT)
	 * @param umlMetaModel the metamodel corresponding to UML 
	 * @param profiles a (String=>Profile) dictionary associating a reference for the profile (as used in the code) with the corresponding profile
	 * @return a collection of inouts, one for each entry (UML model + profiles); the first element of the resulting list is always the "main" configuration
	 */
	public TransformationInOut registerInOutUML(Transformation transfo, String ref, String mmref, Direction dir, MetaModel umlMetaModel, Collection<Profile> profiles) {
		TransformationInOut inout = registerInOut(transfo, ref, mmref, dir, umlMetaModel);
		inout.getProfiles().addAll(profiles);
		return inout;
	}
	
	// Execute a transformation
	// Assuming latest resources in history has been created but does not exist (e.g.: is a place holder) for outputs
	/**
	 * Execute the given transformation with the given execution (which is essentially a list of configurations).
	 * Will use, for the output, the latest resources created; the caller must ensure resources has been correctly created
	 * prior to the call so that they are not overridden plain and simple.
	 * This will also set the origin of the outputs accordingly amd modify the trace of the transformation.
	 * @param transformation transformation to execute
	 * @param exec execution to pass to the transformation
	 */
	public void executeTransformation(Transformation transformation, TransformationExecution exec) {
		//transformation.execute(exec);
		for (TransformationConfiguration conf : exec.getConfigurations()) {
			if (conf.getInout().getDirection() == Direction.OUT) {
				TransformationResult tr = factory.createTransformationResult();
				tr.setConfiguration(conf);
				tr.setExecution(exec);
				tr.setTransformation(transformation);
				Model m = conf.getModel();
				m.setExists(true);
				m.setOrigin(tr);
			}
		}
		//transformation.addTrace(exec);
	}
	
	/**
	 * Create and append a configuration to an execution.
	 * @param te the execution to which the configuration will be appended
	 * @param io the inout to configure
	 * @param model the model that will be fed in or retrieved from the transformation
	 * @return the created configuration
	 */
	public TransformationConfiguration appendConfiguration(TransformationExecution te, TransformationInOut io, Model model) {
		TransformationConfiguration tc = factory.createTransformationConfiguration();
		tc.setInout(io);
		tc.setModel(model);
		te.addConfiguration(tc);
		return tc;
	}
	
	/**
	 * Create and append a configuration to an execution.
	 * @param te the execution to which the configuration will be appended
	 * @param ref the reference to the inout to configure
	 * @param model the model that will be fed in or retrieved from the transformation
	 * @return the created configuration
	 */
	public TransformationConfiguration appendConfiguration(TransformationExecution te, String ref, Model model) {
		Transformation t = te.getConfigurations().get(0).getInout().getTransformation();
		TransformationInOut inout = null;
		for (TransformationInOut io : t.getInouts()) {
			if (io.getReference().equals(ref)) {
				inout = io;
				break;
			}
		}
		if (inout == null)
			return null;
		return appendConfiguration(te, inout, model);
	}
	
	/**
	 * Create a base execution for the given transformation. This execution will contain only the profiles used
	 * by the UML entries (maybe empty).
	 * @param transfo the transformation for which to create the execution
	 * @return the newly created execution
	 */
	public TransformationExecution makeBaseExecution(Transformation transfo) {
		TransformationExecution te = factory.createTransformationExecution();
		
		/*for (TransformationInOut io : transfo.getInouts()) {
			if (io.getMetamodel() instanceof Profile)
				appendConfiguration(te, io, io.getMetamodel());
		}*/
		
		return te;
	}
	
	/**
	 * Prepare an execution before doing the transformation.
	 * This will basically create any required output by cloning outputs and ensure the latest models have been fed as inputs
	 * @param exec execution to prepare
	 * @return new execution
	 */
	public TransformationExecution prepareExecution(TransformationExecution exec) {
		for (TransformationConfiguration conf : exec.getConfigurations()) {
			if (conf.getInout().getDirection() == Direction.OUT/* && conf.getModel().isExists()*/) {
				Model model = (Model)cloneResource(conf.getModel(), null, null, false);
				conf.setModel(model);
			} else {
				Model latest = (Model)conf.getModel().getHistory().latest(true);
				conf.setModel(latest);
			}
		}
		return exec;
	}
	
	// Helpers
	/**
	 * Build a "UserProvided" origin object
	 * @return the requested object
	 */
	public Origin userProvidedOrigin() {
		return factory.createUserProvided();
	}
	
	/**
	 * Build a "Unknown" origin object
	 * @return the requested object
	 */
	public Origin unknownOrigin() {
		return factory.createUnknown();
	}
	
	/**
	 * Build a "Discovered" origin object
	 * @return the requested object
	 */
	public Origin discoveredOrigin() {
		return factory.createDiscovered();
	}
	
	/**
	 * Build an empty metadata set
	 * @return the requested object
	 */
	public MetaData emptyMetaData() {
		return factory.createMetaData();
	}
	
	/**
	 * Build a metadata object based on its version and timestamp.
	 * @param version version to be put in the metadata
	 * @param ts timestamp to be put in the metadata
	 * @return the requested object
	 */
	public MetaData makeMetaData(String version, Timestamp ts) {
		MetaData md = factory.createMetaData();
		md.setVersion(version);
		md.setTimestamp(ts);
		return md;
	}
	
	// Misc
	/**
	 * Generate an URI (typically, for a place holder) from a metamodel.
	 * The generated URI will be of the form: (platform URI) tmp/&lt;name of the metamodel&gt;&lt;hex random long integer&gt;.&lt;extension&gt;
	 * @param name base name of the resource
	 * @param extension the extension used for the generation (e.g.: xmi, uml, ecore, etc.)
	 * @return the generated URI
	 */
	static private URI generateURI(String base, String name, String extension) {
		URI u = URI.createFileURI(base).appendSegment(name).appendFileExtension(extension);
		return u;
	}
	
	/**
	 * Generate a place holder name.
	 * The generated string will be of the form: PlaceHolder&lt;hex random long integer&gt;
	 * @return
	 */
	static private String generatePlaceHolderName(MetaModel mm, Collection<Profile> profiles) {
		long token = Math.abs((new Random()).nextLong());
		StringBuffer sb = new StringBuffer();
		sb.append(mm.getName());
		if (profiles != null) {
			for (Profile p : profiles) {
				sb.append("_");
				sb.append(p.getName());
			}
		}
		sb.append(Long.toHexString(token));
		return sb.toString();
	}
}
