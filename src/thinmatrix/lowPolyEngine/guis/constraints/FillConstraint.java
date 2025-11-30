package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Stretches the scale of the UI to fill up the remaining space of the parent component, minus a specified pixel gap on
 * the far-side. If the position constraint is center, then it leaves the specified gap on both sides.
 */
public class FillConstraint extends UiConstraint {

	private int pixelGap;
	private UiConstraint posConstraint;
	private boolean centered = false;

	public FillConstraint(int pixelGap) {
		super.setScaleOnly();
		this.pixelGap = pixelGap;
	}

	public FillConstraint() {
		this.pixelGap = 0;
	}

	@Override
	public void completeSetUp(UiConstraints otherConstraints) {
		this.posConstraint = isXAxis() ? otherConstraints.getX() : otherConstraints.getY();
		this.centered = posConstraint instanceof CenterConstraint;
	}

	@Override
	public float getRelativeValue() {
		float parentSizePixels = isXAxis() ? getParent().positioning.getPixelWidth() : getParent().positioning.getPixelHeight();
		float relGap = pixelGap / parentSizePixels;
		float relPos = centered ? relGap : posConstraint.getRelativeValue();
		return 1 - (relGap + relPos);
	}

	@Override
	public void setPixelValue(int pixels) {
		if (pixelGap == pixels) {
			return;
		}
		this.pixelGap = pixels;
		notifyDimensionChange(true);
	}

	@Override
	public void setRelativeValue(float value) {
		float parentSizePixels = isXAxis() ? getParent().positioning.getPixelWidth() : getParent().positioning.getPixelHeight();
		this.pixelGap = Math.round(parentSizePixels * value);
		notifyDimensionChange(true);
	}

}
