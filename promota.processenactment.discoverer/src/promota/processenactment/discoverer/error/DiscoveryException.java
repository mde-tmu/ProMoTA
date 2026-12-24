/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;

/**
 * An error that can happen when discovering a resource.
 */
public class DiscoveryException extends Exception {
	private static final long serialVersionUID = 1L;

	public DiscoveryException() {
		super();
	}
	
	public DiscoveryException(String msg) {
		super(msg);
	}
	
	public DiscoveryException(Throwable t) {
		super(t);
	}
	
	public DiscoveryException(String m, Throwable t) {
		super(m, t);
	}
}
