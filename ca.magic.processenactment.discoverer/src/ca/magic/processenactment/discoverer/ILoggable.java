/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer;

/**
 * Convenient interface for defining a loggable class.
 */
public interface ILoggable {
	/**
	 * Message type, by increasing severity order.
	 */
	public static enum MessageType {
		Information, Warning, Error
	}
	
	/**
	 * Callback interface for logging a message.
	 */
	public static interface ILoggingCallback {
		void log(MessageType type, String msg);
	}
	
	/**
	 * Append a logging callback to the object (that we be called when that object need to log something).
	 * @param callback callback to add
	 */
	void addLoggingCallback(ILoggingCallback callback);
	
	/**
	 * Remove a logging callback from the object.
	 * @param callback callback to remove
	 */
	void removeLoggingCallback(ILoggingCallback callback);
}
