package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;
import thinmatrix.toolbox.errors.ProgramError;

/**
 * A positional constraint which positions the component in its place in an array. The array is centered in the parent.
 * The inner padding is set, as is the item size. The number of items in the array must be known in advance. The outer
 * padding varies. There's no guarantee that the array will stay within the bounds of the parent.
 */
public class CenteredArrayConstraint extends UiConstraint {

	private final int index;
	private final int arrayCount;
	private final int innerPadding;

	private UiConstraint sizeConstraint;

	public CenteredArrayConstraint(int index, int arrayCount, int innerPadding) {
		this.index = index;
		this.arrayCount = arrayCount;
		this.innerPadding = innerPadding;
		super.setPosOnly();
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.sizeConstraint = super.getSizeConstraint(otherConstraints);
	}

	@Override
	public float getRelativeValue() {
		float paddingRel = super.pixelsToRelative(innerPadding);
		float itemStep = sizeConstraint.getRelativeValue() + paddingRel;
		float lineStart = (1 - arrayCount * itemStep + paddingRel) / 2;
		return lineStart + index * itemStep;
	}

	@Override
	public void setPixelValue(int pixels) {
		throw new ProgramError("Cannot set pixel value of centered array constraint");
	}

	@Override
	public void setRelativeValue(float value) {
		throw new ProgramError("Cannot set relative value of centered array constraint");
	}
}
