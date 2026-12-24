package ca.magic.traceability.analysis.Visualization;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import ca.magic.processenactment.traceabilitySupport.loader.TraceLoader;


public class Visualization {
	private StringBuffer builder = null;
	
	private final static Map<String,String[]> SourceNodesStyles = new HashMap<>();
	private final static Map<String,String[]> TargetNodesStyles = new HashMap<>();
	private final static Map<String,String[]> IntentEdgeStyles = new HashMap<>();


	
	private final static String INDENT = "    ";
	
	private static Map <String, HashMap<String, String>> traceMap = TraceLoader.getStringMap();

	static {
		for(String sourceElement : traceMap.keySet()){
			SourceNodesStyles.put(sourceElement         , new String[] { "fillcolor", str("#FEE05B") });
			
			for(String intent: traceMap.get(sourceElement).keySet()){
				IntentEdgeStyles.put(intent, new String[] { "label", "<<font>"+intent+"</font>>" });
			}
			for(String targetElement : traceMap.get(sourceElement).values()){
				
			
				TargetNodesStyles.put(targetElement         , new String[] { "fillcolor", str("#FEE05B") });

			}
		}
		
		
	}
	
			
	private Set<String> processed = null; 

	
	
	public String build() {
		
		builder = new StringBuffer();
		processed = new HashSet<>();
		header();
		
		// Nodes
		
		for(String sourceElement : traceMap.keySet()){
			if (processed.contains(sourceElement))
				continue;
			
			node(sourceElement, makeLabel(sourceElement), SourceNodesStyles.get(sourceElement));
			processed.add(sourceElement);
			
			for(String targetElement : traceMap.get(sourceElement).values()){
				if (processed.contains(targetElement))
					continue;
				
				node(targetElement, makeLabel(targetElement), TargetNodesStyles.get(targetElement));
				processed.add(targetElement);
			}
			
		}
		
		
		separator();
		
		// Edges 
	
		for(String sourceElement : traceMap.keySet()){
			for(String intent : traceMap.get(sourceElement).keySet()){
				edge(sourceElement, traceMap.get(sourceElement).get(intent),IntentEdgeStyles.get(intent));
			}
		} 
		
		
		footer();
		return builder.toString();
	}
	
	
	private static String str(String s) {
		return "\"" + s + "\"";
	}
	
	private void header() {
		builder.append("digraph MegaModel {");
		newline();
		indent();
		builder.append("node");
		options("shape", str("box"), "style", str("filled"));
		builder.append(";");
		newline();
		indent();
		builder.append("edge");
		options("arrowsize", str("0.8"));
		builder.append(";");
		newline();
	}
	
	
	private void options(String...options) {
		if (options != null && options.length > 0) {
			builder.append(" [");
			for (int i = 0; i < options.length / 2; i++) {
				builder.append(options[2*i]);
				builder.append('=');
				builder.append(options[2*i+1]);
				if (2*(i + 1) < options.length)
					builder.append(' ');
			}
			builder.append(']');
		}
	}
	
	
	private void node(String name, String label, String...options) {
		indent();
		builder.append(str(name));
		int optlength = (options == null ? 0 : options.length);
		String[] newOptions = new String[optlength + 2];
		if (options != null) System.arraycopy(options, 0, newOptions, 2, options.length);
		newOptions[0] = "label";
		newOptions[1] = str(label);
		options(options);
		builder.append(";");
		newline();
	}
	
	private void edge(String source, String target, String...options) {
		indent();
		builder.append(str(source));
		builder.append(" -> ");
		builder.append(str(target));
		options(options);
		builder.append(";");
		newline();
	}
	
	private void newline() {
		builder.append('\n');
	}
	
	private void indent() {
		builder.append(INDENT);
	}
	
	private String makeLabel(String s){
		return s ; 
	}
	
	
	private void separator() {
		builder.append("\n\n");
	}
	
	private void footer() {
		newline();
		builder.append("}");
	}
}

