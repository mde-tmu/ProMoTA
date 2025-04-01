/**
 */
package Trace;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Acceleo Trace Link</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link Trace.AcceleoTraceLink#getTargetSpan <em>Target Span</em>}</li>
 *   <li>{@link Trace.AcceleoTraceLink#getTransformationSpan <em>Transformation Span</em>}</li>
 *   <li>{@link Trace.AcceleoTraceLink#getSourceTag <em>Source Tag</em>}</li>
 * </ul>
 *
 * @see Trace.TracePackage#getAcceleoTraceLink()
 * @model
 * @generated
 */
public interface AcceleoTraceLink extends EObject {
	/**
	 * Returns the value of the '<em><b>Target Span</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target Span</em>' containment reference.
	 * @see #setTargetSpan(Span)
	 * @see Trace.TracePackage#getAcceleoTraceLink_TargetSpan()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Span getTargetSpan();

	/**
	 * Sets the value of the '{@link Trace.AcceleoTraceLink#getTargetSpan <em>Target Span</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target Span</em>' containment reference.
	 * @see #getTargetSpan()
	 * @generated
	 */
	void setTargetSpan(Span value);

	/**
	 * Returns the value of the '<em><b>Transformation Span</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transformation Span</em>' reference.
	 * @see #setTransformationSpan(Span)
	 * @see Trace.TracePackage#getAcceleoTraceLink_TransformationSpan()
	 * @model
	 * @generated
	 */
	Span getTransformationSpan();

	/**
	 * Sets the value of the '{@link Trace.AcceleoTraceLink#getTransformationSpan <em>Transformation Span</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Transformation Span</em>' reference.
	 * @see #getTransformationSpan()
	 * @generated
	 */
	void setTransformationSpan(Span value);

	/**
	 * Returns the value of the '<em><b>Source Tag</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source Tag</em>' attribute.
	 * @see #setSourceTag(String)
	 * @see Trace.TracePackage#getAcceleoTraceLink_SourceTag()
	 * @model required="true"
	 * @generated
	 */
	String getSourceTag();

	/**
	 * Sets the value of the '{@link Trace.AcceleoTraceLink#getSourceTag <em>Source Tag</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source Tag</em>' attribute.
	 * @see #getSourceTag()
	 * @generated
	 */
	void setSourceTag(String value);

} // AcceleoTraceLink
