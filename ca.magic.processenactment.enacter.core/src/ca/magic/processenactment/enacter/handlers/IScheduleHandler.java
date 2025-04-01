/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter.handlers;

import java.util.Map;

import ca.magic.processenactment.enacter.errors.InitializationEnactmentException;
import ca.magic.processenactment.enacter.errors.ParameterEnactmentException;

/**
 * Interface for defining a handler that can be triggered by an action.
 */
public interface IScheduleHandler {
	/**
	 * Status of the handler.
	 */
	public static enum Status {
		Idle,        /** Not launched yet */
		Running,     /** Currently running */
		Terminated,  /** Terminated (in a normal way) */
		Interrupted  /** Interrupted (typically, by an exception) */
	}
	
	/**
	 * Initialize the handler with the given parameters.
	 * This is typically done during initialization phase of the enactment; so any heavy work that can be
	 * carried on here should be, so that the execution is as flawless as possible.
	 * @param parameters a map containing keys with associated values
	 * @throws ParameterEnactmentException a parameter is not of the good form
	 * @throws InitializationEnactmentException the handler could not be initialized correctly
	 */
	void initialize(Map<String,Object> parameters) throws ParameterEnactmentException, InitializationEnactmentException;
	
	/**
	 * Launch the handler.
	 * Note that this method should not throw any exception. If for any reason the
	 * flow of the action is interrupted, any therefor thrown exception should be given via
	 * the getError() method and the status should become "Interrupted".
	 */
	void execute();
	
	/**
	 * Get the status of the handler.
	 * @return the status of the handler
	 */
	Status getStatus();
	
	/**
	 * Get the error that caused the handler to be interrupted (if it has been).
	 * @return the error that caused the handler to fail
	 */
	Throwable getError();
}
