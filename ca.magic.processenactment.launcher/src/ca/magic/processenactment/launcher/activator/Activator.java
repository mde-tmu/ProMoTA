/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.launcher.activator;

import org.eclipse.core.runtime.Plugin;
import org.osgi.framework.BundleContext;

import ca.magic.processenactment.launcher.TranslaterFactory;
import ca.magic.processenactment.logging.Logger;

/**
 * Activator class for this plugin.
 */
public class Activator extends Plugin {

	// The plug-in ID
	public static final String PLUGIN_ID = "ca.magic.processenactment.launcher"; //$NON-NLS-1$

	// The shared instance
	private static Activator plugin;
	
	private static Logger logger = null;
	
	/**
	 * The constructor
	 */
	public Activator() {
	}
	
	public static Logger logger() {
		if (logger == null)
			logger = new Logger(plugin, PLUGIN_ID);
		return logger;
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.ui.plugin.AbstractUIPlugin#start(org.osgi.framework.BundleContext)
	 */
	public void start(BundleContext context) throws Exception {
		super.start(context);
		plugin = this;
		TranslaterFactory.instance().registerExtensions();
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.ui.plugin.AbstractUIPlugin#stop(org.osgi.framework.BundleContext)
	 */
	public void stop(BundleContext context) throws Exception {
		plugin = null;
		super.stop(context);
	}

	/**
	 * Returns the shared instance
	 *
	 * @return the shared instance
	 */
	public static Activator getDefault() {
		return plugin;
	}
}


