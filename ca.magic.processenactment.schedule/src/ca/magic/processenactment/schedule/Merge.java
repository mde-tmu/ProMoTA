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
 * A representation of the model object '<em><b>Merge</b></em>'.
 * <!-- end-user-doc -->
 *
 *
 * @see ca.magic.processenactment.schedule.SchedulePackage#getMerge()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='HasAtMostOneNext'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot HasAtMostOneNext='\n\t\t\tself.next->size() < 2'"
 * @generated
 */
public interface Merge extends Control {
	/**
	 * @generated NOT
	 */
	void setNext(Node next);
} // Merge
