/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
/**
 * @author Guillaume Dupont
 */
package ca.magic.processenactment.discoverer;

import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.runtime.IProgressMonitor;

import ca.magic.processenactment.MgM.MgMManager;
import ca.magic.processenactment.discoverer.error.DiscoveryException;

/**
 * Specify the general interface for a discoverer.
 * 
 * Discoverers should not be handled by the user. Instead, a DiscovererFactory must be used, that manages
 * discoverers (instantiation, execution, etc.).
 * 
 * A new type of discoverer can be defined through the <i>ca.magic.processenactment.discoverer</i> extension
 * point, and must implement this interface. However for convenience, abstract subclasses are provided, easier
 * to extend.
 * 
 * @see ca.magic.processenactment.discoverer.DiscovererFactory
 *
 */
public interface IDiscoverer {
	/**
	 * Initialize the discoverer.
	 * This method is called by the DiscovererFactory right after it has instantiated the discoverer,
	 * giving itself as argument.
	 * @param f the factory from which this discoverer has been created
	 */
	void initialize(DiscovererFactory f);
	
	/**
	 * Indicates that the discoverer has finished its process.
	 * @return true if the discoverer is finished.
	 */
	boolean done();
	
	/**
	 * Main function of the interface: discovers some resource, filling in the
	 * megamodel accordingly.
	 * Note that the resource that serves as input can really be anything at this level, though
	 * a discoverer should be provided with a <i>matcher</i>, which filters which kind of resource
	 * can be fed into the discoverer.
	 * Note that a discoverer should focus on one type of resource at a time.
	 * @param manager megamodel to which the discover must be done
	 * @param resources the resource to discover
	 * @param monitor progress monitor
	 * @throws DiscoveryException if the discovery encounters a problem (ill-formed resource, incoherent objects, etc.)
	 */
	void discover(MgMManager manager, ExecutionEvent event, IProgressMonitor monitor) throws DiscoveryException;
}
