/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.manager.activator;

import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.IPath;
import org.eclipse.core.runtime.NullProgressMonitor;
import org.eclipse.ui.plugin.AbstractUIPlugin;
import org.osgi.framework.BundleContext;

import ca.magic.processenactment.discoverer.DiscovererFactory;
import ca.magic.processenactment.loaders.ModelLoaderFactory;
import ca.magic.processenactment.logging.Logger;
import ca.magic.processenactment.manager.ManagedMegaModel;

/**
 * The activator class controls the plug-in life cycle
 */
public class Activator extends AbstractUIPlugin {

	// The plug-in ID
	public static final String PLUGIN_ID = "ca.magic.processenactment.manager"; //$NON-NLS-1$
	
	private static final String PLUGIN_WORKSPACE_SUBDIRECTORY = "testMGM";
	public static final IPath PluginBasePath;
	
	static {
		IPath wproot = ResourcesPlugin.getWorkspace().getRoot().getLocation().makeAbsolute();
		PluginBasePath = wproot.append(PLUGIN_WORKSPACE_SUBDIRECTORY);
	}

	// The shared instance
	private static Activator plugin;
	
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
		logger = new Logger(this, PLUGIN_ID);
		if (!PluginBasePath.toFile().exists())
			PluginBasePath.toFile().mkdir();
		ModelLoaderFactory.defaultFactory().readExtensions();
		DiscovererFactory.registerExtensions();
		ManagedMegaModel.loadAll(PluginBasePath, ModelLoaderFactory.defaultFactory(), new NullProgressMonitor());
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
