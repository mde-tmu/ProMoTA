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
 * General type for an exception raised during enactment.
 * These kind of exception can be attached to a specific schedule and node (to be 
 * more precise for the user).
 */
public class EnactmentException extends Exception {
	private static final long serialVersionUID = 1L;
	
	private final Schedule schedule;
	private final Node node;
	
	public EnactmentException(Schedule schedule, Node node, String message) {
		super(message);
		this.schedule = schedule;
		this.node = node;
	}
	
	public EnactmentException(Schedule schedule, Node node, String message, Throwable thro) {
		super(message, thro);
		this.schedule = schedule;
		this.node = node;
	}
	
	public EnactmentException(Schedule schedule, Node node, Throwable thro) {
		super(thro);
		this.schedule = schedule;
		this.node = node;
	}
	
	public EnactmentException(String message) {
		this(null, null, message);
	}
	
	public EnactmentException(Throwable thro) {
		super(thro);
		this.node = null;
		this.schedule = null;
	}
	
	public EnactmentException(String message, Throwable thro) {
		this(null, null, message, thro);
	}
	
	public EnactmentException(Node node, String message) {
		this(null, node, message);
	}
	
	public EnactmentException(Node node, String message, Throwable thro) {
		this(null, node, message, thro);
	}
	
	public EnactmentException(Schedule schedule, String message) {
		this(schedule, null, message);
	}
	
	public EnactmentException(Schedule schedule, String message, Throwable thro) {
		this(schedule, null, message, thro);
	}
	
	public EnactmentException(Node node) {
		super();
		this.node = node;
		this.schedule = null;
	}
	
	public EnactmentException(Node node, Throwable thro) {
		super(thro);
		this.node = node;
		this.schedule = null;
	}
	
	public EnactmentException(Schedule schedule) {
		super();
		this.node = null;
		this.schedule = schedule;
	}
	
	public EnactmentException(Schedule schedule, Throwable thro) {
		super(thro);
		this.node = null;
		this.schedule = schedule;
	}
	
	public Schedule getSchedule() {
		return schedule;
	}
	
	public Node getNode() {
		return node;
	}

}
