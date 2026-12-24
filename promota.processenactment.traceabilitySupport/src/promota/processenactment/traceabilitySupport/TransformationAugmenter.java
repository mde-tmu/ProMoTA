/*******************************************************************************
 * Traceability Support.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Omar Hassane
 ******************************************************************************/
package ca.magic.processenactment.traceabilitySupport;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.HashMap;

import org.eclipse.core.runtime.NullProgressMonitor;
import org.eclipse.emf.common.util.URI;
import org.eclipse.m2m.atl.core.ATLCoreException;
import org.eclipse.m2m.atl.core.IExtractor;
import org.eclipse.m2m.atl.core.IInjector;
import org.eclipse.m2m.atl.core.IModel;
import org.eclipse.m2m.atl.core.ModelFactory;
import org.eclipse.m2m.atl.core.emf.EMFExtractor;
import org.eclipse.m2m.atl.core.emf.EMFInjector;
import org.eclipse.m2m.atl.core.emf.EMFModelFactory;
import org.eclipse.m2m.atl.core.launch.ILauncher;
import org.eclipse.m2m.atl.engine.emfvm.launch.EMFVMLauncher;
import org.eclipse.m2m.atl.core.IReferenceModel;

import ca.magic.processenactment.MgM.Resource;


/**
 * Implementation of Traceability augmenter for ATL transformations. 
 * It adds traceability support to ATL transformation before executing them.
 */
public class TransformationAugmenter {
	
	
public TransformationAugmenter() throws ATLCoreException{}
	
	/**
	 * ATL resource injector.
	 */
	private IInjector injector = new EMFInjector();
	
	/**
	 * ATL resource extractor.
	 */
	private IExtractor extractor = new EMFExtractor();
	
	
	/**
	 * ATL Metamodel.
	 */
	private static final String ATL_MM = "http://www.eclipse.org/gmt/2005/ATL";
	
	
	/**
	 * ATL model factory.
	 */
	private ModelFactory modelFactory = new EMFModelFactory();
	
	/**
	 * ATL Launcher.
	 */
	private ILauncher transformationAugmenter = new EMFVMLauncher();
	
	
	/**
	 * ATL Metamodel Reference.
	 */
	private IReferenceModel atlReference = modelFactory.newReferenceModel();
	
	/**
	 * Injects a resource (a transformation in this case) into an IModel
	 * @param transformation the transformation to inject
	 * @throws ATLCoreException
	 */
	public IModel injectTransformation(Resource transformation) throws ATLCoreException{
		injector.inject(atlReference, ATL_MM);
		IModel inputTransformationModel = modelFactory.newModel(atlReference);
		injector.inject(inputTransformationModel, transformation.getUri().toString());	
		return inputTransformationModel;
	}
	
	
	/**
	 * Augments and extracts the enhanced resource (Transformation)
	 * @param transformation the transformation to augment
	 * @throws ATLCoreException
	 */
	public void augmentTransformation(Resource transformation) throws ATLCoreException, FileNotFoundException{
		IModel inputTransformationModel = injectTransformation(transformation);
		IReferenceModel refiningTraceMetamodel = modelFactory.getBuiltInResource("RefiningTrace.ecore");
		transformationAugmenter.initialize(new HashMap<String, Object>());
		HashMap<String,Object> options =  new HashMap<String,Object>() ;
		options.put("allowInterModelReferences", true) ;
		IModel refiningTraceModel = modelFactory.newModel(refiningTraceMetamodel);
		IModel outputTransformationModel = modelFactory.newModel(atlReference);
		transformationAugmenter.addInModel(inputTransformationModel, "IN", "ATL");
		transformationAugmenter.addOutModel(refiningTraceModel, "refiningTrace", "RefiningTrace");
		transformationAugmenter.addOutModel(outputTransformationModel, "OUT", "ATL");
	    URI augmenterAsmUri = URI.createURI("file:/Users/marko/eclipse-workspaces/maple-t-2021-clean/ca.magic.processenactment.traceabilitySupport/resources/TracerAdderV2.asm") ;
	    FileInputStream augmentedModule = new FileInputStream(augmenterAsmUri.toFileString());
	    transformationAugmenter.launch(ILauncher.RUN_MODE, new NullProgressMonitor(), options, augmentedModule);
	    extractor.extract(outputTransformationModel, transformation.getUri().trimFileExtension()+"_AUGMENTED.atl");
	    transformation.setUri( URI.createURI(transformation.getUri().trimFileExtension()+"_AUGMENTED.atl"));

	}

}
