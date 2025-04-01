/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

public class HtmlAttribute {
	public String key;
	public String value;
	
	public HtmlAttribute(String k, String v) {
		key = k;
		value = v;
	}
	
	public static HtmlAttribute port(String v)    { return new HtmlAttribute("PORT", v); }
	public static HtmlAttribute border(int v)     { return new HtmlAttribute("BORDER", Integer.toString(v)); } 
	public static HtmlAttribute cellborder(int v) { return new HtmlAttribute("CELLBORDER", Integer.toString(v)); } 
	public static HtmlAttribute cellspacing(int v){ return new HtmlAttribute("CELLSPACING", Integer.toString(v)); } 
	public static HtmlAttribute colspan(int v)    { return new HtmlAttribute("COLSPAN", Integer.toString(v)); } 
	public static HtmlAttribute rowspan(int v)    { return new HtmlAttribute("ROWSPAN", Integer.toString(v)); } 
}
