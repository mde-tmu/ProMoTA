/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

import ca.magic.processenactment.schedule.Fork;
import ca.magic.processenactment.visualizers.scheduleviz.DotAttribute.DelimitersType;

public class ScheduleForkNode extends DotNode {
	private final static double NodeHeight = 0.1d;
	private final static double NodeWidth = 0.7d;
	
	@SuppressWarnings("unused")
	private Fork fork;
	
	public ScheduleForkNode(Fork fork) {
		this.fork = fork;
		
		makeAttributes();
	}
	
	private void makeAttributes() {
		addAttribute(new DotAttribute("label", "", DelimitersType.Quotes));
		addAttribute(new DotAttribute("bgcolor", "black"));
		addAttribute(new DotAttribute("fixedsize", "true"));
		addAttribute(new DotAttribute("height", Double.toString(NodeHeight)));
		addAttribute(new DotAttribute("width", Double.toString(NodeWidth)));
	}
	
	@Override
	public String getNamePrefix() {
		return "Fork";
	}
}
