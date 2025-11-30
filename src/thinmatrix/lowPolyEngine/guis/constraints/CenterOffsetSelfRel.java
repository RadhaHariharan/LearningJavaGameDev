package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class CenterOffsetSelfRel extends UiConstraint {

	private UiConstraint sizeConstraint;

	private final float offset;

	/**
	 * @param offset The offset from the center, relative to the size of this component.
	 */
	public CenterOffsetSelfRel(float offset) {
		this.offset = offset;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		//TODO check pos value
		this.sizeConstraint = isXAxis() ? otherConstraints.getWidth() : otherConstraints.getHeight();
	}

	@Override
	public float getRelativeValue() {
		float relSize = sizeConstraint.getRelativeValue();
		return ((1 - relSize) / 2f) + offset * relSize;
	}

	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Can't set a pixel position value for a centered UI component!");
	}

	@Override
	public void setRelativeValue(float value) {
		System.err.println("Can't set a relative position value for a centered UI component!");
	}

}