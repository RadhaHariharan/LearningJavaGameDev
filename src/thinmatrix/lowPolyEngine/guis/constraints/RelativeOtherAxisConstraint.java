package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * A constraint whose value is relative to the size of the other axis.
 */
public class RelativeOtherAxisConstraint extends UiConstraint {

	private float relativeValue;

	public RelativeOtherAxisConstraint(float value) {
		this.relativeValue = value;
	}
	
	public RelativeOtherAxisConstraint() {
		this.relativeValue = 1;
	}

	@Override
	public float getRelativeValue() {
		return super.isXAxis() ? getParent().positioning.getRelativeWidthCoords(relativeValue) : getParent().positioning.getRelativeHeightCoords(relativeValue);
	}

	@Override
	public void setPixelValue(int pixels) {
		this.relativeValue = pixels / super.getParentPixelSize();
		notifyDimensionChange(!super.isPosValue());
		System.err.println("RelativeFlipConstrain pixel setting, don't think this works");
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
