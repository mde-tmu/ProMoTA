/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

import java.util.ArrayList;
import java.util.List;

public abstract class DotElement {
	DotGroup group = null;
	private List<DotAttribute> attributes = new ArrayList<>();
	
	public void addAttribute(DotAttribute attribute) {
		attributes.add(attribute);
	}
	
	public List<DotAttribute> getAttributes() {
		return attributes;
	}
	
	public abstract void generate(DotBuilder builder);
	
	public final void generateAttributes(DotBuilder builder) {
		if (!getAttributes().isEmpty()) {
			builder.beginAttributes();
			for (DotAttribute attr : getAttributes()) {
				builder.attribute(attr);
			}
			builder.endAttributes();
		}
	}
	
	public void setGroup(DotGroup group) {
		group.add(this);
	}
	
	public DotGroup group() {
		return group;
	}
}
