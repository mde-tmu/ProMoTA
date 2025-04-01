/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave;

import ca.magic.processenactment.MgM.Transformation;

import org.eclipse.emf.common.util.EList;
import org.eclipse.uml2.uml.OpaqueAction;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Action Mapping</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getTransformation <em>Transformation</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getAction <em>Action</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getInouts <em>Inouts</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getActionMapping()
 * @model
 * @generated
 */
public interface ActionMapping extends ElementMapping {
	/**
	 * Returns the value of the '<em><b>Transformation</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Transformation</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transformation</em>' reference.
	 * @see #setTransformation(Transformation)
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getActionMapping_Transformation()
	 * @model
	 * @generated
	 */
	Transformation getTransformation();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getTransformation <em>Transformation</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Transformation</em>' reference.
	 * @see #getTransformation()
	 * @generated
	 */
	void setTransformation(Transformation value);

	/**
	 * Returns the value of the '<em><b>Action</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Action</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Action</em>' reference.
	 * @see #setAction(OpaqueAction)
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getActionMapping_Action()
	 * @model
	 * @generated
	 */
	OpaqueAction getAction();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getAction <em>Action</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Action</em>' reference.
	 * @see #getAction()
	 * @generated
	 */
	void setAction(OpaqueAction value);

	/**
	 * Returns the value of the '<em><b>Inouts</b></em>' reference list.
	 * The list contents are of type {@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping}.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getTransformation <em>Transformation</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Inouts</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Inouts</em>' reference list.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getActionMapping_Inouts()
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getTransformation
	 * @model opposite="transformation"
	 * @generated
	 */
	EList<InOutMapping> getInouts();

} // ActionMapping
