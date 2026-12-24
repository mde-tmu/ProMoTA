/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.launcher;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IConfigurationElement;
import org.eclipse.core.runtime.Platform;

import ca.magic.processenactment.launcher.TranslaterFactory.TranslaterEntry;

/**
 * Helper class for reading extensions relative to translation.
 */
public class ExtensionReader {
	/**
	 * Special kind of exception raised when a problem occurred during extension reading.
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
	 * <li>ca.magic.processenactment.extensions.translater
	 *     <ul>
	 *        <li><b>id</b> (identifier): the ID of the translator</li>
	 *        <li><b>class</b> (Java class extending {@link ca.magic.processenactment.launcher.ITranslater}): the translater class</li>
	 *        <li><b>matcher</b> (Java class extending {@link ca.magic.processenactment.launcher.ITranslaterMatcher}): a matcher to determine when the translater can be used</li>
	 *        <li><b>label</b> (string): a human-readable label for the translater</li>
	 *     </ul>
	 * </li>
	 * </ul>
	 */
	public static final String PMTRANSLATER_EXTENSION_ID = "ca.magic.processenactment.extensions.translater";
	public static final String PMTRANSLATER_EXTENSION_TRANSLATER_ID = "translater";
	public static final String PMTRANSLATER_EXTENSION_ID_PROPERTY_NAME = "id";
	public static final String PMTRANSLATER_EXTENSION_CLASS_PROPERTY_NAME = "class";
	public static final String PMTRANSLATER_EXTENSION_MATCHER_PROPERTY_NAME = "matcher";
	
	/**
	 * Read a configuration element and extract an entry.
	 * @param elt configuration element to read
	 * @return the extracted entry
	 * @throws ExtensionReaderException
	 */
	private static TranslaterEntry readConfigurationElement(IConfigurationElement elt) throws ExtensionReaderException {
		TranslaterEntry entry = new TranslaterEntry();
		entry.id = elt.getAttribute(PMTRANSLATER_EXTENSION_ID_PROPERTY_NAME);
		
		Object objTranslater = null;
		try {
			objTranslater = elt.createExecutableExtension(PMTRANSLATER_EXTENSION_CLASS_PROPERTY_NAME);
		} catch (CoreException e) {
			throw new ExtensionReaderException("Cannot load translater id '" + entry.id + "': " + e.getMessage());
		}
		
		if (!(objTranslater instanceof ITranslater))
			throw new ExtensionReaderException("Translater class '" + objTranslater.getClass().getName() + "' does not implement " + ITranslater.class.getName() + ".");
		
		entry.translater = (ITranslater)objTranslater;
		
		// Matcher
		Object objMatcher = null;
		try {
			objMatcher = elt.createExecutableExtension(PMTRANSLATER_EXTENSION_MATCHER_PROPERTY_NAME);
		} catch (CoreException e) {
			throw new ExtensionReaderException("Cannot load matcher for translater id '" + entry.id + "': " + e.getMessage());
		}
		
		if (!(objMatcher instanceof ITranslaterMatcher))
			throw new ExtensionReaderException("Matcher class '" + objMatcher.getClass().getName() + "' does not implement " + ITranslaterMatcher.class.getName() + ".");
		
		entry.matcher = (ITranslaterMatcher)objMatcher;
		
		return entry;
	}
	
	/**
	 * Read all extensions.
	 * @return a list of translaters provided through extension points.
	 * @throws ExtensionReaderException
	 */
	public static List<TranslaterEntry> readExtensions() throws ExtensionReaderException {
		List<TranslaterEntry> entries = new ArrayList<>();
		IConfigurationElement elts[] = Platform.getExtensionRegistry().getConfigurationElementsFor(PMTRANSLATER_EXTENSION_ID);
		for (IConfigurationElement e : elts) {
			entries.add(readConfigurationElement(e));
		}
		return entries;
	}
}

