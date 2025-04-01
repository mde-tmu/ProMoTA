/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter;

import java.util.Collection;

import ca.magic.processenactment.schedule.Node;

/**
 * Interface for defining a token engine to be used in a token-based enacter.
 */
public interface ITokenEngine {
	/**
	 * Take back the control from any node that could have it.
	 */
	void clearControl();
	
	/**
	 * Determines the set of every node that have the control.
	 * @return collection of node that have the control
	 */
	Collection<Node> control();
	
	/**
	 * Test if the given node has the control.
	 * @param node node to test
	 * @return true if the node has the control
	 */
	boolean hasControl(Node node);
	
	/**
	 * Test if every node in the given collection has the control.
	 * @param nodes nodes to test
	 * @return true if \forall n : nodes | hasControl(n)
	 */
	boolean allHasControl(Collection<Node> nodes);
	
	/**
	 * Test if at least one node in the given collection has the control.
	 * @param nodes nodes to test
	 * @return true if \exists n : nodes | hasControl(n)
	 */
	boolean oneHasControl(Collection<Node> nodes);
	
	/**
	 * Test if no node of the given collection has the control.
	 * @param nodes nodes to test
	 * @return true if \forall n : nodes | not(hasControl(n))
	 */
	boolean noneHasControl(Collection<Node> nodes);
	
	/**
	 * Test if no node has the control (in general).
	 * @return true if no node has the control
	 */
	boolean noneHasControl();
	
	/**
	 * Give the control to the specified node.
	 * @param node node to give the control to
	 */
	void giveControl(Node node);
	
	/**
	 * Give the control to each of the specified nodes.
	 * @param nodes nodes to give the control to
	 */
	void giveControl(Collection<Node> nodes);
	
	/**
	 * Take the control from the specified node.
	 * @param node node from which to take the control
	 */
	void takeControl(Node node);
	
	/**
	 * Take the control from all of the specified nodes.
	 * @param nodes nodes from which to take the control
	 */
	void takeControl(Collection<Node> nodes);
}
