/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

public abstract class AbstractBuilder {
	protected StringBuffer builder = new StringBuffer();
	
	protected int indent = 4;
	protected int currentIndentLvl = 0;
	
	public String build() {
		return builder.toString();
	}
	
	public void reset() {
		builder = null;
		builder = new StringBuffer();
		currentIndentLvl = 0;
	}
	
	public void indent() {
		for (int i = 0; i < indent*currentIndentLvl; i++)
			builder.append(' ');
	}
	
	public void newline() {
		builder.append('\n');
	}
	
	public void space() {
		builder.append(' ');
	}
	
	public void line(String content) {
		indent();
		builder.append(content);
		newline();
	}
	
	public void beginSection(String head) {
		line(head);
		currentIndentLvl++;
	}
	
	public void endSection(String tail) {
		currentIndentLvl--;
		if (currentIndentLvl < 0) currentIndentLvl = 0;
		line(tail);
	}
	
	public void quote(String content) {
		builder.append('"');
		builder.append(content);
		builder.append('"');
	}
	
	public void trimLast() {
		if (builder.length() > 0)
			builder.deleteCharAt(builder.length() - 1);
	}
	
	public void append(String str) {
		builder.append(str);
	}
	
	public void append(Character ch) {
		builder.append(ch);
	}
	
	// Getters and setters
	public int getIndent() {
		return this.indent;
	}
	
	public void setIndent(int indent) {
		this.indent = indent;
	}
	
	public int getCurrentIndentLevel() {
		return this.currentIndentLvl;
	}
}
