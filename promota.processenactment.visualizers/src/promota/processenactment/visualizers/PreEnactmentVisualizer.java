package ca.magic.processenactment.visualizers;


import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;


import ca.magic.processenactment.MgM.Derived;
import ca.magic.processenactment.MgM.Direction;
import ca.magic.processenactment.MgM.MegaModel;
import ca.magic.processenactment.MgM.MetaData;
import ca.magic.processenactment.MgM.MgMPackage;
import ca.magic.processenactment.MgM.Model;
import ca.magic.processenactment.MgM.Origin;
import ca.magic.processenactment.MgM.Profile;
import ca.magic.processenactment.MgM.Resource;
import ca.magic.processenactment.MgM.Transformation;
import ca.magic.processenactment.MgM.TransformationInOut;
import ca.magic.processenactment.MgM.UMLModel;
import ca.magic.processenactment.MgM.Unknown;
import ca.magic.processenactment.MgM.UserProvided;
import ca.magic.processenactment.enacter.processmodel.acceleohandler.AcceleoTransformationHandler;
import ca.magic.processenactment.enacter.processmodel.atlhandler.ATLTransformationHandler;

public class PreEnactmentVisualizer {
	private final static Map<EClass,String[]> NodesStyles = new HashMap<>();
	private final static String INDENT = "    ";
	private final static Map<Transformation, String> LTraceMap = ATLTransformationHandler.getLtraceMap() ;
	private final static Map<URI, String> AcceleoLTraceMap = AcceleoTransformationHandler.getLtraceMap() ;
	private final static Map<String, String[]> LTraceStyles = new HashMap<>();
	static {
		NodesStyles.put(MgMPackage.eINSTANCE.getModel()         , new String[] { "fillcolor", str("#ff9a5980"), "shape", "hexagon" });
		NodesStyles.put(MgMPackage.eINSTANCE.getMetaModel()     , new String[] { "fillcolor", str("#70ff8a80"), "shape", "trapezium" });
		NodesStyles.put(MgMPackage.eINSTANCE.getTransformation(), new String[] { "fillcolor", str("#b873ff80"), "shape", "parallelogram" });
		NodesStyles.put(MgMPackage.eINSTANCE.getProfile()       , new String[] { "fillcolor", str("#63ffdc80"), "shape", "trapezium" });
		NodesStyles.put(MgMPackage.eINSTANCE.getUMLModel()      , new String[] { "fillcolor", str("#ff9a5980") });
		NodesStyles.put(MgMPackage.eINSTANCE.getProcessModel()  , new String[] { "fillcolor", str("#ff75a680") });
		NodesStyles.put(MgMPackage.eINSTANCE.getWeavingModel()  , new String[] { "fillcolor", str("#ff75a680") });
		
		for(String trace : LTraceMap.values()){
			LTraceStyles.put(trace         , new String[] { "fillcolor", str("#87ceeb") });
		}
	}
	
	private String[] lTraceStyle = new String[] { "fillcolor", str("#87ceeb") };
	
	private final static String[] ConformanceEdgeStyle = new String[] {
			"color", str("#5425c2"),
			"style", str("dashed"),
			"arrowhead", "onormal"
	};
	
	private final static String[] ProfileEdgeStyle = new String[] {
			"color", str("#5425c2"),
			"style", str("dashed"),
			"arrowhead", "onormal"
	};
	
	private final MegaModel mgm;
	private StringBuffer builder = null;
	private Set<String> processed = null;
	
	public PreEnactmentVisualizer(MegaModel mgm) {
		this.mgm = mgm;
	}
	
	public String build() {
		builder = new StringBuffer();
		processed = new HashSet<>();
		header();
		
		// Nodes
		for (Resource r : mgm.getResources()) {
			if (processed.contains(r))
				continue;
			
			Resource latest = r.getHistory().latest(false);
			node(latest.getName(), makeLabel(latest), NodesStyles.get(latest.eClass()));
			processed.add(latest.getName());
		}
		
		for(String trace : LTraceMap.values()){
			if (processed.contains(trace))
				continue;
			
			node(trace, trace, lTraceStyle);
			processed.add(trace);
		}
		
		// Acceleo-specific trace models.
		for (String trace : AcceleoLTraceMap.values()) {
			if (processed.contains(trace))
				continue;

			node(trace, trace, lTraceStyle);
			processed.add(trace);
		}
		
		
		separator();
		
		// Edges
		for (String n : processed) {
			Resource r = mgm.get(n, null, false);
			if (r instanceof Model) {
				Model model = (Model)r;
				if (model.getConformsTo() != null)
					edge(model.getName(), model.getConformsTo().getName(), ConformanceEdgeStyle);
			}
			
			if (r instanceof UMLModel) {
				UMLModel model = (UMLModel)r;
				for (Profile p : model.getProfiles()) {
					edge(model.getName(), p.getName(), ProfileEdgeStyle);
				}
			}
			
			if (r instanceof Transformation) {
				Transformation trans = (Transformation)r;
				for (TransformationInOut tio : trans.getInouts()) {
					String[] label = new String[] { "label", str("<" + tio.getReference() + ">") };
					if (tio.getDirection() == Direction.IN)
						edge(tio.getMetamodel().getName(), trans.getName(), label);
					else
						edge(trans.getName(), tio.getMetamodel().getName(), label);
				}
			}
		}
		
		for(Transformation transformation : LTraceMap.keySet()){
			String[] label = new String[] { "label", str("<Trace>") };
			edge(transformation.getName(), LTraceMap.get(transformation), label);
		}
		
		for(String trace : AcceleoLTraceMap.values()){
			String[] label = new String[] { "label", str("<Trace>") };
			edge(trace.replaceFirst("^TraceModel_", "") + ".java", trace, label);
		}
		
		for(String trace : LTraceMap.values()){
			edge(trace, "LTrace", ConformanceEdgeStyle);
		}
		
		for(String trace : AcceleoLTraceMap.values()){
			edge(trace, "LTrace", ConformanceEdgeStyle);
		}
		
		footer();
		return builder.toString();
	}
	
	private void newline() {
		builder.append('\n');
	}
	
	private void indent() {
		builder.append(INDENT);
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
	
	private void footer() {
		newline();
		builder.append("}");
	}
	
	private void separator() {
		builder.append("\n\n");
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
	
	private static String str(String s) {
		return "\"" + s + "\"";
	}
	
	private static String makeLabel(Resource r) {
		StringBuffer builder = new StringBuffer();
		builder.append(makeOrigin(r.getOrigin()));
		if (!r.isExists()) builder.append("<i>");
		builder.append(r.getName());
		if (!r.isExists()) builder.append("</i>");
		builder.append("<br/>");
		builder.append(makeUri(r.getUri()));
		builder.append("<br/>");
		builder.append(makeMetaData(r.getMetadata()));
		builder.append("<br/>");
		return builder.toString();
	}
	
	private static String makeOrigin(Origin o) {
		if (o instanceof Unknown)
			return "?";
		else if (o instanceof UserProvided)
			return "";
		else if (o instanceof Derived) {
			return "#";
		}
		
		return null;
	}
	
	private static String makeUri(URI u) {
		StringBuffer builder = new StringBuffer();
		builder.append('[');
		builder.append((u != null ? u.toString() : "<null>"));
		builder.append(']');
		return builder.toString();
	}
	
	private static String makeMetaData(MetaData md) {
		if (md == null)
			return "{}";
		StringBuffer builder = new StringBuffer();
		builder.append('{');
		
		if (md.getTimestamp() != null)
			builder.append(md.getTimestamp().toDate().toString());
		else
			builder.append("--");
		
		builder.append(", v ");
		
		if (md.getVersion() == null || md.getVersion().isEmpty())
			builder.append("?");
		else
			builder.append(md.getVersion());
		
		builder.append('}');
		return builder.toString();
	}
	
	public static void buildDot(MegaModel megamodel, String file) throws IOException {
		PreEnactmentVisualizer builder = new PreEnactmentVisualizer(megamodel);
		String result = builder.build();
		
		FileWriter writer = new FileWriter(file);
		writer.append(result);
		writer.close();
	}

}
