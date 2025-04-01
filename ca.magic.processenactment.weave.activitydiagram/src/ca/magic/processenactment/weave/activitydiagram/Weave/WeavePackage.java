/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.weave.activitydiagram.Weave;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see ca.magic.processenactment.weave.activitydiagram.Weave.WeaveFactory
 * @model kind="package"
 * @generated
 */
public interface WeavePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "Weave";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.magic.ca/ProcessEnactment/Weave";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "Weave";
	
	/**
	 * @generated NOT
	 */
	String FILE_EXTENSION = "weave";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	WeavePackage eINSTANCE = ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeavePackageImpl.init();

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.MgMMappingImpl <em>Mg MMapping</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.MgMMappingImpl
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeavePackageImpl#getMgMMapping()
	 * @generated
	 */
	int MG_MMAPPING = 0;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MG_MMAPPING__MEGAMODEL = 0;

	/**
	 * The feature id for the '<em><b>Activity</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MG_MMAPPING__ACTIVITY = 1;

	/**
	 * The feature id for the '<em><b>Mappings</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MG_MMAPPING__MAPPINGS = 2;

	/**
	 * The number of structural features of the '<em>Mg MMapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MG_MMAPPING_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Mg MMapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MG_MMAPPING_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ElementMappingImpl <em>Element Mapping</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.ElementMappingImpl
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeavePackageImpl#getElementMapping()
	 * @generated
	 */
	int ELEMENT_MAPPING = 1;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_MAPPING__MEGAMODEL = 0;

	/**
	 * The number of structural features of the '<em>Element Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_MAPPING_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Element Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_MAPPING_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ActionMappingImpl <em>Action Mapping</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.ActionMappingImpl
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeavePackageImpl#getActionMapping()
	 * @generated
	 */
	int ACTION_MAPPING = 2;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_MAPPING__MEGAMODEL = ELEMENT_MAPPING__MEGAMODEL;

	/**
	 * The feature id for the '<em><b>Transformation</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_MAPPING__TRANSFORMATION = ELEMENT_MAPPING_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Action</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_MAPPING__ACTION = ELEMENT_MAPPING_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Inouts</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_MAPPING__INOUTS = ELEMENT_MAPPING_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Action Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_MAPPING_FEATURE_COUNT = ELEMENT_MAPPING_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Action Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_MAPPING_OPERATION_COUNT = ELEMENT_MAPPING_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ObjectNodeMappingImpl <em>Object Node Mapping</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.ObjectNodeMappingImpl
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeavePackageImpl#getObjectNodeMapping()
	 * @generated
	 */
	int OBJECT_NODE_MAPPING = 3;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBJECT_NODE_MAPPING__MEGAMODEL = ELEMENT_MAPPING__MEGAMODEL;

	/**
	 * The feature id for the '<em><b>Model</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBJECT_NODE_MAPPING__MODEL = ELEMENT_MAPPING_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Metamodel</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBJECT_NODE_MAPPING__METAMODEL = ELEMENT_MAPPING_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Profiles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBJECT_NODE_MAPPING__PROFILES = ELEMENT_MAPPING_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBJECT_NODE_MAPPING__SOURCE = ELEMENT_MAPPING_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Targets</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBJECT_NODE_MAPPING__TARGETS = ELEMENT_MAPPING_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Object Node Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBJECT_NODE_MAPPING_FEATURE_COUNT = ELEMENT_MAPPING_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Object Node Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBJECT_NODE_MAPPING_OPERATION_COUNT = ELEMENT_MAPPING_OPERATION_COUNT + 0;


	/**
	 * The meta object id for the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.InOutMappingImpl <em>In Out Mapping</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.InOutMappingImpl
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeavePackageImpl#getInOutMapping()
	 * @generated
	 */
	int IN_OUT_MAPPING = 4;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_OUT_MAPPING__MEGAMODEL = ELEMENT_MAPPING__MEGAMODEL;

	/**
	 * The feature id for the '<em><b>Transformation</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_OUT_MAPPING__TRANSFORMATION = ELEMENT_MAPPING_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Inout</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_OUT_MAPPING__INOUT = ELEMENT_MAPPING_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Mapping</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_OUT_MAPPING__MAPPING = ELEMENT_MAPPING_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>In Out Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_OUT_MAPPING_FEATURE_COUNT = ELEMENT_MAPPING_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>In Out Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_OUT_MAPPING_OPERATION_COUNT = ELEMENT_MAPPING_OPERATION_COUNT + 0;


	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping <em>Mg MMapping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Mg MMapping</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping
	 * @generated
	 */
	EClass getMgMMapping();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping#getMegamodel <em>Megamodel</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Megamodel</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping#getMegamodel()
	 * @see #getMgMMapping()
	 * @generated
	 */
	EReference getMgMMapping_Megamodel();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping#getActivity <em>Activity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Activity</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping#getActivity()
	 * @see #getMgMMapping()
	 * @generated
	 */
	EReference getMgMMapping_Activity();

	/**
	 * Returns the meta object for the containment reference list '{@link ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping#getMappings <em>Mappings</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Mappings</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.MgMMapping#getMappings()
	 * @see #getMgMMapping()
	 * @generated
	 */
	EReference getMgMMapping_Mappings();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ElementMapping <em>Element Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Element Mapping</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ElementMapping
	 * @generated
	 */
	EClass getElementMapping();

	/**
	 * Returns the meta object for the container reference '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ElementMapping#getMegamodel <em>Megamodel</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Megamodel</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ElementMapping#getMegamodel()
	 * @see #getElementMapping()
	 * @generated
	 */
	EReference getElementMapping_Megamodel();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping <em>Action Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Action Mapping</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping
	 * @generated
	 */
	EClass getActionMapping();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getTransformation <em>Transformation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Transformation</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getTransformation()
	 * @see #getActionMapping()
	 * @generated
	 */
	EReference getActionMapping_Transformation();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getAction <em>Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Action</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getAction()
	 * @see #getActionMapping()
	 * @generated
	 */
	EReference getActionMapping_Action();

	/**
	 * Returns the meta object for the reference list '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getInouts <em>Inouts</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Inouts</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ActionMapping#getInouts()
	 * @see #getActionMapping()
	 * @generated
	 */
	EReference getActionMapping_Inouts();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping <em>Object Node Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Object Node Mapping</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping
	 * @generated
	 */
	EClass getObjectNodeMapping();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getModel <em>Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Model</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getModel()
	 * @see #getObjectNodeMapping()
	 * @generated
	 */
	EReference getObjectNodeMapping_Model();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getMetamodel <em>Metamodel</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Metamodel</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getMetamodel()
	 * @see #getObjectNodeMapping()
	 * @generated
	 */
	EReference getObjectNodeMapping_Metamodel();

	/**
	 * Returns the meta object for the reference list '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getProfiles <em>Profiles</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Profiles</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getProfiles()
	 * @see #getObjectNodeMapping()
	 * @generated
	 */
	EReference getObjectNodeMapping_Profiles();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Source</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getSource()
	 * @see #getObjectNodeMapping()
	 * @generated
	 */
	EReference getObjectNodeMapping_Source();

	/**
	 * Returns the meta object for the reference list '{@link ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getTargets <em>Targets</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Targets</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.ObjectNodeMapping#getTargets()
	 * @see #getObjectNodeMapping()
	 * @generated
	 */
	EReference getObjectNodeMapping_Targets();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping <em>In Out Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>In Out Mapping</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping
	 * @generated
	 */
	EClass getInOutMapping();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getTransformation <em>Transformation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Transformation</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getTransformation()
	 * @see #getInOutMapping()
	 * @generated
	 */
	EReference getInOutMapping_Transformation();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getInout <em>Inout</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Inout</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getInout()
	 * @see #getInOutMapping()
	 * @generated
	 */
	EReference getInOutMapping_Inout();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getMapping <em>Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Mapping</em>'.
	 * @see ca.magic.processenactment.weave.activitydiagram.Weave.InOutMapping#getMapping()
	 * @see #getInOutMapping()
	 * @generated
	 */
	EReference getInOutMapping_Mapping();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	WeaveFactory getWeaveFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.MgMMappingImpl <em>Mg MMapping</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.MgMMappingImpl
		 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeavePackageImpl#getMgMMapping()
		 * @generated
		 */
		EClass MG_MMAPPING = eINSTANCE.getMgMMapping();

		/**
		 * The meta object literal for the '<em><b>Megamodel</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MG_MMAPPING__MEGAMODEL = eINSTANCE.getMgMMapping_Megamodel();

		/**
		 * The meta object literal for the '<em><b>Activity</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MG_MMAPPING__ACTIVITY = eINSTANCE.getMgMMapping_Activity();

		/**
		 * The meta object literal for the '<em><b>Mappings</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MG_MMAPPING__MAPPINGS = eINSTANCE.getMgMMapping_Mappings();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ElementMappingImpl <em>Element Mapping</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.ElementMappingImpl
		 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeavePackageImpl#getElementMapping()
		 * @generated
		 */
		EClass ELEMENT_MAPPING = eINSTANCE.getElementMapping();

		/**
		 * The meta object literal for the '<em><b>Megamodel</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELEMENT_MAPPING__MEGAMODEL = eINSTANCE.getElementMapping_Megamodel();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ActionMappingImpl <em>Action Mapping</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.ActionMappingImpl
		 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeavePackageImpl#getActionMapping()
		 * @generated
		 */
		EClass ACTION_MAPPING = eINSTANCE.getActionMapping();

		/**
		 * The meta object literal for the '<em><b>Transformation</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ACTION_MAPPING__TRANSFORMATION = eINSTANCE.getActionMapping_Transformation();

		/**
		 * The meta object literal for the '<em><b>Action</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ACTION_MAPPING__ACTION = eINSTANCE.getActionMapping_Action();

		/**
		 * The meta object literal for the '<em><b>Inouts</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ACTION_MAPPING__INOUTS = eINSTANCE.getActionMapping_Inouts();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.ObjectNodeMappingImpl <em>Object Node Mapping</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.ObjectNodeMappingImpl
		 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeavePackageImpl#getObjectNodeMapping()
		 * @generated
		 */
		EClass OBJECT_NODE_MAPPING = eINSTANCE.getObjectNodeMapping();

		/**
		 * The meta object literal for the '<em><b>Model</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference OBJECT_NODE_MAPPING__MODEL = eINSTANCE.getObjectNodeMapping_Model();

		/**
		 * The meta object literal for the '<em><b>Metamodel</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference OBJECT_NODE_MAPPING__METAMODEL = eINSTANCE.getObjectNodeMapping_Metamodel();

		/**
		 * The meta object literal for the '<em><b>Profiles</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference OBJECT_NODE_MAPPING__PROFILES = eINSTANCE.getObjectNodeMapping_Profiles();

		/**
		 * The meta object literal for the '<em><b>Source</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference OBJECT_NODE_MAPPING__SOURCE = eINSTANCE.getObjectNodeMapping_Source();

		/**
		 * The meta object literal for the '<em><b>Targets</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference OBJECT_NODE_MAPPING__TARGETS = eINSTANCE.getObjectNodeMapping_Targets();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.weave.activitydiagram.Weave.impl.InOutMappingImpl <em>In Out Mapping</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.InOutMappingImpl
		 * @see ca.magic.processenactment.weave.activitydiagram.Weave.impl.WeavePackageImpl#getInOutMapping()
		 * @generated
		 */
		EClass IN_OUT_MAPPING = eINSTANCE.getInOutMapping();

		/**
		 * The meta object literal for the '<em><b>Transformation</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference IN_OUT_MAPPING__TRANSFORMATION = eINSTANCE.getInOutMapping_Transformation();

		/**
		 * The meta object literal for the '<em><b>Inout</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference IN_OUT_MAPPING__INOUT = eINSTANCE.getInOutMapping_Inout();

		/**
		 * The meta object literal for the '<em><b>Mapping</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference IN_OUT_MAPPING__MAPPING = eINSTANCE.getInOutMapping_Mapping();

	}

} //WeavePackage
