package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Positions the component using values relative to its own size.
 */
public class RelativeSelfConstraint extends UiConstraint {

	private float value;

	private UiConstraint sizeConstraint;

	/**
	 * @param value The relative value to use - relative to this component's size (on the same axis).
	 */
	public RelativeSelfConstraint(float value) {
		this.value = value;
		super.setPosOnly();
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.sizeConstraint = super.getSizeConstraint(otherConstraints);
	}

	@Override
	public float getRelativeValue() {
		return sizeConstraint.getRelativeValue() * value;
	}

	public float getValue(){
		return value;
	}

	@Override
	public void setPixelValue(int pixels) {

	}

	@Override
	public void setRelativeValue(float value) {
		if(this.value == value)
			return;
		this.value = value;
		super.notifyDimensionChange(false);
	}
}
