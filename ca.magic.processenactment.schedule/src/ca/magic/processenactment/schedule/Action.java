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

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.schedule.Action#getHandlerClass <em>Handler Class</em>}</li>
 *   <li>{@link ca.magic.processenactment.schedule.Action#getParameters <em>Parameters</em>}</li>
 *   <li>{@link ca.magic.processenactment.schedule.Action#isProcessing <em>Processing</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.schedule.SchedulePackage#getAction()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='HasAtMostOnePrevious HasAtMostOneNext'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot HasAtMostOnePrevious='\n\t\t\tself.previous->size() < 2' HasAtMostOneNext='\n\t\t\tself.next->size() < 2'"
 * @generated
 */
public interface Action extends Node {
	/**
	 * Returns the value of the '<em><b>Handler Class</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Handler Class</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Handler Class</em>' attribute.
	 * @see #setHandlerClass(String)
	 * @see ca.magic.processenactment.schedule.SchedulePackage#getAction_HandlerClass()
	 * @model
	 * @generated
	 */
	String getHandlerClass();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.schedule.Action#getHandlerClass <em>Handler Class</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Handler Class</em>' attribute.
	 * @see #getHandlerClass()
	 * @generated
	 */
	void setHandlerClass(String value);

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
	 * @see ca.magic.processenactment.schedule.SchedulePackage#getAction_Parameters()
	 * @model containment="true"
	 * @generated
	 */
	EList<Parameter> getParameters();
	
	/**
	 * Returns the value of the '<em><b>Processing</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Processing</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Processing</em>' attribute.
	 * @see #setProcessing(boolean)
	 * @see ca.magic.processenactment.schedule.SchedulePackage#getAction_Processing()
	 * @model
	 * @generated
	 */
	boolean isProcessing();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.schedule.Action#isProcessing <em>Processing</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Processing</em>' attribute.
	 * @see #isProcessing()
	 * @generated
	 */
	void setProcessing(boolean value);

	/**
	 * @generated NOT
	 */
	void setComplete(boolean c);
	
	/**
	 * @generated NOT
	 */
	Parameter addParameter(String key, Object value);
	
	/**
	 * @generated NOT
	 */
	void setNext(Node next);

} // Action
