/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.MgM;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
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
 * @see ca.magic.processenactment.MgM.MgMFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore invocationDelegates='http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot' settingDelegates='http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot' validationDelegates='http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot'"
 * @generated
 */
public interface MgMPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "MgM";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.magic.ca/ProcessEnactment/MegaModel";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "MgM";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	MgMPackage eINSTANCE = ca.magic.processenactment.MgM.impl.MgMPackageImpl.init();

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.OriginImpl <em>Origin</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.OriginImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getOrigin()
	 * @generated
	 */
	int ORIGIN = 0;

	/**
	 * The feature id for the '<em><b>Of</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ORIGIN__OF = 0;

	/**
	 * The number of structural features of the '<em>Origin</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ORIGIN_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Origin</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ORIGIN_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.UnknownImpl <em>Unknown</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.UnknownImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getUnknown()
	 * @generated
	 */
	int UNKNOWN = 1;

	/**
	 * The feature id for the '<em><b>Of</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNKNOWN__OF = ORIGIN__OF;

	/**
	 * The number of structural features of the '<em>Unknown</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNKNOWN_FEATURE_COUNT = ORIGIN_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Unknown</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNKNOWN_OPERATION_COUNT = ORIGIN_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.UserProvidedImpl <em>User Provided</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.UserProvidedImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getUserProvided()
	 * @generated
	 */
	int USER_PROVIDED = 2;

	/**
	 * The feature id for the '<em><b>Of</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PROVIDED__OF = ORIGIN__OF;

	/**
	 * The number of structural features of the '<em>User Provided</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PROVIDED_FEATURE_COUNT = ORIGIN_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>User Provided</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PROVIDED_OPERATION_COUNT = ORIGIN_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.DerivedImpl <em>Derived</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.DerivedImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getDerived()
	 * @generated
	 */
	int DERIVED = 3;

	/**
	 * The feature id for the '<em><b>Of</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVED__OF = ORIGIN__OF;

	/**
	 * The number of structural features of the '<em>Derived</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVED_FEATURE_COUNT = ORIGIN_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Derived</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVED_OPERATION_COUNT = ORIGIN_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.TransformationResultImpl <em>Transformation Result</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.TransformationResultImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTransformationResult()
	 * @generated
	 */
	int TRANSFORMATION_RESULT = 4;

	/**
	 * The feature id for the '<em><b>Of</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_RESULT__OF = DERIVED__OF;

	/**
	 * The feature id for the '<em><b>Transformation</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_RESULT__TRANSFORMATION = DERIVED_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Configuration</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_RESULT__CONFIGURATION = DERIVED_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Execution</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_RESULT__EXECUTION = DERIVED_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Transformation Result</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_RESULT_FEATURE_COUNT = DERIVED_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Transformation Result</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_RESULT_OPERATION_COUNT = DERIVED_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.DiscoveredImpl <em>Discovered</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.DiscoveredImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getDiscovered()
	 * @generated
	 */
	int DISCOVERED = 5;

	/**
	 * The feature id for the '<em><b>Of</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DISCOVERED__OF = DERIVED__OF;

	/**
	 * The number of structural features of the '<em>Discovered</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DISCOVERED_FEATURE_COUNT = DERIVED_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Discovered</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DISCOVERED_OPERATION_COUNT = DERIVED_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.ResourceImpl <em>Resource</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.ResourceImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getResource()
	 * @generated
	 */
	int RESOURCE = 6;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__URI = 1;

	/**
	 * The feature id for the '<em><b>Origin</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__ORIGIN = 2;

	/**
	 * The feature id for the '<em><b>History</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__HISTORY = 3;

	/**
	 * The feature id for the '<em><b>Metadata</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__METADATA = 4;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__MEGAMODEL = 5;

	/**
	 * The feature id for the '<em><b>Exists</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__EXISTS = 6;

	/**
	 * The number of structural features of the '<em>Resource</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_FEATURE_COUNT = 7;

	/**
	 * The operation id for the '<em>Clone</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE___CLONE = 0;

	/**
	 * The number of operations of the '<em>Resource</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.MetaDataImpl <em>Meta Data</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.MetaDataImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getMetaData()
	 * @generated
	 */
	int META_DATA = 7;

	/**
	 * The feature id for the '<em><b>Version</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_DATA__VERSION = 0;

	/**
	 * The feature id for the '<em><b>Timestamp</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_DATA__TIMESTAMP = 1;

	/**
	 * The feature id for the '<em><b>Resource</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_DATA__RESOURCE = 2;

	/**
	 * The number of structural features of the '<em>Meta Data</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_DATA_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Meta Data</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_DATA_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.MegaModelImpl <em>Mega Model</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.MegaModelImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getMegaModel()
	 * @generated
	 */
	int MEGA_MODEL = 8;

	/**
	 * The feature id for the '<em><b>Resources</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEGA_MODEL__RESOURCES = 0;

	/**
	 * The feature id for the '<em><b>Histories</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEGA_MODEL__HISTORIES = 1;

	/**
	 * The number of structural features of the '<em>Mega Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEGA_MODEL_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Get</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEGA_MODEL___GET__STRING_METADATA_BOOLEAN = 0;

	/**
	 * The number of operations of the '<em>Mega Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEGA_MODEL_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.HistoryImpl <em>History</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.HistoryImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getHistory()
	 * @generated
	 */
	int HISTORY = 9;

	/**
	 * The feature id for the '<em><b>Versions</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY__VERSIONS = 0;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY__MEGAMODEL = 1;

	/**
	 * The number of structural features of the '<em>History</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Latest</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY___LATEST__BOOLEAN = 0;

	/**
	 * The number of operations of the '<em>History</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.ModelImpl <em>Model</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.ModelImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getModel()
	 * @generated
	 */
	int MODEL = 11;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL__NAME = RESOURCE__NAME;

	/**
	 * The feature id for the '<em><b>Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL__URI = RESOURCE__URI;

	/**
	 * The feature id for the '<em><b>Origin</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL__ORIGIN = RESOURCE__ORIGIN;

	/**
	 * The feature id for the '<em><b>History</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL__HISTORY = RESOURCE__HISTORY;

	/**
	 * The feature id for the '<em><b>Metadata</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL__METADATA = RESOURCE__METADATA;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL__MEGAMODEL = RESOURCE__MEGAMODEL;

	/**
	 * The feature id for the '<em><b>Exists</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL__EXISTS = RESOURCE__EXISTS;

	/**
	 * The feature id for the '<em><b>Conforms To</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL__CONFORMS_TO = RESOURCE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_FEATURE_COUNT = RESOURCE_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Clone</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL___CLONE = RESOURCE___CLONE;

	/**
	 * The number of operations of the '<em>Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_OPERATION_COUNT = RESOURCE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.TransformationImpl <em>Transformation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.TransformationImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTransformation()
	 * @generated
	 */
	int TRANSFORMATION = 10;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION__NAME = MODEL__NAME;

	/**
	 * The feature id for the '<em><b>Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION__URI = MODEL__URI;

	/**
	 * The feature id for the '<em><b>Origin</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION__ORIGIN = MODEL__ORIGIN;

	/**
	 * The feature id for the '<em><b>History</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION__HISTORY = MODEL__HISTORY;

	/**
	 * The feature id for the '<em><b>Metadata</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION__METADATA = MODEL__METADATA;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION__MEGAMODEL = MODEL__MEGAMODEL;

	/**
	 * The feature id for the '<em><b>Exists</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION__EXISTS = MODEL__EXISTS;

	/**
	 * The feature id for the '<em><b>Conforms To</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION__CONFORMS_TO = MODEL__CONFORMS_TO;

	/**
	 * The feature id for the '<em><b>Inouts</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION__INOUTS = MODEL_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Trace</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION__TRACE = MODEL_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Transformation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_FEATURE_COUNT = MODEL_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Clone</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION___CLONE = MODEL___CLONE;

	/**
	 * The operation id for the '<em>Execute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION___EXECUTE__TRANSFORMATIONEXECUTION = MODEL_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Transformation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_OPERATION_COUNT = MODEL_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.UMLModelImpl <em>UML Model</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.UMLModelImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getUMLModel()
	 * @generated
	 */
	int UML_MODEL = 12;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL__NAME = MODEL__NAME;

	/**
	 * The feature id for the '<em><b>Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL__URI = MODEL__URI;

	/**
	 * The feature id for the '<em><b>Origin</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL__ORIGIN = MODEL__ORIGIN;

	/**
	 * The feature id for the '<em><b>History</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL__HISTORY = MODEL__HISTORY;

	/**
	 * The feature id for the '<em><b>Metadata</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL__METADATA = MODEL__METADATA;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL__MEGAMODEL = MODEL__MEGAMODEL;

	/**
	 * The feature id for the '<em><b>Exists</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL__EXISTS = MODEL__EXISTS;

	/**
	 * The feature id for the '<em><b>Conforms To</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL__CONFORMS_TO = MODEL__CONFORMS_TO;

	/**
	 * The feature id for the '<em><b>Profiles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL__PROFILES = MODEL_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>UML Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL_FEATURE_COUNT = MODEL_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Clone</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL___CLONE = MODEL___CLONE;

	/**
	 * The number of operations of the '<em>UML Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UML_MODEL_OPERATION_COUNT = MODEL_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.MetaModelImpl <em>Meta Model</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.MetaModelImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getMetaModel()
	 * @generated
	 */
	int META_MODEL = 13;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL__NAME = MODEL__NAME;

	/**
	 * The feature id for the '<em><b>Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL__URI = MODEL__URI;

	/**
	 * The feature id for the '<em><b>Origin</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL__ORIGIN = MODEL__ORIGIN;

	/**
	 * The feature id for the '<em><b>History</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL__HISTORY = MODEL__HISTORY;

	/**
	 * The feature id for the '<em><b>Metadata</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL__METADATA = MODEL__METADATA;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL__MEGAMODEL = MODEL__MEGAMODEL;

	/**
	 * The feature id for the '<em><b>Exists</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL__EXISTS = MODEL__EXISTS;

	/**
	 * The feature id for the '<em><b>Conforms To</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL__CONFORMS_TO = MODEL__CONFORMS_TO;

	/**
	 * The feature id for the '<em><b>Instances</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL__INSTANCES = MODEL_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Meta Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL_FEATURE_COUNT = MODEL_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Clone</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL___CLONE = MODEL___CLONE;

	/**
	 * The number of operations of the '<em>Meta Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_MODEL_OPERATION_COUNT = MODEL_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.ProfileImpl <em>Profile</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.ProfileImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getProfile()
	 * @generated
	 */
	int PROFILE = 14;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE__NAME = META_MODEL__NAME;

	/**
	 * The feature id for the '<em><b>Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE__URI = META_MODEL__URI;

	/**
	 * The feature id for the '<em><b>Origin</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE__ORIGIN = META_MODEL__ORIGIN;

	/**
	 * The feature id for the '<em><b>History</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE__HISTORY = META_MODEL__HISTORY;

	/**
	 * The feature id for the '<em><b>Metadata</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE__METADATA = META_MODEL__METADATA;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE__MEGAMODEL = META_MODEL__MEGAMODEL;

	/**
	 * The feature id for the '<em><b>Exists</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE__EXISTS = META_MODEL__EXISTS;

	/**
	 * The feature id for the '<em><b>Conforms To</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE__CONFORMS_TO = META_MODEL__CONFORMS_TO;

	/**
	 * The feature id for the '<em><b>Instances</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE__INSTANCES = META_MODEL__INSTANCES;

	/**
	 * The feature id for the '<em><b>Profiles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE__PROFILES = META_MODEL_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Profileinstances</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE__PROFILEINSTANCES = META_MODEL_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Profile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE_FEATURE_COUNT = META_MODEL_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Clone</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE___CLONE = META_MODEL___CLONE;

	/**
	 * The number of operations of the '<em>Profile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROFILE_OPERATION_COUNT = META_MODEL_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.ProcessModelImpl <em>Process Model</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.ProcessModelImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getProcessModel()
	 * @generated
	 */
	int PROCESS_MODEL = 15;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL__NAME = MODEL__NAME;

	/**
	 * The feature id for the '<em><b>Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL__URI = MODEL__URI;

	/**
	 * The feature id for the '<em><b>Origin</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL__ORIGIN = MODEL__ORIGIN;

	/**
	 * The feature id for the '<em><b>History</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL__HISTORY = MODEL__HISTORY;

	/**
	 * The feature id for the '<em><b>Metadata</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL__METADATA = MODEL__METADATA;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL__MEGAMODEL = MODEL__MEGAMODEL;

	/**
	 * The feature id for the '<em><b>Exists</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL__EXISTS = MODEL__EXISTS;

	/**
	 * The feature id for the '<em><b>Conforms To</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL__CONFORMS_TO = MODEL__CONFORMS_TO;

	/**
	 * The feature id for the '<em><b>Weave</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL__WEAVE = MODEL_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Process Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL_FEATURE_COUNT = MODEL_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Clone</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL___CLONE = MODEL___CLONE;

	/**
	 * The number of operations of the '<em>Process Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_MODEL_OPERATION_COUNT = MODEL_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.WeavingModelImpl <em>Weaving Model</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.WeavingModelImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getWeavingModel()
	 * @generated
	 */
	int WEAVING_MODEL = 16;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAVING_MODEL__NAME = MODEL__NAME;

	/**
	 * The feature id for the '<em><b>Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAVING_MODEL__URI = MODEL__URI;

	/**
	 * The feature id for the '<em><b>Origin</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAVING_MODEL__ORIGIN = MODEL__ORIGIN;

	/**
	 * The feature id for the '<em><b>History</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAVING_MODEL__HISTORY = MODEL__HISTORY;

	/**
	 * The feature id for the '<em><b>Metadata</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAVING_MODEL__METADATA = MODEL__METADATA;

	/**
	 * The feature id for the '<em><b>Megamodel</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAVING_MODEL__MEGAMODEL = MODEL__MEGAMODEL;

	/**
	 * The feature id for the '<em><b>Exists</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAVING_MODEL__EXISTS = MODEL__EXISTS;

	/**
	 * The feature id for the '<em><b>Conforms To</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAVING_MODEL__CONFORMS_TO = MODEL__CONFORMS_TO;

	/**
	 * The number of structural features of the '<em>Weaving Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAVING_MODEL_FEATURE_COUNT = MODEL_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Clone</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAVING_MODEL___CLONE = MODEL___CLONE;

	/**
	 * The number of operations of the '<em>Weaving Model</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEAVING_MODEL_OPERATION_COUNT = MODEL_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.TransformationInOutImpl <em>Transformation In Out</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.TransformationInOutImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTransformationInOut()
	 * @generated
	 */
	int TRANSFORMATION_IN_OUT = 17;

	/**
	 * The feature id for the '<em><b>Reference</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_IN_OUT__REFERENCE = 0;

	/**
	 * The feature id for the '<em><b>Metamodel Reference</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_IN_OUT__METAMODEL_REFERENCE = 1;

	/**
	 * The feature id for the '<em><b>Direction</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_IN_OUT__DIRECTION = 2;

	/**
	 * The feature id for the '<em><b>Metamodel</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_IN_OUT__METAMODEL = 3;

	/**
	 * The feature id for the '<em><b>Profiles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_IN_OUT__PROFILES = 4;

	/**
	 * The feature id for the '<em><b>Transformation</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_IN_OUT__TRANSFORMATION = 5;

	/**
	 * The number of structural features of the '<em>Transformation In Out</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_IN_OUT_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Transformation In Out</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_IN_OUT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.TransformationConfigurationImpl <em>Transformation Configuration</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.TransformationConfigurationImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTransformationConfiguration()
	 * @generated
	 */
	int TRANSFORMATION_CONFIGURATION = 18;

	/**
	 * The feature id for the '<em><b>Inout</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_CONFIGURATION__INOUT = 0;

	/**
	 * The feature id for the '<em><b>Model</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_CONFIGURATION__MODEL = 1;

	/**
	 * The number of structural features of the '<em>Transformation Configuration</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_CONFIGURATION_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Transformation Configuration</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_CONFIGURATION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.impl.TransformationExecutionImpl <em>Transformation Execution</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.impl.TransformationExecutionImpl
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTransformationExecution()
	 * @generated
	 */
	int TRANSFORMATION_EXECUTION = 19;

	/**
	 * The feature id for the '<em><b>Configurations</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_EXECUTION__CONFIGURATIONS = 0;

	/**
	 * The feature id for the '<em><b>Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_EXECUTION__TIME = 1;

	/**
	 * The number of structural features of the '<em>Transformation Execution</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_EXECUTION_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Transformation Execution</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSFORMATION_EXECUTION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.MgM.Direction <em>Direction</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.Direction
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getDirection()
	 * @generated
	 */
	int DIRECTION = 20;

	/**
	 * The meta object id for the '<em>URI</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.URI
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getURI()
	 * @generated
	 */
	int URI = 21;


	/**
	 * The meta object id for the '<em>Timestamp</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.MgM.Timestamp
	 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTimestamp()
	 * @generated
	 */
	int TIMESTAMP = 22;


	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.Origin <em>Origin</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Origin</em>'.
	 * @see ca.magic.processenactment.MgM.Origin
	 * @generated
	 */
	EClass getOrigin();

	/**
	 * Returns the meta object for the container reference '{@link ca.magic.processenactment.MgM.Origin#getOf <em>Of</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Of</em>'.
	 * @see ca.magic.processenactment.MgM.Origin#getOf()
	 * @see #getOrigin()
	 * @generated
	 */
	EReference getOrigin_Of();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.Unknown <em>Unknown</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Unknown</em>'.
	 * @see ca.magic.processenactment.MgM.Unknown
	 * @generated
	 */
	EClass getUnknown();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.UserProvided <em>User Provided</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>User Provided</em>'.
	 * @see ca.magic.processenactment.MgM.UserProvided
	 * @generated
	 */
	EClass getUserProvided();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.Derived <em>Derived</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Derived</em>'.
	 * @see ca.magic.processenactment.MgM.Derived
	 * @generated
	 */
	EClass getDerived();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.TransformationResult <em>Transformation Result</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Transformation Result</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationResult
	 * @generated
	 */
	EClass getTransformationResult();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.MgM.TransformationResult#getTransformation <em>Transformation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Transformation</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationResult#getTransformation()
	 * @see #getTransformationResult()
	 * @generated
	 */
	EReference getTransformationResult_Transformation();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.MgM.TransformationResult#getConfiguration <em>Configuration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Configuration</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationResult#getConfiguration()
	 * @see #getTransformationResult()
	 * @generated
	 */
	EReference getTransformationResult_Configuration();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.MgM.TransformationResult#getExecution <em>Execution</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Execution</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationResult#getExecution()
	 * @see #getTransformationResult()
	 * @generated
	 */
	EReference getTransformationResult_Execution();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.Discovered <em>Discovered</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Discovered</em>'.
	 * @see ca.magic.processenactment.MgM.Discovered
	 * @generated
	 */
	EClass getDiscovered();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.Resource <em>Resource</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Resource</em>'.
	 * @see ca.magic.processenactment.MgM.Resource
	 * @generated
	 */
	EClass getResource();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.MgM.Resource#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see ca.magic.processenactment.MgM.Resource#getName()
	 * @see #getResource()
	 * @generated
	 */
	EAttribute getResource_Name();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.MgM.Resource#getUri <em>Uri</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Uri</em>'.
	 * @see ca.magic.processenactment.MgM.Resource#getUri()
	 * @see #getResource()
	 * @generated
	 */
	EAttribute getResource_Uri();

	/**
	 * Returns the meta object for the containment reference '{@link ca.magic.processenactment.MgM.Resource#getOrigin <em>Origin</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Origin</em>'.
	 * @see ca.magic.processenactment.MgM.Resource#getOrigin()
	 * @see #getResource()
	 * @generated
	 */
	EReference getResource_Origin();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.MgM.Resource#getHistory <em>History</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>History</em>'.
	 * @see ca.magic.processenactment.MgM.Resource#getHistory()
	 * @see #getResource()
	 * @generated
	 */
	EReference getResource_History();

	/**
	 * Returns the meta object for the containment reference '{@link ca.magic.processenactment.MgM.Resource#getMetadata <em>Metadata</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Metadata</em>'.
	 * @see ca.magic.processenactment.MgM.Resource#getMetadata()
	 * @see #getResource()
	 * @generated
	 */
	EReference getResource_Metadata();

	/**
	 * Returns the meta object for the container reference '{@link ca.magic.processenactment.MgM.Resource#getMegamodel <em>Megamodel</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Megamodel</em>'.
	 * @see ca.magic.processenactment.MgM.Resource#getMegamodel()
	 * @see #getResource()
	 * @generated
	 */
	EReference getResource_Megamodel();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.MgM.Resource#isExists <em>Exists</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Exists</em>'.
	 * @see ca.magic.processenactment.MgM.Resource#isExists()
	 * @see #getResource()
	 * @generated
	 */
	EAttribute getResource_Exists();

	/**
	 * Returns the meta object for the '{@link ca.magic.processenactment.MgM.Resource#clone() <em>Clone</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Clone</em>' operation.
	 * @see ca.magic.processenactment.MgM.Resource#clone()
	 * @generated
	 */
	EOperation getResource__Clone();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.MetaData <em>Meta Data</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Meta Data</em>'.
	 * @see ca.magic.processenactment.MgM.MetaData
	 * @generated
	 */
	EClass getMetaData();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.MgM.MetaData#getVersion <em>Version</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Version</em>'.
	 * @see ca.magic.processenactment.MgM.MetaData#getVersion()
	 * @see #getMetaData()
	 * @generated
	 */
	EAttribute getMetaData_Version();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.MgM.MetaData#getTimestamp <em>Timestamp</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Timestamp</em>'.
	 * @see ca.magic.processenactment.MgM.MetaData#getTimestamp()
	 * @see #getMetaData()
	 * @generated
	 */
	EAttribute getMetaData_Timestamp();

	/**
	 * Returns the meta object for the container reference '{@link ca.magic.processenactment.MgM.MetaData#getResource <em>Resource</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Resource</em>'.
	 * @see ca.magic.processenactment.MgM.MetaData#getResource()
	 * @see #getMetaData()
	 * @generated
	 */
	EReference getMetaData_Resource();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.MegaModel <em>Mega Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Mega Model</em>'.
	 * @see ca.magic.processenactment.MgM.MegaModel
	 * @generated
	 */
	EClass getMegaModel();

	/**
	 * Returns the meta object for the containment reference list '{@link ca.magic.processenactment.MgM.MegaModel#getResources <em>Resources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Resources</em>'.
	 * @see ca.magic.processenactment.MgM.MegaModel#getResources()
	 * @see #getMegaModel()
	 * @generated
	 */
	EReference getMegaModel_Resources();

	/**
	 * Returns the meta object for the containment reference list '{@link ca.magic.processenactment.MgM.MegaModel#getHistories <em>Histories</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Histories</em>'.
	 * @see ca.magic.processenactment.MgM.MegaModel#getHistories()
	 * @see #getMegaModel()
	 * @generated
	 */
	EReference getMegaModel_Histories();

	/**
	 * Returns the meta object for the '{@link ca.magic.processenactment.MgM.MegaModel#get(java.lang.String, ca.magic.processenactment.MgM.MetaData, boolean) <em>Get</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get</em>' operation.
	 * @see ca.magic.processenactment.MgM.MegaModel#get(java.lang.String, ca.magic.processenactment.MgM.MetaData, boolean)
	 * @generated
	 */
	EOperation getMegaModel__Get__String_MetaData_boolean();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.History <em>History</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>History</em>'.
	 * @see ca.magic.processenactment.MgM.History
	 * @generated
	 */
	EClass getHistory();

	/**
	 * Returns the meta object for the reference list '{@link ca.magic.processenactment.MgM.History#getVersions <em>Versions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Versions</em>'.
	 * @see ca.magic.processenactment.MgM.History#getVersions()
	 * @see #getHistory()
	 * @generated
	 */
	EReference getHistory_Versions();

	/**
	 * Returns the meta object for the container reference '{@link ca.magic.processenactment.MgM.History#getMegamodel <em>Megamodel</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Megamodel</em>'.
	 * @see ca.magic.processenactment.MgM.History#getMegamodel()
	 * @see #getHistory()
	 * @generated
	 */
	EReference getHistory_Megamodel();

	/**
	 * Returns the meta object for the '{@link ca.magic.processenactment.MgM.History#latest(boolean) <em>Latest</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Latest</em>' operation.
	 * @see ca.magic.processenactment.MgM.History#latest(boolean)
	 * @generated
	 */
	EOperation getHistory__Latest__boolean();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.Transformation <em>Transformation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Transformation</em>'.
	 * @see ca.magic.processenactment.MgM.Transformation
	 * @generated
	 */
	EClass getTransformation();

	/**
	 * Returns the meta object for the containment reference list '{@link ca.magic.processenactment.MgM.Transformation#getInouts <em>Inouts</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Inouts</em>'.
	 * @see ca.magic.processenactment.MgM.Transformation#getInouts()
	 * @see #getTransformation()
	 * @generated
	 */
	EReference getTransformation_Inouts();

	/**
	 * Returns the meta object for the containment reference list '{@link ca.magic.processenactment.MgM.Transformation#getTrace <em>Trace</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Trace</em>'.
	 * @see ca.magic.processenactment.MgM.Transformation#getTrace()
	 * @see #getTransformation()
	 * @generated
	 */
	EReference getTransformation_Trace();

	/**
	 * Returns the meta object for the '{@link ca.magic.processenactment.MgM.Transformation#execute(ca.magic.processenactment.MgM.TransformationExecution) <em>Execute</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Execute</em>' operation.
	 * @see ca.magic.processenactment.MgM.Transformation#execute(ca.magic.processenactment.MgM.TransformationExecution)
	 * @generated
	 */
	EOperation getTransformation__Execute__TransformationExecution();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.Model <em>Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Model</em>'.
	 * @see ca.magic.processenactment.MgM.Model
	 * @generated
	 */
	EClass getModel();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.MgM.Model#getConformsTo <em>Conforms To</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Conforms To</em>'.
	 * @see ca.magic.processenactment.MgM.Model#getConformsTo()
	 * @see #getModel()
	 * @generated
	 */
	EReference getModel_ConformsTo();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.UMLModel <em>UML Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>UML Model</em>'.
	 * @see ca.magic.processenactment.MgM.UMLModel
	 * @generated
	 */
	EClass getUMLModel();

	/**
	 * Returns the meta object for the reference list '{@link ca.magic.processenactment.MgM.UMLModel#getProfiles <em>Profiles</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Profiles</em>'.
	 * @see ca.magic.processenactment.MgM.UMLModel#getProfiles()
	 * @see #getUMLModel()
	 * @generated
	 */
	EReference getUMLModel_Profiles();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.MetaModel <em>Meta Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Meta Model</em>'.
	 * @see ca.magic.processenactment.MgM.MetaModel
	 * @generated
	 */
	EClass getMetaModel();

	/**
	 * Returns the meta object for the reference list '{@link ca.magic.processenactment.MgM.MetaModel#getInstances <em>Instances</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Instances</em>'.
	 * @see ca.magic.processenactment.MgM.MetaModel#getInstances()
	 * @see #getMetaModel()
	 * @generated
	 */
	EReference getMetaModel_Instances();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.Profile <em>Profile</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Profile</em>'.
	 * @see ca.magic.processenactment.MgM.Profile
	 * @generated
	 */
	EClass getProfile();

	/**
	 * Returns the meta object for the reference list '{@link ca.magic.processenactment.MgM.Profile#getProfileinstances <em>Profileinstances</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Profileinstances</em>'.
	 * @see ca.magic.processenactment.MgM.Profile#getProfileinstances()
	 * @see #getProfile()
	 * @generated
	 */
	EReference getProfile_Profileinstances();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.ProcessModel <em>Process Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Process Model</em>'.
	 * @see ca.magic.processenactment.MgM.ProcessModel
	 * @generated
	 */
	EClass getProcessModel();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.MgM.ProcessModel#getWeave <em>Weave</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Weave</em>'.
	 * @see ca.magic.processenactment.MgM.ProcessModel#getWeave()
	 * @see #getProcessModel()
	 * @generated
	 */
	EReference getProcessModel_Weave();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.WeavingModel <em>Weaving Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Weaving Model</em>'.
	 * @see ca.magic.processenactment.MgM.WeavingModel
	 * @generated
	 */
	EClass getWeavingModel();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.TransformationInOut <em>Transformation In Out</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Transformation In Out</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationInOut
	 * @generated
	 */
	EClass getTransformationInOut();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.MgM.TransformationInOut#getReference <em>Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Reference</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationInOut#getReference()
	 * @see #getTransformationInOut()
	 * @generated
	 */
	EAttribute getTransformationInOut_Reference();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.MgM.TransformationInOut#getMetamodelReference <em>Metamodel Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Metamodel Reference</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationInOut#getMetamodelReference()
	 * @see #getTransformationInOut()
	 * @generated
	 */
	EAttribute getTransformationInOut_MetamodelReference();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.MgM.TransformationInOut#getDirection <em>Direction</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Direction</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationInOut#getDirection()
	 * @see #getTransformationInOut()
	 * @generated
	 */
	EAttribute getTransformationInOut_Direction();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.MgM.TransformationInOut#getMetamodel <em>Metamodel</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Metamodel</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationInOut#getMetamodel()
	 * @see #getTransformationInOut()
	 * @generated
	 */
	EReference getTransformationInOut_Metamodel();

	/**
	 * Returns the meta object for the reference list '{@link ca.magic.processenactment.MgM.TransformationInOut#getProfiles <em>Profiles</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Profiles</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationInOut#getProfiles()
	 * @see #getTransformationInOut()
	 * @generated
	 */
	EReference getTransformationInOut_Profiles();

	/**
	 * Returns the meta object for the container reference '{@link ca.magic.processenactment.MgM.TransformationInOut#getTransformation <em>Transformation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Transformation</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationInOut#getTransformation()
	 * @see #getTransformationInOut()
	 * @generated
	 */
	EReference getTransformationInOut_Transformation();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.TransformationConfiguration <em>Transformation Configuration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Transformation Configuration</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationConfiguration
	 * @generated
	 */
	EClass getTransformationConfiguration();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.MgM.TransformationConfiguration#getInout <em>Inout</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Inout</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationConfiguration#getInout()
	 * @see #getTransformationConfiguration()
	 * @generated
	 */
	EReference getTransformationConfiguration_Inout();

	/**
	 * Returns the meta object for the reference '{@link ca.magic.processenactment.MgM.TransformationConfiguration#getModel <em>Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Model</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationConfiguration#getModel()
	 * @see #getTransformationConfiguration()
	 * @generated
	 */
	EReference getTransformationConfiguration_Model();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.MgM.TransformationExecution <em>Transformation Execution</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Transformation Execution</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationExecution
	 * @generated
	 */
	EClass getTransformationExecution();

	/**
	 * Returns the meta object for the containment reference list '{@link ca.magic.processenactment.MgM.TransformationExecution#getConfigurations <em>Configurations</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Configurations</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationExecution#getConfigurations()
	 * @see #getTransformationExecution()
	 * @generated
	 */
	EReference getTransformationExecution_Configurations();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.MgM.TransformationExecution#getTime <em>Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Time</em>'.
	 * @see ca.magic.processenactment.MgM.TransformationExecution#getTime()
	 * @see #getTransformationExecution()
	 * @generated
	 */
	EAttribute getTransformationExecution_Time();

	/**
	 * Returns the meta object for enum '{@link ca.magic.processenactment.MgM.Direction <em>Direction</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Direction</em>'.
	 * @see ca.magic.processenactment.MgM.Direction
	 * @generated
	 */
	EEnum getDirection();

	/**
	 * Returns the meta object for data type '{@link org.eclipse.emf.common.util.URI <em>URI</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for data type '<em>URI</em>'.
	 * @see org.eclipse.emf.common.util.URI
	 * @model instanceClass="org.eclipse.emf.common.util.URI"
	 * @generated
	 */
	EDataType getURI();

	/**
	 * Returns the meta object for data type '{@link ca.magic.processenactment.MgM.Timestamp <em>Timestamp</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for data type '<em>Timestamp</em>'.
	 * @see ca.magic.processenactment.MgM.Timestamp
	 * @model instanceClass="ca.magic.processenactment.MgM.Timestamp"
	 * @generated
	 */
	EDataType getTimestamp();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	MgMFactory getMgMFactory();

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
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.OriginImpl <em>Origin</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.OriginImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getOrigin()
		 * @generated
		 */
		EClass ORIGIN = eINSTANCE.getOrigin();

		/**
		 * The meta object literal for the '<em><b>Of</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ORIGIN__OF = eINSTANCE.getOrigin_Of();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.UnknownImpl <em>Unknown</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.UnknownImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getUnknown()
		 * @generated
		 */
		EClass UNKNOWN = eINSTANCE.getUnknown();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.UserProvidedImpl <em>User Provided</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.UserProvidedImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getUserProvided()
		 * @generated
		 */
		EClass USER_PROVIDED = eINSTANCE.getUserProvided();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.DerivedImpl <em>Derived</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.DerivedImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getDerived()
		 * @generated
		 */
		EClass DERIVED = eINSTANCE.getDerived();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.TransformationResultImpl <em>Transformation Result</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.TransformationResultImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTransformationResult()
		 * @generated
		 */
		EClass TRANSFORMATION_RESULT = eINSTANCE.getTransformationResult();

		/**
		 * The meta object literal for the '<em><b>Transformation</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSFORMATION_RESULT__TRANSFORMATION = eINSTANCE.getTransformationResult_Transformation();

		/**
		 * The meta object literal for the '<em><b>Configuration</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSFORMATION_RESULT__CONFIGURATION = eINSTANCE.getTransformationResult_Configuration();

		/**
		 * The meta object literal for the '<em><b>Execution</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSFORMATION_RESULT__EXECUTION = eINSTANCE.getTransformationResult_Execution();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.DiscoveredImpl <em>Discovered</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.DiscoveredImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getDiscovered()
		 * @generated
		 */
		EClass DISCOVERED = eINSTANCE.getDiscovered();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.ResourceImpl <em>Resource</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.ResourceImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getResource()
		 * @generated
		 */
		EClass RESOURCE = eINSTANCE.getResource();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE__NAME = eINSTANCE.getResource_Name();

		/**
		 * The meta object literal for the '<em><b>Uri</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE__URI = eINSTANCE.getResource_Uri();

		/**
		 * The meta object literal for the '<em><b>Origin</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RESOURCE__ORIGIN = eINSTANCE.getResource_Origin();

		/**
		 * The meta object literal for the '<em><b>History</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RESOURCE__HISTORY = eINSTANCE.getResource_History();

		/**
		 * The meta object literal for the '<em><b>Metadata</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RESOURCE__METADATA = eINSTANCE.getResource_Metadata();

		/**
		 * The meta object literal for the '<em><b>Megamodel</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RESOURCE__MEGAMODEL = eINSTANCE.getResource_Megamodel();

		/**
		 * The meta object literal for the '<em><b>Exists</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE__EXISTS = eINSTANCE.getResource_Exists();

		/**
		 * The meta object literal for the '<em><b>Clone</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation RESOURCE___CLONE = eINSTANCE.getResource__Clone();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.MetaDataImpl <em>Meta Data</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.MetaDataImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getMetaData()
		 * @generated
		 */
		EClass META_DATA = eINSTANCE.getMetaData();

		/**
		 * The meta object literal for the '<em><b>Version</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute META_DATA__VERSION = eINSTANCE.getMetaData_Version();

		/**
		 * The meta object literal for the '<em><b>Timestamp</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute META_DATA__TIMESTAMP = eINSTANCE.getMetaData_Timestamp();

		/**
		 * The meta object literal for the '<em><b>Resource</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference META_DATA__RESOURCE = eINSTANCE.getMetaData_Resource();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.MegaModelImpl <em>Mega Model</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.MegaModelImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getMegaModel()
		 * @generated
		 */
		EClass MEGA_MODEL = eINSTANCE.getMegaModel();

		/**
		 * The meta object literal for the '<em><b>Resources</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MEGA_MODEL__RESOURCES = eINSTANCE.getMegaModel_Resources();

		/**
		 * The meta object literal for the '<em><b>Histories</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MEGA_MODEL__HISTORIES = eINSTANCE.getMegaModel_Histories();

		/**
		 * The meta object literal for the '<em><b>Get</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MEGA_MODEL___GET__STRING_METADATA_BOOLEAN = eINSTANCE.getMegaModel__Get__String_MetaData_boolean();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.HistoryImpl <em>History</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.HistoryImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getHistory()
		 * @generated
		 */
		EClass HISTORY = eINSTANCE.getHistory();

		/**
		 * The meta object literal for the '<em><b>Versions</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference HISTORY__VERSIONS = eINSTANCE.getHistory_Versions();

		/**
		 * The meta object literal for the '<em><b>Megamodel</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference HISTORY__MEGAMODEL = eINSTANCE.getHistory_Megamodel();

		/**
		 * The meta object literal for the '<em><b>Latest</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation HISTORY___LATEST__BOOLEAN = eINSTANCE.getHistory__Latest__boolean();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.TransformationImpl <em>Transformation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.TransformationImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTransformation()
		 * @generated
		 */
		EClass TRANSFORMATION = eINSTANCE.getTransformation();

		/**
		 * The meta object literal for the '<em><b>Inouts</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSFORMATION__INOUTS = eINSTANCE.getTransformation_Inouts();

		/**
		 * The meta object literal for the '<em><b>Trace</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSFORMATION__TRACE = eINSTANCE.getTransformation_Trace();

		/**
		 * The meta object literal for the '<em><b>Execute</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TRANSFORMATION___EXECUTE__TRANSFORMATIONEXECUTION = eINSTANCE.getTransformation__Execute__TransformationExecution();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.ModelImpl <em>Model</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.ModelImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getModel()
		 * @generated
		 */
		EClass MODEL = eINSTANCE.getModel();

		/**
		 * The meta object literal for the '<em><b>Conforms To</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MODEL__CONFORMS_TO = eINSTANCE.getModel_ConformsTo();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.UMLModelImpl <em>UML Model</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.UMLModelImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getUMLModel()
		 * @generated
		 */
		EClass UML_MODEL = eINSTANCE.getUMLModel();

		/**
		 * The meta object literal for the '<em><b>Profiles</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference UML_MODEL__PROFILES = eINSTANCE.getUMLModel_Profiles();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.MetaModelImpl <em>Meta Model</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.MetaModelImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getMetaModel()
		 * @generated
		 */
		EClass META_MODEL = eINSTANCE.getMetaModel();

		/**
		 * The meta object literal for the '<em><b>Instances</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference META_MODEL__INSTANCES = eINSTANCE.getMetaModel_Instances();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.ProfileImpl <em>Profile</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.ProfileImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getProfile()
		 * @generated
		 */
		EClass PROFILE = eINSTANCE.getProfile();

		/**
		 * The meta object literal for the '<em><b>Profileinstances</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PROFILE__PROFILEINSTANCES = eINSTANCE.getProfile_Profileinstances();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.ProcessModelImpl <em>Process Model</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.ProcessModelImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getProcessModel()
		 * @generated
		 */
		EClass PROCESS_MODEL = eINSTANCE.getProcessModel();

		/**
		 * The meta object literal for the '<em><b>Weave</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PROCESS_MODEL__WEAVE = eINSTANCE.getProcessModel_Weave();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.WeavingModelImpl <em>Weaving Model</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.WeavingModelImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getWeavingModel()
		 * @generated
		 */
		EClass WEAVING_MODEL = eINSTANCE.getWeavingModel();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.TransformationInOutImpl <em>Transformation In Out</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.TransformationInOutImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTransformationInOut()
		 * @generated
		 */
		EClass TRANSFORMATION_IN_OUT = eINSTANCE.getTransformationInOut();

		/**
		 * The meta object literal for the '<em><b>Reference</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TRANSFORMATION_IN_OUT__REFERENCE = eINSTANCE.getTransformationInOut_Reference();

		/**
		 * The meta object literal for the '<em><b>Metamodel Reference</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TRANSFORMATION_IN_OUT__METAMODEL_REFERENCE = eINSTANCE.getTransformationInOut_MetamodelReference();

		/**
		 * The meta object literal for the '<em><b>Direction</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TRANSFORMATION_IN_OUT__DIRECTION = eINSTANCE.getTransformationInOut_Direction();

		/**
		 * The meta object literal for the '<em><b>Metamodel</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSFORMATION_IN_OUT__METAMODEL = eINSTANCE.getTransformationInOut_Metamodel();

		/**
		 * The meta object literal for the '<em><b>Profiles</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSFORMATION_IN_OUT__PROFILES = eINSTANCE.getTransformationInOut_Profiles();

		/**
		 * The meta object literal for the '<em><b>Transformation</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSFORMATION_IN_OUT__TRANSFORMATION = eINSTANCE.getTransformationInOut_Transformation();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.TransformationConfigurationImpl <em>Transformation Configuration</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.TransformationConfigurationImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTransformationConfiguration()
		 * @generated
		 */
		EClass TRANSFORMATION_CONFIGURATION = eINSTANCE.getTransformationConfiguration();

		/**
		 * The meta object literal for the '<em><b>Inout</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSFORMATION_CONFIGURATION__INOUT = eINSTANCE.getTransformationConfiguration_Inout();

		/**
		 * The meta object literal for the '<em><b>Model</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSFORMATION_CONFIGURATION__MODEL = eINSTANCE.getTransformationConfiguration_Model();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.impl.TransformationExecutionImpl <em>Transformation Execution</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.impl.TransformationExecutionImpl
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTransformationExecution()
		 * @generated
		 */
		EClass TRANSFORMATION_EXECUTION = eINSTANCE.getTransformationExecution();

		/**
		 * The meta object literal for the '<em><b>Configurations</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSFORMATION_EXECUTION__CONFIGURATIONS = eINSTANCE.getTransformationExecution_Configurations();

		/**
		 * The meta object literal for the '<em><b>Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TRANSFORMATION_EXECUTION__TIME = eINSTANCE.getTransformationExecution_Time();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.MgM.Direction <em>Direction</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.Direction
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getDirection()
		 * @generated
		 */
		EEnum DIRECTION = eINSTANCE.getDirection();

		/**
		 * The meta object literal for the '<em>URI</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.emf.common.util.URI
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getURI()
		 * @generated
		 */
		EDataType URI = eINSTANCE.getURI();

		/**
		 * The meta object literal for the '<em>Timestamp</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.MgM.Timestamp
		 * @see ca.magic.processenactment.MgM.impl.MgMPackageImpl#getTimestamp()
		 * @generated
		 */
		EDataType TIMESTAMP = eINSTANCE.getTimestamp();

	}

} //MgMPackage
