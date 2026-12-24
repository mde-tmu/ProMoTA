/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer;

import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.runtime.IProgressMonitor;

import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.discoverer.error.DiscoveryException;
import ca.magic.processenactment.loaders.ModelLoaderFactory;

/**
 * This class is an utility for defining one's own discoverer. It handles
 * the very basics (that is, it implements the DiscovererFactory client-side management)
 * as well as some utiliy (namely, the model loader factory).
 * @author Guillaume
 */
public abstract class AbstractDiscoverer implements IDiscoverer {
	/**
	 * The discoverer factory from which this discoverer has been created.
	 */
	private DiscovererFactory factory = null;
	
	/**
	 * Cstr.
	 */
	public AbstractDiscoverer() {
	}
	
	/**
	 * Get the factory for this discoverer.
	 * @return the DiscovererFactory for this discoverer.
	 */
	protected DiscovererFactory getFactory() {
		return factory;
	}
	
	/**
	 * Get the MLF for this discoverer.
	 * @return the MLF.
	 */
	protected ModelLoaderFactory getModelLoaderFactory() {
		return factory.modelLoaderFactory();
	}
	
	/**
	 * Initialize the discoverer.
	 * If this method is overrode, make sure that it calls super (or be prepared for NPE).
	 * @param f the DiscovererFactory
	 */
	@Override
	public void initialize(DiscovererFactory f) {
		factory = f;
	}
	
	/**
	 * Indicates if the discoverer is done.
	 */
	@Override
	public abstract boolean done();
	
	/**
	 * Discover a new resource.
	 */
	@Override
	public abstract /*IDiscoveryTrace*/void discover(MgMManager manager, ExecutionEvent resources, IProgressMonitor monitor) throws DiscoveryException;
}
