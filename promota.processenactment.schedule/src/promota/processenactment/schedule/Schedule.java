/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.schedule;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Schedule</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.schedule.Schedule#getNodes <em>Nodes</em>}</li>
 *   <li>{@link ca.magic.processenactment.schedule.Schedule#getParameters <em>Parameters</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.schedule.SchedulePackage#getSchedule()
 * @model
 * @generated
 */
public interface Schedule extends EObject {
	/**
	 * Returns the value of the '<em><b>Nodes</b></em>' containment reference list.
	 * The list contents are of type {@link ca.magic.processenactment.schedule.Node}.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.schedule.Node#getSchedule <em>Schedule</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Nodes</em>' containment reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nodes</em>' containment reference list.
	 * @see ca.magic.processenactment.schedule.SchedulePackage#getSchedule_Nodes()
	 * @see ca.magic.processenactment.schedule.Node#getSchedule
	 * @model opposite="schedule" containment="true"
	 * @generated
	 */
	EList<Node> getNodes();
	
	/**
	 * Returns the value of the '<em><b>Parameters</b></em>' containment reference list.
	 * The list contents are of type {@link ca.magic.processenactment.schedule.Parameter}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Parameters</em>' containment reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Parameters</em>' containment reference list.
	 * @see ca.magic.processenactment.schedule.SchedulePackage#getSchedule_Parameters()
	 * @model containment="true"
	 * @generated
	 */
	EList<Parameter> getParameters();

	/**
	 * Get the nodes considered as initial (that is, with 0 previous nodes).
	 * @return the collection of initial nodes
	 * @generated NOT
	 */
	Collection<Node> getInitialNodes();
	
	/**
	 * Utility functions for creating schedule element.
	 * @generated NOT
	 */
	Action newAction(String handler);
	Fork newFork();
	Join newJoin();
	Decision newDecision(Condition condition);
	Merge newMerge();
	
	Parameter addParameter(String key, Object value);
	
	void save(File file) throws IOException;
	
	String toDebugString();
	
	/**
	 * Get the joined set of all previous nodes of a collection of nodes.
	 * This function is null-proof on the parameter (that is, if the parameter is null,
	 * it will not raise an exception).
	 * @param nodes the nodes to retrieve the previous
	 * @return the joined set of previous nodes
	 * @generated NOT
	 */
	public static Set<Node> previous(Collection<Node> nodes) {
		Set<Node> result = new HashSet<>();
		if (nodes != null)
			for (Node n : nodes)
				result.addAll(n.getPrevious());
		return result;
	}
	
	/**
	 * Get the joined set of all next nodes of a collection of nodes.
	 * This function is null-proof on the parameter (that is, if the parameter is null,
	 * it will not raise an exception).
	 * @param nodes the nodes to retrieve the next
	 * @return the joined set of next nodes
	 * @generated NOT
	 */
	public static Set<Node> next(Collection<Node> nodes) {
		Set<Node> result = new HashSet<>();
		if (nodes != null)
			for (Node n : nodes)
				result.addAll(n.getNext());
		return result;
	}
	
	/**
	 * TODO
	 * @param params
	 * @return
	 * @generated NOT
	 */
	public static Map<String,Object> makeParameters(Collection<Parameter> params) {
		Map<String,Object> result = new HashMap<>();
		for (Parameter p : params) {
			result.put(p.getKey(), p.getValue().value());
		}
		return result;
	}

} // Schedule
