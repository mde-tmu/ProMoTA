/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

public class HtmlBuilder extends AbstractBuilder {
	
	public HtmlBuilder() {
		setIndent(2);
	}
	
	public void tag(String tagName, boolean closing, boolean unique, HtmlAttribute...attributes) {
		if (closing && unique)
			throw new IllegalArgumentException("You cannot have a tag that is both closing and unique.");
		
		builder.append("<");
		if (closing) {
			builder.append("/");
		}
		builder.append(tagName);
		
		if (attributes != null) {
			for (HtmlAttribute attr : attributes) {
				space();
				builder.append(attr.key);
				builder.append('=');
				quote(attr.value);
			}
		}
		
		if (unique)
			builder.append("/");
		builder.append(">");
	}
	
	public void tag(String tagName, HtmlAttribute...attributes) {
		tag(tagName, false, true, attributes);
	}
	
	public void tag(String tagName, String tagContent, HtmlAttribute...attributes) {
		tag(tagName, false, false, attributes);
		builder.append(tagContent);
		tag(tagName, true, false);
	}
	
	public void beginTable(HtmlAttribute...attributes) {
		indent();
		tag("TABLE", false, false, attributes);
		currentIndentLvl++;
		newline();
	}
	
	public void endTable() {
		currentIndentLvl--;
		indent();
		tag("TABLE", true, false);
		newline();
	}
	
	public void beginRow(HtmlAttribute...attributes) {
		indent();
		tag("TR", false, false, attributes);
		currentIndentLvl++;
		newline();
	}
	
	public void endRow() {
		currentIndentLvl--;
		indent();
		tag("TR", true, false);
		newline();
	}
	
	public void cell(String content, HtmlAttribute...attributes) {
		indent();
		tag("TD", content, attributes);
		newline();
	}
	
	public void beginCell(HtmlAttribute...attributes) {
		indent();
		tag("TD", false, false, attributes);
	}
	
	public void endCell() {
		tag("TD", true, false);
		newline();
	}
	
	public void bold(String content) {
		tag("B", content);
	}
	
	public void italic(String content) {
		tag("I", content);
	}
	
	public void br(HtmlAttribute...attributes) {
		tag("BR", false, true, attributes);
	}
}
