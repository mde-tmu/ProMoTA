/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;

/**
 * A wrapper for CoreException as a discovery exception.
 */
public class CoreDiscoveryException extends DiscoveryException {
	private static final long serialVersionUID = 1L;

	public CoreDiscoveryException() {
		super();
	}
	
	public CoreDiscoveryException(String m) {
		super(m);
	}
	
	public CoreDiscoveryException(String m, Throwable t) {
		super(m, t);
	}
	
	public CoreDiscoveryException(Throwable t) {
		super(t);
	}
}
