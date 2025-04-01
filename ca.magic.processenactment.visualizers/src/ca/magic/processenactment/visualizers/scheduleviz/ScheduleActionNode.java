/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

import ca.magic.processenactment.schedule.Action;
import ca.magic.processenactment.schedule.Parameter;
import ca.magic.processenactment.visualizers.scheduleviz.DotAttribute.DelimitersType;

public class ScheduleActionNode extends DotNode {
	
	private Action action;
	
	public ScheduleActionNode(Action act) {
		action = act;
		
		makeLabel();
	}
	
	private void makeLabel() {
		HtmlBuilder builder = new HtmlBuilder();
		builder.beginTable(HtmlAttribute.border(0), HtmlAttribute.cellborder(0));
		for (Parameter p : action.getParameters()) {
			builder.beginRow();
			
			builder.beginCell(new HtmlAttribute("ALIGN", "LEFT"));
			builder.bold(p.getKey());
			builder.endCell();
			
			builder.cell(p.getValue().value().toString(), new HtmlAttribute("ALIGN", "LEFT"));
			
			builder.endRow();
		}
		builder.endTable();
		
		DotAttribute labelAttribute = new DotAttribute("label", builder.build(), DelimitersType.HTML);
		
		/*String transfoName = "";
		for (Parameter p : action.getParameters()) {
			if (p.getKey().equals("resource")) {
				transfoName = p.getValue().value().toString();
				break;
			}
		}
		
		URI transfoURI = URI.createURI(transfoName);
		transfoName = transfoURI.lastSegment();*/
		//transfoName = transfoName.split(".")[0];
		
		//DotAttribute labelAttribute = new DotAttribute("label", transfoName, DelimitersType.Quotes);
		this.addAttribute(labelAttribute);
	}
	
	@Override
	protected String getNamePrefix() {
		return "Action";
	}
}
