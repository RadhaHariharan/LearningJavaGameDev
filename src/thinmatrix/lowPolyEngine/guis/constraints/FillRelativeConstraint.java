package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class FillRelativeConstraint extends AbstractRelativeConstraint{
	
	private float relGap;
	private UiConstraint posConstraint;

	public FillRelativeConstraint(float relGap) {
		this.relGap = relGap;
		super.setScaleOnly();
	}

	public FillRelativeConstraint() {
		this.relGap = 0;
		super.setScaleOnly();
	}

	@Override
	public void completeSetUp(UiConstraints otherConstraints) {
		this.posConstraint = isXAxis() ? otherConstraints.getX() : otherConstraints.getY();
		// TODO check not pos value
		// check other constraint is not aspect?
	}

	@Override
	public float getRelativeValue() {
		float relPos = posConstraint.getRelativeValue();
		float gap = relGap * getAspectLockedFactor();
		return 1 - (gap + relPos);
	}
	
	@Override
	public void setPixelValue(int pixels) {
		this.relGap = pixels / getParentPixelSize();
		notifyDimensionChange(true);
	}

	@Override
	public void setRelativeValue(float value) {
		if (relGap == value) {
			return;
		}
		this.relGap = value;
		notifyDimensionChange(!super.isPosValue());
	}

}
