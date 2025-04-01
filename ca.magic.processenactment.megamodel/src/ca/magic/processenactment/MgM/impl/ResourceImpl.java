/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM.impl;

import ca.magic.processenactment.MgM.History;
import ca.magic.processenactment.MgM.MegaModel;
import ca.magic.processenactment.MgM.MetaData;
import ca.magic.processenactment.MgM.MgMFactory;
import ca.magic.processenactment.MgM.MgMPackage;
import ca.magic.processenactment.MgM.Origin;
import ca.magic.processenactment.MgM.Resource;

import java.lang.reflect.InvocationTargetException;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.URI;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EcoreUtil;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Resource</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.MgM.impl.ResourceImpl#getName <em>Name</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.ResourceImpl#getUri <em>Uri</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.ResourceImpl#getOrigin <em>Origin</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.ResourceImpl#getHistory <em>History</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.ResourceImpl#getMetadata <em>Metadata</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.ResourceImpl#getMegamodel <em>Megamodel</em>}</li>
 *   <li>{@link ca.magic.processenactment.MgM.impl.ResourceImpl#isExists <em>Exists</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class ResourceImpl extends MinimalEObjectImpl.Container implements Resource {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getUri() <em>Uri</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUri()
	 * @generated
	 * @ordered
	 */
	protected static final URI URI_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getUri() <em>Uri</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUri()
	 * @generated
	 * @ordered
	 */
	protected URI uri = URI_EDEFAULT;

	/**
	 * The cached value of the '{@link #getOrigin() <em>Origin</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrigin()
	 * @generated
	 * @ordered
	 */
	protected Origin origin;

	/**
	 * The cached value of the '{@link #getHistory() <em>History</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHistory()
	 * @generated
	 * @ordered
	 */
	protected History history;

	/**
	 * The cached value of the '{@link #getMetadata() <em>Metadata</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetadata()
	 * @generated
	 * @ordered
	 */
	protected MetaData metadata;

	/**
	 * The default value of the '{@link #isExists() <em>Exists</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isExists()
	 * @generated
	 * @ordered
	 */
	protected static final boolean EXISTS_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isExists() <em>Exists</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isExists()
	 * @generated
	 * @ordered
	 */
	protected boolean exists = EXISTS_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResourceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MgMPackage.Literals.RESOURCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.RESOURCE__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public URI getUri() {
		return uri;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setUri(URI newUri) {
		URI oldUri = uri;
		uri = newUri;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.RESOURCE__URI, oldUri, uri));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Origin getOrigin() {
		return origin;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetOrigin(Origin newOrigin, NotificationChain msgs) {
		Origin oldOrigin = origin;
		origin = newOrigin;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, MgMPackage.RESOURCE__ORIGIN, oldOrigin, newOrigin);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setOrigin(Origin newOrigin) {
		if (newOrigin != origin) {
			NotificationChain msgs = null;
			if (origin != null)
				msgs = ((InternalEObject)origin).eInverseRemove(this, MgMPackage.ORIGIN__OF, Origin.class, msgs);
			if (newOrigin != null)
				msgs = ((InternalEObject)newOrigin).eInverseAdd(this, MgMPackage.ORIGIN__OF, Origin.class, msgs);
			msgs = basicSetOrigin(newOrigin, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.RESOURCE__ORIGIN, newOrigin, newOrigin));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public History getHistory() {
		if (history != null && history.eIsProxy()) {
			InternalEObject oldHistory = (InternalEObject)history;
			history = (History)eResolveProxy(oldHistory);
			if (history != oldHistory) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, MgMPackage.RESOURCE__HISTORY, oldHistory, history));
			}
		}
		return history;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public History basicGetHistory() {
		return history;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public NotificationChain basicSetHistory(History newHistory, NotificationChain msgs) {
		History oldHistory = history;
		history = newHistory;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, MgMPackage.RESOURCE__HISTORY, oldHistory, newHistory);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		
		// REQUIRED TO CORRECTLY SERIALIZE MODEL
		if (this.getMegamodel() != null && history != null && history.getMegamodel() != this.getMegamodel()) {
			history.setMegamodel(getMegamodel());
		}
		
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setHistory(History newHistory) {
		if (newHistory != history) {
			NotificationChain msgs = null;
			if (history != null)
				msgs = ((InternalEObject)history).eInverseRemove(this, MgMPackage.HISTORY__VERSIONS, History.class, msgs);
			if (newHistory != null)
				msgs = ((InternalEObject)newHistory).eInverseAdd(this, MgMPackage.HISTORY__VERSIONS, History.class, msgs);
			msgs = basicSetHistory(newHistory, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.RESOURCE__HISTORY, newHistory, newHistory));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MetaData getMetadata() {
		return metadata;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetMetadata(MetaData newMetadata, NotificationChain msgs) {
		MetaData oldMetadata = metadata;
		metadata = newMetadata;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, MgMPackage.RESOURCE__METADATA, oldMetadata, newMetadata);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMetadata(MetaData newMetadata) {
		if (newMetadata != metadata) {
			NotificationChain msgs = null;
			if (metadata != null)
				msgs = ((InternalEObject)metadata).eInverseRemove(this, MgMPackage.META_DATA__RESOURCE, MetaData.class, msgs);
			if (newMetadata != null)
				msgs = ((InternalEObject)newMetadata).eInverseAdd(this, MgMPackage.META_DATA__RESOURCE, MetaData.class, msgs);
			msgs = basicSetMetadata(newMetadata, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.RESOURCE__METADATA, newMetadata, newMetadata));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MegaModel getMegamodel() {
		if (eContainerFeatureID() != MgMPackage.RESOURCE__MEGAMODEL) return null;
		return (MegaModel)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public NotificationChain basicSetMegamodel(MegaModel newMegamodel, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newMegamodel, MgMPackage.RESOURCE__MEGAMODEL, msgs);
		
		if (this.getHistory() != null) {
			this.getHistory().setMegamodel(newMegamodel);
		}
		
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMegamodel(MegaModel newMegamodel) {
		if (newMegamodel != eInternalContainer() || (eContainerFeatureID() != MgMPackage.RESOURCE__MEGAMODEL && newMegamodel != null)) {
			if (EcoreUtil.isAncestor(this, newMegamodel))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newMegamodel != null)
				msgs = ((InternalEObject)newMegamodel).eInverseAdd(this, MgMPackage.MEGA_MODEL__RESOURCES, MegaModel.class, msgs);
			msgs = basicSetMegamodel(newMegamodel, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.RESOURCE__MEGAMODEL, newMegamodel, newMegamodel));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isExists() {
		return exists;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setExists(boolean newExists) {
		boolean oldExists = exists;
		exists = newExists;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MgMPackage.RESOURCE__EXISTS, oldExists, exists));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public Resource clone() {
		Resource r = (Resource)MgMFactory.eINSTANCE.create(this.eClass());
		r.setName(name);
		r.setUri(uri);
		r.setExists(exists);
		r.setOrigin(origin);
		r.setMetadata(metadata);
		r.setHistory(history);
		r.setMegamodel(getMegamodel());
		return r;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MgMPackage.RESOURCE__ORIGIN:
				if (origin != null)
					msgs = ((InternalEObject)origin).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - MgMPackage.RESOURCE__ORIGIN, null, msgs);
				return basicSetOrigin((Origin)otherEnd, msgs);
			case MgMPackage.RESOURCE__HISTORY:
				if (history != null)
					msgs = ((InternalEObject)history).eInverseRemove(this, MgMPackage.HISTORY__VERSIONS, History.class, msgs);
				return basicSetHistory((History)otherEnd, msgs);
			case MgMPackage.RESOURCE__METADATA:
				if (metadata != null)
					msgs = ((InternalEObject)metadata).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - MgMPackage.RESOURCE__METADATA, null, msgs);
				return basicSetMetadata((MetaData)otherEnd, msgs);
			case MgMPackage.RESOURCE__MEGAMODEL:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetMegamodel((MegaModel)otherEnd, msgs);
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
			case MgMPackage.RESOURCE__ORIGIN:
				return basicSetOrigin(null, msgs);
			case MgMPackage.RESOURCE__HISTORY:
				return basicSetHistory(null, msgs);
			case MgMPackage.RESOURCE__METADATA:
				return basicSetMetadata(null, msgs);
			case MgMPackage.RESOURCE__MEGAMODEL:
				return basicSetMegamodel(null, msgs);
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
			case MgMPackage.RESOURCE__MEGAMODEL:
				return eInternalContainer().eInverseRemove(this, MgMPackage.MEGA_MODEL__RESOURCES, MegaModel.class, msgs);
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
			case MgMPackage.RESOURCE__NAME:
				return getName();
			case MgMPackage.RESOURCE__URI:
				return getUri();
			case MgMPackage.RESOURCE__ORIGIN:
				return getOrigin();
			case MgMPackage.RESOURCE__HISTORY:
				if (resolve) return getHistory();
				return basicGetHistory();
			case MgMPackage.RESOURCE__METADATA:
				return getMetadata();
			case MgMPackage.RESOURCE__MEGAMODEL:
				return getMegamodel();
			case MgMPackage.RESOURCE__EXISTS:
				return isExists();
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
			case MgMPackage.RESOURCE__NAME:
				setName((String)newValue);
				return;
			case MgMPackage.RESOURCE__URI:
				setUri((URI)newValue);
				return;
			case MgMPackage.RESOURCE__ORIGIN:
				setOrigin((Origin)newValue);
				return;
			case MgMPackage.RESOURCE__HISTORY:
				setHistory((History)newValue);
				return;
			case MgMPackage.RESOURCE__METADATA:
				setMetadata((MetaData)newValue);
				return;
			case MgMPackage.RESOURCE__MEGAMODEL:
				setMegamodel((MegaModel)newValue);
				return;
			case MgMPackage.RESOURCE__EXISTS:
				setExists((Boolean)newValue);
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
			case MgMPackage.RESOURCE__NAME:
				setName(NAME_EDEFAULT);
				return;
			case MgMPackage.RESOURCE__URI:
				setUri(URI_EDEFAULT);
				return;
			case MgMPackage.RESOURCE__ORIGIN:
				setOrigin((Origin)null);
				return;
			case MgMPackage.RESOURCE__HISTORY:
				setHistory((History)null);
				return;
			case MgMPackage.RESOURCE__METADATA:
				setMetadata((MetaData)null);
				return;
			case MgMPackage.RESOURCE__MEGAMODEL:
				setMegamodel((MegaModel)null);
				return;
			case MgMPackage.RESOURCE__EXISTS:
				setExists(EXISTS_EDEFAULT);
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
			case MgMPackage.RESOURCE__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case MgMPackage.RESOURCE__URI:
				return URI_EDEFAULT == null ? uri != null : !URI_EDEFAULT.equals(uri);
			case MgMPackage.RESOURCE__ORIGIN:
				return origin != null;
			case MgMPackage.RESOURCE__HISTORY:
				return history != null;
			case MgMPackage.RESOURCE__METADATA:
				return metadata != null;
			case MgMPackage.RESOURCE__MEGAMODEL:
				return getMegamodel() != null;
			case MgMPackage.RESOURCE__EXISTS:
				return exists != EXISTS_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case MgMPackage.RESOURCE___CLONE:
				return clone();
		}
		return super.eInvoke(operationID, arguments);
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
		result.append(" (name: ");
		result.append(name);
		result.append(", uri: ");
		result.append(uri);
		result.append(", exists: ");
		result.append(exists);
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

		StringBuffer result = new StringBuffer();
		result.append(origin.toDebugString());
		result.append(name);
		result.append(exists ? "" : "*");
		result.append(" [");
		result.append(metadata.toDebugString());
		result.append("]");
		return result.toString();
	}

} //ResourceImpl
