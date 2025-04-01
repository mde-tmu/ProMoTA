/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

import java.util.ArrayList;
import java.util.List;

public class DotDiagram extends DotGroup {
	private List<DotAttribute> nodesattributes = new ArrayList<>();
	private List<DotAttribute> edgesattributes = new ArrayList<>();
	
	public DotDiagram(String id) {
		super(id);
		group = null;
	}
	
	public void addNodeAttribute(DotAttribute attr) {
		nodesattributes.add(attr);
	}
	
	public void addEdgeAttribute(DotAttribute attr) {
		edgesattributes.add(attr);
	}
	
	@Override
	public void generate(DotBuilder builder) {
		builder.begin(getId());
		if (!nodesattributes.isEmpty()) {
			builder.indent();
			builder.append("node");
			builder.space();
			builder.attributes(nodesattributes);
			builder.semiColon();
			builder.newline();
		}
		
		if (!nodesattributes.isEmpty()) {
			builder.indent();
			builder.append("edge");
			builder.space();
			builder.attributes(edgesattributes);
			builder.semiColon();
			builder.newline();
		}
		builder.newline();
		for (DotElement elt : content()) {
			builder.element(elt);
		}
		builder.end();
	}
	
	@Override
	public final void setGroup(DotGroup group) {
		// nop
	}
}
