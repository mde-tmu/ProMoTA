/**
 * TraceRecorder -- defines a simple recorder for putting traces, allowing for an exception to be precisely located.
 * 
 * @author Guillaume Dupont
 * @version 1.0
 */
package ca.magic.misc.tracing;

import java.util.ArrayDeque;
import java.util.Deque;

public class TraceRecorder {
	// Static attributes used by the processor for code generation
	public static final String REGISTER_FUNCTION = "register";
	public static final String CLOSE_FUNCTION = "close";
	public static final String RESET_FUNCTION = "reset";
	public static final String BUILD_TRACE_FUNCTION = "buildCurrentTrace";
	
	// Number of space to append when increasing indentation
	private static final String OffsetString = "  ";
	
	/**
	 * Useful auxiliary class for storing trace element.
	 */
	public static class TraceElement {
		// Attributes of a trace element
		public String prefix, name, additionalInformations;
		
		/**
		 * Create a new trace element
		 * @param pr prefix of the element. Can be used to set up a namespace-based log.
		 * @param en name of the element: location where the entry has been created
		 * @param add additional informations
		 */
		public TraceElement(String pr, String en, String add) {
			prefix = pr;
			name = en;
			additionalInformations = add;
		}
		
		/**
		 * Create a trace element from its prefix and its name as well as a varlist of arguments.
		 * The additional args will be put inside the "additionalInformations" attribute after being joined.
		 * There are two ways of joining the args :
		 *    - if "group" is false, the args will simply be comma-joined
		 *    - if "group" is true, the args will be taken 2-by-2 and joined with a colon, then these groups will be comma-joined
		 *      note that if the number of argument is odd, the last argument will be added without colon
		 * Ex: "a", "b", "c", "d", "e" (group=false) will yield "a, b, c, d, e"
		 *     "a", "b", "c", "d", "e" (group=true)  will yield "a: b, c: d, e"
		 * This feature is useful when we want to properly log a value.
		 * @param prefix the prefix of the trace
		 * @param name the name of the trace
		 * @param group indicate we want to group args
		 * @param args arguments that will be processed to give additional informations
		 * @return the created TraceElement
		 */
		static TraceElement build(String prefix, String name, boolean group, String...args) {
			String add = "";
			for (int i = 0; i < args.length; i++) {
				add += args[i];
				if (i < args.length - 1) {
					if (group && i % 2 == 0)
						add += ": ";
					else
						add += ", ";
				}
			}
			return new TraceElement(prefix, name, add);
		}
	}
	
	// A trace is basically a stack
	private Deque<TraceElement> trace = new ArrayDeque<>();
	
	/**
	 * Cstr.
	 */
	public TraceRecorder() {
	}
	
	/**
	 * Get the full trace recorded by the recorder so far.
	 * @return the trace
	 */
	public Deque<TraceElement> getTrace() {
		return trace;
	}
	
	/**
	 * Register a new trace element (entering a function or that kind of thing)
	 * @param elt the element to register
	 */
	public void register(TraceElement elt) {
		trace.push(elt);
	}
	
	/**
	 * Register a new trace element using a more convenient syntax
	 * @param p prefix of the element
	 * @param n name of the element
	 * @param group group the arguments (@see TraceElement.build)
	 * @param args additional arguments
	 */
	public void register(String p, String n, boolean group, String...args) {
		register(TraceElement.build(p, n, group, args));
	}
	
	/**
	 * Close the top trace element (leaving the function)
	 */
	public void close() {
		trace.pop();
	}
	
	/**
	 * Clear the trace
	 */
	public void reset() {
		trace.clear();
	}
	
	/**
	 * Return the current trace as an human readable string.
	 * The elements of the trace will be disposed in occurring order, each one indented more than the previous one,
	 * and the last element to be shown will be the throwable object that triggered this building (that will most likely used in an exception)
	 * @param thro throwable to be shown at the end of the trace
	 * @return human readable version of the trace
	 */
	public String buildCurrentTrace(Throwable thro) {
		StringBuffer sb = new StringBuffer();
		String offset = "";
		
		for (TraceRecorder.TraceElement telt : trace) {
			sb.append(offset);
			if (telt.prefix != null && !telt.prefix.isEmpty()) {
				sb.append("[");
				sb.append(telt.prefix);
				sb.append("] ");
			}
			sb.append("In ");
			sb.append(telt.name);
			sb.append(" (");
			sb.append(telt.additionalInformations);
			sb.append("):\n");
			offset += OffsetString;
		}
		
		sb.append(offset);
		sb.append("(");
		sb.append(thro.getClass().getSimpleName());
		sb.append(") ");
		sb.append(thro.getMessage());
		return sb.toString();
	}
}
