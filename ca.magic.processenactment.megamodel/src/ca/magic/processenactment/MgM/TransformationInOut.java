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
 * A representation of the model object '<em><b>Transformation In Out</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationInOut#getReference <em>Reference</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationInOut#getMetamodelReference <em>Metamodel Reference</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationInOut#getDirection <em>Direction</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationInOut#getMetamodel <em>Metamodel</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationInOut#getProfiles <em>Profiles</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationInOut#getTransformation <em>Transformation</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationInOut()
 * @model
 * @generated
 */
public interface TransformationInOut extends EObject {
	/**
	 * Returns the value of the '<em><b>Reference</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Reference</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Reference</em>' attribute.
	 * @see #setReference(String)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationInOut_Reference()
	 * @model
	 * @generated
	 */
	String getReference();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.TransformationInOut#getReference <em>Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Reference</em>' attribute.
	 * @see #getReference()
	 * @generated
	 */
	void setReference(String value);

	/**
	 * Returns the value of the '<em><b>Metamodel Reference</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Metamodel Reference</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Metamodel Reference</em>' attribute.
	 * @see #setMetamodelReference(String)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationInOut_MetamodelReference()
	 * @model
	 * @generated
	 */
	String getMetamodelReference();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.TransformationInOut#getMetamodelReference <em>Metamodel Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Metamodel Reference</em>' attribute.
	 * @see #getMetamodelReference()
	 * @generated
	 */
	void setMetamodelReference(String value);

	/**
	 * Returns the value of the '<em><b>Direction</b></em>' attribute.
	 * The literals are from the enumeration {@link ca.magic.processenactment.MgM.Direction}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Direction</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Direction</em>' attribute.
	 * @see ca.magic.processenactment.MgM.Direction
	 * @see #setDirection(Direction)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationInOut_Direction()
	 * @model
	 * @generated
	 */
	Direction getDirection();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.TransformationInOut#getDirection <em>Direction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Direction</em>' attribute.
	 * @see ca.magic.processenactment.MgM.Direction
	 * @see #getDirection()
	 * @generated
	 */
	void setDirection(Direction value);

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
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationInOut_Metamodel()
	 * @model
	 * @generated
	 */
	MetaModel getMetamodel();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.TransformationInOut#getMetamodel <em>Metamodel</em>}' reference.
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
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationInOut_Profiles()
	 * @model
	 * @generated
	 */
	EList<Profile> getProfiles();

	/**
	 * Returns the value of the '<em><b>Transformation</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.MgM.Transformation#getInouts <em>Inouts</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Transformation</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transformation</em>' container reference.
	 * @see #setTransformation(Transformation)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationInOut_Transformation()
	 * @see ca.magic.processenactment.MgM.Transformation#getInouts
	 * @model opposite="inouts" transient="false"
	 * @generated
	 */
	Transformation getTransformation();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.TransformationInOut#getTransformation <em>Transformation</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Transformation</em>' container reference.
	 * @see #getTransformation()
	 * @generated
	 */
	void setTransformation(Transformation value);

} // TransformationInOut
