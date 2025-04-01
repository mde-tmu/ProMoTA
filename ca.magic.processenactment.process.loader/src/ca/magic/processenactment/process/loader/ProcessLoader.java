/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Omar Hassane
 ******************************************************************************/
package ca.magic.processenactment.process.loader;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import ca.magic.processenactment.MgM.MetaData;
import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Profile;
import ca.magic.processenactment.MgM.Timestamp;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.loaders.IModelLoader;
import ca.magic.processenactment.loaders.ITransformationLoader;
import ca.magic.processenactment.loaders.ModelLoaderException;
import ca.magic.processenactment.loaders.ModelLoaderFactory;
import ca.magic.processenactment.loaders.ecore.EcoreMetaModelLoader;
import ca.magic.processenactment.loaders.uml.UMLModelLoader;
import ca.magic.processenactment.process.ProcessPackage;
import ca.magic.processenactment.process.Value;
import ca.magic.processenactment.process.Direction;
import ca.magic.processenactment.process.ModelValue;
import ca.magic.processenactment.process.Parameter;
import ca.magic.processenactment.process.Process;

public class ProcessLoader implements ITransformationLoader {
	/**
	 * Name of the meta-model.
	 */
	public final static String PROCESS_METAMODEL_NAME = "Process";
	
	/**
	 * URI of the meta-model.
	 */
	public final static String PROCESS_METAMODEL_URI = ProcessPackage.eNS_URI;
	
	/**
	 * Version of the meta-model.
	 */ 
	public final static String PROCESS_METAMODEL_VERSION = "0.1";
	
	/**
	 * File extension for the instances of the meta-model.
	 */
	public final static String PROCESS_FILE_EXTENSION = ProcessPackage.eFILE_EXTENSION;
	
	/**
	 * Meta-model.
	 */
	private MetaModel metamodel;
	
	/**
	 * Resource set (for loading purposes).
	 */
	private ResourceSet rscset;

	/**
	 * Prepare the model loader for reading resources (typically: register the packages
	 * that will be used, like Ecore ou UML, as well as the XMI loaders, etc.)
	 * @param resset resource set in which to register the model loader resources
	 * @throws ModelLoaderException
	 */
	@Override
	public void registerResource(ResourceSet resset) throws ModelLoaderException {
		IModelLoader.registerMetaModel(resset, ProcessPackage.eNS_URI, ProcessPackage.eINSTANCE);
		IModelLoader.registerExtension(resset, ProcessPackage.eFILE_EXTENSION, new XMIResourceFactoryImpl());
		
		rscset = resset;
	}

	/**
	 * Register the meta-model that corresponds to this model loader (e.g.: Ecore,
	 * UML, ATL, etc.).
	 * @param manager the manager in which to do the registering.
	 * @throws ModelLoaderException
	 */
	@Override
	public void registerMetamodel(MgMManager manager) throws ModelLoaderException {
		ca.magic.processenactment.MgM.Resource mm = manager.get(EcoreMetaModelLoader.ECORE_METAMODEL_NAME);
		
		if (mm == null || !(mm instanceof MetaModel))
			throw new ModelLoaderException(ProcessLoader.class, "Ecore meta model cannot be found");
		
		MetaModel ecoremm = (MetaModel)mm;
		metamodel = IModelLoader.registerInMgM(manager, PROCESS_METAMODEL_NAME, URI.createURI(PROCESS_METAMODEL_URI), PROCESS_METAMODEL_VERSION, ecoremm);
	}

	/**
	 * Test if the given resource (represented by an URI) can be loaded by this model loader.
	 * Note that this should only be a superficial check; any errors regarding content should
	 * be revealed in the doRegister() method.
	 * @param uri the resource to test
	 * @return true if the URI is conform
	 */
	@Override
	public boolean isConform(URI uri) {
		String fileName = uri.lastSegment();
		String parts[] = fileName.split("\\.");
		
		if (parts.length < 2)
			return false;
		
		return parts[parts.length-1].equals(PROCESS_FILE_EXTENSION);
	}

	/**
	 * Name of the model loader (typically, name of the meta-model this loader deal with).
	 * @return model loader name
	 */
	@Override
	public String getName() {
		return PROCESS_METAMODEL_NAME;
	}
	
	/**
	 * Get the file extension (usually) associated with the models this loader can load.
	 * @return file extension (without the dot)
	 */
	@Override
	public String getModelExtension() {
		return PROCESS_FILE_EXTENSION;
	}

	/**
	 * Get the meta-model of the models this model loader can deal with.
	 * The meta-model create should not belong to any megamodel (so that it can be used by
	 * anyone).
	 * @return the meta-model
	 */
	@Override
	public MetaModel getCorrespondingMetaModel() {
		return metamodel;
	}

	/**
	 * Load the resource specified by the given URI
	 * @param uri URI of the resource
	 * @return the resource loaded (as an Ecore Resource)
	 * @throws ModelLoaderException
	 */
	@Override
	public Resource load(URI uri) throws ModelLoaderException {
		
		return IModelLoader.load(rscset, uri);
	}

	/**
	 * Register a resource inside a megamodel.
	 * @param manager megamodel in which to register the resource.
	 * @param uri URI of the resource to register
	 * @return the megamodel resource created by registering
	 * @throws ModelLoaderException
	 */
	@Override
	public ca.magic.processenactment.MgM.Resource doRegister(MgMManager manager, URI nuri) throws ModelLoaderException {
		URI uri = IModelLoader.normalize(nuri);
		
		 System.out.println("Process Loader.java ----------  NURI PROCESS " +nuri );
		System.out.println("Process Loader.java ---------- UR PPROCESS : " +uri);
		// Load model and retrieve name 
		String name = "";
		Resource r = load(uri);
		
		System.out.println("Process Loader.java ---------- Resource Process : " +r);
		System.out.println("Process Loader.java ---------- Process resource content : " +r.getContents());
		EObject eobj = r.getContents().get(0);
		Process process = null;
		
		if (eobj instanceof Process) {
			process = (Process)eobj;
			name = process.getName();
		}
		
		if (process == null || name == null) {
			throw new ModelLoaderException(ProcessLoader.class, "Illformed process specification.");
		}
		
		// Check existence of the model in the megamodel
		IModelLoader.checkExistence(manager, name, uri);
		
		// Generate meta-data
		Timestamp ts = null;
		try {
			ts = Timestamp.fromURI(uri);
		} catch (IOException io) {
			ts = Timestamp.now();
		}
		MetaData md = manager.makeMetaData(null, ts);
		
		// Register transformation
		Transformation trans = manager.registerTransformation(name, uri, manager.userProvidedOrigin(), md, metamodel);
		
		// If already filled: empty it (to avoid stacking in/outs)
		if (!trans.getInouts().isEmpty()) {
			trans = (Transformation)manager.cloneResource(trans, null, md, true);
			trans.getInouts().clear();
		}
		
		// Read the ModelValue of the process (which holds its inputs/outputs)
		for (Parameter p : process.getParameters()) {
			Value v = p.getValue();
			if (v instanceof ModelValue) {
				ModelValue modelvalue = (ModelValue)v;
				
				// Retrieve meta-model
				URI mmuri = IModelLoader.normalize(modelvalue.getMetaModel());
				MetaModel metamodel = tryRetrieving(manager, mmuri);
				if (metamodel == null)
					throw new ModelLoaderException(ProcessLoader.class, "Cannot load meta-model '" + modelvalue.getMetaModelReference() + "' @ <" + mmuri + ">");
				
		
				
				// Register in/out
				if (metamodel instanceof Profile) {
					System.out.println("TEST PROFILE PROCESS ");
					MetaModel umlMetaModel = (MetaModel)manager.get(UMLModelLoader.UML_METAMODEL_NAME);
					List<Profile> profiles = new ArrayList<>();
					profiles.add((Profile)metamodel);
					manager.registerInOutUML(trans, modelvalue.getModelReference(), modelvalue.getMetaModelReference(), getMgMDirection(modelvalue.getDirection()), umlMetaModel, profiles);
				} else {
				
				manager.registerInOut(
						trans,
						modelvalue.getModelReference(),
						modelvalue.getMetaModelReference(),
						getMgMDirection(modelvalue.getDirection()),
						metamodel
				);
				}
			}
		}
		
		return trans;
	}
	
	/**
	 * Try to retrieve a meta-model from the manager using its URI or register it with\
	 * the informations given.
	 * @param manager megamodel
	 * @param uri URI of the meta-model
	 * @return the already existing meta-model or newly registered one
	 * @throws ModelLoaderException
	 */
	private static MetaModel tryRetrieving(MgMManager manager, URI uri) throws ModelLoaderException {
		MetaModel mm = null;
		ca.magic.processenactment.MgM.Resource r = manager.getByURI(uri);
		
		if (r == null) {
			IModelLoader ml = ModelLoaderFactory.defaultFactory().guessModelLoader(uri);
			if (ml != null)
				r = ml.doRegister(manager, uri);
		}
		
		if (r != null && r instanceof MetaModel) {
			mm = (MetaModel)r;
		}
		
		return mm;
	}
	
	/**
	 * Retrieve MgM Direction from Process Direction.
	 * @param dir direction
	 * @return normalized direction
	 */
	private static ca.magic.processenactment.MgM.Direction getMgMDirection(ca.magic.processenactment.process.Direction dir) {
		if (dir == Direction.INPUT)
			return ca.magic.processenactment.MgM.Direction.IN;
		else
			return ca.magic.processenactment.MgM.Direction.OUT;
	}

}
