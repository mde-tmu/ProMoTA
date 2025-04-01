/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.loaders.extensions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IConfigurationElement;
import org.eclipse.core.runtime.Platform;

import ca.magic.processenactment.loaders.IModelLoader;
import ca.magic.processenactment.loaders.extensions.IDependencyMap.NotAcyclicException;

/**
 * Utility class for reading model loader extension points.
 * This class uses a system of dependencies to avoid registering model loaders
 * that needs other loaders (typically: trying to register UML before Ecore).
 */
public interface ExtensionReader {
	/**
	 * Special type of exception that can occur when reading an extension.
	 */
	public static class ExtensionReaderException extends Exception {
		private static final long serialVersionUID = 1L;

		public ExtensionReaderException(String msg) {
			super(msg);
		}
	}
	
	/**
	 * Specific error that occurs when a loader that is required by an extension is
	 * missing.
	 */
	public static class MissingExtensionException extends ExtensionReaderException {
		private static final long serialVersionUID = 1L;

		public MissingExtensionException(String e) {
			super("The extension '" + e + "' is required by another extension but has not been registered.");
		}
	}
	
	/**
	 * Define the handler extension point's various elements:
	 * <ul>
	 * <li>ca.magic.processenactment.extensions.modelloader
	 *     <ul>
	 *        <li><b>name</b> (identifier): the ID of the model loader</li>
	 *        <li><b>class</b> (Java class extending {@link ca.magic.processenactment.loaders.IModelLoader}): the model loader class</li>
	 *        <li><b>requires</b> (zero or more):<ul>
	 *        	<li><b>name</b> (identifier): ID of the required loader
	 *        </ul></li>
	 *     </ul>
	 * </li>
	 * </ul>
	 */
	public static final String MODEL_LOADER_EXTENSION_ID = "ca.magic.processenactment.extensions.modelloader";
	public static final String MODEL_LOADER_EXTENSION_CLASS_PROPERTY_NAME = "class";
	public static final String MODEL_LOADER_EXTENSION_NAME_PROPERTY_NAME = "name";
	public static final String MODEL_LOADER_EXTENSION_REQUIRES_ID = "requires";
	public static final String MODEL_LOADER_EXTENSION_REQUIRES_NAME_PROPERTY_NAME = "name";
	
	/**
	 * Read extensions and retrieve every model loader possible, in an order that does not induce
	 * any dependency problem.
	 * @return ordered list of model loaders.
	 * @throws ExtensionReaderException
	 */
	public static List<IModelLoader> readExtensions() throws ExtensionReaderException {
		Map<String,IConfigurationElement> namedConfs = new HashMap<>();  // { model loader name -> actual configuration } mapping
		IDependencyMap<String> deps = new SimpleDependencyMap<String>(); // Dependency map
		List<IModelLoader> result = new ArrayList<>();                   // result
		
		// Grab every registered extension point with the relevant ID
		IConfigurationElement elts[] = Platform.getExtensionRegistry().getConfigurationElementsFor(MODEL_LOADER_EXTENSION_ID);
		
		// Read every configuration
		for (IConfigurationElement e : elts) {
			String ename = e.getAttribute(MODEL_LOADER_EXTENSION_NAME_PROPERTY_NAME);
			namedConfs.put(ename, e);
			deps.addNode(ename);
			
			// Grab every eventual requirements
			IConfigurationElement children[] = e.getChildren(MODEL_LOADER_EXTENSION_REQUIRES_ID);
			for (IConfigurationElement c : children) {
				String cname = c.getAttribute(MODEL_LOADER_EXTENSION_REQUIRES_NAME_PROPERTY_NAME);
				deps.addDependency(ename, cname);
			}
		}
		
		// Get order from the map
		List<String> orderedReqs;
		try {
			orderedReqs = deps.getOrder();
		} catch (NotAcyclicException e1) {
			throw new ExtensionReaderException("Extensions dependency are cyclic; cannot determine a proper loading order.");
		}
		
		// Transform that order into model loaders
		for (String rname : orderedReqs) {
			IConfigurationElement e = namedConfs.get(rname);
			
			if (e == null)
				throw new MissingExtensionException(rname);
			
			Object o = null;
			try {
				o = e.createExecutableExtension(ExtensionReader.MODEL_LOADER_EXTENSION_CLASS_PROPERTY_NAME);
			} catch (CoreException e1) {
				throw new ExtensionReaderException(
					"Problem while loading model loader from configuration '" + rname + "': " + e1.getMessage() + "."
				);
			}
			if (o instanceof IModelLoader) {
				IModelLoader ml = (IModelLoader)o;
				result.add(ml);
			} else {
				throw new ExtensionReaderException(
					"Class " + o.getClass().getName() + " provided through extension point " + ExtensionReader.MODEL_LOADER_EXTENSION_ID + " does not implement " + IModelLoader.class.getName()
				);
			}
		}
		
		return result;
	}
}
