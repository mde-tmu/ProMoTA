/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;

/**
 * A specific type of loading discovery exception regarding files that are ill-formed.
 * For example, emtpy models, resources that are not attached to a root element, deceiving
 * file extension, etc.
 */
public class UnexpectedFileContentDiscoveryException extends LoadingDiscoveryException {
	private static final long serialVersionUID = 1L;

	public UnexpectedFileContentDiscoveryException() {
		super();
	}
	
	public UnexpectedFileContentDiscoveryException(String m) {
		super(m);
	}
}
