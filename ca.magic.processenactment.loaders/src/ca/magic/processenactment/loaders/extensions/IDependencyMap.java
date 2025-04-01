/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 * IDependencyMap -- defines the (very) basics of a dependency map
 * 
 * @author G. Dupont
 */
package ca.magic.processenactment.loaders.extensions;

import java.util.List;

/**
 * Defines the basic interface of a dependency map.
 * The only thing we ask for such a map is:
 *    1) We can add a node to the map
 *    2) We can add a dependency "a requires b" (a < b) to the map (between existing nodes or not; does not matter)
 *    3) We can retrieve one (bijective) order O:S->[0..|S|-1] for the added nodes S such as :
 *    	\A a,b \in S: a < b => O(a) > O(b)
 *
 * @param <T> type of the nodes
 */
public interface IDependencyMap<T> {
	/**
	 * Define an exception raised whenever the user tries to order a cyclic dependency graph.
	 */
	public static class NotAcyclicException extends Exception {
		private static final long serialVersionUID = 1L;
		public NotAcyclicException() {
			super("This dependency map is not acyclic.");
		}
		
		public NotAcyclicException(String m) {
			super(m);
		}
	}
	
	/**
	 * Add a node to the graph, with no dependency.
	 * @param node node to be added
	 */
	void addNode(T node);
	
	/**
	 * Add a dependency (a < b or "a requires b") into the graph.
	 * If one or both of the nodes are not in the graph yet, they are simply added.
	 * @param node client of the dependency
	 * @param requires supplier of the dependency
	 */
	void addDependency(T node, T requires);
	
	/**
	 * Return an order of the nodes in the graph respecting the constraints above.
	 * @return the order
	 * @throws NotAcyclicException if the graph is not acyclic
	 */
	List<T> getOrder() throws NotAcyclicException;
}
