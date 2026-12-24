/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Omar Hassane
 ******************************************************************************/
package ca.magic.processenactment.enacter.processmodel.atlhandler;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.emf.common.util.URI;
import org.eclipse.m2m.atl.common.ATL.Module;
import org.eclipse.m2m.atl.core.ATLCoreException;
import org.eclipse.m2m.atl.core.IExtractor;
import org.eclipse.m2m.atl.core.IInjector;
import org.eclipse.m2m.atl.core.IModel;
import org.eclipse.m2m.atl.core.IReferenceModel;
import org.eclipse.m2m.atl.core.ModelFactory;
import org.eclipse.m2m.atl.core.launch.ILauncher;
import org.eclipse.m2m.atl.emftvm.launcher.compat.EMFTVMLauncher;
import org.eclipse.m2m.atl.core.emf.EMFExtractor;
import org.eclipse.m2m.atl.core.emf.EMFInjector;
import org.eclipse.m2m.atl.core.emf.EMFModel;
import org.eclipse.m2m.atl.core.emf.EMFModelFactory;
import org.eclipse.m2m.atl.core.emf.EMFReferenceModel;
import org.eclipse.m2m.atl.engine.compiler.AtlCompiler;
import org.eclipse.m2m.atl.engine.emfvm.launch.EMFVMLauncher;

import ca.magic.processenactment.MgM.Direction;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.enacter.processmodel.handlers.AbstractTransformationProcessModelHandler;
import ca.magic.processenactment.loaders.atl.ATLTransformationLoader;
import ca.magic.processenactment.traceabilitySupport.TransformationAugmenter;



/**
 * Implementation of IProcessModelHandler for dealing with ATL transformations.
 */
public class ATLTransformationHandler extends AbstractTransformationProcessModelHandler {
	/**
	 * Alias of the model holding the refining trace (when using ATL in refining mode).
	 */
	private static final String REFINING_TRACE_MODEL_ALIAS = "refiningTrace";
	
	/**
	 * Alias of the meta-model of the refining trace (when using ATL in refining mode).
	 */
	private static final String REFINING_TRACE_METAMODEL_ALIAS = "RefiningTrace";
	
	/**
	 * ATL transformation launcher.
	 */
	private ILauncher transformationLauncher = new EMFTVMLauncher();
	
	/**
	 * ATL model factory.
	 */
	private ModelFactory modelFactory = new EMFModelFactory();
	
	/**
	 * ATL resource injector.
	 */
	private IInjector injector = new EMFInjector();
	
	/**
	 * ATL resource extractor.
	 */
	private IExtractor extractor = new EMFExtractor();
	
	/**
	 * Modul file.
	 */
	private FileInputStream module;
	
	/**
	 * Meta-models that have been loaded and need to be unloaded.
	 */
	private Set<IReferenceModel> loadedReferenceModels = new HashSet<>();
	
	/**
	 * Meta-models associated with their alias in the transformation.
	 */
	private Map<String,IReferenceModel> referenceModels = new HashMap<>();
	
	/***** REFINING RELATED STUFF *****/
	private static class RefinedModel {
		public InOut inConf, outConf;
		public IModel model;
		public RefinedModel(InOut i, InOut o) { inConf = i; outConf = o; }
	}
	
	/**
	 * Refining trace meta-model (when using ATL in refining mode).
	 * If null, ATL is being used in standard mode.
	 */
	private IReferenceModel refiningTraceReferenceModel = null;
	
	private Set<RefinedModel> refinedModels = new HashSet<>();
	
	/**
	 * Cstr.
	 * Profiles are set as being meta-models.
	 */
	public ATLTransformationHandler() {
		super(true);
	}

	List<URI> listofURIs = new ArrayList<URI>();
	
	private static Map<Transformation, String> LtraceMap = new HashMap<Transformation, String>();
	
	private static Set<URI> loadedInModels = new HashSet<>();
	 
	/**
	 * Execute the handler (occur only if handler has been properly initialized).
	 * @param monitor progress monitor to notify the user
	 * @throws Exception
	 */
	@Override
	public void execute(IProgressMonitor monitor) throws Exception {
		if (true) {
			return;
		}
		// Prepare transformation
		
		Set<IModel> loadedModels = new HashSet<>();
		
		
		// Inject models
		for (InOut inout : getInOuts()) {
			try {
				IModel model = appendConfiguration(inout.metamodelReference, inout.modelReference, inout.modelUri, referenceModels.get(inout.metamodelReference), inout.direction);
				loadedModels.add(model);
				if(inout.direction == Direction.IN){
					loadedInModels.add(inout.modelUri);
				}
	
			} catch (ATLCoreException exception) {
				throw new Exception("in file " + inout.modelUri + " (" + inout.modelReference + "," + inout.direction + ")", exception);
			}
		}
		Transformation transformation = transformation();
		String transformationName  = transformation.getName();
		IReferenceModel traceRef = modelFactory.newReferenceModel();
		injector.inject(traceRef, "file:/Users/marko/eclipse-workspaces/maple-t-2021-clean/ca.magic.processenactment.traceabilitySupport/resources/Trace.ecore");
		
		
		
		IModel traceModel = appendConfiguration("Trace", "trace", URI.createURI("file:/Users/marko/TraceModel_"+transformationName+".ecore"), traceRef, Direction.OUT);
		loadedModels.add(traceModel);
		
		LtraceMap.put(transformation, "TraceModel_"+transformationName);
		
		// Deal with refined models
		for (RefinedModel refined : refinedModels) {
			// 1. Copy input model to output model (and use output as both in and out)
			File outFile = new File(refined.outConf.modelUri.toFileString());
			if (!outFile.getParentFile().exists())
				outFile.getParentFile().mkdirs();
			Files.copy(
				new File(refined.inConf.modelUri.toFileString()).toPath(),
				outFile.toPath(),
				StandardCopyOption.REPLACE_EXISTING
			);
			
			// 2. Add in-out model
			try {
				refined.model = appendConfiguration(
					refined.inConf.metamodelReference,
					refined.inConf.modelReference,
					refined.outConf.modelUri,
					referenceModels.get(refined.inConf.metamodelReference)
				);
				loadedModels.add(refined.model);
			} catch (ATLCoreException exception) {
				throw new Exception("in file " + refined.inConf.modelUri + " (" + refined.inConf.modelReference + "/" + refined.outConf.modelReference + ")", exception);
			}
		}
		
		// Refining Trace model
		if (refiningTraceReferenceModel != null) {
			IModel refiningTraceModel = appendConfiguration(
					REFINING_TRACE_METAMODEL_ALIAS,
					REFINING_TRACE_MODEL_ALIAS,
					null,
					refiningTraceReferenceModel,
					Direction.OUT
			);
			loadedModels.add(refiningTraceModel);
		}
		
		// Launch transformation
		try {
			
			
			
			HashMap<String,Object> options =  new HashMap<String,Object>() ;
			options.put("allowInterModelReferences", true) ;    // to support inter-model references when running ATL transformations
			
			
			
			transformationLauncher.launch(ILauncher.RUN_MODE, monitor, options, module);
			
		} catch (Exception e) {
			//throw new Exception("in transformation " + this.transformation().getName() + ": " + e.getMessage(), e);
		}
		
		// Update MgM
		//manager().executeTransformation(transformation(), execution());
		// Extract models
		for (InOut inout : getInOuts()) {
		
			if (inout.direction == Direction.OUT) {
				IModel model = transformationLauncher.getModel(inout.modelReference);
				System.out.println("Model URIS ----->: " +inout.modelUri.toString());
				extractor.extract(model, inout.modelUri.toString());
				
			}
		}
		extractor.extract(traceModel, "file:/Users/marko/TraceModel_"+transformationName+".ecore");
		// Extract refined models
		for (RefinedModel refined : refinedModels) {
			extractor.extract(refined.model, refined.outConf.modelUri.toString());
		}
		
		// Unload models when necessary
		if (modelFactory instanceof EMFModelFactory) {
			EMFModelFactory emffactory = (EMFModelFactory)modelFactory;
			for (IModel model : loadedModels) {
				if (model instanceof EMFModel)
					emffactory.unload((EMFModel)model);
			}
			for (IReferenceModel refmodel : loadedReferenceModels) {
				if (refmodel instanceof EMFReferenceModel)
					emffactory.unload((EMFReferenceModel)refmodel);
			}
		}
	}

	/**
	 * Initialize the handler with every information needed to be executed.
	 * This allows to carry on the initialization during the initialization phase of the enactment
	 * so that the execution is as smooth as possible.
	 * @param manager the megamodel (as a manager) from which resources are taken
	 * @param resource the main resource to enact (typically, a transformation)
	 * @param parameters parameters to enact the resource (content is implementation dependent)
	 * @throws Exception
	 */
	@Override
	public void initialize(MgMManager manager, Resource resource, Map<String,Object> parameters) throws Exception {
		super.initialize(manager, resource, parameters);
		
//		return;
		//Augment Transformation with Traceability
		TransformationAugmenter traceAugmenter = new TransformationAugmenter();
		traceAugmenter.augmentTransformation(resource);
		referenceModels.clear();
		loadedReferenceModels.clear();
		refiningTraceReferenceModel = null;
		
		// Get ASM from ATL file
		URI asmuri = resource.getUri().trimFileExtension().appendFileExtension("emftvm");
		
		// If does not exist, compile it
		File file = new File(asmuri.toFileString());
		if (!file.exists()) {
			FileInputStream input = new FileInputStream(resource.getUri().toFileString());
			AtlCompiler.compile(new InputStreamReader(input), asmuri.toFileString());
		}
		
		// Setup module
		module = new FileInputStream(asmuri.toFileString());
				
		// Create a transformation execution
		transformationLauncher.initialize(new HashMap<String,Object>());
		
		for (InOut inout : getInOuts()) {
			 listofURIs.add(inout.modelUri);
			   
			if (!loadedReferenceModels.contains(inout.metamodelReference)) {
				IReferenceModel ref = modelFactory.newReferenceModel();
				injector.inject(ref, inout.metamodelUri.toString());
				referenceModels.put(inout.metamodelReference, ref);
				loadedReferenceModels.add(ref);
			}
		}
		
		// Also: initialize the RefiningTraceMetamodel and the models being refined
		Module atlmodule = ATLTransformationLoader.loadModule(resource.getUri());
		if (atlmodule.isIsRefining()) {
			// Initialize refining trace
			refiningTraceReferenceModel = modelFactory.getBuiltInResource("RefiningTrace.ecore");
			
			// Guess models being defined
			Map<String,Set<InOut>> byMetaModel = new HashMap<>();
			
			// Sort models by meta-model alias (in a dictionary of the form { meta-model alias => set of inouts with that meta-model })
			 
			for (InOut io : getInOuts()) {
				  
				   listofURIs.add(io.modelUri);
				   
				
				if (byMetaModel.get(io.metamodelReference) == null)
					byMetaModel.put(io.metamodelReference, new HashSet<InOut>());
				
				byMetaModel.get(io.metamodelReference).add(io);
			}
			
			// For each set of inouts with the same meta-model, we try to find (in, out) pairs that
			// could be refined
			for (Set<InOut> inouts : byMetaModel.values()) {
				if (inouts.size() != 2) // A pair has two elements so we skip every non conforming set
					continue;
				
				// Get the two elements (in an arbitrary order)
				Iterator<InOut> it = inouts.iterator();
				InOut in = it.next(), out = it.next();
				
				// In case in and out are not corresponding (meaning in contains the output and vice versa)
				// we swap them
				if (in.direction == Direction.OUT) {
					InOut tmp = in;
					in = out;
					out = tmp;
				}
				
				// If in still contains an output, that means that both in and out are outputs
				// (same thing with out being an input)
				if (in.direction == Direction.OUT || out.direction == Direction.IN)
					continue;
				
				// We do not want those in/outs to be treated like the other models so we put them apart
				getInOuts().remove(in);
				getInOuts().remove(out);
				refinedModels.add(new RefinedModel(in, out));
			}
		}
		
		
		
		

	}
	
	/**
	 * Helper function for creating a model and adding it to the launcher.
	 * @param mmref alias of the meta-model
	 * @param ref alias of the model
	 * @param modelUri URI of the model
	 * @param refmodel IReferenceModel corresponding to the meta-model
	 * @param dir direction
	 * @return the created IModel
	 * @throws ATLCoreException
	 */
	private IModel appendConfiguration(String mmref, String ref, URI modelUri, IReferenceModel refmodel, Direction dir) throws ATLCoreException {
		IModel imodel = modelFactory.newModel(refmodel);
		if (dir == Direction.IN) {
			injector.inject(imodel, modelUri.toString());
			transformationLauncher.addInModel(imodel, ref, mmref);
		} else {
			transformationLauncher.addOutModel(imodel, ref, mmref);
		}
		
		return imodel;
	}
	
	/**
	 * Helper function for creating a input/output model and adding it to the launcher.
	 * @param mmref alias of the meta-model
	 * @param ref alias of the model
	 * @param modelUri URI of the model
	 * @param refmodel IReferenceModel corresponding to the meta-model
	 * @return the created IModel
	 * @throws ATLCoreException
	 */
	private IModel appendConfiguration(String mmref, String ref, URI modelUri, IReferenceModel refmodel) throws ATLCoreException {
		IModel imodel = modelFactory.newModel(refmodel);
		injector.inject(imodel, modelUri.toString());
		transformationLauncher.addInOutModel(imodel, ref, mmref);
		return imodel;
	}
	
	public static Map<Transformation,String> getLtraceMap(){
		return LtraceMap ;
	}
	
	public static Set<URI> getInModels(){
		return loadedInModels;
	}
	
}
