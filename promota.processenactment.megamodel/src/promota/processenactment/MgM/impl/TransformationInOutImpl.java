/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM.impl;

import ca.magic.processenactment.MgM.Direction;
import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMPackage;
import ca.magic.processenactment.MgM.Profile;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.MgM.TransformationInOut;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;
import org.eclipse.emf.ecore.util.EcoreUtil;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Transformation In Out</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationInOutImpl#getReference <em>Reference</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationInOutImpl#getMetamodelReference <em>Metamodel Reference</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationInOutImpl#getDirection <em>Direction</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationInOutImpl#getMetamodel <em>Metamodel</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationInOutImpl#getProfiles <em>Profiles</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.TransformationInOutImpl#getTransformation <em>Transformation</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TransformationInOutImpl extends MinimalEObjectImpl.Container implements TransformationInOut {
	/**
	 * The default value of the '{@link #getReference() <em>Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getReference()
	 * @generated
	 * @ordered
	 */
	protected static final String REFERENCE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getReference() <em>Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getReference()
	 * @generated
	 * @ordered
	 */
	protected String reference = REFERENCE_EDEFAULT;

	/**
	 * The default value of the '{@link #getMetamodelReference() <em>Metamodel Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetamodelReference()
	 * @generated
	 * @ordered
	 */
	protected static final String METAMODEL_REFERENCE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMetamodelReference() <em>Metamodel Reference</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetamodelReference()
	 * @generated
	 * @ordered
	 */
	protected String metamodelReference = METAMODEL_REFERENCE_EDEFAULT;

	/**
	 * The default value of the '{@link #getDirection() <em>Direction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDirection()
	 * @generated
	 * @ordered
	 */
	protected static final Direction DIRECTION_EDEFAULT = Direction.IN;

	/**
	 * The cached value of the '{@link #getDirection() <em>Direction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDirection()
	 * @generated
	 * @ordered
	 */
	protected Direction direction = DIRECTION_EDEFAULT;

	/**
	 * The cached value of the '{@link #getMetamodel() <em>Metamodel</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetamodel()
	 * @generated
	 * @ordered
	 */
	protected MetaModel metamodel;

	/**
	 * The cached value of the '{@link #getProfiles() <em>Profiles</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProfiles()
	 * @generated
	 * @ordered
	 */
	protected EList<Profile> profiles;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TransformationInOutImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MgMPackage.Literals.TRANSFORMATION_IN_OUT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getReference() {
		return reference;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setReference(String newReference) {
		String oldReference = reference;
		reference = newReference;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.TRANSFORMATION_IN_OUT__REFERENCE, oldReference, reference));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getMetamodelReference() {
		return metamodelReference;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMetamodelReference(String newMetamodelReference) {
		String oldMetamodelReference = metamodelReference;
		metamodelReference = newMetamodelReference;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.TRANSFORMATION_IN_OUT__METAMODEL_REFERENCE, oldMetamodelReference, metamodelReference));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Direction getDirection() {
		return direction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDirection(Direction newDirection) {
		Direction oldDirection = direction;
		direction = newDirection == null ? DIRECTION_EDEFAULT : newDirection;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.TRANSFORMATION_IN_OUT__DIRECTION, oldDirection, direction));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MetaModel getMetamodel() {
		if (metamodel != null && metamodel.eIsProxy()) {
			InternalEObject oldMetamodel = (InternalEObject)metamodel;
			metamodel = (MetaModel)eResolveProxy(oldMetamodel);
			if (metamodel != oldMetamodel) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, MgMPackage.TRANSFORMATION_IN_OUT__METAMODEL, oldMetamodel, metamodel));
			}
		}
		return metamodel;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MetaModel basicGetMetamodel() {
		return metamodel;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMetamodel(MetaModel newMetamodel) {
		MetaModel oldMetamodel = metamodel;
		metamodel = newMetamodel;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.TRANSFORMATION_IN_OUT__METAMODEL, oldMetamodel, metamodel));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Profile> getProfiles() {
		if (profiles == null) {
			profiles = new EObjectResolvingEList<Profile>(Profile.class, this, MgMPackage.TRANSFORMATION_IN_OUT__PROFILES);
		}
		return profiles;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Transformation getTransformation() {
		if (eContainerFeatureID() != MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION) return null;
		return (Transformation)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTransformation(Transformation newTransformation, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newTransformation, MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTransformation(Transformation newTransformation) {
		if (newTransformation != eInternalContainer() || (eContainerFeatureID() != MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION && newTransformation != null)) {
			if (EcoreUtil.isAncestor(this, newTransformation))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newTransformation != null)
				msgs = ((InternalEObject)newTransformation).eInverseAdd(this, MgMPackage.TRANSFORMATION__INOUTS, Transformation.class, msgs);
			msgs = basicSetTransformation(newTransformation, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION, newTransformation, newTransformation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetTransformation((Transformation)otherEnd, msgs);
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
			case MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION:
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
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
			case MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION:
				return eInternalContainer().eInverseRemove(this, MgMPackage.TRANSFORMATION__INOUTS, Transformation.class, msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MgMPackage.TRANSFORMATION_IN_OUT__REFERENCE:
				return getReference();
			case MgMPackage.TRANSFORMATION_IN_OUT__METAMODEL_REFERENCE:
				return getMetamodelReference();
			case MgMPackage.TRANSFORMATION_IN_OUT__DIRECTION:
				return getDirection();
			case MgMPackage.TRANSFORMATION_IN_OUT__METAMODEL:
				if (resolve) return getMetamodel();
				return basicGetMetamodel();
			case MgMPackage.TRANSFORMATION_IN_OUT__PROFILES:
				return getProfiles();
			case MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION:
				return getTransformation();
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
			case MgMPackage.TRANSFORMATION_IN_OUT__REFERENCE:
				setReference((String)newValue);
				return;
			case MgMPackage.TRANSFORMATION_IN_OUT__METAMODEL_REFERENCE:
				setMetamodelReference((String)newValue);
				return;
			case MgMPackage.TRANSFORMATION_IN_OUT__DIRECTION:
				setDirection((Direction)newValue);
				return;
			case MgMPackage.TRANSFORMATION_IN_OUT__METAMODEL:
				setMetamodel((MetaModel)newValue);
				return;
			case MgMPackage.TRANSFORMATION_IN_OUT__PROFILES:
				getProfiles().clear();
				getProfiles().addAll((Collection<? extends Profile>)newValue);
				return;
			case MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION:
				setTransformation((Transformation)newValue);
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
			case MgMPackage.TRANSFORMATION_IN_OUT__REFERENCE:
				setReference(REFERENCE_EDEFAULT);
				return;
			case MgMPackage.TRANSFORMATION_IN_OUT__METAMODEL_REFERENCE:
				setMetamodelReference(METAMODEL_REFERENCE_EDEFAULT);
				return;
			case MgMPackage.TRANSFORMATION_IN_OUT__DIRECTION:
				setDirection(DIRECTION_EDEFAULT);
				return;
			case MgMPackage.TRANSFORMATION_IN_OUT__METAMODEL:
				setMetamodel((MetaModel)null);
				return;
			case MgMPackage.TRANSFORMATION_IN_OUT__PROFILES:
				getProfiles().clear();
				return;
			case MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION:
				setTransformation((Transformation)null);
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
			case MgMPackage.TRANSFORMATION_IN_OUT__REFERENCE:
				return REFERENCE_EDEFAULT == null ? reference != null : !REFERENCE_EDEFAULT.equals(reference);
			case MgMPackage.TRANSFORMATION_IN_OUT__METAMODEL_REFERENCE:
				return METAMODEL_REFERENCE_EDEFAULT == null ? metamodelReference != null : !METAMODEL_REFERENCE_EDEFAULT.equals(metamodelReference);
			case MgMPackage.TRANSFORMATION_IN_OUT__DIRECTION:
				return direction != DIRECTION_EDEFAULT;
			case MgMPackage.TRANSFORMATION_IN_OUT__METAMODEL:
				return metamodel != null;
			case MgMPackage.TRANSFORMATION_IN_OUT__PROFILES:
				return profiles != null && !profiles.isEmpty();
			case MgMPackage.TRANSFORMATION_IN_OUT__TRANSFORMATION:
				return getTransformation() != null;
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

		StringBuffer result = new StringBuffer(super.toString());
		result.append(" (reference: ");
		result.append(reference);
		result.append(", metamodelReference: ");
		result.append(metamodelReference);
		result.append(", direction: ");
		result.append(direction);
		result.append(')');
		return result.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public String toDebugString() {
		if (eIsProxy()) return super.toString();

		StringBuffer result = new StringBuffer(super.toString());
		result.append(direction);
		result.append(":\"");
		result.append(reference);
		result.append("\" <");
		result.append(metamodel);
		result.append(">");
		return result.toString();
	}

} //TransformationInOutImpl
