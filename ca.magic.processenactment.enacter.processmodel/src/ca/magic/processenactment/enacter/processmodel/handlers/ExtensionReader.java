/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter.processmodel.handlers;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IConfigurationElement;
import org.eclipse.core.runtime.Platform;

import ca.magic.processenactment.enacter.processmodel.handlers.ProcessModelHandlerFactory.HandlerEntry;

/**
 * Utility set of tools for reading handlers registered as extensions.
 */
public class ExtensionReader {
	/**
	 * Specific exception that can be raised when reading extensions.
	 */
	public static class ExtensionReaderException extends Exception {
		private static final long serialVersionUID = 1L;

		public ExtensionReaderException(String msg) {
			super(msg);
		}
	}
	
	private ExtensionReader() {}
	
	/**
	 * Define the handler extension point's various elements:
	 * <ul>
	 * <li>ca.magic.processenactment.enacter.processmodel.handler
	 *     <ul>
	 *        <li><b>id</b> (identifier): the ID of the handler</li>
	 *        <li><b>class</b> (Java class extending {@link ca.magic.processenactment.enacter.processmodel.IProcessModelHandler}): the handler class</li>
	 *        <li><b>matcher</b> (Java class extending {@link ca.magic.processenactment.enacter.processmodel.IResourceMatcher}): a matcher to determining when the handler should be used</li>
	 *     </ul>
	 * </li>
	 * </ul>
	 */
	public static final String PMHANDLER_EXTENSION_ID = "ca.magic.processenactment.enacter.processmodel.handler";
	//public static final String PMHANDLER_EXTENSION_HANDLER_ID = "handler";
	public static final String PMHANDLER_EXTENSION_ID_PROPERTY_NAME = "id";
	public static final String PMHANDLER_EXTENSION_CLASS_PROPERTY_NAME = "class";
	public static final String PMHANDLER_EXTENSION_MATCHER_PROPERTY_NAME = "matcher";
	
	/**
	 * Read a configuration element, creating a HandlerEntry for storing it
	 * @param elt the configuration element
	 * @return the correpsonding entry
	 * @throws ExtensionReaderException
	 */
	private static HandlerEntry readConfigurationElement(IConfigurationElement elt) throws ExtensionReaderException {
		HandlerEntry entry = new HandlerEntry();
		entry.id = elt.getAttribute(PMHANDLER_EXTENSION_ID_PROPERTY_NAME);
		
		String handlerClassName = elt.getAttribute(PMHANDLER_EXTENSION_CLASS_PROPERTY_NAME);
		
		// Handler
		Object objHandler = null;
		try {
			objHandler = elt.createExecutableExtension(PMHANDLER_EXTENSION_CLASS_PROPERTY_NAME);
		} catch (CoreException e) {
			throw new ExtensionReaderException("Cannot load handler '" + handlerClassName + "': " + e.getMessage());
		}
		
		if (!(objHandler instanceof IProcessModelHandler))
			throw new ExtensionReaderException("Handler class '" + handlerClassName + "' does not implement " + IProcessModelHandler.class.getName());
		
		entry.handlerClass = ((IProcessModelHandler)objHandler).getClass().asSubclass(IProcessModelHandler.class);
		
		// Matcher
		Object objMatcher = null;
		try {
			objMatcher = elt.createExecutableExtension(PMHANDLER_EXTENSION_MATCHER_PROPERTY_NAME);
		} catch (CoreException e) {
			throw new ExtensionReaderException("Cannot load matcher for handler '" + handlerClassName + "': " + e.getMessage());
		}
		
		if (!(objMatcher instanceof IResourceMatcher))
			throw new ExtensionReaderException("Matcher class '" + objMatcher.getClass().getName() + "' does not implement " + IResourceMatcher.class.getName() + ".");
		
		entry.matcher = (IResourceMatcher)objMatcher;
		
		return entry;
	}
	
	/**
	 * Read the extensions.
	 * @return the list of extensions (as a list of entries)
	 * @throws ExtensionReaderException
	 */
	public static List<HandlerEntry> readExtensions() throws ExtensionReaderException {
		List<HandlerEntry> entries = new ArrayList<>();
		IConfigurationElement elts[] = Platform.getExtensionRegistry().getConfigurationElementsFor(PMHANDLER_EXTENSION_ID);
		for (IConfigurationElement e : elts) {
			entries.add(readConfigurationElement(e));
		}
		return entries;
	}
}
