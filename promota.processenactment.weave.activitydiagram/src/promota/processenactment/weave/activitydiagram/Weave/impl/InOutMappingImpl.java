/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave.impl;

import ca.magic.processenactment.MgM.TransformationInOut;

import ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>In Out Mapping</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.InOutMappingImpl#getTransformation <em>Transformation</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.InOutMappingImpl#getInout <em>Inout</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.InOutMappingImpl#getMapping <em>Mapping</em>}</li>
 * </ul>
 *
 * @generated
 */
public class InOutMappingImpl extends ElementMappingImpl implements InOutMapping {
	/**
	 * The cached value of the '{@link #getTransformation() <em>Transformation</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTransformation()
	 * @generated
	 * @ordered
	 */
	protected ActionMapping transformation;

	/**
	 * The cached value of the '{@link #getInout() <em>Inout</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInout()
	 * @generated
	 * @ordered
	 */
	protected TransformationInOut inout;

	/**
	 * The cached value of the '{@link #getMapping() <em>Mapping</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMapping()
	 * @generated
	 * @ordered
	 */
	protected ObjectNodeMapping mapping;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected InOutMappingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return WeavePackage.Literals.IN_OUT_MAPPING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ActionMapping getTransformation() {
		if (transformation != null && transformation.eIsProxy()) {
			InternalEObject oldTransformation = (InternalEObject)transformation;
			transformation = (ActionMapping)eResolveProxy(oldTransformation);
			if (transformation != oldTransformation) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, WeavePackage.IN_OUT_MAPPING__TRANSFORMATION, oldTransformation, transformation));
			}
		}
		return transformation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ActionMapping basicGetTransformation() {
		return transformation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTransformation(ActionMapping newTransformation, NotificationChain msgs) {
		ActionMapping oldTransformation = transformation;
		transformation = newTransformation;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, WeavePackage.IN_OUT_MAPPING__TRANSFORMATION, oldTransformation, newTransformation);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTransformation(ActionMapping newTransformation) {
		if (newTransformation != transformation) {
			NotificationChain msgs = null;
			if (transformation != null)
				msgs = ((InternalEObject)transformation).eInverseRemove(this, WeavePackage.ACTION_MAPPING__INOUTS, ActionMapping.class, msgs);
			if (newTransformation != null)
				msgs = ((InternalEObject)newTransformation).eInverseAdd(this, WeavePackage.ACTION_MAPPING__INOUTS, ActionMapping.class, msgs);
			msgs = basicSetTransformation(newTransformation, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, WeavePackage.IN_OUT_MAPPING__TRANSFORMATION, newTransformation, newTransformation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TransformationInOut getInout() {
		if (inout != null && inout.eIsProxy()) {
			InternalEObject oldInout = (InternalEObject)inout;
			inout = (TransformationInOut)eResolveProxy(oldInout);
			if (inout != oldInout) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, WeavePackage.IN_OUT_MAPPING__INOUT, oldInout, inout));
			}
		}
		return inout;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TransformationInOut basicGetInout() {
		return inout;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setInout(TransformationInOut newInout) {
		TransformationInOut oldInout = inout;
		inout = newInout;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, WeavePackage.IN_OUT_MAPPING__INOUT, oldInout, inout));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ObjectNodeMapping getMapping() {
		if (mapping != null && mapping.eIsProxy()) {
			InternalEObject oldMapping = (InternalEObject)mapping;
			mapping = (ObjectNodeMapping)eResolveProxy(oldMapping);
			if (mapping != oldMapping) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, WeavePackage.IN_OUT_MAPPING__MAPPING, oldMapping, mapping));
			}
		}
		return mapping;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ObjectNodeMapping basicGetMapping() {
		return mapping;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMapping(ObjectNodeMapping newMapping) {
		ObjectNodeMapping oldMapping = mapping;
		mapping = newMapping;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, WeavePackage.IN_OUT_MAPPING__MAPPING, oldMapping, mapping));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case WeavePackage.IN_OUT_MAPPING__TRANSFORMATION:
				if (transformation != null)
					msgs = ((InternalEObject)transformation).eInverseRemove(this, WeavePackage.ACTION_MAPPING__INOUTS, ActionMapping.class, msgs);
				return basicSetTransformation((ActionMapping)otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case WeavePackage.IN_OUT_MAPPING__TRANSFORMATION:
				return basicSetTransformation(null, msgs);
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
			case WeavePackage.IN_OUT_MAPPING__TRANSFORMATION:
				if (resolve) return getTransformation();
				return basicGetTransformation();
			case WeavePackage.IN_OUT_MAPPING__INOUT:
				if (resolve) return getInout();
				return basicGetInout();
			case WeavePackage.IN_OUT_MAPPING__MAPPING:
				if (resolve) return getMapping();
				return basicGetMapping();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case WeavePackage.IN_OUT_MAPPING__TRANSFORMATION:
				setTransformation((ActionMapping)newValue);
				return;
			case WeavePackage.IN_OUT_MAPPING__INOUT:
				setInout((TransformationInOut)newValue);
				return;
			case WeavePackage.IN_OUT_MAPPING__MAPPING:
				setMapping((ObjectNodeMapping)newValue);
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
			case WeavePackage.IN_OUT_MAPPING__TRANSFORMATION:
				setTransformation((ActionMapping)null);
				return;
			case WeavePackage.IN_OUT_MAPPING__INOUT:
				setInout((TransformationInOut)null);
				return;
			case WeavePackage.IN_OUT_MAPPING__MAPPING:
				setMapping((ObjectNodeMapping)null);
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
			case WeavePackage.IN_OUT_MAPPING__TRANSFORMATION:
				return transformation != null;
			case WeavePackage.IN_OUT_MAPPING__INOUT:
				return inout != null;
			case WeavePackage.IN_OUT_MAPPING__MAPPING:
				return mapping != null;
		}
		return super.eIsSet(featureID);
	}

} //InOutMappingImpl
