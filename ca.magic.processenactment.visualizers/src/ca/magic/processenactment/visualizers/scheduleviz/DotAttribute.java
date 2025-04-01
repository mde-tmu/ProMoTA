/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers.scheduleviz;

public class DotAttribute {
	public String key, value;
	
	public static enum DelimitersType {
		None("",""), Quotes("\"","\""), HTML("<",">");
		
		public final String begin, end;
		private DelimitersType(String b, String e) {
			begin = b;
			end = e;
		}
	}
	
	private DelimitersType delim;
	
	public DotAttribute(String key, String value, DelimitersType delimiters) {
		this.key = key;
		this.value = value;
		this.delim = delimiters;
	}
	
	public DotAttribute(String key, String value) {
		this(key, value, DelimitersType.None);
	}
	
	public void generate(DotBuilder builder) {
		builder.append(key);
		builder.append('=');
		builder.append(delim.begin);
		builder.append(value);
		builder.append(delim.end);
	}
}
