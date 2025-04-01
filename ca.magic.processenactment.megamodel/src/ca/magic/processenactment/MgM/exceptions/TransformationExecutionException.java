/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.MgM.exceptions;

import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.MgM.TransformationExecution;

public class TransformationExecutionException extends TransformationException {
	private static final long serialVersionUID = 1L;
	private final TransformationExecution exec;
	
	public TransformationExecutionException(Transformation t, TransformationExecution te) {
		super(t);
		exec = te;
	}
	
	public TransformationExecution getExecution() {
		return exec;
	}
	
	@Override
	public String getMessage() {
		return "A problem happened while executing transformation " + getTransformation().getName() + ". Configuration:\n" + exec.toString();
	}

}
