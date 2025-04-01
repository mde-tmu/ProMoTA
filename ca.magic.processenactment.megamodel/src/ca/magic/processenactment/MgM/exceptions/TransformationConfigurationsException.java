/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.MgM.exceptions;

import java.util.ArrayList;
import java.util.List;

import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.MgM.TransformationConfiguration;

public class TransformationConfigurationsException extends TransformationException {
	private static final long serialVersionUID = 1L;
	private final List<TransformationConfiguration> configurations;

	public TransformationConfigurationsException(Transformation t, List<TransformationConfiguration> confs) {
		super(t);
		this.configurations = confs;
	}
	
	public TransformationConfigurationsException(Transformation t, TransformationConfiguration conf) {
		super(t);
		configurations = new ArrayList<>();
		configurations.add(conf);
	}
	
	public List<TransformationConfiguration> getConfigurations() {
		return configurations;
	}

	@Override
	public String getMessage() {
		StringBuffer msg = new StringBuffer();
		msg.append("The transformation ");
		msg.append(getTransformation().getName());
		msg.append(" has received an invalid configuration:\n");
		for (TransformationConfiguration tc : configurations) {
			msg.append(" => ");
			msg.append(tc);
			msg.append("\n");
		}
		return msg.toString();
	}
}
