package thinmatrix.lowPolyEngine.guis.customCursor;

import org.lwjgl.glfw.GLFW;
import thinmatrix.lowPolyEngine.inputsOutputs.windowing.Window;
import thinmatrix.toolbox.errors.ProgramError;

import java.io.File;
import java.util.HashSet;
import java.util.Set;

/**
 * Manages the creation of cursors and switching between different cursors.
 *
 */
public class CursorManager {
	
	private final Window window;
	private final CursorLoader loader;
	
	private final Set<Cursor> cursors = new HashSet<>();

	private Cursor currentCursor = null;
	
	CursorManager(Window window, CursorLoader loader){
		this.window = window;
		this.loader = loader;
	}
	
	/**
	 * Creates a new custom cursor that can be used in the game.
	 * @param file The png image file for the curor.
	 * @param xHot x position of hotspot, relative to top-left.
	 * @param yHot y position of hotspot, relative to top-left.
	 * @return The created cursor.
	 */
	public Cursor loadCursor(File file, int xHot, int yHot) {
		try {
			Cursor cursor = loader.load(file, xHot, yHot);
			cursors.add(cursor);
			return cursor;
		} catch (Exception e) {
			throw new ProgramError(e);
		}
	}

	/**
	 * Switches the current cursor to the given cursor. The cursor will be visible after this, even if it was previously hidden.
	 * @param cursor The cursor to switch to. Null if you want to hide the cursor.
	 */
	public void setCursor(Cursor cursor){
		if(currentCursor == cursor)
			return;
		if(cursor!=null) {
			GLFW.glfwSetCursor(window.getId(), cursor.id);
		}
		makeCursorVisible(cursor!=null);
		this.currentCursor = cursor;
	}
	
	/**Hide or show the mouse cursor.
	 * @param enabled True if the cursor should be visible.
	 */
	private void makeCursorVisible(boolean enabled) {
		GLFW.glfwSetInputMode(window.getId(), GLFW.GLFW_CURSOR, enabled ? GLFW.GLFW_CURSOR_NORMAL : GLFW.GLFW_CURSOR_DISABLED);
	}
	
	/**
	 * When the game closes, delete all cursors that were created.
	 */
	public void cleanUp() {
		for(Cursor cursor : cursors) {
			cursor.delete();
		}
	}
	
	public static CursorManager init(Window window) {
		CursorLoader loader = new CursorLoader();//could have different loaders
		return new CursorManager(window, loader);
	}

}
