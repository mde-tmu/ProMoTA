/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.schedule;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Decision</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.schedule.Decision#getCondition <em>Condition</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.schedule.SchedulePackage#getDecision()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='HasAtMostOnePrevious'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot HasAtMostOnePrevious='\n\t\t\tself.previous->size() < 2'"
 * @generated
 */
public interface Decision extends Control {
	/**
	 * Returns the value of the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Condition</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Condition</em>' attribute.
	 * @see #setCondition(Condition)
	 * @see ca.magic.processenactment.schedule.SchedulePackage#getDecision_Condition()
	 * @model dataType="ca.magic.processenactment.schedule.Condition"
	 * @generated
	 */
	Condition getCondition();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.schedule.Decision#getCondition <em>Condition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Condition</em>' attribute.
	 * @see #getCondition()
	 * @generated
	 */
	void setCondition(Condition value);
	
	/**
	 * @generated NOT
	 */
	void addNext(Node next);

} // Decision
