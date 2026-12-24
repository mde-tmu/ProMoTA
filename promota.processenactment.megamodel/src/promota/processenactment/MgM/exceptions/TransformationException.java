/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.MgM.exceptions;

import ca.magic.processenactment.MgM.Transformation;

public class TransformationException extends Exception {
	private static final long serialVersionUID = 1L;
	private final Transformation transfo;
	
	public TransformationException(Transformation t) {
		transfo = t;
	}
	
	public Transformation getTransformation() {
		return transfo;
	}
	
	@Override
	public String getMessage() {
		return "A problem happened in transformation " + transfo.getName() + ".";
	}
}
