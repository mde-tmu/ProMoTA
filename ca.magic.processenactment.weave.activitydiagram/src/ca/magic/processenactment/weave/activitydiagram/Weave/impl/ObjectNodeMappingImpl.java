/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave.impl;

import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.Profile;
import ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;
import org.eclipse.uml2.uml.ObjectNode;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Object Node Mapping</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ObjectNodeMappingImpl#getModel <em>Model</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ObjectNodeMappingImpl#getMetamodel <em>Metamodel</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ObjectNodeMappingImpl#getProfiles <em>Profiles</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ObjectNodeMappingImpl#getSource <em>Source</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ObjectNodeMappingImpl#getTargets <em>Targets</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ObjectNodeMappingImpl extends ElementMappingImpl implements ObjectNodeMapping {
	/**
	 * The cached value of the '{@link #getModel() <em>Model</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getModel()
	 * @generated
	 * @ordered
	 */
	protected Model model;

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
	 * The cached value of the '{@link #getSource() <em>Source</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSource()
	 * @generated
	 * @ordered
	 */
	protected ObjectNode source;

	/**
	 * The cached value of the '{@link #getTargets() <em>Targets</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargets()
	 * @generated
	 * @ordered
	 */
	protected EList<ObjectNode> targets;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ObjectNodeMappingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return WeavePackage.Literals.OBJECT_NODE_MAPPING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Model getModel() {
		if (model != null && model.eIsProxy()) {
			InternalEObject oldModel = (InternalEObject)model;
			model = (Model)eResolveProxy(oldModel);
			if (model != oldModel) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, WeavePackage.OBJECT_NODE_MAPPING__MODEL, oldModel, model));
			}
		}
		return model;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Model basicGetModel() {
		return model;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setModel(Model newModel) {
		Model oldModel = model;
		model = newModel;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, WeavePackage.OBJECT_NODE_MAPPING__MODEL, oldModel, model));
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
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, WeavePackage.OBJECT_NODE_MAPPING__METAMODEL, oldMetamodel, metamodel));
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
			eNotify(new ENotificationImpl(this, Notification.SET, WeavePackage.OBJECT_NODE_MAPPING__METAMODEL, oldMetamodel, metamodel));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Profile> getProfiles() {
		if (profiles == null) {
			profiles = new EObjectResolvingEList<Profile>(Profile.class, this, WeavePackage.OBJECT_NODE_MAPPING__PROFILES);
		}
		return profiles;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ObjectNode getSource() {
		if (source != null && source.eIsProxy()) {
			InternalEObject oldSource = (InternalEObject)source;
			source = (ObjectNode)eResolveProxy(oldSource);
			if (source != oldSource) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, WeavePackage.OBJECT_NODE_MAPPING__SOURCE, oldSource, source));
			}
		}
		return source;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ObjectNode basicGetSource() {
		return source;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSource(ObjectNode newSource) {
		ObjectNode oldSource = source;
		source = newSource;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, WeavePackage.OBJECT_NODE_MAPPING__SOURCE, oldSource, source));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<ObjectNode> getTargets() {
		if (targets == null) {
			targets = new EObjectResolvingEList<ObjectNode>(ObjectNode.class, this, WeavePackage.OBJECT_NODE_MAPPING__TARGETS);
		}
		return targets;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case WeavePackage.OBJECT_NODE_MAPPING__MODEL:
				if (resolve) return getModel();
				return basicGetModel();
			case WeavePackage.OBJECT_NODE_MAPPING__METAMODEL:
				if (resolve) return getMetamodel();
				return basicGetMetamodel();
			case WeavePackage.OBJECT_NODE_MAPPING__PROFILES:
				return getProfiles();
			case WeavePackage.OBJECT_NODE_MAPPING__SOURCE:
				if (resolve) return getSource();
				return basicGetSource();
			case WeavePackage.OBJECT_NODE_MAPPING__TARGETS:
				return getTargets();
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
			case WeavePackage.OBJECT_NODE_MAPPING__MODEL:
				setModel((Model)newValue);
				return;
			case WeavePackage.OBJECT_NODE_MAPPING__METAMODEL:
				setMetamodel((MetaModel)newValue);
				return;
			case WeavePackage.OBJECT_NODE_MAPPING__PROFILES:
				getProfiles().clear();
				getProfiles().addAll((Collection<? extends Profile>)newValue);
				return;
			case WeavePackage.OBJECT_NODE_MAPPING__SOURCE:
				setSource((ObjectNode)newValue);
				return;
			case WeavePackage.OBJECT_NODE_MAPPING__TARGETS:
				getTargets().clear();
				getTargets().addAll((Collection<? extends ObjectNode>)newValue);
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
			case WeavePackage.OBJECT_NODE_MAPPING__MODEL:
				setModel((Model)null);
				return;
			case WeavePackage.OBJECT_NODE_MAPPING__METAMODEL:
				setMetamodel((MetaModel)null);
				return;
			case WeavePackage.OBJECT_NODE_MAPPING__PROFILES:
				getProfiles().clear();
				return;
			case WeavePackage.OBJECT_NODE_MAPPING__SOURCE:
				setSource((ObjectNode)null);
				return;
			case WeavePackage.OBJECT_NODE_MAPPING__TARGETS:
				getTargets().clear();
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
			case WeavePackage.OBJECT_NODE_MAPPING__MODEL:
				return model != null;
			case WeavePackage.OBJECT_NODE_MAPPING__METAMODEL:
				return metamodel != null;
			case WeavePackage.OBJECT_NODE_MAPPING__PROFILES:
				return profiles != null && !profiles.isEmpty();
			case WeavePackage.OBJECT_NODE_MAPPING__SOURCE:
				return source != null;
			case WeavePackage.OBJECT_NODE_MAPPING__TARGETS:
				return targets != null && !targets.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ObjectNodeMappingImpl
