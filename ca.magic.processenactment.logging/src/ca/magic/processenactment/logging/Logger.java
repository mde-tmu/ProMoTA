/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.logging;

import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Plugin;
import org.eclipse.core.runtime.Status;

/**
 * Utility class for logging (using Eclipse logging facitily).
 */
public final class Logger {
	/**
	 * Plugin for the logger.
	 */
	private Plugin plugin;
	
	/**
	 * Plugin ID for the logger.
	 */
	private String pluginId;
	
	/**
	 * Create a new logger for a specific plugin.
	 * @param p plugin
	 * @param pid plugin ID
	 */
	public Logger(Plugin p, String pid) {
		plugin = p;
		pluginId = pid;
	}
	
	/**
	 * Log a status.
	 * @param severity severity of the status
	 * @param message message
	 * @param throwable throwable
	 */
	public void logStatus(int severity, String message, Throwable throwable) {
		plugin.getLog().log(new Status(severity, pluginId, message, throwable));
	}
	
	/**
	 * Log a status.
	 * @param severity severity of the status
	 * @param message message
	 */
	public void logStatus(int severity, String message) {
		plugin.getLog().log(new Status(severity, pluginId, message));
	}
	
	/**
	 * Log a IStatus.INFO type status.
	 * @param message message
	 */
	public void logInfo(String message) {
		logStatus(IStatus.INFO, message);
	}

	/**
	 * Log a IStatus.WARNING type status
	 * @param message message
	 * @param t throwable
	 */
	public void logWarning(String message, Throwable t) {
		logStatus(IStatus.WARNING, message, t);
	}
	
	/**
	 * Log a IStatus.WARNING type status
	 * @param message message
	 */
	public void logWarning(String message) {
		logStatus(IStatus.WARNING, message);
	}
	
	/**
	 * Log a IStatus.ERROR type status
	 * @param message message
	 * @param t throwable
	 */
	public void logError(String message, Throwable t) {
		logStatus(IStatus.ERROR, message, t);
	}
	
	/**
	 * Log a IStatus.ERROR type status
	 * @param message message
	 */
	public void logError(String message) {
		logStatus(IStatus.ERROR, message);
	}
}
