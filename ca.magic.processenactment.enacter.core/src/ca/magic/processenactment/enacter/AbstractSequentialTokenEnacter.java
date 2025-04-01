/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import ca.magic.processenactment.enacter.errors.EnactmentException;
import ca.magic.processenactment.schedule.Action;
import ca.magic.processenactment.schedule.Decision;
import ca.magic.processenactment.schedule.Node;
import ca.magic.processenactment.schedule.Schedule;

/**
 * Partial implementation of the IEnacter interface with a token-based behavior.
 * A node that receive a token gets the control and is responsible of passing on the
 * token to the next action when it is done.
 * A token is given to the "initial nodes" (nodes without predecessors) and the execution
 * is finished when the token cannot be passed further.
 * 
 * This implementation delegates the behavior of the actions and the initialization to its
 * subclasses, and only implements the action flow.
 */
public abstract class AbstractSequentialTokenEnacter implements IEnacter {
	/**
	 * Token engine, providing the actual action flow.
	 */
	private ITokenEngine tokenEngine = null;
	
	/**
	 * Cstr.
	 * @param te token engine for ruling the control flow.
	 */
	public AbstractSequentialTokenEnacter(ITokenEngine te) {
		tokenEngine = te;
	}
	
	/**
	 * Get the token engine
	 * @return token engine
	 */
	protected ITokenEngine tokenEngine() {
		return tokenEngine;
	}
	
	/**
	 * Method called whenever an action is encountered.
	 * Delegates the execution of an action to the subclass.
	 * @param action action to enact
	 * @throws EnactmentException
	 */
	protected abstract void enactAction(Action action) throws EnactmentException;
	
	/**
	 * Method called whenever a decision node is encountered.
	 * Delegates the choice of the branch to pursue to the subclass.
	 * @param decision decision node
	 * @return number of the branch to pursue
	 * @throws EnactmentException
	 */
	protected abstract int determineBranch(Decision decision) throws EnactmentException;
	
	/**
	 * Method called before the beginning of the enactment and that can hold any further and
	 * custom initialization.
	 * @param schedule schedule that will be enacted
	 * @throws EnactmentException
	 */
	protected abstract void initialize(Schedule schedule) throws EnactmentException;
	
	/**
	 * Method called at the end of every iteration of the enactment.
	 * @param iteration number of the iteration
	 * @param onHold set of nodes for which we are currently awaiting the end
	 * @param completed set of nodes completed for this iteration
	 * @throws EnactmentException
	 */
	protected abstract void endOfIteration(long iteration, Set<Node> onHold, Set<Node> completed) throws EnactmentException;
	
	/**
	 * Method called at the end of the enactment.
	 * @param iteration number of iterations
	 * @throws EnactmentException
	 */
	protected abstract void endOfEnactment(long iteration) throws EnactmentException;

	/**
	 * Enact the given schedule.
	 * @param schedule the schedule to enact
	 * @throws EnactmentException
	 */
	@Override
	final public void enact(Schedule schedule) throws EnactmentException {
		// (Re-)initialize the state of the enacter
		tokenEngine.clearControl();
		initialize(schedule);
		
		// Give the control to the initial nodes
		tokenEngine.giveControl(schedule.getInitialNodes());
		
		// Internal status
		long iteration = 0;                    // Iteration number
		Set<Node> onHold = new HashSet<>();    // Actions for which we are awaiting the end
		Set<Node> completed = new HashSet<>(); // Actions that are completed on each iteration
		
		while (!tokenEngine.noneHasControl()) { // While a node still has the control
			completed.clear();
			
			// For every node that has the control
			Collection<Node> control = tokenEngine.control();
			for (Node n : control) {
				if (n instanceof Action) { // If it is an action...
					Action act = (Action)n;
					if (!act.isProcessing()) { // ...and it is not processing (so has not been started yet)...
						// ...start the action
						onHold.add(act);
						act.setProcessing(true);
						enactAction(act);
					}
				}
				
				if (n instanceof Decision) { // Special case: when having a decision node, the control is given to ONE successor
					tokenEngine.takeControl(n);
					Decision dec = (Decision)n;
					Node next = n.getNext().get(determineBranch(dec));
					tokenEngine.giveControl(next);
					
					completed.add(n);
				} else { // General case: when the node is complete, give the control to all of its successors
					if (n.isComplete()) {
						tokenEngine.takeControl(n);
						tokenEngine.giveControl(n.getNext());
						
						completed.add(n);
						onHold.remove(n);
						
						if (n instanceof Action)
							((Action)n).setProcessing(false);
					} else {
						onHold.add(n);
					}
				}
			}
			
			endOfIteration(iteration, onHold, completed);
			iteration++;
		}
		
		endOfEnactment(iteration);
	}
}
