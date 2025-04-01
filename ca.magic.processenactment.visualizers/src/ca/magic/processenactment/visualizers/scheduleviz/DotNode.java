/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

public abstract class DotNode extends DotElement {
	private static int idgen = 0;
	
	protected final int id;
	
	public DotNode() {
		id = idgen++;
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return getNamePrefix() + id;
	}
	
	public void generate(DotBuilder builder) {
		builder.quote(getName());
	}
	
	protected abstract String getNamePrefix();
}
