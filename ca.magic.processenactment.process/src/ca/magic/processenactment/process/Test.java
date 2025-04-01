package ca.magic.processenactment.process;

import java.util.Collection;

import org.eclipse.emf.common.util.URI;


public class Test {

	public static void main(String[] args) {
		ProcessFactory factory = ProcessFactory.eINSTANCE;
		
		Process p = factory.createProcess();
		p.getCommand().add("perl");
		p.getCommand().add("test.pl");
		
		ModelValue mv1 = factory.createModelValue();
		mv1.setDirection(Direction.INPUT);
		mv1.setMetaModel(URI.createURI("http://www.example.org/metamodel"));
		mv1.setMetaModelReference("metamodel");
		mv1.setModel(URI.createURI("file:/test/model.xmi"));
		mv1.setModelReference("model");
		
		FixedValue fv1 = factory.createFixedValue();
		fv1.setValue("45");
		
		FixedValue fv2 = factory.createFixedValue();
		fv2.setValue("/usr/local");
		
		OrderedParameter op1 = factory.createOrderedParameter();
		op1.setOrder(1);
		op1.setProcess(p);
		op1.setValue(mv1);
		
		KeyedParameter kp1 = factory.createKeyedParameter();
		kp1.setKey("-f");
		kp1.setValue(fv1);
		kp1.setProcess(p);
		
		KeyedParameter kp2 = factory.createKeyedParameter();
		kp2.setKey("--prefix");
		kp2.setValue(fv2);
		kp2.setSeparator("=");
		kp2.setProcess(p);
		
		Collection<String> result = null;
		try {
			result = p.compose();
		} catch (IncompatibleOrdersException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (CompositionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for (String s : result)
			System.out.println(s);
	}

}
