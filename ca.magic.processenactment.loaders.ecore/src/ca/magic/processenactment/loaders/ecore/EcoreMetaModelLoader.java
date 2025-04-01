/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.loaders.ecore;

import ca.magic.processenactment.loaders.IModelLoader;
import ca.magic.processenactment.loaders.ModelLoaderException;

import org.eclipse.emf.ecore.ENamedElement;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.xmi.impl.EcoreResourceFactoryImpl;

import java.io.IOException;

import org.eclipse.emf.common.util.URI;

import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Timestamp;

/**
 * Model loader for Ecore-based meta-models.
 */
public class EcoreMetaModelLoader implements IModelLoader {
	/**
	 * Name of the Ecore (meta-)meta-model.
	 */
	public static final String ECORE_METAMODEL_NAME = "Ecore";
	
	/**
	 * URI of the Ecore meta-model.
	 */
	public static final String ECORE_METAMODEL_URI = EcorePackage.eNS_URI;
	
	/**
	 * Version of Ecore.
	 */
	public static final String ECORE_METAMODEL_VERSION = "2002";
	
	/**
	 * File extension for Ecore meta-models.
	 */
	public static final String ECORE_FILE_EXTENSION = "ecore";
	
	/**
	 * The Ecore (meta-)meta-model.
	 */
	private MetaModel ecore;
	
	/**
	 * Resource set.
	 */
	private ResourceSet rscset;

	/**
	 * Name of the model loader (typically, name of the meta-model this loader deal with).
	 * @return model loader name
	 */
	@Override
	public String getName() {
		return ECORE_METAMODEL_NAME;
	}
	
	/**
	 * Get the file extension (usually) associated with the models this loader can load.
	 * @return file extension (without the dot)
	 */
	@Override
	public String getModelExtension() {
		return ECORE_FILE_EXTENSION;
	}
	
	/**
	 * Prepare the model loader for reading resources (typically: register the packages
	 * that will be used, like Ecore ou UML, as well as the XMI loaders, etc.)
	 * @param resset resource set in which to register the model loader resources
	 * @throws ModelLoaderException
	 */
	@Override
	public void registerResource(ResourceSet resset) throws ModelLoaderException {
		IModelLoader.registerMetaModel(resset, EcorePackage.eNS_URI, EcorePackage.eINSTANCE);
		IModelLoader.registerExtension(resset, ECORE_FILE_EXTENSION, new EcoreResourceFactoryImpl());
		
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
		ecore = IModelLoader.registerInMgM(manager, ECORE_METAMODEL_NAME, URI.createURI(ECORE_METAMODEL_URI), ECORE_METAMODEL_VERSION, null);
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
		
		return parts[parts.length-1].equals(ECORE_FILE_EXTENSION);
	}

	/**
	 * Get the meta-model of the models this model loader can deal with.
	 * The meta-model create should not belong to any megamodel (so that it can be used by
	 * anyone).
	 * @return the meta-model
	 */
	@Override
	public MetaModel getCorrespondingMetaModel() {
		return ecore;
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
	public ca.magic.processenactment.MgM.Resource doRegister(MgMManager manager, URI uri) throws ModelLoaderException {
		String name = "";
		String fileName = uri.lastSegment();
		Resource r = load(uri);
		EObject eobj = r.getContents().get(0);
		
		if (eobj instanceof ENamedElement) {
			name = ((ENamedElement)eobj).getName();
		} else {
			name = fileName.substring(0, fileName.lastIndexOf('.'));
		}
		
		IModelLoader.checkExistence(manager, name, uri);
		
		Timestamp ts = null;
		try {
			ts = Timestamp.fromURI(uri);
		} catch (IOException io) {
			ts = Timestamp.now();
		}
		
		return manager.registerMetaModel(name, uri, manager.userProvidedOrigin(), manager.makeMetaData(null, ts), ecore);
	}

}
