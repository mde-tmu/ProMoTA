/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.loaders;

import java.net.MalformedURLException;
import java.net.URL;

import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.IWorkspaceRoot;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.ui.PlatformUI;
import org.eclipse.emf.ecore.resource.Resource;

import ca.magic.processenactment.MgM.MetaData;
import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Timestamp;

/**
 * Interface for defining a model loader, ie: an object that can read and manipulate a specific type of file.
 * Note that any model loader is bound to exactly one megamodel.
 */
public interface IModelLoader {
	/**
	 * Prepare the model loader for reading resources (typically: register the packages
	 * that will be used, like Ecore ou UML, as well as the XMI loaders, etc.)
	 * @param resset resource set in which to register the model loader resources
	 * @throws ModelLoaderException
	 */
	void registerResource(ResourceSet resset) throws ModelLoaderException;
	
	/**
	 * Register the meta-model that corresponds to this model loader (e.g.: Ecore,
	 * UML, ATL, etc.).
	 * @param manager the manager in which to do the registering.
	 * @throws ModelLoaderException
	 */
	void registerMetamodel(MgMManager manager) throws ModelLoaderException;
	
	/**
	 * Test if the given resource (represented by an URI) can be loaded by this model loader.
	 * Note that this should only be a superficial check; any errors regarding content should
	 * be revealed in the doRegister() method.
	 * @param uri the resource to test
	 * @return true if the URI is conform
	 */
	boolean isConform(URI uri);
	
	/**
	 * Name of the model loader (typically, name of the meta-model this loader deal with).
	 * @return model loader name
	 */
	String getName();
	
	/**
	 * Get the file extension (usually) associated with the models this loader can load.
	 * @return file extension (without the dot)
	 */
	String getModelExtension();
	
	/**
	 * Get the meta-model of the models this model loader can deal with.
	 * The meta-model create should not belong to any megamodel (so that it can be used by
	 * anyone).
	 * @return the meta-model
	 */
	MetaModel getCorrespondingMetaModel();
	
	/**
	 * Load the resource specified by the given URI
	 * @param uri URI of the resource
	 * @return the resource loaded (as an Ecore Resource)
	 * @throws ModelLoaderException
	 */
	Resource load(URI uri) throws ModelLoaderException;
	
	/**
	 * Register a resource inside a megamodel.
	 * @param manager megamodel in which to register the resource.
	 * @param uri URI of the resource to register
	 * @return the megamodel resource created by registering
	 * @throws ModelLoaderException
	 */
	ca.magic.processenactment.MgM.Resource doRegister(MgMManager manager, URI uri) throws ModelLoaderException;
	
	/**
	 * Helper function for registering a meta-model inside a megamodel.
	 * @param manager the manager in which to register the resource
	 * @param mmname the name of the meta-model
	 * @param mmuri the URI of the meta-model
	 * @param mmversion the version of the meta-model (optional)
	 * @param conformsTo the meta-model this meta-model is conforming to (null indicates self-conformance,
	 * like in the acse of Ecore)
	 * @return
	 */
	public static MetaModel registerInMgM(MgMManager manager, String mmname, URI mmuri, String mmversion, MetaModel conformsTo) {
		MetaData md = manager.makeMetaData(mmversion, Timestamp.zero());
		MetaModel mm = manager.registerMetaModel(mmname, mmuri, manager.userProvidedOrigin(), md);
		
		if (conformsTo == null)
			mm.setConformsTo(mm);
		else
			mm.setConformsTo(conformsTo);
		
		return mm;
	}
	
	/**
	 * Helper function for registering a meta-model resource in a resource set (to be able
	 * to load its instances later).
	 * @param rscset the resource set
	 * @param uri the URI of the resource
	 * @param pack the package object corresponding to the URI
	 */
	public static void registerMetaModel(ResourceSet rscset, String uri, Object pack) {
		rscset.getPackageRegistry().put(uri, pack);
	}
	
	/**
	 * Register a file extension inside a resource set and in the global registry, mapping
	 * it to a specific factory (typically used when registering the XMI loader). 
	 * @param rscset the resource set
	 * @param extension the extension to map the factory with
	 * @param factory the factory associated with the extension
	 */
	public static void registerExtension(ResourceSet rscset, String extension, Object factory) {
		registerExtension(rscset, extension, factory, true);
	}
	
	/**
	 * Register a file extension inside the resource set as well as in the global registry if wanted.
	 * @param rscset the resource set
	 * @param extension the extension to map the factory with
	 * @param factory the factory associated with the extension
	 * @param global if set to true, register the extension in the global registry too
	 */
	public static void registerExtension(ResourceSet rscset, String extension, Object factory, boolean global) {
		rscset.getResourceFactoryRegistry().getExtensionToFactoryMap().put(extension, factory);
		if (global) Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap().put(extension, factory);
	}
	
	/**
	 * Load a file using a resource set.
	 * @param rscset resource set to load the file
	 * @param uri URI of the resource
	 * @return an Ecore resource that is the content of the file
	 */
	public static Resource load(ResourceSet rscset, URI uri) {
		Resource res = null;
		res = rscset.getResource(uri, true);
		return res;
	}
	
	/**
	 * Check if the given megamodel already has a resource of given name but with a different URI
	 * and ask the user what to do about it, that is, either abort (which means there should not be
	 * any conflict) or continue (which means the resource has been moved)
	 * @param manager megamodel
	 * @param name name of the resource to check
	 * @param uri URI of the resource to check
	 * @throws ModelLoaderException
	 */
	public static void checkExistence(MgMManager manager, String name, URI uri) throws ModelLoaderException {
		ca.magic.processenactment.MgM.Resource r = manager.get(name);
		
		if (r != null && !r.getUri().equals(uri)) {
			boolean result = MessageDialog.openQuestion(
				PlatformUI.getWorkbench().getActiveWorkbenchWindow().getShell(),
				"Discovery",
				"Resource '" + name + "' has already been registered with a different URI\n(" + r.getUri().toString() + ")\nDo you want to overwrite it anyway? (Resources with the same name are considered to be the same)"
			);
			
			if (!result)
				throw new ModelLoaderException("Resource with name '" + name + "' already exists and operation has been aborted.");
		}
	}
	
	/**
	 * Normalize given URI so that it can be fed to the Ecore model loader (among other).
	 * Eclipse supports "platform:" scheme, which is not the case of the Ecore model loader;
	 * any URI with this scheme should therefore be transformed into a suitable file URI.
	 * Similarly, URI without scheme are in fact implicit file URI which root is considered
	 * to be the workspace root.
	 * To sum up, any URI of the form "platform:/foo/bar" or "/foo/bar" should be converted
	 * into URI of the form "file:/<workspace root>/foo/bar".
	 * @param uri un-normalized URI
	 * @return normalized URI
	 * @throws ModelLoaderException raised if resource cannot be located in workspace or if the URI yields a
	 * malformed URL (which will cause errors during model loading by Ecore).
	 */
	public static URI normalize(URI uri) throws ModelLoaderException {
		URI realuri = null;
		
		if (uri.scheme() == null || uri.scheme().equals("platform")) {
			// URI is of the form '/foo/bar'
			IWorkspaceRoot root = ResourcesPlugin.getWorkspace().getRoot();
			IResource res = root.findMember(String.join("/", uri.segmentsList()));
			if (res == null)
				throw new ModelLoaderException("Metamodel '" + uri.toString() + "' cannot be located in the workspace.");
			realuri = URI.createFileURI(res.getRawLocation().toString());
		} else {
			realuri = uri;
		}
		
		try {
			new URL(realuri.toString());
		} catch (MalformedURLException e) {
			throw new ModelLoaderException("Malformed URI '" + realuri.toString() + "': " + e.getMessage());
		}
		
		return realuri;
	}
}
