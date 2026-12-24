package ca.magic.processenactment.enacter.processmodel.acceleohandler;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class AcceleoTransformationAugmenter {
	public static void augment(String sourceMtlPath, String augmentedMtlPath) throws IOException {
//		String sourceJavaPath = sourceMtlPath.replaceAll("", augmentedMtlPath)
//		Files.write(new File(sourceMtlPath.replaceAll(".mtl$", ".java")), ;
		
		String source = readFile(sourceMtlPath);
		
		String out = source
				.replaceAll("GenerateC", "GenerateC_AUGMENTED")
				.replaceAll("(\\[for \\([^|]+\\|\\W+([^)]+)\\)\\])", "$0{{$2}}")
				.replaceAll("\\[/for\\]", "{{/}}$0");
		
		Files.write(new File(augmentedMtlPath).toPath(), out.getBytes());
		System.out.println("Done.");
	}
	
	public static String readFile(String path) throws IOException {
		return Files.readString(new File(path).toPath());
	}
}
