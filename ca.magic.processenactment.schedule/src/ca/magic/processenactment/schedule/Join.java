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
 * A representation of the model object '<em><b>Join</b></em>'.
 * <!-- end-user-doc -->
 *
 *
 * @see ca.magic.processenactment.schedule.SchedulePackage#getJoin()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='HasAtMostOnePrevious'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot HasAtMostOnePrevious='\n\t\t\tself.previous->size() < 2'"
 * @generated
 */
public interface Join extends Control {
	/**
	 * @generated NOT
	 */
	void setNext(Node next);
} // Join
