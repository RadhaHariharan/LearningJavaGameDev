package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Positions a component in the correct position in a list of components. The list always scales to fit the parent and
 * the component are equally spaced. The outer padding can be chosen, the inner padding will be calculated.
 */
public class RelScalingArrayConstraint extends UiConstraint {

	private final int index;
	private final int arrayCount;
	private final float outerPadding;

	private UiConstraint sizeConstraint;

	/**
	 * @param index        The index of the component in the array.
	 * @param arrayCount   The number of components in the array.
	 * @param outerPadding The outer padding, relative to the parent's size (before the first component and after the
	 *                     last).
	 */
	public RelScalingArrayConstraint(int index, int arrayCount, float outerPadding) {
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
		float componentSizeRel = sizeConstraint.getRelativeValue();
		float totalGaps = (1f - 2 * outerPadding) - (arrayCount * componentSizeRel);
		float gapRel = totalGaps / (arrayCount - 1);
		return outerPadding + index * (componentSizeRel + gapRel);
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
