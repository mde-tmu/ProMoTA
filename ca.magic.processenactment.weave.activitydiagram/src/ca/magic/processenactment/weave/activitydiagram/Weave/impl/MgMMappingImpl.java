/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave.impl;

import ca.magic.processenactment.MgM.MegaModel;
import ca.magic.processenactment.MgM.MetaData;
import ca.magic.processenactment.MgM.MetaModel;
import ca.magic.processenactment.MgM.MgMFactory;
import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.Profile;
import ca.magic.processenactment.MgM.Timestamp;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.MgM.TransformationInOut;
import ca.magic.processenactment.MgM.WeavingModel;
import ca.magic.processenactment.loaders.ecore.EcoreMetaModelLoader;
import ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.ElementMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping;
import ca.magic.processenactment.weave.activitydiagram.Weave.WeaveFactory;
import ca.magic.processenactment.weave.activitydiagram.Weave.WeavePackage;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.eclipse.core.runtime.IPath;
import org.eclipse.core.runtime.Path;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.util.InternalEList;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.uml2.uml.Activity;
import org.eclipse.uml2.uml.ObjectNode;
import org.eclipse.uml2.uml.OpaqueAction;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Mg MMapping</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.MgMMappingImpl#getMegamodel <em>Megamodel</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.MgMMappingImpl#getActivity <em>Activity</em>}</li>
 *   <li>{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.MgMMappingImpl#getMappings <em>Mappings</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MgMMappingImpl extends MinimalEObjectImpl.Container implements MgMMapping {
	/**
	 * The cached value of the '{@link #getMegamodel() <em>Megamodel</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMegamodel()
	 * @generated
	 * @ordered
	 */
	protected MegaModel megamodel;

	/**
	 * The cached value of the '{@link #getActivity() <em>Activity</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getActivity()
	 * @generated
	 * @ordered
	 */
	protected Activity activity;

	/**
	 * The cached value of the '{@link #getMappings() <em>Mappings</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMappings()
	 * @generated
	 * @ordered
	 */
	protected EList<ElementMapping> mappings;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MgMMappingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return WeavePackage.Literals.MG_MMAPPING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MegaModel getMegamodel() {
		if (megamodel != null && megamodel.eIsProxy()) {
			InternalEObject oldMegamodel = (InternalEObject)megamodel;
			megamodel = (MegaModel)eResolveProxy(oldMegamodel);
			if (megamodel != oldMegamodel) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, WeavePackage.MG_MMAPPING__MEGAMODEL, oldMegamodel, megamodel));
			}
		}
		return megamodel;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MegaModel basicGetMegamodel() {
		return megamodel;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMegamodel(MegaModel newMegamodel) {
		MegaModel oldMegamodel = megamodel;
		megamodel = newMegamodel;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, WeavePackage.MG_MMAPPING__MEGAMODEL, oldMegamodel, megamodel));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Activity getActivity() {
		if (activity != null && activity.eIsProxy()) {
			InternalEObject oldActivity = (InternalEObject)activity;
			activity = (Activity)eResolveProxy(oldActivity);
			if (activity != oldActivity) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, WeavePackage.MG_MMAPPING__ACTIVITY, oldActivity, activity));
			}
		}
		return activity;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Activity basicGetActivity() {
		return activity;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setActivity(Activity newActivity) {
		Activity oldActivity = activity;
		activity = newActivity;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, WeavePackage.MG_MMAPPING__ACTIVITY, oldActivity, activity));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<ElementMapping> getMappings() {
		if (mappings == null) {
			mappings = new EObjectContainmentWithInverseEList<ElementMapping>(ElementMapping.class, this, WeavePackage.MG_MMAPPING__MAPPINGS, WeavePackage.ELEMENT_MAPPING__MEGAMODEL);
		}
		return mappings;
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
			case WeavePackage.MG_MMAPPING__MAPPINGS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getMappings()).basicAdd(otherEnd, msgs);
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
			case WeavePackage.MG_MMAPPING__MAPPINGS:
				return ((InternalEList<?>)getMappings()).basicRemove(otherEnd, msgs);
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
			case WeavePackage.MG_MMAPPING__MEGAMODEL:
				if (resolve) return getMegamodel();
				return basicGetMegamodel();
			case WeavePackage.MG_MMAPPING__ACTIVITY:
				if (resolve) return getActivity();
				return basicGetActivity();
			case WeavePackage.MG_MMAPPING__MAPPINGS:
				return getMappings();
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
			case WeavePackage.MG_MMAPPING__MEGAMODEL:
				setMegamodel((MegaModel)newValue);
				return;
			case WeavePackage.MG_MMAPPING__ACTIVITY:
				setActivity((Activity)newValue);
				return;
			case WeavePackage.MG_MMAPPING__MAPPINGS:
				getMappings().clear();
				getMappings().addAll((Collection<? extends ElementMapping>)newValue);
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
			case WeavePackage.MG_MMAPPING__MEGAMODEL:
				setMegamodel((MegaModel)null);
				return;
			case WeavePackage.MG_MMAPPING__ACTIVITY:
				setActivity((Activity)null);
				return;
			case WeavePackage.MG_MMAPPING__MAPPINGS:
				getMappings().clear();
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
			case WeavePackage.MG_MMAPPING__MEGAMODEL:
				return megamodel != null;
			case WeavePackage.MG_MMAPPING__ACTIVITY:
				return activity != null;
			case WeavePackage.MG_MMAPPING__MAPPINGS:
				return mappings != null && !mappings.isEmpty();
		}
		return super.eIsSet(featureID);
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public Collection<EObject> getFromResource(EObject rsc) {
		Set<EObject> objects = new HashSet<>();
		for (ElementMapping map : this.getMappings()) {
			if (map instanceof ActionMapping) {
				ActionMapping amap = (ActionMapping)map; 
				if (EcoreUtil.equals(rsc, amap.getTransformation()))
					objects.add(amap.getTransformation());
			} else if (map instanceof ObjectNodeMapping) {
				ObjectNodeMapping onmap = (ObjectNodeMapping)map;
				if (EcoreUtil.equals(rsc, onmap.getModel())) {
					objects.add(onmap.getSource());
					objects.addAll(onmap.getTargets());
				}
				for (Profile pro : onmap.getProfiles()) {
					if (EcoreUtil.equals(rsc, pro)) {
						objects.add(onmap.getSource());
						objects.addAll(onmap.getTargets());
					}
				}
			}
		}
		return objects;
	}

	/**
	 * @generated NOT
	 */
	@Override
	public Collection<EObject> getFromElement(EObject elt) {
		Set<EObject> resources = new HashSet<>();
		for (ElementMapping map : this.getMappings()) {
			if (map instanceof ActionMapping) {
				ActionMapping amap = (ActionMapping)map;
				if (EcoreUtil.equals(elt, amap.getAction()))
					resources.add(amap.getTransformation());
			} else if (map instanceof ObjectNodeMapping) {
				ObjectNodeMapping onmap = (ObjectNodeMapping)map;
				if (EcoreUtil.equals(elt, onmap.getSource()) || MgMMapping.contains(onmap.getTargets(), elt)) {
					for (Profile profile : onmap.getProfiles())
						resources.add(profile);
					resources.add(onmap.getModel());
					resources.add(onmap.getMetamodel());
				}
			}
		}
		return resources;
	}

	/**
	 * @generated NOT
	 */
	@Override
	public WeavingModel autoRegisterAndSave(File base) throws IOException {
		org.eclipse.emf.ecore.resource.Resource.Factory.Registry reg = org.eclipse.emf.ecore.resource.Resource.Factory.Registry.INSTANCE;
		Map<String, Object> m = reg.getExtensionToFactoryMap();
        m.put(WeavePackage.FILE_EXTENSION, new XMIResourceFactoryImpl());
        
        ResourceSet resourceSet = new ResourceSetImpl();
        
        Timestamp ts = Timestamp.now();
        
        IPath p = (new Path(base.getAbsolutePath()))
        		.append(activity.getName() + "-" + Long.toString(ts.getTime()))
        		.addFileExtension(WeavePackage.FILE_EXTENSION);
		
		URI uri = URI.createFileURI(p.makeAbsolute().toString());
		org.eclipse.emf.ecore.resource.Resource rsc = resourceSet.createResource(uri);
		rsc.getContents().add(this);
		rsc.save(Collections.EMPTY_MAP);
		
		MgMManager mgm = new MgMManager(MgMFactory.eINSTANCE, megamodel);
		
		MetaModel ecoremm = (MetaModel)mgm.get(EcoreMetaModelLoader.ECORE_METAMODEL_NAME);
		MetaModel weavemm = mgm.registerMetaModel(WeavePackage.eNAME, URI.createURI(WeavePackage.eNS_URI), null, null, ecoremm);
		
		String name = activity.getQualifiedName() + "::Weave";
		MetaData md = mgm.makeMetaData("1", ts);
		return mgm.registerWeavingModel(name, uri, mgm.discoveredOrigin(), md, weavemm);
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public ActionMapping appendMapping(Transformation transformation, OpaqueAction action) {
		ActionMapping mapping = WeaveFactory.eINSTANCE.createActionMapping();
		mapping.setTransformation(transformation);
		mapping.setAction(action);
		mapping.setMegamodel(this);
		return mapping;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public ObjectNodeMapping appendMapping(ObjectNode source, Collection<ObjectNode> targets, Model model, MetaModel metamodel, Profile...profiles) {
		ObjectNodeMapping mapping = WeaveFactory.eINSTANCE.createObjectNodeMapping();
		mapping.setSource(source);
		mapping.getTargets().addAll(targets);
		mapping.setModel(model);
		mapping.setMetamodel(metamodel);
		
		if (profiles != null && profiles.length > 0) {
			for (Profile p : profiles)
				if (p != null)
					mapping.getProfiles().add(p);
		}
		
		mapping.setMegamodel(this);
		return mapping;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public InOutMapping appendMapping(ActionMapping transformation, ObjectNodeMapping objectnode, TransformationInOut inout) {
		InOutMapping mapping = WeaveFactory.eINSTANCE.createInOutMapping();
		mapping.setInout(inout);
		mapping.setMapping(objectnode);
		mapping.setTransformation(transformation);
		mapping.setMegamodel(this);
		return mapping;
	}
} //MgMMappingImpl
