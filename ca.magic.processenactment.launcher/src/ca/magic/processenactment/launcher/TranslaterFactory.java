/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.launcher;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import ca.magic.processenactment.MgM.ProcessModel;
import ca.magic.processenactment.launcher.ExtensionReader.ExtensionReaderException;
import ca.magic.processenactment.launcher.activator.Activator;

/**
 * Factory for creating and configuring translaters.
 * This factory takes care of readings extensions and serves as an interface to
 * determine applicable translaters.
 * This class is a singleton.
 */
public class TranslaterFactory {
	/**
	 * An entry of a translater read from extensions.
	 */
	public static class TranslaterEntry {
		public String id, label;
		public ITranslater translater;
		public ITranslaterMatcher matcher;
	}
	
	/**
	 * Available translaters.
	 */
	private Collection<TranslaterEntry> translaters = new ArrayList<>();

	private TranslaterFactory() {}
	
	/**
	 * Register extensions in this factory.
	 * @throws ExtensionReaderException
	 */
	public void registerExtensions() throws ExtensionReaderException {
		translaters.clear();
		translaters.addAll(ExtensionReader.readExtensions());
	}
	
	/**
	 * Get translaters that are applicable to the given process model under the form of a
	 * (id => label) dictionary.
	 * @param pm process model to test
	 * @return list of available translaters
	 */
	public Map<String,String> getAvailableTranslaters(ProcessModel pm) {
		Map<String,String> result = new HashMap<>();
		for (TranslaterEntry te : translaters) {
			if (te.matcher.match(pm))
				result.put(te.id, te.label);
		}
		return result;
	}
	
	/**
	 * Get the translater for the given ID
	 * @param id id of the translater
	 * @return the corresponding translater
	 */
	public ITranslater getTranslater(String id) {
		for (TranslaterEntry te : translaters) {
			if (te.id.equals(id))
				return te.translater;
		}
		return null;
	}
	
	/**
	 * The instance.
	 */
	private static TranslaterFactory instance = null;
	
	/**
	 * Get the instance of the factory.
	 * @return the instance of the factory
	 */
	public static TranslaterFactory instance() {
		if (instance == null)
			initialize();
		return instance;
	}
	
	/**
	 * Initialize the factory.
	 */
	private static void initialize() {
		instance = new TranslaterFactory();
		try {
			instance.registerExtensions();
		} catch (ExtensionReaderException e) {
			Activator.logger().logError("Error while initializing factory: " + e.getMessage());
		}
	}

}
