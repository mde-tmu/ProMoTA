/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter.processmodel.handlers;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.NullProgressMonitor;

import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.enacter.handlers.HandlerFactoryException;
import ca.magic.processenactment.enacter.handlers.IHandlerFactory;
import ca.magic.processenactment.enacter.handlers.IScheduleHandler;
import ca.magic.processenactment.schedule.Schedule;

/**
 * Implementation of the IHandlerFactory interface that is able to deal with
 * IProcessModelHandler and wrap them so that they can be safely executed from
 * the enacter.
 */
public class ProcessModelHandlerFactory implements IHandlerFactory {
	/**
	 * Helper class representing a handler (read from the extensions)
	 */
	public static class HandlerEntry {
		public String id;
		public java.lang.Class<? extends IProcessModelHandler> handlerClass;
		public IResourceMatcher matcher;
	}
	
	/**
	 * Read handlers.
	 */
	private List<HandlerEntry> handlers = new ArrayList<>();
	
	/**
	 * Megamodel associated with this factory
	 */
	private MgMManager manager;
	
	/**
	 * Progress monitor to be used in every handler
	 */
	private IProgressMonitor monitor = new NullProgressMonitor();

	/**
	 * Cstr.
	 * @param manager the associated megamodel
	 */
	public ProcessModelHandlerFactory(MgMManager manager) {
		this.manager = manager;
	}
	
	/**
	 * Register every handlers provided through extension point.
	 * @throws ExtensionReader.ExtensionReaderException
	 */
	public void registerExtensions() throws ExtensionReader.ExtensionReaderException {
		handlers.addAll(ExtensionReader.readExtensions());
	}
	
	/**
	 * Change the monitor
	 * @param monitor new monitor
	 */
	public void setMonitor(IProgressMonitor monitor) {
		this.monitor = monitor;
	}

	/**
	 * Initialize the factory.
	 * @param schedule schedule that is being enacted
	 * @throws HandlerFactoryException
	 */
	@Override
	public void initialize(Schedule schedule) throws HandlerFactoryException {
	}

	/**
	 * Get a schedule handler from a IProcessModelHandler id.
	 * This will create a ProcessModelScheduleHandler wrapper object and configure it.
	 * @param handlerId ID of the handler to create
	 * @return the handler provided through extension point and wrapped inside a ProcessModelScheduleHandler
	 */
	@Override
	public IScheduleHandler get(String handlerId) throws HandlerFactoryException {
		java.lang.Class<? extends IProcessModelHandler> handlerClass = null;
		for (HandlerEntry he : handlers) {
			if (he.id.equals(handlerId)) {
				handlerClass = he.handlerClass;
				break;
			}
		}
		
		if (handlerClass == null)
			throw new HandlerFactoryException("Handler id '" + handlerId + "' is not bound to any class.");
		
		IProcessModelHandler handler = null;
		try {
			handler = handlerClass.newInstance();
		} catch (InstantiationException e) {
			throw new HandlerFactoryException("Error while instantiating handler '" + handlerId + "': " + e.getMessage());
		} catch (IllegalAccessException e) {
			throw new HandlerFactoryException("Error with handler '" + handlerId + "': no null-ary constructor accessible.");
		}
		
		ProcessModelScheduleHandler theHandler = new ProcessModelScheduleHandler(manager, handler);
		theHandler.setMonitor(monitor);
		return theHandler;
	}
	
	/**
	 * Determines the set of applicable handlers for the given resource
	 * @param resource resource to test
	 * @return the set of IDs corresponding to every handlers applicable to the given resource
	 */
	public Set<String> applicableHandlers(Resource resource) {
		Set<String> result = new HashSet<>();
		for (HandlerEntry he : handlers) {
			if (he.matcher.applicable(resource))
				result.add(he.id);
		}
		return result;
	}
	
	/**
	 * Determines the first applicable handler for the given resource
	 * @param resource resource to test
	 * @return the ID of one handler applicable to the given resource
	 */
	public String firstApplicableHandler(Resource resource) {
		for (HandlerEntry he : handlers) {
			System.out.println("IDDDSSSS "+ he.id);
		}
		for (HandlerEntry he : handlers) {
			if (he.matcher.applicable(resource))
				return he.id;
		}
		return null;
	}

}
