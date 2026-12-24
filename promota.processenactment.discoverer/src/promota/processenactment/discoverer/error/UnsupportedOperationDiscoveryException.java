/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;

/**
 * Unsupported operation type of discovery exception.
 * Typically raised when it is not possible for an algorithm to process specific
 * resources (for example, the algorithm can deal with ATL transformations iff they
 * are not refining).
 */
public class UnsupportedOperationDiscoveryException extends DiscoveryException {
	private static final long serialVersionUID = 1L;

	public UnsupportedOperationDiscoveryException() {
		super();
	}

	public UnsupportedOperationDiscoveryException(String msg) {
		super(msg);
	}

}
