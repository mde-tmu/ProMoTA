/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.launcher;

/**
 * Special type of exception that can occurs during the translation of a process model.
 */
public class TranslationException extends Exception {
	private static final long serialVersionUID = 1L;

	public TranslationException() {
		super();
	}

	public TranslationException(String m) {
		super(m);
	}
	
	public TranslationException(String m, Throwable t) {
		super(m, t);
	}

}
