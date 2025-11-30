package thinmatrix.lowPolyEngine.inputsOutputs.userInputs;

import thinmatrix.lowPolyEngine.engineMain.master.Engine;

class DoubleClickChecker {

	private static final float TIME_THRESHOLD = 0.3f;

	private final Mouse mouse;

	private float timeSinceLastClick = 0;
	private boolean hasMovedSinceLastClick = true;

	DoubleClickChecker(Mouse mouse){
		this.mouse = mouse;
	}

	void update(){
		if(mouse.isClickEvent(MouseButton.LEFT)) {
			timeSinceLastClick = 0;
			hasMovedSinceLastClick = false;
		}else{
			timeSinceLastClick += Engine.instance().getDelta();
			hasMovedSinceLastClick |= (mouse.getDx() != 0 || mouse.getDy() != 0);
		}
	}

	boolean isDoubleClickEvent(){
		return mouse.isClickEvent(MouseButton.LEFT) && timeSinceLastClick < TIME_THRESHOLD && !hasMovedSinceLastClick;
	}

}
