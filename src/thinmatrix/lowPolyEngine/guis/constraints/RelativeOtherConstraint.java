package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class RelativeOtherConstraint extends AbstractRelativeConstraint{
	
	private float padding;

	private UiConstraint sizeConstraint;

	public RelativeOtherConstraint(float padding) {
		this.padding = padding;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.sizeConstraint = isXAxis() ? otherConstraints.getWidth() : otherConstraints.getHeight();
	}

	@Override
	public float getRelativeValue() {
		float actualPadding = padding * getAspectLockedFactor();
		float size = sizeConstraint.getRelativeValue();
		return 1 - (size + actualPadding);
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
