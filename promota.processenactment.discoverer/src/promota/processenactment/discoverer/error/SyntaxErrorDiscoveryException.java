/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;

/**
 * A specific type of bad configuration exception targeting at syntax errors.
 * Typically, an error in the naming of some resource/elements.
 */
public class SyntaxErrorDiscoveryException extends BadConfigurationDiscoveryException {
	private static final long serialVersionUID = 1L;
	
	public SyntaxErrorDiscoveryException() {
		super();
	}
	
	public SyntaxErrorDiscoveryException(String msg) {
		super(msg);
	}

}
