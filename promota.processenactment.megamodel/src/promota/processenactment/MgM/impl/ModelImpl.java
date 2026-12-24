/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM.impl;

import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMPackage;
import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.Resource;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Model</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.impl.ModelImpl#getConformsTo <em>Conforms To</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ModelImpl extends ResourceImpl implements Model {
	/**
	 * The cached value of the '{@link #getConformsTo() <em>Conforms To</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConformsTo()
	 * @generated
	 * @ordered
	 */
	protected MetaModel conformsTo;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ModelImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MgMPackage.Literals.MODEL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MetaModel getConformsTo() {
		if (conformsTo != null && conformsTo.eIsProxy()) {
			InternalEObject oldConformsTo = (InternalEObject)conformsTo;
			conformsTo = (MetaModel)eResolveProxy(oldConformsTo);
			if (conformsTo != oldConformsTo) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, MgMPackage.MODEL__CONFORMS_TO, oldConformsTo, conformsTo));
			}
		}
		return conformsTo;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MetaModel basicGetConformsTo() {
		return conformsTo;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetConformsTo(MetaModel newConformsTo, NotificationChain msgs) {
		MetaModel oldConformsTo = conformsTo;
		conformsTo = newConformsTo;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, MgMPackage.MODEL__CONFORMS_TO, oldConformsTo, newConformsTo);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setConformsTo(MetaModel newConformsTo) {
		if (newConformsTo != conformsTo) {
			NotificationChain msgs = null;
			if (conformsTo != null)
				msgs = ((InternalEObject)conformsTo).eInverseRemove(this, MgMPackage.META_MODEL__INSTANCES, MetaModel.class, msgs);
			if (newConformsTo != null)
				msgs = ((InternalEObject)newConformsTo).eInverseAdd(this, MgMPackage.META_MODEL__INSTANCES, MetaModel.class, msgs);
			msgs = basicSetConformsTo(newConformsTo, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.MODEL__CONFORMS_TO, newConformsTo, newConformsTo));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MgMPackage.MODEL__CONFORMS_TO:
				if (conformsTo != null)
					msgs = ((InternalEObject)conformsTo).eInverseRemove(this, MgMPackage.META_MODEL__INSTANCES, MetaModel.class, msgs);
				return basicSetConformsTo((MetaModel)otherEnd, msgs);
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
			case MgMPackage.MODEL__CONFORMS_TO:
				return basicSetConformsTo(null, msgs);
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
			case MgMPackage.MODEL__CONFORMS_TO:
				if (resolve) return getConformsTo();
				return basicGetConformsTo();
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
			case MgMPackage.MODEL__CONFORMS_TO:
				setConformsTo((MetaModel)newValue);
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
			case MgMPackage.MODEL__CONFORMS_TO:
				setConformsTo((MetaModel)null);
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
			case MgMPackage.MODEL__CONFORMS_TO:
				return conformsTo != null;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public Resource clone() {
		Model c = (Model)super.clone();
		c.setConformsTo(conformsTo);
		return c;
	}

} //ModelImpl
