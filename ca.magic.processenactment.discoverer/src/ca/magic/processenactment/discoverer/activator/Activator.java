/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.activator;

import org.eclipse.core.runtime.Plugin;
import org.osgi.framework.BundleContext;

import ca.magic.processenactment.logging.Logger;

/**
 * Standard activator for this plug-in
 */
public class Activator extends Plugin {

	// The plug-in ID
	public static final String PLUGIN_ID = "ca.magic.processenactment.loaders"; //$NON-NLS-1$

	// The shared instance
	private static Activator plugin;
	
	// A global logger
	private static Logger logger;
	
	/**
	 * The constructor
	 */
	public Activator() {
	}
	
	public static Logger logger() {
		return logger;
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.ui.plugin.AbstractUIPlugin#start(org.osgi.framework.BundleContext)
	 */
	public void start(BundleContext context) throws Exception {
		super.start(context);
		plugin = this;
		logger = new Logger(plugin, PLUGIN_ID);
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

