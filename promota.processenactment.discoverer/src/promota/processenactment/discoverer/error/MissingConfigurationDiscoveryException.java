/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;

/**
 * A specific bad configuration type of discovery exception covering the absent configuration.
 * Typically, an unidentified resource.
 */
public class MissingConfigurationDiscoveryException extends BadConfigurationDiscoveryException {
	private static final long serialVersionUID = 1L;

	public MissingConfigurationDiscoveryException() {
		super();
	}

	public MissingConfigurationDiscoveryException(String msg) {
		super(msg);
	}

}
