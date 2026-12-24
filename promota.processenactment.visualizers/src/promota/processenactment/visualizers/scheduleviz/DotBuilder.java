/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

import java.util.Collection;

public class DotBuilder extends AbstractBuilder {
	private boolean digraph = true;
	private boolean hasAttribute = false;
	
	public DotBuilder() {
	}
	
	@Override
	public void reset() {
		super.reset();
	}
	
	// General methods
	public void semiColon() {
		builder.append(';');
	}
	
	// Specific methods
	public void begin(String id) {
		beginSection((digraph ? "di" : "") + "graph " + id + " {");
	}
	
	public void end() {
		endSection("}");
		newline();
	}
	
	public void beginGroup(String id) {
		beginSection((id.isEmpty() ? "" : id + " ") + "{");
	}
	
	public void endGroup() {
		endSection("{");
	}
	
	public void beginAttributes() {
		builder.append("[");
		hasAttribute = false;
	}
	
	public void endAttributes() {
		if (hasAttribute)
			trimLast();
		builder.append("]");
	}
	
	public void attribute(DotAttribute attr) {
		attr.generate(this);
		space();
		hasAttribute = true;
	}
	
	public void attributes(Collection<DotAttribute> attributes) {
		beginAttributes();
		for (DotAttribute attr : attributes)
			attribute(attr);
		endAttributes();
	}
	
	public void element(DotElement element) {
		indent();
		element.generate(this);
		space();
		element.generateAttributes(this);
		semiColon();
		newline();
	}
	
	// Getters and setters
	public boolean isDigraph() {
		return digraph;
	}
	
	public void setDigraph(boolean di) {
		digraph = di;
	}
}
