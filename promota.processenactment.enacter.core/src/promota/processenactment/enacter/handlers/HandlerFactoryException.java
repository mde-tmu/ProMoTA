/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package promota.processenactment.enacter.handlers;

import promota.processenactment.enacter.errors.EnactmentException;
import promota.processenactment.schedule.Schedule;

/**
 * Exception that can be raised when loading a handler.
 */
public class HandlerFactoryException extends EnactmentException {
	private static final long serialVersionUID = 1L;

	public HandlerFactoryException(String message) {
		super(message);
	}

	public HandlerFactoryException(Schedule schedule, String message) {
		super(schedule, message);
	}
}
