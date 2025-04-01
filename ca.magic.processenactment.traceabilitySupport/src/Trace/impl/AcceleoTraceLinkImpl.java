/**
 */
package Trace.impl;

import Trace.AcceleoTraceLink;
import Trace.Span;
import Trace.TracePackage;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Acceleo Trace Link</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link Trace.impl.AcceleoTraceLinkImpl#getTargetSpan <em>Target Span</em>}</li>
 *   <li>{@link Trace.impl.AcceleoTraceLinkImpl#getTransformationSpan <em>Transformation Span</em>}</li>
 *   <li>{@link Trace.impl.AcceleoTraceLinkImpl#getSourceTag <em>Source Tag</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AcceleoTraceLinkImpl extends MinimalEObjectImpl.Container implements AcceleoTraceLink {
	/**
	 * The cached value of the '{@link #getTargetSpan() <em>Target Span</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetSpan()
	 * @generated
	 * @ordered
	 */
	protected Span targetSpan;

	/**
	 * The cached value of the '{@link #getTransformationSpan() <em>Transformation Span</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTransformationSpan()
	 * @generated
	 * @ordered
	 */
	protected Span transformationSpan;

	/**
	 * The default value of the '{@link #getSourceTag() <em>Source Tag</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSourceTag()
	 * @generated
	 * @ordered
	 */
	protected static final String SOURCE_TAG_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getSourceTag() <em>Source Tag</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSourceTag()
	 * @generated
	 * @ordered
	 */
	protected String sourceTag = SOURCE_TAG_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AcceleoTraceLinkImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TracePackage.Literals.ACCELEO_TRACE_LINK;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Span getTargetSpan() {
		return targetSpan;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTargetSpan(Span newTargetSpan, NotificationChain msgs) {
		Span oldTargetSpan = targetSpan;
		targetSpan = newTargetSpan;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, TracePackage.ACCELEO_TRACE_LINK__TARGET_SPAN, oldTargetSpan, newTargetSpan);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTargetSpan(Span newTargetSpan) {
		if (newTargetSpan != targetSpan) {
			NotificationChain msgs = null;
			if (targetSpan != null)
				msgs = ((InternalEObject)targetSpan).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - TracePackage.ACCELEO_TRACE_LINK__TARGET_SPAN, null, msgs);
			if (newTargetSpan != null)
				msgs = ((InternalEObject)newTargetSpan).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - TracePackage.ACCELEO_TRACE_LINK__TARGET_SPAN, null, msgs);
			msgs = basicSetTargetSpan(newTargetSpan, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TracePackage.ACCELEO_TRACE_LINK__TARGET_SPAN, newTargetSpan, newTargetSpan));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Span getTransformationSpan() {
		if (transformationSpan != null && transformationSpan.eIsProxy()) {
			InternalEObject oldTransformationSpan = (InternalEObject)transformationSpan;
			transformationSpan = (Span)eResolveProxy(oldTransformationSpan);
			if (transformationSpan != oldTransformationSpan) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, TracePackage.ACCELEO_TRACE_LINK__TRANSFORMATION_SPAN, oldTransformationSpan, transformationSpan));
			}
		}
		return transformationSpan;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Span basicGetTransformationSpan() {
		return transformationSpan;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTransformationSpan(Span newTransformationSpan) {
		Span oldTransformationSpan = transformationSpan;
		transformationSpan = newTransformationSpan;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TracePackage.ACCELEO_TRACE_LINK__TRANSFORMATION_SPAN, oldTransformationSpan, transformationSpan));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getSourceTag() {
		return sourceTag;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSourceTag(String newSourceTag) {
		String oldSourceTag = sourceTag;
		sourceTag = newSourceTag;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TracePackage.ACCELEO_TRACE_LINK__SOURCE_TAG, oldSourceTag, sourceTag));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case TracePackage.ACCELEO_TRACE_LINK__TARGET_SPAN:
				return basicSetTargetSpan(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TracePackage.ACCELEO_TRACE_LINK__TARGET_SPAN:
				return getTargetSpan();
			case TracePackage.ACCELEO_TRACE_LINK__TRANSFORMATION_SPAN:
				if (resolve) return getTransformationSpan();
				return basicGetTransformationSpan();
			case TracePackage.ACCELEO_TRACE_LINK__SOURCE_TAG:
				return getSourceTag();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case TracePackage.ACCELEO_TRACE_LINK__TARGET_SPAN:
				setTargetSpan((Span)newValue);
				return;
			case TracePackage.ACCELEO_TRACE_LINK__TRANSFORMATION_SPAN:
				setTransformationSpan((Span)newValue);
				return;
			case TracePackage.ACCELEO_TRACE_LINK__SOURCE_TAG:
				setSourceTag((String)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case TracePackage.ACCELEO_TRACE_LINK__TARGET_SPAN:
				setTargetSpan((Span)null);
				return;
			case TracePackage.ACCELEO_TRACE_LINK__TRANSFORMATION_SPAN:
				setTransformationSpan((Span)null);
				return;
			case TracePackage.ACCELEO_TRACE_LINK__SOURCE_TAG:
				setSourceTag(SOURCE_TAG_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case TracePackage.ACCELEO_TRACE_LINK__TARGET_SPAN:
				return targetSpan != null;
			case TracePackage.ACCELEO_TRACE_LINK__TRANSFORMATION_SPAN:
				return transformationSpan != null;
			case TracePackage.ACCELEO_TRACE_LINK__SOURCE_TAG:
				return SOURCE_TAG_EDEFAULT == null ? sourceTag != null : !SOURCE_TAG_EDEFAULT.equals(sourceTag);
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (sourceTag: ");
		result.append(sourceTag);
		result.append(')');
		return result.toString();
	}

} //AcceleoTraceLinkImpl
