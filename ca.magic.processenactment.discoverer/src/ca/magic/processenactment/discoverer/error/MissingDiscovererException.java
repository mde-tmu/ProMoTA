/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;


/**
 * An error raised when a discoverer has not been registered.
 */
public class MissingDiscovererException extends Exception {
	private static final long serialVersionUID = 1L;
	
	public MissingDiscovererException() {
		super();
	}
	
	public MissingDiscovererException(String m) {
		super(m);
	}
}
