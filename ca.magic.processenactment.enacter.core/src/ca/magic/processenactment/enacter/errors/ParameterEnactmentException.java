/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter.errors;

import ca.magic.processenactment.schedule.Node;
import ca.magic.processenactment.schedule.Schedule;

/**
 * Exception that can be raised because of a parameter of an action.
 */
public class ParameterEnactmentException extends EnactmentException {
	private static final long serialVersionUID = 1L;

	public ParameterEnactmentException(String message) {
		super(message);
	}

	public ParameterEnactmentException(Schedule schedule, Node node, String message) {
		super(schedule, node, message);
	}

	public ParameterEnactmentException(Node node, String message) {
		super(node, message);
	}

	public ParameterEnactmentException(Schedule schedule, String message) {
		super(schedule, message);
	}

}
