/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer;

import java.util.ArrayList;
import java.util.List;

/**
 * A convenient subclass for defining a discoverable with logging capabilities.
 */
public abstract class AbstractLoggableDiscoverer extends AbstractDiscoverer implements ILoggable {
	/**
	 * List of callbacks for this discoverer.
	 * Callbacks are called whenever something happen.
	 */
	private List<ILoggingCallback> callbacks = new ArrayList<>();
	
	/**
	 * Add a callback to the discoverer.
	 * @param cb the callback to add
	 */
	@Override
	public void addLoggingCallback(ILoggingCallback cb) {
		callbacks.add(cb);
	}
	
	/**
	 * Remove a callback from the discoverer.
	 * @param cb the callback to remove
	 */
	@Override
	public void removeLoggingCallback(ILoggingCallback cb) {
		callbacks.remove(cb);
	}
	
	/**
	 * Log a message. This will call every callbacks registered with the specified message.
	 * @param type type of the message
	 * @param message message to log
	 */
	protected void log(MessageType type, String message) {
		for (ILoggingCallback cb : callbacks)
			cb.log(type, message);
	}
	
	/**
	 * Convenient method for logging a warning message.
	 * @param message message to log
	 */
	protected void logWarning(String message) {
		log(MessageType.Warning, message);
	}
	
	/**
	 * Convenient method for logging an informative message.
	 * @param message message to log
	 */
	protected void logInformation(String message) {
		log(MessageType.Information, message);
	}
	
	/**
	 * Convenient method for logging an error message.
	 * @param message message to log
	 */
	protected void logError(String message) {
		log(MessageType.Error, message);
	}
}
