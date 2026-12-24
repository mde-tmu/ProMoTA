/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 * SimpleDependencyMap -- a simple implementation of the IDependencyMap
 * 
 * @author G. Dupont
 */
package ca.magic.processenactment.loaders.extensions;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/**
 * Implements the IDependencyMap interface, basing its graph on a { T -> Set<T> } map for storing
 * dependencies.
 *
 * @param <T> type of the dependency map
 */
public class SimpleDependencyMap<T> implements IDependencyMap<T> {
	/**
	 * Stores the dependencies.
	 * \A a,b : b \in nodes[a] <=> a < b
	 */
	private Map<T,Set<T>> nodes = new HashMap<>();
	
	public SimpleDependencyMap() {}
	
	/**
	 * Add a node to the graph.
	 * This basically create an entry in the map with an empty set of dependencies.
	 * @param node node to add to the map
	 */
	@Override
	public void addNode(T node) {
		if (nodes.get(node) == null)
			nodes.put(node, new HashSet<T>());
	}

	/**
	 * Add a dependency (a < b or "a requires b") into the graph.
	 * If one or both of the nodes are not in the graph yet, they are simply added.
	 * @param node client of the dependency
	 * @param requires supplier of the dependency
	 */
	@Override
	public void addDependency(T node, T requires) {
		if (nodes.get(node) == null)
			nodes.put(node, new HashSet<T>());
		nodes.get(node).add(requires);
	}
	
	/**
	 * Helpers for retrieving the "initial nodes" of a graph G, that is :
	 *    i is initial <=> \not(\E a \in G : i < a)
	 * that is, i requires no other nodes.
	 * @param map map from which to retrieve the initial nodes
	 * @param fullSet every nodes of the graph (calculable from the map but factorized for performance)
	 * @return
	 */
	private static <T> Set<T> getInitialNodes(Map<T,Set<T>> map, Set<T> fullSet) {
		Set<T> set = new HashSet<>();
		for (T key : fullSet) {
			if (map.get(key) == null || map.get(key).isEmpty())
				set.add(key);
		}
		return set;
	}
	
	/**
	 * Create a copy of a set; that is, a different object with every element of the source.
	 * @param source set to copy
	 * @return copy of the set
	 */
	private static <T> Set<T> deepCopy(Set<T> source) {
		Set<T> set = new HashSet<>();
		set.addAll(source);
		return set;
	}
	
	/**
	 * Create a copy of a graph represented as a map.
	 * This is required as the algorithm for determining the order is greedy.
	 * @param source graph to copy
	 * @return copy of the graph
	 */
	private static <T> Map<T,Set<T>> deepCopy(Map<T,Set<T>> source) {
		Map<T,Set<T>> map = new HashMap<>();
		for (T key : source.keySet())
			map.put(key, deepCopy(source.get(key)));
		return map;
	}
	
	/**
	 * Calculate the transitive (NOT reflexive) closure of the "requires" relation in a graph,
	 * starting from a given element, that is:
	 *    \A a in G : closure_G(a) = { b \in G | a <^+ b }
	 * '<^+' being the transitive closure of '<' that is :
	 *    \A a,b \in G : a <^+ b => (\E n \in N, \E c1,c2,...,cn : a < c1 < c2 < ... < cn < b)
	 * 
	 * This algorithm is guaranteed to terminate even if the graph is cyclic.
	 * @param graph the graph in which to calculate the closure
	 * @param elt the starting point of the calculation
	 * @param result an accumulator for determining which element has been visited
	 * @return the transitive closure described above
	 */
	private static <T> Set<T> closure(Map<T,Set<T>> graph, T elt, Set<T> result) {
		Set<T> reqs = graph.get(elt);
		
		if (reqs != null) {
			for (T r : reqs) {
				if (!result.contains(r)) { // argument for termination: we do not calculate the closure of a previously visited node
					result.add(r);
					closure(graph, r, result);
				}
			}
		}
		
		return result;
	}
	
	/**
	 * Detect if the graph is cyclic.
	 * This boils down doing the test:
	 *    G not cyclic => \A a \in G : a \notin closure_G(a)
	 * @param graph
	 * @return
	 */
	private static <T> boolean detectCycle(Map<T,Set<T>> graph) {
		for (T key : graph.keySet()) {
			Set<T> set = closure(graph, key, new HashSet<T>());
			if (set.contains(key))
				return true;
		}
		return false;
	}
	
	/**
	 * Determines the full set of nodes constituting the graph.
	 * @param graph graph from which to retrieve the nodes
	 * @return the set of nodes in the graph
	 */
	private static <T> Set<T> fullSet(Map<T,Set<T>> graph) {
		Set<T> set = new HashSet<>();
		for (T k : graph.keySet()) {
			set.add(k);
			set.addAll(graph.get(k));
		}
		return set;
	}

	/**
	 * Build an ordered list from the nodes in the graph such as:
	 *     S is the set of nodes in the graph
	 *     O is the order function O: S -> [0..|S|-1] (|S| is the cardinality of S)
	 *     O is bijective
	 *     \A a,b \in S: a < b => O(a) > O(b)
	 * This order is built using a greedy algorithm that "eats" the initial nodes and add them
	 * to the result (in an arbitrary order) and then remove every dependency these nodes were in,
	 * forming new initial nodes for the next iteration, until the graph is empty.
	 * The algorithm is guaranteed to terminate because every intermediate graphs it manipulates is acyclic, thus
	 * containing a set of initial nodes.
	 * @return an order for the set of nodes of the graph, satisfying the constraints
	 * @throws NotAcyclicException if the map is not acyclic
	 */
	@Override
	public List<T> getOrder() throws NotAcyclicException {
		if (detectCycle(nodes))
			throw new NotAcyclicException();
		
		List<T> result = new ArrayList<>();
		Map<T,Set<T>> theseNodes = deepCopy(nodes); // Copy the graph to avoid damaging it
		Set<T> fullSet = fullSet(theseNodes); // Get the full set of nodes for grabbing initial nodes
		while(!theseNodes.isEmpty()) {
			// Calculate the initial nodes of the current graph
			Set<T> initial = getInitialNodes(theseNodes, fullSet);
			
			// For each of these nodes
			for (T i : initial) {
				// Add the node to the results (if not done already)
				if (!result.contains(i)) result.add(i);
				
				// Remove the node from the graph (and from the full set of nodes)
				fullSet.remove(i);
				theseNodes.remove(i);
				
				// Remove any occurrence of the node in the dependencies (ie: remove every edges formed with the node)
				for (Set<T> val : theseNodes.values())
					val.remove(i);
			}
		}
		
		return result;
	}

}
