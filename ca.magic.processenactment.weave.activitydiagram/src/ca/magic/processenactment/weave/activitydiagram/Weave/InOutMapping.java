/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave;

import ca.magic.processenactment.MgM.TransformationInOut;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>In Out Mapping</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getTransformation <em>Transformation</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getInout <em>Inout</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getMapping <em>Mapping</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getInOutMapping()
 * @model
 * @generated
 */
public interface InOutMapping extends ElementMapping {
	/**
	 * Returns the value of the '<em><b>Transformation</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getInouts <em>Inouts</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Transformation</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transformation</em>' reference.
	 * @see #setTransformation(ActionMapping)
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getInOutMapping_Transformation()
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getInouts
	 * @model opposite="inouts"
	 * @generated
	 */
	ActionMapping getTransformation();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getTransformation <em>Transformation</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Transformation</em>' reference.
	 * @see #getTransformation()
	 * @generated
	 */
	void setTransformation(ActionMapping value);

	/**
	 * Returns the value of the '<em><b>Inout</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Inout</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Inout</em>' reference.
	 * @see #setInout(TransformationInOut)
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getInOutMapping_Inout()
	 * @model
	 * @generated
	 */
	TransformationInOut getInout();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getInout <em>Inout</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Inout</em>' reference.
	 * @see #getInout()
	 * @generated
	 */
	void setInout(TransformationInOut value);

	/**
	 * Returns the value of the '<em><b>Mapping</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Mapping</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mapping</em>' reference.
	 * @see #setMapping(ObjectNodeMapping)
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getInOutMapping_Mapping()
	 * @model
	 * @generated
	 */
	ObjectNodeMapping getMapping();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getMapping <em>Mapping</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Mapping</em>' reference.
	 * @see #getMapping()
	 * @generated
	 */
	void setMapping(ObjectNodeMapping value);

} // InOutMapping
