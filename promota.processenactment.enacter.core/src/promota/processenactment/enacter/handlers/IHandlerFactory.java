/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package promota.processenactment.enacter.handlers;

import promota.processenactment.schedule.Schedule;

/**
 * Interface for a handler factory that can be used by the SequentialTokenEnacter class.
 * @see promota.processenactment.enacter.SequentialTokenEnacter
 */
public interface IHandlerFactory {
	/**
	 * Initialize the factory; this will typically fetch and pre-load any needed
	 * handlers used in the schedule.
	 * @param schedule schedule that will be enacted
	 * @throws HandlerFactoryException
	 */
	void initialize(Schedule schedule) throws HandlerFactoryException;
	
	/**
	 * Get a handler from an ID (the ID being stored in the action node).
	 * @param handlerId ID of the handler for which to retrieve a ScheduleHandler
	 * @return the corresponding IScheduleHandler
	 * @throws HandlerFactoryException
	 * @see promota.processenactment.enacter.handlers.IScheduleHandler
	 */
	IScheduleHandler get(String handlerId) throws HandlerFactoryException;
}
