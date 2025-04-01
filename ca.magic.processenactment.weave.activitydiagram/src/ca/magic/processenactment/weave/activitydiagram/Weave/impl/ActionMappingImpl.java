/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave.impl;

import ca.magic.processenactment.MgM.Transformation;

import ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectWithInverseResolvingEList;
import org.eclipse.emf.ecore.util.InternalEList;
import org.eclipse.uml2.uml.OpaqueAction;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Action Mapping</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ActionMappingImpl#getTransformation <em>Transformation</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ActionMappingImpl#getAction <em>Action</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ActionMappingImpl#getInouts <em>Inouts</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ActionMappingImpl extends ElementMappingImpl implements ActionMapping {
	/**
	 * The cached value of the '{@link #getTransformation() <em>Transformation</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTransformation()
	 * @generated
	 * @ordered
	 */
	protected Transformation transformation;

	/**
	 * The cached value of the '{@link #getAction() <em>Action</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAction()
	 * @generated
	 * @ordered
	 */
	protected OpaqueAction action;

	/**
	 * The cached value of the '{@link #getInouts() <em>Inouts</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInouts()
	 * @generated
	 * @ordered
	 */
	protected EList<InOutMapping> inouts;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ActionMappingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return WeavePackage.Literals.ACTION_MAPPING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Transformation getTransformation() {
		if (transformation != null && transformation.eIsProxy()) {
			InternalEObject oldTransformation = (InternalEObject)transformation;
			transformation = (Transformation)eResolveProxy(oldTransformation);
			if (transformation != oldTransformation) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, WeavePackage.ACTION_MAPPING__TRANSFORMATION, oldTransformation, transformation));
			}
		}
		return transformation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Transformation basicGetTransformation() {
		return transformation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTransformation(Transformation newTransformation) {
		Transformation oldTransformation = transformation;
		transformation = newTransformation;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, WeavePackage.ACTION_MAPPING__TRANSFORMATION, oldTransformation, transformation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public OpaqueAction getAction() {
		if (action != null && action.eIsProxy()) {
			InternalEObject oldAction = (InternalEObject)action;
			action = (OpaqueAction)eResolveProxy(oldAction);
			if (action != oldAction) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, WeavePackage.ACTION_MAPPING__ACTION, oldAction, action));
			}
		}
		return action;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public OpaqueAction basicGetAction() {
		return action;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setAction(OpaqueAction newAction) {
		OpaqueAction oldAction = action;
		action = newAction;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, WeavePackage.ACTION_MAPPING__ACTION, oldAction, action));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<InOutMapping> getInouts() {
		if (inouts == null) {
			inouts = new EObjectWithInverseResolvingEList<InOutMapping>(InOutMapping.class, this, WeavePackage.ACTION_MAPPING__INOUTS, WeavePackage.IN_OUT_MAPPING__TRANSFORMATION);
		}
		return inouts;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case WeavePackage.ACTION_MAPPING__INOUTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getInouts()).basicAdd(otherEnd, msgs);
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
			case WeavePackage.ACTION_MAPPING__INOUTS:
				return ((InternalEList<?>)getInouts()).basicRemove(otherEnd, msgs);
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
			case WeavePackage.ACTION_MAPPING__TRANSFORMATION:
				if (resolve) return getTransformation();
				return basicGetTransformation();
			case WeavePackage.ACTION_MAPPING__ACTION:
				if (resolve) return getAction();
				return basicGetAction();
			case WeavePackage.ACTION_MAPPING__INOUTS:
				return getInouts();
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
			case WeavePackage.ACTION_MAPPING__TRANSFORMATION:
				setTransformation((Transformation)newValue);
				return;
			case WeavePackage.ACTION_MAPPING__ACTION:
				setAction((OpaqueAction)newValue);
				return;
			case WeavePackage.ACTION_MAPPING__INOUTS:
				getInouts().clear();
				getInouts().addAll((Collection<? extends InOutMapping>)newValue);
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
			case WeavePackage.ACTION_MAPPING__TRANSFORMATION:
				setTransformation((Transformation)null);
				return;
			case WeavePackage.ACTION_MAPPING__ACTION:
				setAction((OpaqueAction)null);
				return;
			case WeavePackage.ACTION_MAPPING__INOUTS:
				getInouts().clear();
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
			case WeavePackage.ACTION_MAPPING__TRANSFORMATION:
				return transformation != null;
			case WeavePackage.ACTION_MAPPING__ACTION:
				return action != null;
			case WeavePackage.ACTION_MAPPING__INOUTS:
				return inouts != null && !inouts.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ActionMappingImpl
