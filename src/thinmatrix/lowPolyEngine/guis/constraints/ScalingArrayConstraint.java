package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Used to position the component in the correct place in an array of components. The array always scales to fill the
 * parent (with optional outer padding). The inner padding between array components is therefore flexible and cannot be
 * set.
 */
public class ScalingArrayConstraint extends UiConstraint {

	private final int index;
	private final int arrayCount;
	private final int outerPadding;

	private UiConstraint sizeConstraint;

	/**
	 * @param index The index of the component in the array.
	 * @param arrayCount The size of the array.
	 * @param outerPadding The outer padding in pixels (before the first component and after the last).
	 */
	public ScalingArrayConstraint(int index, int arrayCount, int outerPadding) {
		this.index = index;
		this.arrayCount = arrayCount;
		this.outerPadding = outerPadding;
		super.setPosOnly();
	}


	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.sizeConstraint = super.getSizeConstraint(otherConstraints);
	}

	@Override
	public float getRelativeValue() {
		float paddingRel = super.pixelsToRelative(outerPadding);
		float componentSizeRel = sizeConstraint.getRelativeValue();
		float totalGaps = (1f - 2*paddingRel) - (arrayCount * componentSizeRel);
		float gapRel = totalGaps / (arrayCount - 1);
		return paddingRel + index * (componentSizeRel + gapRel);
	}

	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Cannot set pixel value of scaling array constraint");
	}

	@Override
	public void setRelativeValue(float value) {
		System.err.println("Cannot set relative value of scaling array constraint");
	}
}
