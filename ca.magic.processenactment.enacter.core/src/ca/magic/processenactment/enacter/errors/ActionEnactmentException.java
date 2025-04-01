/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter.errors;

import ca.magic.processenactment.enacter.handlers.IScheduleHandler;
import ca.magic.processenactment.schedule.Node;
import ca.magic.processenactment.schedule.Schedule;

/**
 * Exception raised when an action fails.
 */
public class ActionEnactmentException extends EnactmentException {
	private static final long serialVersionUID = 1L;
	
	final private IScheduleHandler handler;
	
	public ActionEnactmentException(IScheduleHandler handler, Schedule schedule, Node node, String message) {
		super(schedule, node, message, handler.getError());
		this.handler = handler;
	}
	
	public ActionEnactmentException(IScheduleHandler handler, Schedule schedule, Node node) {
		super(schedule, node, handler.getError());
		this.handler = handler;
	}
	
	public IScheduleHandler getHandler() {
		return handler;
	}

}
