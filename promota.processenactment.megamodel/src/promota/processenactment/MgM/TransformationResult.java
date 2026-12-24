/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Transformation Result</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationResult#getTransformation <em>Transformation</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationResult#getConfiguration <em>Configuration</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.TransformationResult#getExecution <em>Execution</em>}</li>
 * </ul>
 *
 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationResult()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='CoherentTransformation CoherentExecution ConfigurationIsInExecution ExecutionIsInTransformationTrace IsAnOutput'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot CoherentTransformation='\n\t\t\tself.transformation = self.configuration.inout.transformation\n\t\t' CoherentExecution='\n\t\t\tself.execution.configurations->collect(inout.transformation)\n\t\t\t\t->forAll(t | t = self.transformation)\n\t\t' ConfigurationIsInExecution='\n\t\t\tself.execution.configurations->includes(self.configuration)\n\t\t' ExecutionIsInTransformationTrace='\n\t\t\tself.transformation.trace->includes(self.execution)\n\t\t' IsAnOutput='\n\t\t\tself.configuration.inout.direction = Direction::OUT\n\t\t'"
 * @generated
 */
public interface TransformationResult extends Derived {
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
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationResult_Transformation()
	 * @model
	 * @generated
	 */
	Transformation getTransformation();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.TransformationResult#getTransformation <em>Transformation</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Transformation</em>' reference.
	 * @see #getTransformation()
	 * @generated
	 */
	void setTransformation(Transformation value);

	/**
	 * Returns the value of the '<em><b>Configuration</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Configuration</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Configuration</em>' reference.
	 * @see #setConfiguration(TransformationConfiguration)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationResult_Configuration()
	 * @model
	 * @generated
	 */
	TransformationConfiguration getConfiguration();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.TransformationResult#getConfiguration <em>Configuration</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Configuration</em>' reference.
	 * @see #getConfiguration()
	 * @generated
	 */
	void setConfiguration(TransformationConfiguration value);

	/**
	 * Returns the value of the '<em><b>Execution</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Execution</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Execution</em>' reference.
	 * @see #setExecution(TransformationExecution)
	 * @see ca.magic.processenactment.MgM.MgMPackage#getTransformationResult_Execution()
	 * @model
	 * @generated
	 */
	TransformationExecution getExecution();

	/**
	 * Sets the value of the '{@link ca.magic.processenactment.MgM.TransformationResult#getExecution <em>Execution</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Execution</em>' reference.
	 * @see #getExecution()
	 * @generated
	 */
	void setExecution(TransformationExecution value);

} // TransformationResult
