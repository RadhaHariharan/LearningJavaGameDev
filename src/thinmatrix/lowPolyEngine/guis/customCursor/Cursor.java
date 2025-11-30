package thinmatrix.lowPolyEngine.guis.customCursor;

import org.lwjgl.glfw.GLFW;

public class Cursor{

	final long id;
	
	Cursor(long id){
		this.id = id;
	}

	void delete() {
		GLFW.glfwDestroyCursor(id);
	}

}
