package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class PixelConstraint extends UiConstraint {

	private int value;
	private final boolean flipAxis;

	public PixelConstraint(int value) {
		this.value = value;
		this.flipAxis = false;
	}

	public PixelConstraint(int value, boolean flipAxis) {
		this.value = value;
		this.flipAxis = flipAxis;
	}

	@Override
	public void completeSetUp(UiConstraints otherConstraints) {

	}

	@Override
	public float getRelativeValue() {
		float parentSizePixels = super.getParentPixelSize();
		float relValue = value / parentSizePixels;
		if (flipAxis) {
			return 1 - relValue;
		}
		return relValue;
	}
	
	@Override
	public float getScreenSpaceScale() {
		float multiplier = super.isXAxis() ? super.getParent().positioning.getScreenWidthMultiplier() :
			super.getParent().positioning.getScreenHeightMultiplier();
		return value * multiplier;
	}

	@Override
	public void setPixelValue(int pixels) {
		if(value == pixels) {
			return;
		}
		this.value = pixels;
		notifyDimensionChange(!super.isPosValue());
	}

	@Override
	public void setRelativeValue(float value) {
		value = flipAxis ? 1 - value : value;
		this.value = Math.round(super.getParentPixelSize() * value);
		notifyDimensionChange(!super.isPosValue());
	}

}
