/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.loaders.ecore;

import java.io.IOException;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.ENamedElement;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Timestamp;
import ca.magic.processenactment.loaders.IModelLoader;
import ca.magic.processenactment.loaders.ModelLoaderException;

/**
 * Model loader for Ecore-based models.
 */
public class EcoreModelLoader implements IModelLoader {
	/**
	 * Ecore models file extension (by default).
	 */
	public static final String ECORE_XMI_FILE_EXTENSION = "xmi";
	
	/**
	 * Resource set.
	 */
	private ResourceSet rscset;
	
	/**
	 * Ecore meta-meta-model.
	 */
	private MetaModel metamodel;

	/**
	 * Prepare the model loader for reading resources (typically: register the packages
	 * that will be used, like Ecore ou UML, as well as the XMI loaders, etc.)
	 * @param resset resource set in which to register the model loader resources
	 * @throws ModelLoaderException
	 */
	@Override
	public void registerResource(ResourceSet resset) throws ModelLoaderException {
		IModelLoader.registerExtension(resset, ECORE_XMI_FILE_EXTENSION, new XMIResourceFactoryImpl());
		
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
		metamodel = (MetaModel) manager.get(EcoreMetaModelLoader.ECORE_METAMODEL_NAME);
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
		
		return parts[parts.length-1].equals(ECORE_XMI_FILE_EXTENSION);
	}

	/**
	 * Name of the model loader (typically, name of the meta-model this loader deal with).
	 * @return model loader name
	 */
	@Override
	public String getName() {
		return EcoreMetaModelLoader.ECORE_METAMODEL_NAME;
	}

	/**
	 * Get the file extension (usually) associated with the models this loader can load.
	 * @return file extension (without the dot)
	 */
	@Override
	public String getModelExtension() {
		return ECORE_XMI_FILE_EXTENSION;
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
	public ca.magic.processenactment.MgM.Resource doRegister(MgMManager manager, URI uri) throws ModelLoaderException {
		String name = "";
		String fileName = uri.lastSegment();
		//String extension = fileName.substring(fileName.lastIndexOf('.')+1);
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
		
		EPackage pack = eobj.eClass().getEPackage();
		
		MetaModel metamodel = null;
		ca.magic.processenactment.MgM.Resource metamodelrsc = manager.get(pack.getName());
		
		if (metamodelrsc == null)
			metamodelrsc = manager.getByURI(URI.createURI(pack.getNsURI()));
		
		if (metamodelrsc == null) {
			EcoreMetaModelLoader emm = new EcoreMetaModelLoader();
			emm.registerMetamodel(new MgMManager());
			metamodel = (MetaModel)emm.doRegister(manager, URI.createURI(pack.getNsURI()));
		} else {
			if (metamodelrsc instanceof MetaModel)
				metamodel = (MetaModel)metamodelrsc;
			else
				throw new ModelLoaderException(EcoreModelLoader.class, "The meta-model for model '" + uri.toString() + "' has name that is already taken");
		}
		
		return manager.registerModel(name, uri, manager.unknownOrigin(), manager.makeMetaData(null, ts), metamodel);
	}

}
