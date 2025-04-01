/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;

/**
 * A loading error type of discovery exception.
 * Typically, an ill-formed path or file, a missing resource, etc.
 */
public class LoadingDiscoveryException extends DiscoveryException {

	private static final long serialVersionUID = 1L;

	public LoadingDiscoveryException() {
		super();
	}
	
	public LoadingDiscoveryException(String m) {
		super(m);
	}
	
	public LoadingDiscoveryException(String m, Throwable t) {
		super(m, t);
	}
}
