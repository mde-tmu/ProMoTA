/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;

/**
 * Discovery exception representing a bad configuration type of error.
 * Typically, a missing meta-model reference in a transformation or in a process model,
 * an ill-formed URI, etc.
 */
public class BadConfigurationDiscoveryException extends DiscoveryException {
	private static final long serialVersionUID = 1L;

	public BadConfigurationDiscoveryException() {
		super();
	}

	public BadConfigurationDiscoveryException(String msg) {
		super(msg);
	}

}
