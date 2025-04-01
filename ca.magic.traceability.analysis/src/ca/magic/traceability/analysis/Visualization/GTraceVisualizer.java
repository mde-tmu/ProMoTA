package ca.magic.traceability.analysis.Visualization;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;

import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.IPath;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.util.EcoreUtil;

import Trace.AcceleoTraceLink;
import Trace.Span;
import Trace.TraceLink;

public class GTraceVisualizer {
	private ArrayList<TraceLink> traceLinks;
	private ArrayList<AcceleoTraceLink> acceleoTraceLinks;
	private StringBuilder builder;
	
	public GTraceVisualizer(ArrayList<TraceLink> traceLinks, ArrayList<AcceleoTraceLink> acceleoTraceLinks) {
		this.traceLinks = traceLinks;
		this.acceleoTraceLinks = acceleoTraceLinks;
		this.builder = new StringBuilder();
	}
	
	public void generateGraphviz() {
		builder.append("digraph GTrace {");
		this.newline();
		builder.append("    node[shape=\"box\" style=\"filled\"]");
		this.newline();
		builder.append("    edge[arrowsize=\"0.8\"]");
		this.newline();
		
		this.links();
		
		builder.append("}");
		this.newline();
		
		IPath wproot = ResourcesPlugin.getWorkspace().getRoot().getLocation().makeAbsolute();

		try {
			Files.write(
				wproot.append("gtrace.dot").toFile().toPath(),
				Arrays.asList(builder.toString().split("\n")),
				Charset.forName("UTF-8")
			);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private void newline() {
		builder.append("\n");
	}
	
	private String uriToLabel(URI uri) {
		return uri.lastSegment() + "#" + uri.fragment();
	}
	
	private void links() {
		for (TraceLink tl : traceLinks) {
			builder.append("    \"" + tl.getRuleName() + "\" [fillcolor=\"#ff11a8\"]");
			this.newline();
			
			String source = uriToLabel(EcoreUtil.getURI(tl.getSourceElements().get(0)));
			String target = uriToLabel(EcoreUtil.getURI(tl.getTargetElements().get(0)));

			builder.append("    \"" + source + "\" [fillcolor=\"#11c3ff\"]");
			this.newline();
			builder.append("    \"" + target + "\" [fillcolor=\"#11c3ff\"]");
			this.newline();
			
			builder.append("    \"" + source + "\" -> \"" + tl.getRuleName() + "\";");
			this.newline();
			builder.append("    \"" + tl.getRuleName() + "\" -> \"" + target + "\";");
			this.newline();
		}
		
		int idx = 0;
		for (AcceleoTraceLink l : acceleoTraceLinks) {
			Span targetSpan = l.getTargetSpan();
			String target = "out.c[" + targetSpan.getStart() + " - " + targetSpan.getEnd() + "]";
			String source = uriToLabel(EcoreUtil.getURI(traceLinks.get(idx).getTargetElements().get(0)));
			String ruleName = "GenerateC";

			builder.append("    \"" + ruleName + "\" [fillcolor=\"#ff11a8\"]");
			this.newline();
			builder.append("    \"" + target + "\" [fillcolor=\"#11c3ff\"]");
			this.newline();
			builder.append("    \"" + source + "\" [fillcolor=\"#11c3ff\"]");
			this.newline();
			builder.append("    \"" + source + "\" -> \"" + ruleName + "\";");
			this.newline();
			builder.append("    \"" + ruleName + "\" -> \"" + target + "\";");
			this.newline();
			idx += 1;
		}
	}
}
