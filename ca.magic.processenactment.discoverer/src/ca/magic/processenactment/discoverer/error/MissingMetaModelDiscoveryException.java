/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.error;

/**
 * A specific type of missing resource exception, targeting at meta-models.
 * Typically, when a resource conforms to a meta-model but this meta-model has not
 * been registered.
 */
public class MissingMetaModelDiscoveryException extends MissingResourceDiscoveryException {
	private static final long serialVersionUID = 1L;

	public MissingMetaModelDiscoveryException() {
		super();
	}

	public MissingMetaModelDiscoveryException(String msg) {
		super(msg);
	}

}
