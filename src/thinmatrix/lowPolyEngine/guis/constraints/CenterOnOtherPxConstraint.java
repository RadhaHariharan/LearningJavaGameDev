package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Position constraint. Centers a component on a specific pixel position value from the opposite edge (bottom or right) of the parent.
 */
public class CenterOnOtherPxConstraint extends UiConstraint {

	private UiConstraint sizeConstraint;

	private int pixelPos;

	/**
	 * Position constraint. Centers a component on a specific pixel position value from the opposite edge (bottom or right) of the parent.
	 * @param pixelPos The pixel position (relative to parent's opposite edge) to center on.

	 */
	public CenterOnOtherPxConstraint(int pixelPos) {
		super.setPosOnly();
		this.pixelPos = pixelPos;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.sizeConstraint = super.getSizeConstraint(otherConstraints);
	}

	@Override
	public float getRelativeValue() {
		float relSize = sizeConstraint.getRelativeValue();
		float centerValue = 1 - super.pixelsToRelative(pixelPos);
		return centerValue - (relSize *0.5f);
	}

	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Can't set a pixel position value for a CenterOnOtherPxConstraint!");
	}

	@Override
	public void setRelativeValue(float value) {
		System.err.println("Can't set a relative position value for a CenterOnOtherPxConstraint!");
	}
}
