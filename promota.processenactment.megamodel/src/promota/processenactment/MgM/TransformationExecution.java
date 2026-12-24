/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Transformation Execution</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationExecution#getConfigurations <em>Configurations</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationExecution#getTime <em>Time</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationExecution()
 * @model
 * @generated
 */
public interface TransformationExecution extends EObject {
	/**
	 * Returns the value of the '<em><b>Configurations</b></em>' containment reference list.
	 * The list contents are of type {@link ca.magic.processenactment.MgM.TransformationConfiguration}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Configurations</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Configurations</em>' containment reference list.
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationExecution_Configurations()
	 * @model containment="true"
	 * @generated
	 */
	EList<TransformationConfiguration> getConfigurations();
	
	/**
	 * Returns the value of the '<em><b>Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Time</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Time</em>' attribute.
	 * @see #setTime(Timestamp)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationExecution_Time()
	 * @model dataType="ca.magic.processenactment.MgM.Timestamp"
	 * @generated
	 */
	Timestamp getTime();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.TransformationExecution#getTime <em>Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Time</em>' attribute.
	 * @see #getTime()
	 * @generated
	 */
	void setTime(Timestamp value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	void addConfiguration(TransformationConfiguration conf);

} // TransformationExecution
