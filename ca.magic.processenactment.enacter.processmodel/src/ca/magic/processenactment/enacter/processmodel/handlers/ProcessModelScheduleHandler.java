/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter.processmodel.handlers;

import java.util.HashMap;
import java.util.Map;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.NullProgressMonitor;
import org.eclipse.emf.common.util.URI;

import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.enacter.errors.InitializationEnactmentException;
import ca.magic.processenactment.enacter.errors.ParameterEnactmentException;
import ca.magic.processenactment.enacter.handlers.IScheduleHandler;

/**
 * Implementation of the IScheduleHandler interface that wraps another type
 * of handler so that it can be executed safely and with the correct configuration.
 * Each instance of this handler correspond to a specific action in the schedule.
 */
public class ProcessModelScheduleHandler implements IScheduleHandler {
	/**
	 * Key of the parameter holding the resource being enacted.
	 */
	private static final String RESOURCE_NAME_KEY = "resource";
	
	/**
	 * Resource being enacted.
	 */
	private Resource resource;
	
	/**
	 * Megamodel to which the resource belongs.
	 */
	private MgMManager manager;
	
	/**
	 * Wrapped handler.
	 */
	private IProcessModelHandler handler;
	
	/**
	 * Status of the handler.
	 */
	private IScheduleHandler.Status status = Status.Idle;
	
	/**
	 * Cause of interruption of the handler (if any).
	 */
	private Throwable error = null;
	
	/**
	 * Progress monitor to be used when handler is launched.
	 */
	private IProgressMonitor monitor = new NullProgressMonitor();

	/**
	 * Cstr. Create a handler from the megamodel it is associated to and the handler it is wrapping.
	 * @param m megamodel to be associated with
	 * @param h wrapped handler
	 */
	public ProcessModelScheduleHandler(MgMManager m, IProcessModelHandler h) {
		manager = m;
		handler = h;
	}
	
	/**
	 * Get the resource this handler instance is attached to.
	 * @return the resource
	 */
	public Resource getResource() {
		return resource;
	}
	
	/**
	 * Initialize the handler with the given parameters.
	 * This is typically done during initialization phase of the enactment; so any heavy work that can be
	 * carried on here should be, so that the execution is as flawless as possible.
	 * In this case, this method will extract the resource being enacted and initialize the wrapped handler.
	 * @param parameters a map containing keys with associated values
	 * @throws ParameterEnactmentException a parameter is not of the good form
	 * @throws InitializationEnactmentException the handler could not be initialized correctly
	 */
	@Override
	public void initialize(Map<String,Object> parameters) throws ParameterEnactmentException, InitializationEnactmentException {
		Object obj = parameters.get(RESOURCE_NAME_KEY);
		
		if (obj == null)
			throw new ParameterEnactmentException("Cannot execute handler " + handler.getClass().getName() + ": no resource provided.");
		
		resource = null;
		
		if (obj instanceof Resource) {
			resource = (Resource)obj;
		} else if (obj instanceof URI) {
			resource = manager.getByURI((URI)obj);
		} else if (obj instanceof String) {
			resource = manager.get((String)obj);
		}
		
		if (resource == null)
			throw new ParameterEnactmentException("Cannot execute handler " + handler.getClass().getName() + ": no valid resource provided.");
		
		Map<String,Object> newParameters = new HashMap<>();
		newParameters.putAll(parameters);
		newParameters.remove(RESOURCE_NAME_KEY);
		
		try {
			handler.initialize(manager, resource, newParameters);
		} catch (Exception e) {
			throw new InitializationEnactmentException("Problem when initializing handler " + handler.getClass().getName() + " with resource '" + resource.getName() + "': " + e.getMessage(), e);
		}
	}
	
	/**
	 * Set the monitor
	 * @param monitor new monitor
	 */
	public void setMonitor(IProgressMonitor monitor) {
		this.monitor = monitor;
	}

	/**
	 * Launch the handler.
	 * Note that this method should not throw any exception. If for any reason the
	 * flow of the action is interrupted, any therefor thrown exception should be given via
	 * the getError() method and the status should become "Interrupted".
	 */
	@Override
	public void execute() {
		status = Status.Running;
		
		try {
			handler.execute(monitor);
			status = Status.Terminated;
		} catch (Exception e) {
			error = e;
			status = Status.Interrupted;
		}
	}

	/**
	 * Get the status of the handler.
	 * @return the status of the handler
	 */
	@Override
	public Status getStatus() {
		return status;
	}

	/**
	 * Get the error that caused the handler to be interrupted (if it has been).
	 * @return the error that caused the handler to fail
	 */
	@Override
	public Throwable getError() {
		return error;
	}

}
