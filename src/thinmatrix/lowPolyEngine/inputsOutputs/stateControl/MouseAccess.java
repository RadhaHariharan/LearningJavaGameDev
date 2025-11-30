package thinmatrix.lowPolyEngine.inputsOutputs.stateControl;

import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Mouse;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.MouseButton;

public class MouseAccess {

	private final Mouse mouse;

	private boolean enabled = false;

	MouseAccess(Mouse mouse){
		this.mouse = mouse;
	}

	void enable(boolean enable) {
		this.enabled = enable;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public boolean isButtonDown(MouseButton button){
		return enabled && mouse.isButtonDown(button);
	}

	public boolean isClickEvent(MouseButton button){
		return enabled && mouse.isClickEvent(button);
	}

	public boolean isReleaseEvent(MouseButton button){
		return enabled && mouse.isReleaseEvent(button);
	}

	public boolean isButtonHeld(MouseButton button){
		return enabled && mouse.isButtonHeld(button);
	}

	public boolean isShortClick(MouseButton button){
		return enabled && mouse.isShortClick(button);
	}

	public float getDx(){
		if(!enabled)
			return 0;
		return mouse.getDx();
	}

	public float getDy(){
		if(!enabled)
			return 0;
		return mouse.getDy();
	}

	public float getScroll(){
		if(!enabled)
			return 0;
		return mouse.getScroll();
	}

}
