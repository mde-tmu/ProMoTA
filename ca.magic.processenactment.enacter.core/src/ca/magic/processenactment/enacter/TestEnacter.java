/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.enacter;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import ca.magic.processenactment.enacter.errors.EnactmentException;
import ca.magic.processenactment.enacter.errors.ParameterEnactmentException;
import ca.magic.processenactment.enacter.handlers.HandlerFactoryException;
import ca.magic.processenactment.enacter.handlers.IHandlerFactory;
import ca.magic.processenactment.enacter.handlers.IScheduleHandler;
import ca.magic.processenactment.enacter.handlers.ThreadedHandlerFactory;
import ca.magic.processenactment.schedule.*;

public class TestEnacter {
	
	public static class PrinterHandler implements IScheduleHandler {
		public static final String MESSAGE_PARAMETER_KEY = "message";
		private Throwable error = null;
		private IScheduleHandler.Status status = Status.Idle;
		private String msg = null;

		@Override
		public void execute() {
			status = Status.Running;
			System.out.println(msg);
			status = Status.Terminated;
		}

		@Override
		public Status getStatus() {
			return status;
		}

		@Override
		public Throwable getError() {
			return error;
		}

		@Override
		public void initialize(Map<String, Object> parameters) throws ParameterEnactmentException {
			Object o = parameters.get(MESSAGE_PARAMETER_KEY);
			
			if (o == null || !(o instanceof String)) {
				throw new ParameterEnactmentException("Missing parameter '" + MESSAGE_PARAMETER_KEY + "'.");
			}
			
			msg = (String)o;
		}
		
	}
	
	public static class PrinterHandlerFactory implements IHandlerFactory {
		@Override
		public void initialize(Schedule schedule) throws HandlerFactoryException {
		}

		@Override
		public IScheduleHandler get(String handlerId) throws HandlerFactoryException {
			if (handlerId.equals(PrinterHandler.class.getName()))
				return new PrinterHandler();
			else
				throw new HandlerFactoryException("Class not found");
		}
		
	}

	public static void main(String[] args) {
		ScheduleFactory factory = ScheduleFactory.eINSTANCE;
		Schedule schedule = factory.createSchedule();
		
		/*        f1                  j1
		A -> B -> || -> C11 -> C12 -> || -> D
		          || -----> C2 -----> ||
		*/
		Action actionA = factory.createAction();
		actionA.setHandlerClass(PrinterHandler.class.getName());
		actionA.addParameter(PrinterHandler.MESSAGE_PARAMETER_KEY, "A");
		actionA.setSchedule(schedule);
		
		Action actionB = factory.createAction();
		actionB.setHandlerClass(PrinterHandler.class.getName());
		actionB.addParameter(PrinterHandler.MESSAGE_PARAMETER_KEY, "B");
		actionB.setSchedule(schedule);
		
		Action actionC11 = factory.createAction();
		actionC11.setHandlerClass(PrinterHandler.class.getName());
		actionC11.addParameter(PrinterHandler.MESSAGE_PARAMETER_KEY, "C11");
		actionC11.setSchedule(schedule);
		
		Action actionC12 = factory.createAction();
		actionC12.setHandlerClass(PrinterHandler.class.getName());
		actionC12.addParameter(PrinterHandler.MESSAGE_PARAMETER_KEY, "C12");
		actionC12.setSchedule(schedule);
		
		Action actionC2 = factory.createAction();
		actionC2.setHandlerClass(PrinterHandler.class.getName());
		actionC2.addParameter(PrinterHandler.MESSAGE_PARAMETER_KEY, "C2");
		actionC2.addParameter("testUri", URI.createURI("http://www.eclipse.org/"));
		actionC2.setSchedule(schedule);
		
		Action actionD = factory.createAction();
		actionD.setHandlerClass(PrinterHandler.class.getName());
		actionD.addParameter(PrinterHandler.MESSAGE_PARAMETER_KEY, "D");
		actionD.addParameter("testEobj", actionB);
		actionD.setSchedule(schedule);
		
		Fork forkf1 = factory.createFork();
		forkf1.setSchedule(schedule);
		Join joinj1 = factory.createJoin();
		joinj1.setSchedule(schedule);
		
		actionA.setNext(actionB);
		actionB.setNext(forkf1);
		forkf1.getNext().add(actionC11);
		forkf1.getNext().add(actionC2);
		actionC11.setNext(actionC12);
		actionC12.setNext(joinj1);
		actionC2.setNext(joinj1);
		joinj1.getNext().add(actionD);
		
		// Schedule
		System.out.println("BEGINNING ENACTMENT");
		IEnacter ssts = new SequentialTokenEnacter(new ThreadedHandlerFactory(new PrinterHandlerFactory()), new SetTokenEngine());
		try {
			ssts.enact(schedule);
		} catch (EnactmentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("END OF ENACTMENT");
		
		org.eclipse.emf.ecore.resource.Resource.Factory.Registry reg = org.eclipse.emf.ecore.resource.Resource.Factory.Registry.INSTANCE;
		Map<String, Object> m = reg.getExtensionToFactoryMap();
        m.put("xmi", new XMIResourceFactoryImpl());
        
        ResourceSet resourceSet = new ResourceSetImpl();
		
		URI uri = URI.createFileURI("C:\\Users\\Guillaume\\Schedule.xmi");
		org.eclipse.emf.ecore.resource.Resource rsc = resourceSet.createResource(uri);
		rsc.getContents().add(schedule);
		try {
			rsc.save(Collections.EMPTY_MAP);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
