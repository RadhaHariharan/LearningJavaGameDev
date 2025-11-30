package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;
import thinmatrix.lowPolyEngine.guis.uiMain.Ui;

public class MouseFollowConstraint extends UiConstraint{

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {

	}

	@Override
	public float getRelativeValue() {
		return super.isXAxis() ? Ui.getMouse().getX() : Ui.getMouse().getY();
	}

	@Override
	public void setPixelValue(int pixels) {

	}

	@Override
	public void setRelativeValue(float value) {

	}

}
