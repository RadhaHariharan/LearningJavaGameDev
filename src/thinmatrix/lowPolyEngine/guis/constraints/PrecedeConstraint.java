package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Used to position a component before (to the left or above) another sibling component, with a specified gap in pixels.
 */
public class PrecedeConstraint extends UiConstraint {

	private final UiComponent sibling;

	private int pixelGap;

	private UiConstraint sizeConstraint;

	/**
	 * @param sibling The sibling component.
	 * @param pixelGap The gap in pixels between the two components.
	 */
	public PrecedeConstraint(UiComponent sibling, int pixelGap) {
		this.pixelGap = pixelGap;
		this.sibling = sibling;
		super.setPosOnly();
	}

	@Override
	public void completeSetUp(UiConstraints otherConstraints) {
		this.sizeConstraint = super.getSizeConstraint(otherConstraints);
	}

	@Override
	public float getRelativeValue() {
		float relGap = pixelGap / getParentPixelSize();
		float componentRelSize = sizeConstraint.getRelativeValue();
		if(sibling == null)
			return 1 - (relGap + componentRelSize);
		UiConstraints siblingCons = sibling.positioning.getConstraints();
		float siblingRelPos = isXAxis() ? siblingCons.getX().getRelativeValue() : siblingCons.getY().getRelativeValue();
		float siblingSize = isXAxis() ? siblingCons.getWidth().getRelativeValue() : siblingCons.getHeight().getRelativeValue();
		return siblingRelPos - (relGap+componentRelSize);
	}


	@Override
	public void setPixelValue(int pixels) {
		if(pixelGap == pixels) {
			return;
		}
		this.pixelGap = pixels;
		notifyDimensionChange(false);
	}

	@Override
	public void setRelativeValue(float value) {
		this.pixelGap = Math.round(super.getParentPixelSize() * value);
		notifyDimensionChange(false);
	}
}
