package thinmatrix.lowPolyEngine.guis.customCursor;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import thinmatrix.lowPolyEngine.utils.EngineUtils;

import java.io.File;

class CursorLoader {

	CursorLoader(){
	}

	Cursor load(File file, int xHot, int yHot) throws Exception{
		GLFWImage image = EngineUtils.loadGlfwImage(file);
		long id = GLFW.glfwCreateCursor(image, xHot, yHot);
		return new Cursor(id);
	}
	
}
