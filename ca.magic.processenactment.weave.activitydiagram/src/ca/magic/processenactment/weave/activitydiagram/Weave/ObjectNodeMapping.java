/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave;

import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.Profile;
import org.eclipse.emf.common.util.EList;
import org.eclipse.uml2.uml.ObjectNode;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Object Node Mapping</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getModel <em>Model</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getMetamodel <em>Metamodel</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getProfiles <em>Profiles</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getSource <em>Source</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getTargets <em>Targets</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getObjectNodeMapping()
 * @model
 * @generated
 */
public interface ObjectNodeMapping extends ElementMapping {
	/**
	 * Returns the value of the '<em><b>Model</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Model</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Model</em>' reference.
	 * @see #setModel(Model)
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getObjectNodeMapping_Model()
	 * @model
	 * @generated
	 */
	Model getModel();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getModel <em>Model</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Model</em>' reference.
	 * @see #getModel()
	 * @generated
	 */
	void setModel(Model value);

	/**
	 * Returns the value of the '<em><b>Metamodel</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Metamodel</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Metamodel</em>' reference.
	 * @see #setMetamodel(MetaModel)
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getObjectNodeMapping_Metamodel()
	 * @model
	 * @generated
	 */
	MetaModel getMetamodel();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getMetamodel <em>Metamodel</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Metamodel</em>' reference.
	 * @see #getMetamodel()
	 * @generated
	 */
	void setMetamodel(MetaModel value);

	/**
	 * Returns the value of the '<em><b>Profiles</b></em>' reference list.
	 * The list contents are of type {@link ca.magic.processenactment.MgM.Profile}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Profiles</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Profiles</em>' reference list.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getObjectNodeMapping_Profiles()
	 * @model
	 * @generated
	 */
	EList<Profile> getProfiles();

	/**
	 * Returns the value of the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Source</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source</em>' reference.
	 * @see #setSource(ObjectNode)
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getObjectNodeMapping_Source()
	 * @model
	 * @generated
	 */
	ObjectNode getSource();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getSource <em>Source</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source</em>' reference.
	 * @see #getSource()
	 * @generated
	 */
	void setSource(ObjectNode value);

	/**
	 * Returns the value of the '<em><b>Targets</b></em>' reference list.
	 * The list contents are of type {@link org.eclipse.uml2.uml.ObjectNode}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Targets</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Targets</em>' reference list.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage#getObjectNodeMapping_Targets()
	 * @model
	 * @generated
	 */
	EList<ObjectNode> getTargets();

} // ObjectNodeMapping
