package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class RelativeConstraint extends AbstractRelativeConstraint {

	private float relativeValue;

	public RelativeConstraint(float value) {
		this.relativeValue = value;
	}

	@Override
	public float getRelativeValue() {
		return relativeValue * super.getAspectLockedFactor();
	}

	@Override
	public void setPixelValue(int pixels) {
		this.relativeValue = pixels / super.getParentPixelSize();
		notifyDimensionChange(!super.isPosValue());
	}

	@Override
	public void setRelativeValue(float value) {
		if (relativeValue == value) {
			return;
		}
		this.relativeValue = value;
		notifyDimensionChange(!super.isPosValue());
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {

	}

}
