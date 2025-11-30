package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Same as RelativeOtherConstraint but capped at a specific minimum rel value.
 *
 */
public class RelOtherMaxConstraint extends AbstractRelativeConstraint{
	
	private float padding;
	private float minValue;

	private UiConstraint sizeConstraint;

	public RelOtherMaxConstraint(float padding, float minValue) {
		this.padding = padding;
		this.minValue = minValue;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.sizeConstraint = isXAxis() ? otherConstraints.getWidth() : otherConstraints.getHeight();
	}

	@Override
	public float getRelativeValue() {
		float actualPadding = padding * getAspectLockedFactor();
		float size = sizeConstraint.getRelativeValue();
		float value = 1 - (size + actualPadding);
		return Math.max(value, minValue);
	}
	
	@Override
	public void setPixelValue(int pixels) {
		this.padding = pixels / super.getParentPixelSize();
		notifyDimensionChange(false);
	}

	@Override
	public void setRelativeValue(float padding) {
		if (this.padding == padding) {
			return;
		}
		this.padding = padding;
		notifyDimensionChange(false);
	}
}
