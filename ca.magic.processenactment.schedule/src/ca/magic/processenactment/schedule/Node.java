/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.schedule;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Node</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.schedule.Node#getSchedule <em>Schedule</em>}</li>
 *   <li>{@link ca.magic.processenactment.schedule.Node#getPrevious <em>Previous</em>}</li>
 *   <li>{@link ca.magic.processenactment.schedule.Node#getNext <em>Next</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.schedule.SchedulePackage#getNode()
 * @model abstract="true"
 * @generated
 */
public interface Node extends EObject {
	/**
	 * Returns the value of the '<em><b>Schedule</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.schedule.Schedule#getNodes <em>Nodes</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Schedule</em>' container reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Schedule</em>' container reference.
	 * @see #setSchedule(Schedule)
	 * @see ca.magic.processenactment.schedule.SchedulePackage#getNode_Schedule()
	 * @see ca.magic.processenactment.schedule.Schedule#getNodes
	 * @model opposite="nodes" transient="false"
	 * @generated
	 */
	Schedule getSchedule();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.schedule.Node#getSchedule <em>Schedule</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Schedule</em>' container reference.
	 * @see #getSchedule()
	 * @generated
	 */
	void setSchedule(Schedule value);

	/**
	 * Returns the value of the '<em><b>Previous</b></em>' reference list.
	 * The list contents are of type {@link ca.magic.processenactment.schedule.Node}.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.schedule.Node#getNext <em>Next</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Previous</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Previous</em>' reference list.
	 * @see ca.magic.processenactment.schedule.SchedulePackage#getNode_Previous()
	 * @see ca.magic.processenactment.schedule.Node#getNext
	 * @model opposite="next"
	 * @generated
	 */
	EList<Node> getPrevious();

	/**
	 * Returns the value of the '<em><b>Next</b></em>' reference list.
	 * The list contents are of type {@link ca.magic.processenactment.schedule.Node}.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.schedule.Node#getPrevious <em>Previous</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Next</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Next</em>' reference list.
	 * @see ca.magic.processenactment.schedule.SchedulePackage#getNode_Next()
	 * @see ca.magic.processenactment.schedule.Node#getPrevious
	 * @model opposite="previous"
	 * @generated
	 */
	EList<Node> getNext();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model kind="operation"
	 * @generated
	 */
	boolean isComplete();

} // Node
