/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;

/**
 * A specific type of unsupported operation exception regarding elements that cannot be dealt
 * with by a method.
 * Typically, when using a subset of a language (e.g.: for process modeling) some elements cannot
 * be understood.
 */
public class UnexpectedElementDiscoveryException extends UnsupportedOperationDiscoveryException {
	private static final long serialVersionUID = 1L;

	public UnexpectedElementDiscoveryException() {
	}

	public UnexpectedElementDiscoveryException(String msg) {
		super(msg);
	}

}
