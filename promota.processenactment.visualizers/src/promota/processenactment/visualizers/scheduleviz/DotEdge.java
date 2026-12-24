/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

public class DotEdge extends DotElement {
	private DotNode source, target;
	
	public DotEdge(DotNode source, DotNode target) {
		this.source = source;
		this.target = target;
	}
	
	@Override
	public void generate(DotBuilder builder) {
		builder.quote(source.getName());
		builder.space();
		if (builder.isDigraph())
			builder.append("->");
		else
			builder.append("--");
		builder.space();
		builder.quote(target.getName());
	}
}
