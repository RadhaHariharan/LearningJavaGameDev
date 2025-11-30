package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Centers a component on a specific relative position value.
 */
public class CenterOnRelConstraint extends UiConstraint{

	private UiConstraint sizeConstraint;

	private float centerValue;

	public CenterOnRelConstraint(float centerPosRel) {
		super.setPosOnly();
		this.centerValue = centerPosRel;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.sizeConstraint = super.getSizeConstraint(otherConstraints);
	}

	@Override
	public float getRelativeValue() {
		float relSize = sizeConstraint.getRelativeValue();
		return centerValue - (relSize *0.5f);
	}

	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Can't set a pixel position value for a CenterOnConstraint!");
	}

	@Override
	public void setRelativeValue(float value) {
		if(this.centerValue == value)
			return;
		this.centerValue = value;
		notifyDimensionChange(false);
	}

}
