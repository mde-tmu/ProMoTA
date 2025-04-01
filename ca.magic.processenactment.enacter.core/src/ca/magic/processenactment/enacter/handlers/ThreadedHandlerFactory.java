/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter.handlers;

import ca.magic.processenactment.schedule.Schedule;

/**
 * Implementation of the handler factory based on another handler factory to
 * automatically create threaded version of its handlers.
 */
public class ThreadedHandlerFactory implements IHandlerFactory {
	/**
	 * The wrapped handler factory.
	 */
	private IHandlerFactory factory;
	
	/**
	 * Cstr.
	 * @param f the handler factory to wrap
	 */
	public ThreadedHandlerFactory(IHandlerFactory f) {
		factory = f;
	}

	/**
	 * Initialize the factory; this will typically fetch and pre-load any needed
	 * handlers used in the schedule.
	 * In this case, this will simply initialize the wrapped factory.
	 * @param schedule schedule that will be enacted
	 * @throws HandlerFactoryException
	 */
	@Override
	public void initialize(Schedule schedule) throws HandlerFactoryException {
		factory.initialize(schedule);
	}

	/**
	 * Get a handler from an ID (the ID being stored in the action node).
	 * This will basically fetch the handler in the wrapped handler factory and wrap it
	 * in a ThreadedHandler.
	 * @param handlerId ID of the handler for which to retrieve a ScheduleHandler
	 * @return the corresponding IScheduleHandler
	 * @throws HandlerFactoryException
	 * @see ca.magic.processenactment.enacter.handlers.IScheduleHandler
	 */
	@Override
	public IScheduleHandler get(String handlerId) throws HandlerFactoryException {
		return new ThreadedHandler(factory.get(handlerId));
	}

}
