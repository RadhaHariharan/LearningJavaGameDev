package thinmatrix.lowPolyEngine.utils;

import org.lwjgl.glfw.GLFWImage;
import thinmatrix.toolbox.images.RawByteImage;

import java.io.File;

public class EngineUtils {
	
	public static GLFWImage loadGlfwImage(File file) throws Exception {
		RawByteImage rawImage = RawByteImage.load(file);
		GLFWImage image = GLFWImage.malloc();
		image.set(rawImage.getWidth(), rawImage.getHeight(), rawImage.getImage());
		return image;
	}

}
