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

import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.enacter.IEnacter;
import ca.magic.processenactment.enacter.ITokenEngine;
import ca.magic.processenactment.enacter.SequentialTokenEnacter;
import ca.magic.processenactment.enacter.SetTokenEngine;
import ca.magic.processenactment.enacter.handlers.IHandlerFactory;
import ca.magic.processenactment.enacter.processmodel.handlers.ExtensionReader.ExtensionReaderException;

/**
 * Factory for creating and configuring enacters.
 * The factory takes care of instantiating the correct enacter and configures it with
 * the megamodel, the handler factory, etc.
 */
public class EnacterFactory {
	/**
	 * We want exactly one instance of handler factory per megamodel (to avoid concurret access to
	 * megamodels and to optimize object creation a little bit)
	 */
	private static Map<MgMManager,ProcessModelHandlerFactory> handlerFactories = new HashMap<>();
	
	/**
	 * Retrieve (or create) the handler factory associated with the given manager and configure it.
	 * If the handler factory does not exsit, create it and register extensions.
	 * @param manager manager associated with the factory
	 * @param monitor process monitor that should be used with the factory
	 * @return the handler factory for this manager
	 * @throws ExtensionReaderException
	 */
	public static ProcessModelHandlerFactory getHandlerFactory(MgMManager manager, IProgressMonitor monitor) throws ExtensionReaderException {
		ProcessModelHandlerFactory factory = handlerFactories.get(manager);
		if (factory == null) {
			factory = new ProcessModelHandlerFactory(manager);
			factory.registerExtensions();
			handlerFactories.put(manager, factory);
		}
		factory.setMonitor(monitor);
		return factory;
	}
	
	/**
	 * Create a new enacter for the given megamodel and configure it.
	 * @param manager the megamodel (as a manager) from which resources are taken during enactment
	 * @param monitor a progress monitor for the enacter and the handlers
	 * @return the newly created enacter
	 * @throws ExtensionReaderException
	 */
	public static IEnacter newEnacter(MgMManager manager, IProgressMonitor monitor) throws ExtensionReaderException {
		IHandlerFactory hf = getHandlerFactory(manager, monitor);
		ITokenEngine te = new SetTokenEngine();
		return new SequentialTokenEnacter(hf, te);
	}
}
