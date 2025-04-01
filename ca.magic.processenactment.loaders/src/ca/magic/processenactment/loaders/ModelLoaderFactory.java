/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.loaders;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;

import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.loaders.extensions.ExtensionReader;
import ca.magic.processenactment.loaders.extensions.ExtensionReader.ExtensionReaderException;

/**
 * Factory for managing, instantiating and configuring model loaders.
 * In particular, the factory takes care of reading extensions, to register meta-models inside
 * manager, and overall to access global model loaders functionalities (extensions, meta-model,
 * etc.)
 */
public class ModelLoaderFactory {
	/**
	 * Loaders of this factory.
	 */
	private List<IModelLoader> loaders = new ArrayList<>();
	
	/**
	 * Resource set shared by every loaders of this factory
	 */
	private ResourceSet resset = new ResourceSetImpl();
	
	/**
	 * Cstr.
	 */
	public ModelLoaderFactory() {}
	
	/**
	 * Retrieve the model loaders provided through extension points and register any resources in
	 * the shared resource set.
	 * @throws ExtensionReaderException problem while retrieving the extensions
	 * @throws ModelLoaderException problem while registering resources
	 */
	public void readExtensions() throws ExtensionReaderException, ModelLoaderException {
		List<IModelLoader> extensions = ExtensionReader.readExtensions();
		
		for (IModelLoader ml : extensions) {
			System.out.println("ML Extension: " +ml);
			ml.registerResource(resset);
			loaders.add(ml);
		}
	}
	
	/**
	 * Get the model loader of requested type.
	 * @param type type of the model loader to get
	 * @return corresponding model loader or null of not found.
	 */
	public IModelLoader getModelLoader(java.lang.Class<? extends IModelLoader> type) {
		for (IModelLoader ml : loaders) {
			if (ml.getClass().equals(type))
				return ml;
		}
		return null;
	}
	
	/**
	 * Get the model loader of requested name.
	 * @param name name of the model loader (as returned by the getName() method)
	 * @return corresponding model loader or null of not found.
	 */
	public IModelLoader getModelLoaderByName(String name) {
		for (IModelLoader ml : loaders) {
			System.out.println("ML name: "+ml.getName() +"ML:  --->" +ml);
			if (ml.getName().equals(name))
				return ml;
		}
		return null;
	}
	
	/**
	 * Try to guess the relevant model loader for a resource based on its URI.
	 * @param uri URI of the resource to be loaded
	 * @return the corresponding model loader or null if not found
	 */
	public IModelLoader guessModelLoader(URI uri) {
		for (IModelLoader ml : loaders) {
			System.out.println("Loader :  " +ml); 
			if (ml.isConform(uri))
				return ml;
		}
		return null;
	}
	
	/**
	 * Register any meta-model dealt with model loaders inside the given megamodel.
	 * @param manager megamodel
	 * @throws ModelLoaderException
	 */
	public void registerAllMetamodels(MgMManager manager) throws ModelLoaderException {
		for (IModelLoader loader : loaders)
			loader.registerMetamodel(manager);
	}
	
	/**
	 * Get the resource set for this model loader.
	 * @return the resource set
	 */
	public ResourceSet getResourceSet() {
		return resset;
	}
	
	/**
	 * Get the extension corresponding to the given meta-model, or "xmi" by default.
	 * @param metamodel meta-model for which we want the extension
	 * @return the corresponding extension or "xmi" if nothing found
	 */
	public String getCorrespondingExtension(MetaModel metamodel) {
		for (IModelLoader ml : loaders) {
			if (ml.getName().equals(metamodel.getName()))
				return ml.getModelExtension();
		}
		return "xmi";
	}
	
	/**
	 * A default instance (usable everywhere when fine model loader management is not
	 * needed).
	 */
	private static ModelLoaderFactory defaultInstance = null;
	
	/**
	 * Get the default model loader factory (usable everywhere when fine model loader
	 * management is not needed).
	 * @return default model loader factory
	 */
	public static ModelLoaderFactory defaultFactory() {
		if (defaultInstance == null)
			initDefault();
		return defaultInstance;
	}
	
	/**
	 * Initialize the default factory.
	 */
	private static void initDefault() {
		defaultInstance = new ModelLoaderFactory();
	}
}
