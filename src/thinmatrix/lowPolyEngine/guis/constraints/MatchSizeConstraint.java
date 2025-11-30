package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Scale only. Matches the size of a sibling component.
 */
public class MatchSizeConstraint extends UiConstraint {

	private final UiComponent sibling;

	public MatchSizeConstraint(UiComponent sibling) {
		super.setScaleOnly();
		this.sibling = sibling;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {

	}

	@Override
	public float getRelativeValue() {
		UiConstraints siblingCons = sibling.positioning.getConstraints();
		UiConstraint siblingSize = super.isXAxis() ? siblingCons.getWidth() : siblingCons.getHeight();
		return siblingSize.getRelativeValue();
	}

	@Override
	public void setPixelValue(int pixels) {

	}

	@Override
	public void setRelativeValue(float value) {

	}
}
