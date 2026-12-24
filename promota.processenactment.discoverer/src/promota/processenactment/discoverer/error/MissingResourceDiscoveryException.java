/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;

/**
 * Missing resource type of discovery exception.
 * Typically, a resource that should be present/registered in the megamodel and that is not.
 */
public class MissingResourceDiscoveryException extends DiscoveryException {
	private static final long serialVersionUID = 1L;

	public MissingResourceDiscoveryException() {
		super();
	}

	public MissingResourceDiscoveryException(String msg) {
		super(msg);
	}

}
