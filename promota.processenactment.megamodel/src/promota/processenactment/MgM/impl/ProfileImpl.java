/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM.impl;

import ca.magic.processenactment.MgM.MgMPackage;
import ca.magic.processenactment.MgM.Profile;

import ca.magic.processenactment.MgM.UMLModel;
import java.util.Collection;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.util.EObjectWithInverseResolvingEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Profile</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.impl.ProfileImpl#getProfiles <em>Profiles</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.ProfileImpl#getProfileinstances <em>Profileinstances</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ProfileImpl extends MetaModelImpl implements Profile {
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
	 * The cached value of the '{@link #getProfileinstances() <em>Profileinstances</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProfileinstances()
	 * @generated
	 * @ordered
	 */
	protected EList<UMLModel> profileinstances;
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ProfileImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MgMPackage.Literals.PROFILE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Profile> getProfiles() {
		if (profiles == null) {
			profiles = new EObjectWithInverseResolvingEList.ManyInverse<Profile>(Profile.class, this, MgMPackage.PROFILE__PROFILES, MgMPackage.PROFILE__PROFILEINSTANCES);
		}
		return profiles;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<UMLModel> getProfileinstances() {
		if (profileinstances == null) {
			profileinstances = new EObjectWithInverseResolvingEList.ManyInverse<UMLModel>(UMLModel.class, this, MgMPackage.PROFILE__PROFILEINSTANCES, MgMPackage.UML_MODEL__PROFILES);
		}
		return profileinstances;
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
			case MgMPackage.PROFILE__PROFILES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getProfiles()).basicAdd(otherEnd, msgs);
			case MgMPackage.PROFILE__PROFILEINSTANCES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getProfileinstances()).basicAdd(otherEnd, msgs);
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
			case MgMPackage.PROFILE__PROFILES:
				return ((InternalEList<?>)getProfiles()).basicRemove(otherEnd, msgs);
			case MgMPackage.PROFILE__PROFILEINSTANCES:
				return ((InternalEList<?>)getProfileinstances()).basicRemove(otherEnd, msgs);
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
			case MgMPackage.PROFILE__PROFILES:
				return getProfiles();
			case MgMPackage.PROFILE__PROFILEINSTANCES:
				return getProfileinstances();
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
			case MgMPackage.PROFILE__PROFILES:
				getProfiles().clear();
				getProfiles().addAll((Collection<? extends Profile>)newValue);
				return;
			case MgMPackage.PROFILE__PROFILEINSTANCES:
				getProfileinstances().clear();
				getProfileinstances().addAll((Collection<? extends UMLModel>)newValue);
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
			case MgMPackage.PROFILE__PROFILES:
				getProfiles().clear();
				return;
			case MgMPackage.PROFILE__PROFILEINSTANCES:
				getProfileinstances().clear();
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
			case MgMPackage.PROFILE__PROFILES:
				return profiles != null && !profiles.isEmpty();
			case MgMPackage.PROFILE__PROFILEINSTANCES:
				return profileinstances != null && !profileinstances.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == UMLModel.class) {
			switch (derivedFeatureID) {
				case MgMPackage.PROFILE__PROFILES: return MgMPackage.UML_MODEL__PROFILES;
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == UMLModel.class) {
			switch (baseFeatureID) {
				case MgMPackage.UML_MODEL__PROFILES: return MgMPackage.PROFILE__PROFILES;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //ProfileImpl
