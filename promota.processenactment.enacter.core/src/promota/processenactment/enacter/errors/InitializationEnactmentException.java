/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter.errors;

/**
 * Exception that can be raised during the initialization of the enacter.
 */
public class InitializationEnactmentException extends EnactmentException {
	private static final long serialVersionUID = 1L;
	
	public InitializationEnactmentException(String message, Throwable thro) {
		super(message, thro);
	}
	
	public InitializationEnactmentException(String message) {
		super(message);
	}
}
