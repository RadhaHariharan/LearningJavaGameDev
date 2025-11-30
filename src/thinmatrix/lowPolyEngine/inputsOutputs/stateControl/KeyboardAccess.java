package thinmatrix.lowPolyEngine.inputsOutputs.stateControl;

import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Keyboard;

import java.util.ArrayList;
import java.util.List;

public class KeyboardAccess {

	private static final List<Integer> EMPTY_LIST = new ArrayList<>();

	private final Keyboard keyboard;

	private boolean enabled = false;

	KeyboardAccess(Keyboard keyboard){
		this.keyboard = keyboard;
	}

	public boolean isEnabled() {
		return enabled;
	}

	void enable(boolean enable) {
		this.enabled = enable;
	}

	public boolean isKeyDown(int key){
		return enabled && keyboard.isKeyDown(key);
	}

	public boolean keyPressEvent(int key){
		return enabled && keyboard.keyPressEvent(key);
	}

	public boolean keyPressEvent(int key, boolean checkRepeats){
		return enabled && keyboard.keyPressEvent(key, checkRepeats);
	}

	public boolean keyReleaseEvent(int key){
		return enabled && keyboard.keyReleaseEvent(key);
	}

	public List<Integer> getChars() {
		if(!enabled)
			return EMPTY_LIST;
		return keyboard.getChars();
	}


}
