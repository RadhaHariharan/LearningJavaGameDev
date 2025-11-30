package thinmatrix.lowPolyEngine.inputsOutputs.userInputs;

import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Keyboard {

	private final Set<Integer> keysPressedThisFrame = new HashSet<>();
	private final Set<Integer> keysRepeatedThisFrame = new HashSet<>();
	private final Set<Integer> keysReleasedThisFrame = new HashSet<>();
	private final Set<Integer> keysDown = new HashSet<>();
	private final List<Integer> charsThisFrame = new ArrayList<>();

	public Keyboard(long windowId) {
		addKeyListener(windowId);
		addTextListener(windowId);
	}

	protected Keyboard() {
	}

	public void update() {
		keysPressedThisFrame.clear();
		keysReleasedThisFrame.clear();
		keysRepeatedThisFrame.clear();
		charsThisFrame.clear();;
	}

	public boolean isKeyDown(int key) {
		return keysDown.contains(key);
	}

	public List<Integer> getChars() {
		return charsThisFrame;
	}

	public boolean keyPressEvent(int key) {
		return keysPressedThisFrame.contains(key);
	}

	public boolean keyPressEvent(int key, boolean checkRepeats) {
		return keysPressedThisFrame.contains(key) || (checkRepeats && keysRepeatedThisFrame.contains(key));
	}

	public boolean keyReleaseEvent(int key) {
		return keysReleasedThisFrame.contains(key);
	}
	
	public boolean isAnyKeyPressed() {
		return !keysPressedThisFrame.isEmpty();
	}

	private void reportKeyPress(int key) {
		keysDown.add(key);
		keysPressedThisFrame.add(key);
	}

	private void reportKeyRelease(int key) {
		keysDown.remove(((Integer) key));
		keysReleasedThisFrame.add(key);
	}

	private void addTextListener(long windowId) {
		GLFW.glfwSetCharCallback(windowId, (window, unicode) -> {
			charsThisFrame.add(unicode);
		});
	}

	private void addKeyListener(long windowId) {
		GLFW.glfwSetKeyCallback(windowId, (window, key, scancode, action, mods) -> {
			if (action == GLFW.GLFW_PRESS) {
				reportKeyPress(key);
			} else if (action == GLFW.GLFW_RELEASE) {
				reportKeyRelease(key);
			} else if (action == GLFW.GLFW_REPEAT) {
				keysRepeatedThisFrame.add(key);
			}
		});
	}

}
