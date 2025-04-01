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

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Transformation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.Transformation#getInouts <em>Inouts</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.Transformation#getTrace <em>Trace</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformation()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='HomogeneousExecution HomogemeousConfiguration'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot HomogeneousExecution='\n\t\t\tself.trace->forAll(e | e.configurations->forAll(c | c.inout.transformation = self))\n\t\t' HomogemeousConfiguration='\n\t\t\tself.trace->forAll(te | te.configurations->collect(c | c.inout)->asSet() = self.inouts->asSet())\n\t\t'"
 * @generated
 */
public interface Transformation extends Model {
	/**
	 * Returns the value of the '<em><b>Inouts</b></em>' containment reference list.
	 * The list contents are of type {@link ca.magic.processenactment.MgM.TransformationInOut}.
	 * It is bidirectional and its opposite is '{@link ca.magic.processenactment.MgM.TransformationInOut#getTransformation <em>Transformation</em>}'.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Inouts</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Inouts</em>' containment reference list.
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformation_Inouts()
	 * @see ca.magic.processenactment.MgM.TransformationInOut#getTransformation
	 * @model opposite="transformation" containment="true"
	 * @generated
	 */
	EList<TransformationInOut> getInouts();

	/**
	 * Returns the value of the '<em><b>Trace</b></em>' containment reference list.
	 * The list contents are of type {@link ca.magic.processenactment.MgM.TransformationExecution}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Trace</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Trace</em>' containment reference list.
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformation_Trace()
	 * @model containment="true"
	 * @generated
	 */
	EList<TransformationExecution> getTrace();
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model
	 * @generated
	 */
	void execute(TransformationExecution execution);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	void addInOut(TransformationInOut inout);
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	TransformationInOut getFromReference(String ref);
	
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	void addTrace(TransformationExecution exec);

} // Transformation
