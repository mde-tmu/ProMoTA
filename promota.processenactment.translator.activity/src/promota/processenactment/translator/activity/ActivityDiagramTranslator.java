/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.translator.activity;

import java.io.File;
import java.io.IOException;
import java.net.URL;

import org.eclipse.core.runtime.FileLocator;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.Platform;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;

import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.MgMPackage;
import ca.magic.processenactment.MgM.ProcessModel;
import ca.magic.processenactment.enacter.processmodel.handlers.ProcessModelHandlerFactory;
import ca.magic.processenactment.launcher.ITranslater;
import ca.magic.processenactment.launcher.TranslationException;
import ca.magic.processenactment.schedule.Schedule;
import ca.magic.processenactment.schedule.SchedulePackage;
import ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage;

import org.eclipse.epsilon.common.parse.problem.ParseProblem;
import org.eclipse.epsilon.common.util.StringProperties;
import org.eclipse.epsilon.emc.emf.EmfModel;
import org.eclipse.epsilon.emc.uml.UmlModel;
import org.eclipse.epsilon.eol.dt.ExtensionPointToolNativeTypeDelegate;
import org.eclipse.epsilon.eol.exceptions.EolRuntimeException;
import org.eclipse.epsilon.eol.exceptions.models.EolModelLoadingException;
import org.eclipse.epsilon.eol.execute.context.Variable;
import org.eclipse.epsilon.eol.models.IRelativePathResolver;
import org.eclipse.epsilon.eol.types.EolAnyType;
import org.eclipse.epsilon.eol.types.EolType;
import org.eclipse.epsilon.etl.EtlModule;

import org.eclipse.uml2.uml.UMLPackage;

/**
 * Translator for UML Activity Diagram based process models.
 * This translator is only a wrapper for executing an ETL transformation.
 */
public class ActivityDiagramTranslator implements ITranslater {
	/**
	 * Name of the megamodel meta-model in the transformation.
	 */
	private static final String MGM_NAME = "MgM";
	
	/**
	 * Name of the weaving meta-model in the transformation.
	 */
	private static final String WEAVE_NAME = "Weave";
	
	/**
	 * Name of the schedule meta-model in the transformation.
	 */
	private static final String SCHEDULE_NAME = "schedule";
	
	/**
	 * Name of the UML meta-model in the transformation.
	 */
	private static final String UML_NAME = "UML";
	
	/**
	 * Path to the ETL transformation (main) module.
	 */
	private static final String MODULE_PATH = "transformations/ScheduleGen.etl";
	
	/**
	 * Name of the handler factory variable.
	 */
	private static final String HANDLER_FACTORY_VARIABLE = "handlerFactory";
	
	
	/**
	 * Output model (the resulting schedule).
	 */
	private EmfModel schedmodel;
	
	/**
	 * ETL module.
	 */
	private EtlModule module;
	
	/**
	 * Initialize the translation process.
	 * This will basically instanciate and configure the module.
	 * @param handlerFactory handler factory that will be used to configure the actions in the schedule
	 * @param processmodel source process model
	 * @throws TranslationException
	 */
	//@Override
	public void initialize(MgMManager manager, ProcessModelHandlerFactory hf, ProcessModel pm) throws TranslationException {
		URL fileUrl = Platform.getBundle(Activator.PLUGIN_ID).getEntry(MODULE_PATH);
		File file = null;
		
		try {
			URL resolved = FileLocator.resolve(fileUrl);
			file = new File(resolved.getFile());
		} catch (IOException e1) {
			throw new RuntimeException("Cannot find main module!");
		}
		
		try {
			// Create module
			module = new EtlModule();
			module.parse(file);
			
			if (!module.getParseProblems().isEmpty()) {
				for (ParseProblem p : module.getParseProblems())
					Activator.logger().logError(p.toString());
				throw new RuntimeException("Problem detected in module!");
			}
			
			// Add native delegates
			module.getContext().getNativeTypeDelegates().add(new ExtensionPointToolNativeTypeDelegate());
			
			// Add models
			URI mgmuri = EcoreUtil.getURI(pm).trimFragment();
			createEmfModel(MGM_NAME, mgmuri, URI.createURI(MgMPackage.eNS_URI), true, false);
			createEmfModel(WEAVE_NAME, pm.getWeave().getHistory().latest(true).getUri(), URI.createURI(WeavePackage.eNS_URI), true, false);
			schedmodel = createEmfModel(SCHEDULE_NAME, null, URI.createURI(SchedulePackage.eNS_URI), false, false);
			createUmlModel(UML_NAME, pm.getHistory().latest(true).getUri(), true, false);
			
			// Add parameters
			addVariable(HANDLER_FACTORY_VARIABLE, hf, true);
		} catch (EolModelLoadingException e) {
			throw new TranslationException("Problem while loading resources", e);
		} catch (Exception e) {
			throw new TranslationException("Problem while parsing main module", e);
		}
	}
	
	/**
	 * Translate the process model given in initialize() to a schedule.
	 * This will simply execute the configured module.
	 * @param monitor progress monitor to notify the user of the advancement
	 * @throws TranslationException
	 */
	//@Override
	public void translate(IProgressMonitor monitor) throws TranslationException {
		try {
			module.execute();
		} catch (EolRuntimeException e) {
			throw new TranslationException("Problem while translating", e);
		}
	}

	/**
	 * Result of the translation
	 * @return the result (null before translate)
	 */
	//@Override
	public Schedule result() {
		for (EObject r : schedmodel.getResource().getContents())
			if (r instanceof Schedule)
				return (Schedule)r;
		return null;
	}
	
	/**
	 * Finalize function to free the models (if needed).
	 */
	protected final void finalize() {
		if (module != null)
			module.getContext().getModelRepository().dispose();
	}
	
	/**
	 * Helper function for adding a variable to the module.
	 * @param key name of the variable
	 * @param value value of the variable
	 * @param readOnly whether or not the variable is read only
	 * @return the created variable
	 */
	protected Variable addVariable(String key, Object value, boolean readOnly) {
		EolType type = new EolAnyType();
		Variable var = new Variable(key, value, type, readOnly);
		module.getContext().getFrameStack().put(var);
		return var;
	}
	
	/**
	 * Create an EMF model used in the module.
	 * @param name alias of the model in the module
	 * @param model URI of the model
	 * @param metamodel URI of the meta-model this model conforms to
	 * @param readOnLoad if the model should be read on load
	 * @param storeOnDisposal if the model should be stored when disposed
	 * @return the created model
	 * @throws EolModelLoadingException
	 */
	protected EmfModel createEmfModel(String name, URI model, URI metamodel, boolean readOnLoad, boolean storeOnDisposal) throws EolModelLoadingException {
		EmfModel emfModel = new EmfModel();
		StringProperties properties = new StringProperties();
		properties.put(EmfModel.PROPERTY_NAME, name);
		properties.put(EmfModel.PROPERTY_METAMODEL_URI, metamodel.toString());
		if (model != null) properties.put(EmfModel.PROPERTY_MODEL_URI, model.toString());
		properties.put(EmfModel.PROPERTY_READONLOAD, readOnLoad + "");
		properties.put(EmfModel.PROPERTY_STOREONDISPOSAL, storeOnDisposal + "");
		emfModel.load(properties, (IRelativePathResolver) null);
		
		module.getContext().getModelRepository().addModel(emfModel);
		
		return emfModel;
	}
	
	/**
	 * Create a UML model used in the module.
	 * @param name alias of the model in the module
	 * @param model URI of the model
	 * @param readOnLoad if the model should be read on load
	 * @param storeOnDisposal if the model should be stored when disposed
	 * @return the created model
	 * @throws EolModelLoadingException
	 */
	protected UmlModel createUmlModel(String name, URI model, boolean readOnLoad, boolean storeOnDisposal) throws EolModelLoadingException {
		UmlModel umlModel = new UmlModel();
		StringProperties properties = new StringProperties();
		properties.put(EmfModel.PROPERTY_NAME, name);
		properties.put(EmfModel.PROPERTY_METAMODEL_URI, UMLPackage.eNS_URI);
		if (model != null) properties.put(EmfModel.PROPERTY_MODEL_URI, model.toString());
		properties.put(EmfModel.PROPERTY_READONLOAD, readOnLoad + "");
		properties.put(EmfModel.PROPERTY_STOREONDISPOSAL, storeOnDisposal + "");
		umlModel.load(properties, (IRelativePathResolver) null);
		
		module.getContext().getModelRepository().addModel(umlModel);
		
		return umlModel;
	}
}
