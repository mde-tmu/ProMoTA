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
 * Implementation of the IScheduleHandler interface that wraps another handler and make
 * it concurrent.
 * Basically, when used instead of regular handlers, the call to {@link ca.magic.processenactment.enacter.AbstractSequentialTokenEnacter#enactAction()}
 * is not blocking, allowing to have a hint of parallelization (in that every action that has the control will be launched).
 */
public class ThreadedHandler implements IScheduleHandler {
	/**
	 * Runnable to run the handler in another thread.
	 */
	private static class HandlerRun implements Runnable {
		private IScheduleHandler handler;
		
		public HandlerRun(IScheduleHandler h) {
			this.handler = h;
		}
		
		public void run() {
			handler.execute();
		}
	}
	
	/**
	 * The handler.
	 */
	private IScheduleHandler handler;

	/**
	 * Build the handler from another handler.
	 * @param h
	 */
	public ThreadedHandler(IScheduleHandler h) {
		handler = h;
	}
	
	@Override
	public void initialize(Map<String, Object> parameters) throws ParameterEnactmentException, InitializationEnactmentException {
		handler.initialize(parameters);
	}

	@Override
	public void execute() {
		HandlerRun hr = new HandlerRun(handler);
		new Thread(hr).start();
	}

	@Override
	public Status getStatus() {
		Status stat;
		synchronized(handler) {
			stat = handler.getStatus();
		}
		return stat;
	}

	@Override
	public Throwable getError() {
		Throwable t = null;
		synchronized(handler) {
			t = handler.getError();
		}
		return t;
	}

}
