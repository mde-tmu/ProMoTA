/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IConfigurationElement;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Platform;
import org.eclipse.core.runtime.Status;

import ca.magic.processenactment.MgM.MegaModel;
import ca.magic.processenactment.MgM.MgMFactory;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.discoverer.activator.Activator;
import ca.magic.processenactment.discoverer.error.MissingDiscovererException;
import ca.magic.processenactment.loaders.ModelLoaderFactory;

/**
 * Defining a standard factory design pattern for dealing with discoverers in a safe way.
 * The factory takes care of registering relevant discoverers (provided through extension
 * points), providing model loaders, and building discoverers.
 * 
 * The class also provide a static interface that serve as a discoverer factory factory.
 * Indeed, every discoverer factory is bound to a megamodel and needs to be correctly
 * configured (especially when it comes to register discoverers in extension points).
 * 
 * A correct way of using the factory would be:
 * <pre>
 * {@code
 * // Initialization phase (need to be done at least once before any other call)
 * DiscovererFactory.registerExtensions();
 * 
 * // Create a factory or get an existing factory corresponding to the given megamodel
 * DiscovererFactory factory = DiscovererFactory.getFactory(MgMFactory.eINSTANCE, megamodel, modelLoaderFactory);
 * }
 * 
 * @see ca.magic.processenactment.discoverer.IDiscoverer
 * @see ca.magic.processenactment.loaders.ModelLoaderFactory
 * </pre>
 */
public class DiscovererFactory {
	/***************************************************************************
	 * Extension point management.
	 ***************************************************************************/
	/**
	 * Define the discoverer extension point's various elements:
	 * <ul>
	 * <li>ca.magic.processenactment.discoverer
	 *     <ul>
	 *        <li><b>id</b> (identifier): the ID of the discoverer</li>
	 *        <li><b>class</b> (Java class extending {@link ca.magic.processenactment.discoverer.IDiscoverer}): the discoverer class</li>
	 *        <li><b>label</b> (string, optional): human readable name of the discoverer</li>
	 *        <li><b>matcher</b> (Java class extending {@link ca.magic.processenactment.discoverer.IDiscovererMatcher}, optional): a matcher to determing when the discoverer should be used</li>
	 *     </ul>
	 * </li>
	 * </ul>
	 */
	public static final String DISCOVERER_EXTENSION_ID = "ca.magic.processenactment.discoverer";//$NON-NLS-1$
	public static final String DISCOVERER_EXTENSION_CLASS_PROPERTY_NAME = "class";//$NON-NLS-1$
	public static final String DISCOVERER_EXTENSION_MATCHER_PROPERTY_NAME = "matcher";//$NON-NLS-1$
	public static final String DISCOVERER_EXTENSION_ID_PROPERTY_NAME = "id";//$NON-NLS-1$
	public static final String DISCOVERER_EXTENSION_LABEL_PROPERTY_NAME = "label";//$NON-NLS-1$
	
	/**
	 * Inside cache for factories bound to every megamodel.
	 */
	private static Map<MegaModel,DiscovererFactory> factories = new HashMap<>();
	
	/**
	 * Convenient subclass for storing discoverers that come form an extension point.
	 */
	private static class ExtensionDiscovererEntry {
		/**
		 * Class of the discoverer.
		 */
		public java.lang.Class<? extends IDiscoverer> discoverer;
		
		/**
		 * Matcher object for the discoverer.
		 * @see ca.magic.processenactment.discoverer.IDiscvererMatcher
		 */
		public IDiscovererMatcher matcher = null;
		
		/**
		 * Human-readable name for the discoverer (to be used in UI for instance).
		 */
		public String label;
	}
	
	/**
	 * List of extensions associated with their respective ID.
	 */
	private static Map<String,ExtensionDiscovererEntry> extensions = new HashMap<>();
	
	/***************************************************************************
	 * Discoverer factory
	 ***************************************************************************/
	/**
	 * Model loader factory for this discoverer factory.
	 * @see ca.magic.processenactment.loaders.ModelLoaderFactory
	 */
	private ModelLoaderFactory mlf;
	
	/**
	 * Constructor. Must not be used by the user.
	 * @param mgmm manager to bind with the factory
	 * @param m model loader factory to use with the factory
	 */
	private DiscovererFactory(ModelLoaderFactory m) {
		mlf = m;
		
		if (mlf == null)
			mlf = ModelLoaderFactory.defaultFactory();
	}
	
	/**
	 * Get the model loader factory associated with this factory
	 * @return the model loader factory
	 * @see ca.magic.processenactment.loaders.ModelLoaderFactory
	 */
	public ModelLoaderFactory modelLoaderFactory() {
		return mlf;
	}
	
	/**
	 * Create a discoverer from the given java class.
	 * This will instantiate the given discoverer and configure it correctly.
	 * @param discovererClass class to instantiate
	 * @return an IDiscoverer correctly configured and ready to be used
	 * @see ca.magic.processenactmet.discoverer.IDiscoverer
	 */
	public IDiscoverer createDiscoverer(java.lang.Class<? extends IDiscoverer> discovererClass) {
		// Try to obtain the constructor for this class
		Constructor<? extends IDiscoverer> cstr = null;
		try {
			cstr = discovererClass.getConstructor();
		} catch (NoSuchMethodException e) {
			Activator.logger().logError("Class " + discovererClass.getCanonicalName() + " (implementing IDiscoverer) must have a nullary constructor.", e);
		} catch (SecurityException e) {
			Activator.logger().logError("Class " + discovererClass.getCanonicalName() + " (implementing IDiscoverer) must have a *visible* nullary constructor.", e);
		}
		
		// Try to instantiate the class by calling its constructor
		IDiscoverer disco = null;
		try {
			disco = cstr.newInstance();
		} catch (IllegalAccessException e) {
			Activator.logger().logError("Class " + discovererClass.getCanonicalName() + " (implementing IDiscoverer) must have a *visible* nullary constructor.", e);
		} catch (IllegalArgumentException e) {
			// Should not happen
			Activator.logger().logError("A very unexpected event occurred while trying to instanciate " + discovererClass.getCanonicalName() + ": it appears the nullary constructor has arguments (?!)\nOriginal message: " + e.getMessage(), e);
		} catch (InstantiationException e) {
			Activator.logger().logError("The class " + discovererClass.getCanonicalName() + " (implementing IDiscoverer) appears to be abstract.", e);
		} catch (InvocationTargetException e) {
			Activator.logger().logError("An exception was raised while instanciating class " + discovererClass.getCanonicalName() + ": (" + e.getTargetException().getClass().getSimpleName() + ") " + e.getMessage(), e);
		} catch (ExceptionInInitializerError e) {
			Activator.logger().logError("An exception was raised while initializing class " + discovererClass.getCanonicalName() + ": (" + e.getException().getClass().getSimpleName() + ") " + e.getMessage(), e);
		}
		
		// Initialize the discoverer
		disco.initialize(this);
		
		// Return the newly created object
		return disco;
	}
	
	/**
	 * Create and configure a discoverer provided through an extension point, with the given ID.
	 * @param discoId id of the extension point
	 * @return the correctly configured discoverer
	 */
	public IDiscoverer createDiscovererFromExtensionPoint(String discoId) {
		// Retrieve the discoverer from the extensions list
		ExtensionDiscovererEntry entry = extensions.get(discoId);
		
		// Verify the extension does exist
		if (entry == null) {
			try {
				throw new MissingDiscovererException();
			} catch (MissingDiscovererException e) {
				Activator.logger().logError("The requested discoverer (id:" + discoId + ") has not been properly registered.", e);
			}
		}
		
		// Once we have the extension, we have the discoverer class; so we can simply call createDiscoverer()
		return createDiscoverer(entry.discoverer);
	}
	
	/***************************************************************************
	 * Discoverer factory static part (the "factory factory")
	 ***************************************************************************/
	/**
	 * Retrieve the discoverers provided through extension points.
	 * @throws Exception a problem appeared when trying to get the extension point
	 */
	public static void registerExtensions() throws Exception {
		// Clear the existing extensions
		extensions.clear();
		
		// Retrieve every extension with the good ID
		IConfigurationElement elts[] = Platform.getExtensionRegistry().getConfigurationElementsFor(DISCOVERER_EXTENSION_ID);
		for (IConfigurationElement elt : elts) {
			// Retrieve the extension's data
			String id = elt.getAttribute(DISCOVERER_EXTENSION_ID_PROPERTY_NAME);
			String discoClassName = elt.getAttribute(DISCOVERER_EXTENSION_CLASS_PROPERTY_NAME);     // Only used in error messages
			String matcherClassName = elt.getAttribute(DISCOVERER_EXTENSION_MATCHER_PROPERTY_NAME); // Idem
			
			// Verify if the extension has already been registered (just to inform the user)
			if (extensions.containsKey(id))
				Activator.logger().logWarning("Discoverer " + id + " as already been registered; settings will be overwritten.");
			
			// Build the entry
			ExtensionDiscovererEntry entry = new ExtensionDiscovererEntry();
			
			// Try to instanciate the discoverer in the extension to see if it is correct
			Object obj = elt.createExecutableExtension(DISCOVERER_EXTENSION_CLASS_PROPERTY_NAME);
			if (!(obj instanceof IDiscoverer)) {
				throw new CoreException(new Status(
					IStatus.WARNING, Activator.PLUGIN_ID,
					"Class " + discoClassName + " registered as a discoverer does not implement the interface " + IDiscoverer.class.getName()
				));
			}
			
			IDiscoverer disco = (IDiscoverer)obj;
			entry.discoverer = disco.getClass().asSubclass(IDiscoverer.class);
			entry.label = elt.getAttribute(DISCOVERER_EXTENSION_LABEL_PROPERTY_NAME);
			
			// Try to retrieve the matcher
			if (matcherClassName != null) {
				Object o = elt.createExecutableExtension(DISCOVERER_EXTENSION_MATCHER_PROPERTY_NAME);
				
				if (o instanceof IDiscovererMatcher)
					entry.matcher = (IDiscovererMatcher)o;
			}
			
			// Put the entry in the extension list
			extensions.put(id, entry);
		}
	}
	
	/**
	 * Get a list of the available discoverers (from the extensions) for a specific target.
	 * Discoverers are chosen if they have no matcher or if the matcher yields a
	 * positive result when asked.
	 * @param target execution event that must be matched for the discoverer to be accepted
	 * @return a list of discoverer IDs associated with their respective labels
	 * @see ca.magic.processenactment.discoverer.IDiscovererMatcher
	 */
	public static Map<String,String> getAvailableDiscoverers(ExecutionEvent target) {
		Map<String,String> result = new HashMap<>();
		for (String extid : extensions.keySet()) {
			ExtensionDiscovererEntry ede = extensions.get(extid);
			if (ede.matcher == null || ede.matcher.match(target))
				result.put(extid, ede.label);
		}
		return result;
	}
	
	/**
	 * Create a brand new discoverer factory, with a new megamodel.
	 * @param mlf model loader factory (if null, the default one will be taken)
	 * @return the newly created factory
	 * @see ca.magic.processenactment.loaders.ModelLoaderFactory
	 */
	public static DiscovererFactory newFactory(ModelLoaderFactory mlf) {
		MgMManager manager = new MgMManager();
		DiscovererFactory dfact = new DiscovererFactory(mlf);
		factories.put(manager.getMegaModel(), dfact);
		return dfact;
	}
	
	/**
	 * Create a discoverer factory from the given megamodel manager and model loader factory,
	 * overriding whichever factory was already registered with that megamodel if needed.
	 * This function is intended to be used when we already have an existing megamodel.
	 * @param manager megamodel manager to bind with the factory
	 * @param mlf model loader factory to use for the factory
	 * @return the newly created discoverer factory
	 */
	public static DiscovererFactory bindFactory(MgMManager manager, ModelLoaderFactory mlf) {
		DiscovererFactory dfact = new DiscovererFactory(mlf);
		factories.put(manager.getMegaModel(), dfact);
		return dfact;
	}
	
	/**
	 * Retrieve the discoverer factory corresponding to the given megamodel, or create one with
	 * the given factories and bind it to that megamodel.
	 * @param factory element factory for the megamodel (in general, MgMFactory.eINSTANCE)
	 * @param mgm megamodel to create the discoverer factory with
	 * @param mlf model loader factory for the discoverer factory
	 * @return the newly created or retrieved discoverer factory
	 */
	public static DiscovererFactory getFactory(MgMFactory factory, MegaModel mgm, ModelLoaderFactory mlf) {
		if (factories.containsKey(mgm))
			return factories.get(mgm);
		
		MgMManager manager = null;
		
		if (mgm == null || factory == null)
			manager = new MgMManager();
		else
			manager = new MgMManager(factory, mgm);
		
		DiscovererFactory dfact = new DiscovererFactory(mlf);
		factories.put(manager.getMegaModel(), dfact);
		return dfact;
	}
	
	/**
	 * Destroy the given discoverer factory (removing it from the factory register).
	 * @param factory factory to remove
	 */
	public static void destroyFactory(DiscovererFactory factory) {
		for (MegaModel mgm : factories.keySet()) {
			if (factories.get(mgm) == factory)
				factories.remove(mgm, factory);
		}
	}

}
