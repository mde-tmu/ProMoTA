package ca.magic.processenactment.enacter.processmodel.acceleohandler;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class AcceleoTransformationExtractor {
	private String outPath;
	
	public AcceleoTransformationExtractor(String outPath) {
		this.outPath = outPath;
	}
	
	public void extract() throws IOException {
		File folder = new File(outPath);
		for (File file : folder.listFiles()) {
			if (file.isHidden() || file.isDirectory() || file.toPath().toString().endsWith(".trace")) {
				continue;
			}
			
			if (new File(file.toPath().toAbsolutePath().toString() + ".trace").exists()) {
				continue;
			}
			
			String content;
			
			try {
				content = Files.readString(file.toPath());
			} catch (Exception e) {
				throw new IOException(
					"Error reading file. Is this not supposed to be in the " +	
					"generated directory?",
					e
				);
			}
			
			try {
				extractFile(file, content);
			} catch (Exception e) {
//				throw new IOException("Failed to extract model from acceleo output", e);
			}
			
		}
		
		System.out.println();
	}
	
	private void extractFile(File file, String body) throws IOException {
		System.out.println("body: " + body);
		String output = "";
		String content = body;
		
		ArrayList<Span> spanStack = new ArrayList();
		ArrayList<Span> spans = new ArrayList();
		int len = 0;
		
		while (content.length() > 0) {
			int openIdx = content.indexOf("{{");
			len += openIdx;
			
			if (openIdx < 0) {
				output += content;
				break;
			}
			
			output += content.substring(0, openIdx);
			
			
			content = content.substring(openIdx + 2);
			
			int endIdx = content.indexOf("}}");
			String tag = content.substring(0, endIdx);
			
			content = content.substring(endIdx + 2);
			
			if (tag.equals("/")) {
				Span span = spanStack.remove(spanStack.size() - 1);
				span.end = len;
				spans.add(span);
			} else {
				spanStack.add(new Span(tag, len));
			}
		}
		
		Files.writeString(file.toPath(), output);
		Files.writeString(Path.of(file.toPath() + ".trace"), spanString(spans, output));
	}
	
	private String spanString(ArrayList<Span> spans, String output) {
		// String out = "[\n";
		// for (Span s : spans) {
		// 	out += "    Span {";
		// 	out += "        \"tag\": \"" + s.tag + "\",\n";
		// 	out += "        \"start\": " + s.start + ",\n";
		// 	out += "        \"end\": " + s.end + "\n";
		// 	out += "    }\n";
		// }
		// out += "]\n";
		
		String out = "<?xml version=\"1.0\" encoding=\"ISO-8859-1\"?>\n"
				+ "<xmi:XMI xmi:version=\"2.0\" xmlns:xmi=\"http://www.omg.org/XMI\" xmlns:Trace=\"http://www.magic.ca/ProcessEnactment/LTrace\">\n";
		
		for (Span s : spans) {
			String start = offsetToLineCol(output, s.start);
			String end = offsetToLineCol(output, s.end);
			
			out += "  <Trace:AcceleoTraceLink sourceTag=\"" + s.tag + "\">\n";
			out += "    <targetSpan start=\"" + start + "\" end=\"" + end + "\" />\n";
			out += "  </Trace:AcceleoTraceLink>\n";
		}
		
		out += "</xmi:XMI>\n";
		
		return out;
	}
	
	private String offsetToLineCol(String text, int offset) {
		int col = 0;
		int line = 1;
		
		for (int i = 0; i < offset; i++) {
			char c = text.charAt(i);
			
			if (c == '\n') {
				col = 0;
				line += 1;
			} else {
				col += 1;
			}
		}
		
		return line + ":" + col;
	}
	
	private class Span {
		public String tag;
		public int start;
		public int end;
		
		public Span(String tag, int start) {
			this.tag = tag;
			this.start = start;
			this.end = Integer.MAX_VALUE;
		}
	}
	
	
}