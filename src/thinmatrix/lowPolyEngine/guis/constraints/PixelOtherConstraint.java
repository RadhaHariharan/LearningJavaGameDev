package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * A constraint that allows you to set the gap in pixels between the "other" (right or bottom) edge of the parent and
 * the "other" edge of this component. e.g. setting the padding to 10 when used as an x position constraint will
 * position the right edge of this component 10 pixels inside the right edge of the parent.
 */
public class PixelOtherConstraint extends UiConstraint {

	private int padding;

	private UiConstraint otherConstraint;

	/**
	 * @param padding The padding in pixels between the "far" (right or bottom) side of the parent and the far side of this component.
	 */
	public PixelOtherConstraint(int padding) {
		this.padding = padding;
		super.setPosOnly();
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.otherConstraint = isXAxis() ? otherConstraints.getWidth() : otherConstraints.getHeight();
	}

	@Override
	public float getRelativeValue() {
		float size = otherConstraint.getRelativeValue();
		float pad = isXAxis() ? getParent().positioning.pixelsToRelativeX(padding)
				: getParent().positioning.pixelsToRelativeY(padding);
		return 1 - (size + pad);
	}

	@Override
	public void setPixelValue(int pixels) {
		if (padding == pixels) {
			return;
		}
		this.padding = pixels;
		notifyDimensionChange(false);
	}

	@Override
	public void setRelativeValue(float value) {
		this.padding = Math.round(super.getParentPixelSize() * value);
		notifyDimensionChange(false);
	}

}
