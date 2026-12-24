/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers;

public interface DotUtils {
	public static final String BaseIndent = "    ";
	public static void indent(StringBuilder builder, String indent, int number) {
		for (int i = 0; i < number; i++)
			builder.append(indent);
	}
}
