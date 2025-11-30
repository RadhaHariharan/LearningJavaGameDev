package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Centers a component on a specific pixel position value.
 */
public class CenterOnPxConstraint extends UiConstraint{


	private UiConstraint sizeConstraint;

	private int pixelPos;

	/**
	 * Centers a component on a specific pixel position value.
	 * @param pixelPos The pixel position (relative to parent's origin) to center on.
	 */
	public CenterOnPxConstraint(int pixelPos) {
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
		float centerValue = super.pixelsToRelative(pixelPos);
		return centerValue - (relSize *0.5f);
	}

	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Can't set a pixel position value for a CenterOnConstraint!");
	}

	@Override
	public void setRelativeValue(float value) {
		System.err.println("Can't set a relative position value for a CenterOnConstraint!");
	}

}
