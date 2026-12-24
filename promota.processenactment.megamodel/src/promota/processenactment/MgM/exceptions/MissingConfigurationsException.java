/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.MgM.exceptions;

import java.util.List;

import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.MgM.TransformationConfiguration;

public class MissingConfigurationsException extends TransformationConfigurationsException {
	private static final long serialVersionUID = 1L;

	public MissingConfigurationsException(Transformation t, List<TransformationConfiguration> confs) {
		super(t, confs);
	}

	public MissingConfigurationsException(Transformation t, TransformationConfiguration conf) {
		super(t, conf);
	}
	
	@Override
	public String getMessage() {
		StringBuffer msg = new StringBuffer();
		msg.append("The following mandatory configurations appear to be missing for transformation ");
		msg.append(getTransformation().getName());
		msg.append(":\n");
		for (TransformationConfiguration tc : getConfigurations()) {
			msg.append(" => ");
			msg.append(tc.getInout());
			msg.append("\n");
		}
		return msg.toString();
	}

}
