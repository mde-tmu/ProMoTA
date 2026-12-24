/**
 */
package Trace;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Link</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link Trace.TraceLink#getSourceElements <em>Source Elements</em>}</li>
 *   <li>{@link Trace.TraceLink#getRuleName <em>Rule Name</em>}</li>
 *   <li>{@link Trace.TraceLink#getIntent <em>Intent</em>}</li>
 *   <li>{@link Trace.TraceLink#getSubIntent <em>Sub Intent</em>}</li>
 *   <li>{@link Trace.TraceLink#getTargetElements <em>Target Elements</em>}</li>
 * </ul>
 *
 * @see Trace.TracePackage#getTraceLink()
 * @model
 * @generated
 */
public interface TraceLink extends EObject {
	/**
	 * Returns the value of the '<em><b>Rule Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Rule Name</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Rule Name</em>' attribute.
	 * @see #setRuleName(String)
	 * @see Trace.TracePackage#getTraceLink_RuleName()
	 * @model required="true" ordered="false"
	 * @generated
	 */
	String getRuleName();

	/**
	 * Sets the value of the '{@link Trace.TraceLink#getRuleName <em>Rule Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Rule Name</em>' attribute.
	 * @see #getRuleName()
	 * @generated
	 */
	void setRuleName(String value);

	/**
	 * Returns the value of the '<em><b>Source Elements</b></em>' reference list.
	 * The list contents are of type {@link org.eclipse.emf.ecore.EObject}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Source Elements</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source Elements</em>' reference list.
	 * @see Trace.TracePackage#getTraceLink_SourceElements()
	 * @model
	 * @generated
	 */
	EList<EObject> getSourceElements();

	/**
	 * Returns the value of the '<em><b>Target Elements</b></em>' reference list.
	 * The list contents are of type {@link org.eclipse.emf.ecore.EObject}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Target Elements</em>' reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target Elements</em>' reference list.
	 * @see Trace.TracePackage#getTraceLink_TargetElements()
	 * @model
	 * @generated
	 */
	EList<EObject> getTargetElements();

	/**
	 * Returns the value of the '<em><b>Intent</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Intent</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Intent</em>' attribute.
	 * @see #setIntent(String)
	 * @see Trace.TracePackage#getTraceLink_Intent()
	 * @model required="true" ordered="false"
	 * @generated
	 */
	String getIntent();

	/**
	 * Sets the value of the '{@link Trace.TraceLink#getIntent <em>Intent</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Intent</em>' attribute.
	 * @see #getIntent()
	 * @generated
	 */
	void setIntent(String value);

	/**
	 * Returns the value of the '<em><b>Sub Intent</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Sub Intent</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sub Intent</em>' attribute.
	 * @see #setSubIntent(String)
	 * @see Trace.TracePackage#getTraceLink_SubIntent()
	 * @model required="true" ordered="false"
	 * @generated
	 */
	String getSubIntent();

	/**
	 * Sets the value of the '{@link Trace.TraceLink#getSubIntent <em>Sub Intent</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Sub Intent</em>' attribute.
	 * @see #getSubIntent()
	 * @generated
	 */
	void setSubIntent(String value);

} // TraceLink
