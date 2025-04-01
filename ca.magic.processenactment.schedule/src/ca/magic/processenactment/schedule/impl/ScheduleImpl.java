/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 */
package ca.magic.processenactment.schedule.impl;

import ca.magic.processenactment.schedule.Action;
import ca.magic.processenactment.schedule.Condition;
import ca.magic.processenactment.schedule.Decision;
import ca.magic.processenactment.schedule.EObjectParameterValue;
import ca.magic.processenactment.schedule.Fork;
import ca.magic.processenactment.schedule.Join;
import ca.magic.processenactment.schedule.Merge;
import ca.magic.processenactment.schedule.Node;
import ca.magic.processenactment.schedule.Parameter;
import ca.magic.processenactment.schedule.ReferenceParameterValue;
import ca.magic.processenactment.schedule.Schedule;
import ca.magic.processenactment.schedule.ScheduleFactory;
import ca.magic.processenactment.schedule.SchedulePackage;
import ca.magic.processenactment.schedule.StringParameterValue;
import ca.magic.processenactment.schedule.URIParameterValue;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.InternalEList;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Schedule</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link ca.magic.processenactment.schedule.impl.ScheduleImpl#getNodes <em>Nodes</em>}</li>
 *   <li>{@link ca.magic.processenactment.schedule.impl.ScheduleImpl#getParameters <em>Parameters</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ScheduleImpl extends MinimalEObjectImpl.Container implements Schedule {
	/**
	 * The cached value of the '{@link #getNodes() <em>Nodes</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNodes()
	 * @generated
	 * @ordered
	 */
	protected EList<Node> nodes;

	/**
	 * The cached value of the '{@link #getParameters() <em>Parameters</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getParameters()
	 * @generated
	 * @ordered
	 */
	protected EList<Parameter> parameters;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ScheduleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SchedulePackage.Literals.SCHEDULE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Node> getNodes() {
		if (nodes == null) {
			nodes = new EObjectContainmentWithInverseEList<Node>(Node.class, this, SchedulePackage.SCHEDULE__NODES, SchedulePackage.NODE__SCHEDULE);
		}
		return nodes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Parameter> getParameters() {
		if (parameters == null) {
			parameters = new EObjectContainmentEList<Parameter>(Parameter.class, this, SchedulePackage.SCHEDULE__PARAMETERS);
		}
		return parameters;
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
			case SchedulePackage.SCHEDULE__NODES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getNodes()).basicAdd(otherEnd, msgs);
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
			case SchedulePackage.SCHEDULE__NODES:
				return ((InternalEList<?>)getNodes()).basicRemove(otherEnd, msgs);
			case SchedulePackage.SCHEDULE__PARAMETERS:
				return ((InternalEList<?>)getParameters()).basicRemove(otherEnd, msgs);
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
			case SchedulePackage.SCHEDULE__NODES:
				return getNodes();
			case SchedulePackage.SCHEDULE__PARAMETERS:
				return getParameters();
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
			case SchedulePackage.SCHEDULE__NODES:
				getNodes().clear();
				getNodes().addAll((Collection<? extends Node>)newValue);
				return;
			case SchedulePackage.SCHEDULE__PARAMETERS:
				getParameters().clear();
				getParameters().addAll((Collection<? extends Parameter>)newValue);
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
			case SchedulePackage.SCHEDULE__NODES:
				getNodes().clear();
				return;
			case SchedulePackage.SCHEDULE__PARAMETERS:
				getParameters().clear();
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
			case SchedulePackage.SCHEDULE__NODES:
				return nodes != null && !nodes.isEmpty();
			case SchedulePackage.SCHEDULE__PARAMETERS:
				return parameters != null && !parameters.isEmpty();
		}
		return super.eIsSet(featureID);
	}
	
	/**
	 * Get the nodes considered as initial (that is, with 0 previous nodes).
	 * @return the list of initial nodes
	 * @generated NOT
	 */
	@Override
	public Collection<Node> getInitialNodes() {
		Set<Node> result = new HashSet<>();
		for (Node n : getNodes()) {
			if (n.getPrevious().isEmpty())
				result.add(n);
		}
		return result;
	}
	
	/**
	 * Utility functions for creating schedule element.
	 * @generated NOT
	 */
	@Override
	public Action newAction(String handler) {
		Action act = ScheduleFactory.eINSTANCE.createAction();
		act.setSchedule(this);
		act.setComplete(false);
		act.setProcessing(false);
		act.setHandlerClass(handler);
		return act;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public Fork newFork() {
		Fork fork = ScheduleFactory.eINSTANCE.createFork();
		fork.setSchedule(this);
		return fork;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public Join newJoin() {
		Join join = ScheduleFactory.eINSTANCE.createJoin();
		join.setSchedule(this);
		return join;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public Decision newDecision(Condition condition) {
		Decision dec = ScheduleFactory.eINSTANCE.createDecision();
		dec.setSchedule(this);
		dec.setCondition(condition);
		return dec;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public Merge newMerge() {
		Merge merge = ScheduleFactory.eINSTANCE.createMerge();
		merge.setSchedule(this);
		return merge;
	}
	
	/**
	 * @generated NOT
	 */
	@Override
	public Parameter addParameter(String key, Object value) {
		Parameter param = ScheduleFactory.eINSTANCE.createParameter();
		param.setKey(key);
		
		if (value instanceof URI) {
			URIParameterValue upv = ScheduleFactory.eINSTANCE.createURIParameterValue();
			upv.setValue((URI)value);
			param.setValue(upv);
		} else if (value instanceof EObject) {
			EObjectParameterValue epv = ScheduleFactory.eINSTANCE.createEObjectParameterValue();
			epv.setValue((EObject)value);
			param.setValue(epv);
		} else if (value instanceof Parameter) {
			ReferenceParameterValue rpv = ScheduleFactory.eINSTANCE.createReferenceParameterValue();
			rpv.setReference((Parameter)value);
			param.setValue(rpv);
		} else {
			StringParameterValue spv = ScheduleFactory.eINSTANCE.createStringParameterValue();
			if (value instanceof String)
				spv.setValue((String)value);
			else
				spv.setValue("<undef>");
			param.setValue(spv);
		}
		
		getParameters().add(param);
		return param;
	}

	@Override
	public void save(File file) throws IOException {
		org.eclipse.emf.ecore.resource.Resource.Factory.Registry reg = org.eclipse.emf.ecore.resource.Resource.Factory.Registry.INSTANCE;
		Map<String, Object> m = reg.getExtensionToFactoryMap();
        m.put(SchedulePackage.FILE_EXTENSION, new XMIResourceFactoryImpl());
        
        ResourceSet resourceSet = new ResourceSetImpl();
		
		URI uri = URI.createFileURI(file.getAbsolutePath());
		org.eclipse.emf.ecore.resource.Resource rsc = resourceSet.createResource(uri);
		rsc.getContents().add(this);
		rsc.save(Collections.EMPTY_MAP);
	}
	
	@Override
	public String toDebugString() {
		return "Schedule";
	}

} //ScheduleImpl
