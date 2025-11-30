package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class TextHeightConstraint extends UiConstraint{
	
	private int heightPixels;

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {

	}

	@Override
	public float getRelativeValue() {
		return (float) heightPixels / super.getParentPixelSize();
	}

	@Override
	public void setPixelValue(int pixels) {
		this.heightPixels = pixels;
		notifyDimensionChange(false);//TODO bit dodgy. Done only so that position is recalculated in case it relies on text height (e.g. y centered)
	}

	@Override
	public void setRelativeValue(float value) {
		this.heightPixels = (int) (super.getParentPixelSize() * value);
	}

}
