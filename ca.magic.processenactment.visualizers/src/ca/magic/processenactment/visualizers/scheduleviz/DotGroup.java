/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DotGroup extends DotElement {
	private static Set<DotGroup> instances = new HashSet<>();
	
	private Set<DotElement> content = new HashSet<>();
	private String id = "";
	
	public DotGroup(String id) {
		instances.add(this);
		this.id = id;
	}
	
	public DotGroup() {
		this("");
	}
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public void add(DotElement elt) {
		if (elt.group != null)
			elt.group.remove(elt);
		content.add(elt);
		elt.group = this;
	}
	
	public void remove(DotElement elt) {
		content.remove(elt);
		elt.group = null;
	}
	
	public void absorb(DotGroup other) {
		for (DotElement elt : other.content)
			add(elt);
	}
	
	public Collection<DotElement> content() {
		return content;
	}
	
	@Override
	public final List<DotAttribute> getAttributes() {
		return new ArrayList<>();
	}
	
	@Override
	public void generate(DotBuilder builder) {
		builder.beginGroup(id);
		builder.indent();
		builder.append("rank=same");
		builder.newline();
		for (DotElement elt : content) {
			builder.element(elt);
		}
		builder.endGroup();
	}
	
	public static DotGroup group(Collection<DotElement> elements) {
		DotGroup group = new DotGroup();
		for (DotElement elt : elements) {
			elt.setGroup(group);
		}
		return group;
	}
}
