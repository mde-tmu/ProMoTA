/**
 */
package ca.magic.processenactment.process;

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
 * @see ca.magic.processenactment.process.ProcessFactory
 * @model kind="package"
 * @generated
 */
public interface ProcessPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "process";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.magic.ca/ProcessEnactment/Process";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "process";
	
	/**
	 * The package model file extension.
	 * @generated NOT
	 */
	String eFILE_EXTENSION = "process";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ProcessPackage eINSTANCE = ca.magic.processenactment.process.impl.ProcessPackageImpl.init();

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.process.impl.ProcessImpl <em>Process</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.process.impl.ProcessImpl
	 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getProcess()
	 * @generated
	 */
	int PROCESS = 0;

	/**
	 * The feature id for the '<em><b>Command</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS__COMMAND = 0;

	/**
	 * The feature id for the '<em><b>Parameters</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS__PARAMETERS = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS__NAME = 2;

	/**
	 * The number of structural features of the '<em>Process</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>Compose</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS___COMPOSE = 0;

	/**
	 * The number of operations of the '<em>Process</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROCESS_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.process.impl.ParameterImpl <em>Parameter</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.process.impl.ParameterImpl
	 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getParameter()
	 * @generated
	 */
	int PARAMETER = 1;

	/**
	 * The feature id for the '<em><b>Process</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAMETER__PROCESS = 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAMETER__VALUE = 1;

	/**
	 * The number of structural features of the '<em>Parameter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAMETER_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Compose</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAMETER___COMPOSE = 0;

	/**
	 * The number of operations of the '<em>Parameter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAMETER_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.process.impl.OrderedParameterImpl <em>Ordered Parameter</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.process.impl.OrderedParameterImpl
	 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getOrderedParameter()
	 * @generated
	 */
	int ORDERED_PARAMETER = 2;

	/**
	 * The feature id for the '<em><b>Process</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ORDERED_PARAMETER__PROCESS = PARAMETER__PROCESS;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ORDERED_PARAMETER__VALUE = PARAMETER__VALUE;

	/**
	 * The feature id for the '<em><b>Order</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ORDERED_PARAMETER__ORDER = PARAMETER_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Ordered Parameter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ORDERED_PARAMETER_FEATURE_COUNT = PARAMETER_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Compose</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ORDERED_PARAMETER___COMPOSE = PARAMETER___COMPOSE;

	/**
	 * The number of operations of the '<em>Ordered Parameter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ORDERED_PARAMETER_OPERATION_COUNT = PARAMETER_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.process.impl.KeyedParameterImpl <em>Keyed Parameter</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.process.impl.KeyedParameterImpl
	 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getKeyedParameter()
	 * @generated
	 */
	int KEYED_PARAMETER = 3;

	/**
	 * The feature id for the '<em><b>Process</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYED_PARAMETER__PROCESS = PARAMETER__PROCESS;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYED_PARAMETER__VALUE = PARAMETER__VALUE;

	/**
	 * The feature id for the '<em><b>Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYED_PARAMETER__KEY = PARAMETER_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Separator</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYED_PARAMETER__SEPARATOR = PARAMETER_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Keyed Parameter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYED_PARAMETER_FEATURE_COUNT = PARAMETER_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Compose</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYED_PARAMETER___COMPOSE = PARAMETER___COMPOSE;

	/**
	 * The number of operations of the '<em>Keyed Parameter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYED_PARAMETER_OPERATION_COUNT = PARAMETER_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.process.impl.ValueImpl <em>Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.process.impl.ValueImpl
	 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getValue()
	 * @generated
	 */
	int VALUE = 4;

	/**
	 * The number of structural features of the '<em>Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VALUE_FEATURE_COUNT = 0;

	/**
	 * The operation id for the '<em>Value</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VALUE___VALUE = 0;

	/**
	 * The number of operations of the '<em>Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VALUE_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.process.impl.FixedValueImpl <em>Fixed Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.process.impl.FixedValueImpl
	 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getFixedValue()
	 * @generated
	 */
	int FIXED_VALUE = 5;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FIXED_VALUE__VALUE = VALUE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Fixed Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FIXED_VALUE_FEATURE_COUNT = VALUE_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Value</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FIXED_VALUE___VALUE = VALUE___VALUE;

	/**
	 * The number of operations of the '<em>Fixed Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FIXED_VALUE_OPERATION_COUNT = VALUE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.process.impl.ModelValueImpl <em>Model Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.process.impl.ModelValueImpl
	 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getModelValue()
	 * @generated
	 */
	int MODEL_VALUE = 6;

	/**
	 * The feature id for the '<em><b>Model Reference</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_VALUE__MODEL_REFERENCE = VALUE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_VALUE__MODEL = VALUE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Meta Model Reference</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_VALUE__META_MODEL_REFERENCE = VALUE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Meta Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_VALUE__META_MODEL = VALUE_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Direction</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_VALUE__DIRECTION = VALUE_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Model Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_VALUE_FEATURE_COUNT = VALUE_FEATURE_COUNT + 5;

	/**
	 * The operation id for the '<em>Value</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_VALUE___VALUE = VALUE___VALUE;

	/**
	 * The number of operations of the '<em>Model Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_VALUE_OPERATION_COUNT = VALUE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.magic.processenactment.process.Direction <em>Direction</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.process.Direction
	 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getDirection()
	 * @generated
	 */
	int DIRECTION = 7;

	/**
	 * The meta object id for the '<em>URI</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.URI
	 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getURI()
	 * @generated
	 */
	int URI = 8;

	/**
	 * The meta object id for the '<em>Composition Exception</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.magic.processenactment.process.CompositionException
	 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getCompositionException()
	 * @generated
	 */
	int COMPOSITION_EXCEPTION = 9;


	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.process.Process <em>Process</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Process</em>'.
	 * @see ca.magic.processenactment.process.Process
	 * @generated
	 */
	EClass getProcess();

	/**
	 * Returns the meta object for the attribute list '{@link ca.magic.processenactment.process.Process#getCommand <em>Command</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Command</em>'.
	 * @see ca.magic.processenactment.process.Process#getCommand()
	 * @see #getProcess()
	 * @generated
	 */
	EAttribute getProcess_Command();

	/**
	 * Returns the meta object for the containment reference list '{@link ca.magic.processenactment.process.Process#getParameters <em>Parameters</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Parameters</em>'.
	 * @see ca.magic.processenactment.process.Process#getParameters()
	 * @see #getProcess()
	 * @generated
	 */
	EReference getProcess_Parameters();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.process.Process#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see ca.magic.processenactment.process.Process#getName()
	 * @see #getProcess()
	 * @generated
	 */
	EAttribute getProcess_Name();

	/**
	 * Returns the meta object for the '{@link ca.magic.processenactment.process.Process#compose() <em>Compose</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Compose</em>' operation.
	 * @see ca.magic.processenactment.process.Process#compose()
	 * @generated
	 */
	EOperation getProcess__Compose();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.process.Parameter <em>Parameter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Parameter</em>'.
	 * @see ca.magic.processenactment.process.Parameter
	 * @generated
	 */
	EClass getParameter();

	/**
	 * Returns the meta object for the container reference '{@link ca.magic.processenactment.process.Parameter#getProcess <em>Process</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Process</em>'.
	 * @see ca.magic.processenactment.process.Parameter#getProcess()
	 * @see #getParameter()
	 * @generated
	 */
	EReference getParameter_Process();

	/**
	 * Returns the meta object for the containment reference '{@link ca.magic.processenactment.process.Parameter#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see ca.magic.processenactment.process.Parameter#getValue()
	 * @see #getParameter()
	 * @generated
	 */
	EReference getParameter_Value();

	/**
	 * Returns the meta object for the '{@link ca.magic.processenactment.process.Parameter#compose() <em>Compose</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Compose</em>' operation.
	 * @see ca.magic.processenactment.process.Parameter#compose()
	 * @generated
	 */
	EOperation getParameter__Compose();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.process.OrderedParameter <em>Ordered Parameter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Ordered Parameter</em>'.
	 * @see ca.magic.processenactment.process.OrderedParameter
	 * @generated
	 */
	EClass getOrderedParameter();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.process.OrderedParameter#getOrder <em>Order</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Order</em>'.
	 * @see ca.magic.processenactment.process.OrderedParameter#getOrder()
	 * @see #getOrderedParameter()
	 * @generated
	 */
	EAttribute getOrderedParameter_Order();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.process.KeyedParameter <em>Keyed Parameter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Keyed Parameter</em>'.
	 * @see ca.magic.processenactment.process.KeyedParameter
	 * @generated
	 */
	EClass getKeyedParameter();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.process.KeyedParameter#getKey <em>Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Key</em>'.
	 * @see ca.magic.processenactment.process.KeyedParameter#getKey()
	 * @see #getKeyedParameter()
	 * @generated
	 */
	EAttribute getKeyedParameter_Key();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.process.KeyedParameter#getSeparator <em>Separator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Separator</em>'.
	 * @see ca.magic.processenactment.process.KeyedParameter#getSeparator()
	 * @see #getKeyedParameter()
	 * @generated
	 */
	EAttribute getKeyedParameter_Separator();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.process.Value <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Value</em>'.
	 * @see ca.magic.processenactment.process.Value
	 * @generated
	 */
	EClass getValue();

	/**
	 * Returns the meta object for the '{@link ca.magic.processenactment.process.Value#value() <em>Value</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Value</em>' operation.
	 * @see ca.magic.processenactment.process.Value#value()
	 * @generated
	 */
	EOperation getValue__Value();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.process.FixedValue <em>Fixed Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Fixed Value</em>'.
	 * @see ca.magic.processenactment.process.FixedValue
	 * @generated
	 */
	EClass getFixedValue();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.process.FixedValue#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see ca.magic.processenactment.process.FixedValue#getValue()
	 * @see #getFixedValue()
	 * @generated
	 */
	EAttribute getFixedValue_Value();

	/**
	 * Returns the meta object for class '{@link ca.magic.processenactment.process.ModelValue <em>Model Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Model Value</em>'.
	 * @see ca.magic.processenactment.process.ModelValue
	 * @generated
	 */
	EClass getModelValue();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.process.ModelValue#getModelReference <em>Model Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Model Reference</em>'.
	 * @see ca.magic.processenactment.process.ModelValue#getModelReference()
	 * @see #getModelValue()
	 * @generated
	 */
	EAttribute getModelValue_ModelReference();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.process.ModelValue#getModel <em>Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Model</em>'.
	 * @see ca.magic.processenactment.process.ModelValue#getModel()
	 * @see #getModelValue()
	 * @generated
	 */
	EAttribute getModelValue_Model();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.process.ModelValue#getMetaModelReference <em>Meta Model Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Meta Model Reference</em>'.
	 * @see ca.magic.processenactment.process.ModelValue#getMetaModelReference()
	 * @see #getModelValue()
	 * @generated
	 */
	EAttribute getModelValue_MetaModelReference();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.process.ModelValue#getMetaModel <em>Meta Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Meta Model</em>'.
	 * @see ca.magic.processenactment.process.ModelValue#getMetaModel()
	 * @see #getModelValue()
	 * @generated
	 */
	EAttribute getModelValue_MetaModel();

	/**
	 * Returns the meta object for the attribute '{@link ca.magic.processenactment.process.ModelValue#getDirection <em>Direction</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Direction</em>'.
	 * @see ca.magic.processenactment.process.ModelValue#getDirection()
	 * @see #getModelValue()
	 * @generated
	 */
	EAttribute getModelValue_Direction();

	/**
	 * Returns the meta object for enum '{@link ca.magic.processenactment.process.Direction <em>Direction</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Direction</em>'.
	 * @see ca.magic.processenactment.process.Direction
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
	 * Returns the meta object for data type '{@link ca.magic.processenactment.process.CompositionException <em>Composition Exception</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for data type '<em>Composition Exception</em>'.
	 * @see ca.magic.processenactment.process.CompositionException
	 * @model instanceClass="ca.magic.processenactment.process.CompositionException"
	 * @generated
	 */
	EDataType getCompositionException();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ProcessFactory getProcessFactory();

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
		 * The meta object literal for the '{@link ca.magic.processenactment.process.impl.ProcessImpl <em>Process</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.process.impl.ProcessImpl
		 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getProcess()
		 * @generated
		 */
		EClass PROCESS = eINSTANCE.getProcess();

		/**
		 * The meta object literal for the '<em><b>Command</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PROCESS__COMMAND = eINSTANCE.getProcess_Command();

		/**
		 * The meta object literal for the '<em><b>Parameters</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PROCESS__PARAMETERS = eINSTANCE.getProcess_Parameters();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PROCESS__NAME = eINSTANCE.getProcess_Name();

		/**
		 * The meta object literal for the '<em><b>Compose</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation PROCESS___COMPOSE = eINSTANCE.getProcess__Compose();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.process.impl.ParameterImpl <em>Parameter</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.process.impl.ParameterImpl
		 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getParameter()
		 * @generated
		 */
		EClass PARAMETER = eINSTANCE.getParameter();

		/**
		 * The meta object literal for the '<em><b>Process</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PARAMETER__PROCESS = eINSTANCE.getParameter_Process();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PARAMETER__VALUE = eINSTANCE.getParameter_Value();

		/**
		 * The meta object literal for the '<em><b>Compose</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation PARAMETER___COMPOSE = eINSTANCE.getParameter__Compose();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.process.impl.OrderedParameterImpl <em>Ordered Parameter</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.process.impl.OrderedParameterImpl
		 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getOrderedParameter()
		 * @generated
		 */
		EClass ORDERED_PARAMETER = eINSTANCE.getOrderedParameter();

		/**
		 * The meta object literal for the '<em><b>Order</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ORDERED_PARAMETER__ORDER = eINSTANCE.getOrderedParameter_Order();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.process.impl.KeyedParameterImpl <em>Keyed Parameter</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.process.impl.KeyedParameterImpl
		 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getKeyedParameter()
		 * @generated
		 */
		EClass KEYED_PARAMETER = eINSTANCE.getKeyedParameter();

		/**
		 * The meta object literal for the '<em><b>Key</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute KEYED_PARAMETER__KEY = eINSTANCE.getKeyedParameter_Key();

		/**
		 * The meta object literal for the '<em><b>Separator</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute KEYED_PARAMETER__SEPARATOR = eINSTANCE.getKeyedParameter_Separator();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.process.impl.ValueImpl <em>Value</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.process.impl.ValueImpl
		 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getValue()
		 * @generated
		 */
		EClass VALUE = eINSTANCE.getValue();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation VALUE___VALUE = eINSTANCE.getValue__Value();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.process.impl.FixedValueImpl <em>Fixed Value</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.process.impl.FixedValueImpl
		 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getFixedValue()
		 * @generated
		 */
		EClass FIXED_VALUE = eINSTANCE.getFixedValue();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute FIXED_VALUE__VALUE = eINSTANCE.getFixedValue_Value();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.process.impl.ModelValueImpl <em>Model Value</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.process.impl.ModelValueImpl
		 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getModelValue()
		 * @generated
		 */
		EClass MODEL_VALUE = eINSTANCE.getModelValue();

		/**
		 * The meta object literal for the '<em><b>Model Reference</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_VALUE__MODEL_REFERENCE = eINSTANCE.getModelValue_ModelReference();

		/**
		 * The meta object literal for the '<em><b>Model</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_VALUE__MODEL = eINSTANCE.getModelValue_Model();

		/**
		 * The meta object literal for the '<em><b>Meta Model Reference</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_VALUE__META_MODEL_REFERENCE = eINSTANCE.getModelValue_MetaModelReference();

		/**
		 * The meta object literal for the '<em><b>Meta Model</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_VALUE__META_MODEL = eINSTANCE.getModelValue_MetaModel();

		/**
		 * The meta object literal for the '<em><b>Direction</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_VALUE__DIRECTION = eINSTANCE.getModelValue_Direction();

		/**
		 * The meta object literal for the '{@link ca.magic.processenactment.process.Direction <em>Direction</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.process.Direction
		 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getDirection()
		 * @generated
		 */
		EEnum DIRECTION = eINSTANCE.getDirection();

		/**
		 * The meta object literal for the '<em>URI</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.emf.common.util.URI
		 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getURI()
		 * @generated
		 */
		EDataType URI = eINSTANCE.getURI();

		/**
		 * The meta object literal for the '<em>Composition Exception</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.magic.processenactment.process.CompositionException
		 * @see ca.magic.processenactment.process.impl.ProcessPackageImpl#getCompositionException()
		 * @generated
		 */
		EDataType COMPOSITION_EXCEPTION = eINSTANCE.getCompositionException();

	}

} //ProcessPackage
