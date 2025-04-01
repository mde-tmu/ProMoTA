/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Transformation Configuration</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationConfiguration#getInout <em>Inout</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationConfiguration#getModel <em>Model</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationConfiguration()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='CoherantConformance EveryOutIsATransformationResult'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot CoherantConformance='\n\t\t\tmodel.conformsTo->includes(inout.metamodel)\n\t\t' EveryOutIsATransformationResult='\n\t\t\tinout.direction = Direction::OUT implies model.origin.oclIsKindOf(TransformationResult)\n\t\t'"
 * @generated
 */
public interface TransformationConfiguration extends EObject {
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
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationConfiguration_Inout()
	 * @model
	 * @generated
	 */
	TransformationInOut getInout();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.TransformationConfiguration#getInout <em>Inout</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Inout</em>' reference.
	 * @see #getInout()
	 * @generated
	 */
	void setInout(TransformationInOut value);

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
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationConfiguration_Model()
	 * @model
	 * @generated
	 */
	Model getModel();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.TransformationConfiguration#getModel <em>Model</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Model</em>' reference.
	 * @see #getModel()
	 * @generated
	 */
	void setModel(Model value);

} // TransformationConfiguration
