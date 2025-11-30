package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class RatioConstraint extends UiConstraint {

	private UiConstraint otherConstraint;
	private final float aspectRatio;

	public RatioConstraint(float aspect) {
		this.aspectRatio = aspect;
	}

	@Override
	public void completeSetUp(UiConstraints otherConstraints) {
		if (isPosValue()) {
			this.otherConstraint = isXAxis() ? otherConstraints.getY() : otherConstraints.getX();
		} else {
			this.otherConstraint = isXAxis() ? otherConstraints.getHeight() : otherConstraints.getWidth();
		}
	}

	@Override
	public float getRelativeValue() {
		float otherRelValue = otherConstraint.getRelativeValue();
		float relValue = isXAxis() ? getParent().positioning.getRelativeWidthCoords(otherRelValue)
				: getParent().positioning.getRelativeHeightCoords(otherRelValue);
		return relValue * aspectRatio;
	}
	
	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Can't set a pixel position value for an aspect ratio controlled UI constraint!");
	}

	@Override
	public void setRelativeValue(float value) {
		System.err.println("Can't set a relative position value for an aspect ratio controlled UI constraint!");
	}
	

}
