package thinmatrix.lowPolyEngine.inputsOutputs.stateControl;

import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Keyboard;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Mouse;

public abstract class InputUser {//TODO could all input user classes be together somewhere? Or some good way of quickly seeing all the current key bindings
	
	protected final MouseAccess mouse;
	protected final KeyboardAccess keyboard;
	
	protected InputUser(Mouse mouse, Keyboard keyboard){
		this.mouse = new MouseAccess(mouse);
		this.keyboard = new KeyboardAccess(keyboard);
	}

	void enableKeyboardUse(boolean enable) {
		keyboard.enable(enable);
	}
	
	void enableMouseUse(boolean enable) {
		mouse.enable(enable);
	}

}
