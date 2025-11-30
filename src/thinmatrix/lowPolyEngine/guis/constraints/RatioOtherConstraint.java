package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class RatioOtherConstraint extends UiConstraint  {
	
	private UiConstraint otherConstraint;
	private UiConstraint scaleConstraint;
	private final float aspectRatio;

	public RatioOtherConstraint(float aspect) {
		this.aspectRatio = aspect;
	}

	@Override
	public void completeSetUp(UiConstraints otherConstraints) {
		this.otherConstraint = isXAxis() ? otherConstraints.getY() : otherConstraints.getX();
		this.scaleConstraint = isXAxis() ? otherConstraints.getWidth() : otherConstraints.getHeight();
	}

	@Override
	public float getRelativeValue() {
		float otherRelValue = otherConstraint.getRelativeValue();
		float relValue = isXAxis() ? getParent().positioning.getRelativeWidthCoords(otherRelValue)
				: getParent().positioning.getRelativeHeightCoords(otherRelValue);
		float size = scaleConstraint.getRelativeValue();
		return 1 - ((relValue * aspectRatio) + size);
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
