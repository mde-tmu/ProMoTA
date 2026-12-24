/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import ca.magic.processenactment.enacter.errors.ActionEnactmentException;
import ca.magic.processenactment.enacter.errors.EnactmentException;
import ca.magic.processenactment.enacter.handlers.IHandlerFactory;
import ca.magic.processenactment.enacter.handlers.IScheduleHandler;
import ca.magic.processenactment.enacter.handlers.IScheduleHandler.Status;
import ca.magic.processenactment.schedule.Action;
import ca.magic.processenactment.schedule.Decision;
import ca.magic.processenactment.schedule.Node;
import ca.magic.processenactment.schedule.Schedule;

/**
 * Specification of the abstract sequential token enacter providing a handler-based
 * semantic.
 * 
 * The class has a handler factory to which it refers whenever enacting an action.
 * 
 * The enacter is said to be sequential because every action is executed one after the other.
 * 
 * Concretely, only one handler is called at the same time (meaning that if the call is
 * blocking, the action are enacted always one by one).
 * Non-blocking handlers allows to achieve a bit of parallelization though.
 */
public class SequentialTokenEnacter extends AbstractSequentialTokenEnacter {
	/**
	 * Handler factory: authority to refer when enacting an action.
	 * @see ca.magic.processenactment.enacter.handlers.IHandlerFactory
	 */
	private IHandlerFactory handlerFactory;
	
	/**
	 * Define a handler that is running, with its corresponding action.
	 */
	private static class RunningHandler {
		public Action action;
		public IScheduleHandler handler;
		public RunningHandler(Action a, IScheduleHandler h) {
			action = a; handler = h;
		}
	}
	
	/**
	 * List of currently running handlers.
	 */
	private List<RunningHandler> runningHandlers = new ArrayList<>();
	
	/**
	 * List of actions with their corresponding handler.
	 */
	private Map<Action,IScheduleHandler> loadedHandlers = new HashMap<>();
	
	/**
	 * Schedule being enacted.
	 */
	private Schedule schedule;
	
	/**
	 * Cstr.
	 * @param hf handler factory. Different implementations give different semantic to the enacter.
	 * @param te token engine
	 */
	public SequentialTokenEnacter(IHandlerFactory hf, ITokenEngine te) {
		super(te);
		handlerFactory = hf;
	}

	/**
	 * Initialize the enacter. This will pre-load every handlers and map them to the actions
	 * calling them.
	 * @param schedule schedule that is being enacted.
	 */
	@Override
	protected void initialize(Schedule schedule) throws EnactmentException {
		handlerFactory.initialize(schedule);
		this.schedule = schedule;
		
		// Pre-load handlers
		for (Node n : schedule.getNodes()) {
			if (n instanceof Action) {
				Action action = (Action)n;
				IScheduleHandler handler = handlerFactory.get(action.getHandlerClass());
				handler.initialize(Schedule.makeParameters(action.getParameters()));
				loadedHandlers.put(action, handler);
			}
		}
	}
	
	/**
	 * Called at the end of every iteration.
	 * Determine the status of every actions based on the status of its corresponding handler.
	 * Also, fail the global enactment if a handler has failed.
	 * @param iteration number of the iteration
	 * @param onHold set of nodes for which we are currently awaiting the end
	 * @param completed set of nodes completed for this iteration
	 * @throws EnactmentException
	 */
	@Override
	protected void endOfIteration(long iteration, Set<Node> onHold, Set<Node> completed) throws EnactmentException {
		List<RunningHandler> handlers = new ArrayList<>();
		handlers.addAll(runningHandlers);
		for (RunningHandler rh : handlers) {
			IScheduleHandler handler = rh.handler;
			if (handler.getStatus() == Status.Interrupted) {
				// The handler has been interrupted (by an exception) => fail the whole enactment
				runningHandlers.remove(rh);
				throw new ActionEnactmentException(handler, schedule, rh.action);
			} else if (handler.getStatus() == Status.Terminated) {
				// The handler has terminated normally => mark the action as complete
				runningHandlers.remove(rh);
				rh.action.setComplete(true);
			}
		}
	}
	
	@Override
	protected void endOfEnactment(long iteration) throws EnactmentException {
	}

	/**
	 * Enact an action based on the datas in the handler factory.
	 * @param action action to enact
	 */
	@Override
	protected void enactAction(Action action) throws EnactmentException {
		IScheduleHandler handler = loadedHandlers.get(action);
		runningHandlers.add(new RunningHandler(action, handler));
		handler.execute();
	}

	/**
	 * Determine the branch to take when encountering a decision.
	 */
	@Override
	protected int determineBranch(Decision dec) throws EnactmentException {
//		IScheduleHandler handler = loadedHandlers.get(dec);
//		runningHandlers.add(new RunningHandler(dec, handler));
//		handler.execute();
		// This returns the first successor.
		
		dec.getCondition();
		return 0;
	}

}
