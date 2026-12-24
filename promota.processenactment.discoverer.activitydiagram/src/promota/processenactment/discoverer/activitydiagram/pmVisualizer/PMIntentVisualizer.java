
/*******************************************************************************
 * PM-level traceability visualizer.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Omar Hassane
 ******************************************************************************/
package ca.magic.processenactment.discoverer.activitydiagram.pmVisualizer;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.eclipse.uml2.uml.Activity;
import org.eclipse.uml2.uml.OpaqueAction;

import ca.magic.processenactment.discoverer.activitydiagram.ProcessModelDiscoverer;

public class PMIntentVisualizer {
	private StringBuffer builder = null;
	
	private final static Map<Activity,String[]> ActivityNodesStyles = new HashMap<>();
	private final static Map<OpaqueAction,String[]> ActionNodesStyles = new HashMap<>();
	private final static Map<String,String[]> IntentNodesStyles = new HashMap<>();
	
	private final static String INDENT = "    ";
	
	private static Map<Activity, String> activityMap = ProcessModelDiscoverer.getIntentActivityMap();
	private static Map<OpaqueAction, String> actionMap = ProcessModelDiscoverer.getIntentActionMap();

	static {
		for(Activity ac : activityMap.keySet()){
			ActivityNodesStyles.put(ac         , new String[] { "fillcolor", str("#c0c0c080") });
		}
		
		for(OpaqueAction oa : actionMap.keySet()){
			ActionNodesStyles.put(oa         , new String[] { "fillcolor", str("#69A89A") });
		}
		
		for(String intent : actionMap.values()){
			IntentNodesStyles.put(intent         , new String[] { "fillcolor", str("#FFFF00") });
		}
		
		for(String intent : activityMap.values()){
			IntentNodesStyles.put(intent         , new String[] { "fillcolor", str("#FFFF00") });
		}
		
	}
	
	private final static String[] EdgeStyle = new String[] {
			"color", str("#a50000"),
			"style", "dashed",
			"arrowhead", "onormal"
	};
	
	private final static String[] AcEdgeStyle = new String[] {
			"color", str("#0a9800"),
			"style", "dashed",
			"arrowhead", "onormal"
	};
		
		
	
	private Set<String> processed = null; 

	
	
	public String build() {
		
		builder = new StringBuffer();
		processed = new HashSet<>();
		header();
		
		// Nodes
		
		for(OpaqueAction oa : actionMap.keySet()){
			if (processed.contains(oa))
				continue;
			
			node(oa.getName(), makeActionLabel(oa), ActionNodesStyles.get(oa));
			processed.add(oa.getName());
		}
		
		for(Activity activity : activityMap.keySet()){
			if (processed.contains(activity))
				continue;
			
			node(activity.getName(), makeActivityLabel(activity), ActivityNodesStyles.get(activity));
			processed.add(activity.getName());
		}
		
		for(String intent : activityMap.values()){
			if (processed.contains(intent))
				continue;
			
			node(intent, intent, IntentNodesStyles.get(intent));
			processed.add(intent);
		}
		
		for(String intent : actionMap.values()){
			if (processed.contains(intent))
				continue;
			
			node(intent, intent, IntentNodesStyles.get(intent));
			processed.add(intent);
		}
		
		separator();
		
		// Edges 
	
		for(OpaqueAction action : actionMap.keySet()){
			edge(actionMap.get(action), action.getName(), EdgeStyle);
			if(activityMap.containsKey(action.getActivity()))
			edge(action.getName(), action.getActivity().getName(),AcEdgeStyle);
		}
		for(Activity activity : activityMap.keySet()){
			edge(activityMap.get(activity), activity.getName(), EdgeStyle);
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
	
	private String makeActionLabel(OpaqueAction action){
		return action.getName() ; 
	}
	
	private String makeActivityLabel(Activity activity){
		return activity.getName(); 
	}
	
	private void separator() {
		builder.append("\n\n");
	}
	
	private void footer() {
		newline();
		builder.append("}");
	}
}

