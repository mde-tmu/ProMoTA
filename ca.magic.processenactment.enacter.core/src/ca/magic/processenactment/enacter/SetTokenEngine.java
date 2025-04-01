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

import ca.magic.processenactment.schedule.Node;

/**
 * A simple set based token engine.
 * The engine keep track of who has the control thanks to a set (which contains the nodes
 * that have it).
 * Therefore, giving and taking the control is simply a matter of altering the set.
 */
public class SetTokenEngine implements ITokenEngine {
	/**
	 * Elements having the control.
	 */
	private Set<Node> control = null;
	
	/**
	 * Cstr.
	 */
	public SetTokenEngine() {
		clearControl();
	}
	
	/**
	 * Take back the control from any node that could have it.
	 */
	public void clearControl() {
		if (control != null) {
			control.clear();
			control = null;
		}
		control = new HashSet<>();
	}
	
	/**
	 * Determines the set of every node that have the control.
	 * @return collection of node that have the control
	 */
	public Collection<Node> control() {
		Set<Node> result = new HashSet<>();
		result.addAll(control);
		return result;
	}
	
	/**
	 * Test if the given node has the control.
	 * @param node node to test
	 * @return true if the node has the control
	 */
	public boolean hasControl(Node node) {
		return control.contains(node);
	}
	
	/**
	 * Test if every node in the given collection has the control.
	 * @param nodes nodes to test
	 * @return true if \forall n : nodes | hasControl(n)
	 */
	public boolean allHasControl(Collection<Node> nodes) {
		return control.containsAll(nodes);
	}
	
	/**
	 * Test if at least one node in the given collection has the control.
	 * @param nodes nodes to test
	 * @return true if \exists n : nodes | hasControl(n)
	 */
	public boolean oneHasControl(Collection<Node> nodes) {
		for (Node n : nodes) {
			if (control.contains(n))
				return true;
		}
		return false;
	}
	
	/**
	 * Test if no node of the given collection has the control.
	 * @param nodes nodes to test
	 * @return true if \forall n : nodes | not(hasControl(n))
	 */
	public boolean noneHasControl(Collection<Node> nodes) {
		return !oneHasControl(nodes);
	}
	
	/**
	 * Test if no node has the control (in general).
	 * @return true if no node has the control
	 */
	public boolean noneHasControl() {
		return control.isEmpty();
	}
	
	/**
	 * Give the control to the specified node.
	 * @param node node to give the control to
	 */
	public void giveControl(Node node) {
		control.add(node);
	}
	
	/**
	 * Give the control to each of the specified nodes.
	 * @param nodes nodes to give the control to
	 */
	public void giveControl(Collection<Node> nodes) {
		control.addAll(nodes);
	}
	
	/**
	 * Take the control from the specified node.
	 * @param node node from which to take the control
	 */
	public void takeControl(Node node) {
		control.remove(node);
	}
	
	/**
	 * Take the control from all of the specified nodes.
	 * @param nodes nodes from which to take the control
	 */
	public void takeControl(Collection<Node> nodes) {
		control.removeAll(nodes);
	}
}
