/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.visualizers;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import ca.magic.processenactment.schedule.Action;
import ca.magic.processenactment.schedule.Fork;
import ca.magic.processenactment.schedule.Join;
import ca.magic.processenactment.schedule.Node;
import ca.magic.processenactment.schedule.Schedule;
import ca.magic.processenactment.schedule.SchedulePackage;
import ca.magic.processenactment.visualizers.scheduleviz.*;

public class Schedule2Dot {
	private Schedule schedule;
	
	public Schedule2Dot(Schedule schedule) {
		this.schedule = schedule;
	}
	
	public String build() {
		DotDiagram diagram = new DotDiagram("Schedule");
		diagram.addNodeAttribute(new DotAttribute("shape", "box"));
		diagram.addNodeAttribute(new DotAttribute("style", "filled"));
		diagram.addEdgeAttribute(new DotAttribute("arrowsize", "0.8"));
		
		Map<Node,DotNode> trace = new HashMap<>();
		
		for (Node node : schedule.getNodes()) {
			DotNode dotnode = null;
			if (node instanceof Action)
				dotnode = new ScheduleActionNode((Action)node);
			else if (node instanceof Join)
				dotnode = new ScheduleJoinNode((Join)node);
			else if (node instanceof Fork)
				dotnode = new ScheduleForkNode((Fork)node);
			else {
				dotnode = new DotNode() {
					@Override
					protected String getNamePrefix() {
						return node.getClass().getSimpleName();
					}
				};
			}
			
			diagram.add(dotnode);
			trace.put(node, dotnode);
		}
		
		putEdges(diagram, trace, schedule.getInitialNodes());
		
		DotBuilder builder = new DotBuilder();
		diagram.generate(builder);
		return builder.build();
	}
	
	private void putEdges(DotDiagram diagram, Map<Node,DotNode> mapping, Collection<Node> nodes) {
		if (nodes.isEmpty())
			return;
		
		Set<Node> globalNexts = new HashSet<>();
		for (Node n : nodes) {
			Collection<Node> nexts = n.getNext();
			for (Node n2 : nexts) {
				DotEdge edge = new DotEdge(mapping.get(n), mapping.get(n2));
				diagram.add(edge);
			}
			globalNexts.addAll(nexts);
		}
		
		putEdges(diagram, mapping, globalNexts);
	}
	
	public static void main(String[] args) {
		// Expected: schedule2dot <schedule> <outputfile>
		if (args.length < 2) {
			System.err.println("Usage: schedule2dot <schedule> <output>");
			return;
		}
		
		File scheduleFile = new File(args[0]);
		String outputFile = args[1];
		
		org.eclipse.emf.ecore.resource.Resource.Factory.Registry reg = org.eclipse.emf.ecore.resource.Resource.Factory.Registry.INSTANCE;
        Map<String, Object> m = reg.getExtensionToFactoryMap();
        m.put(SchedulePackage.FILE_EXTENSION, new XMIResourceFactoryImpl());
        
        ResourceSet resourceSet = new ResourceSetImpl();
        
        resourceSet.getPackageRegistry().put(SchedulePackage.eINSTANCE.getNsURI(), SchedulePackage.eINSTANCE);
        
        org.eclipse.emf.ecore.resource.Resource rsc = resourceSet.getResource(URI.createFileURI(scheduleFile.getAbsolutePath()), true);
        Schedule schedule = (Schedule)rsc.getContents().get(0);
        
        Schedule2Dot s2d = new Schedule2Dot(schedule);
        String dot = s2d.build();
        
		try {
			FileWriter writer = new FileWriter(outputFile);
			writer.append(dot);
	        writer.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
