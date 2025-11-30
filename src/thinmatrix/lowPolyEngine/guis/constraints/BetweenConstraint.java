package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Constraints the size of a component to always stretch between two sibling components (with a specified padding).
 */
public class BetweenConstraint extends UiConstraint {

	private final UiComponent sibling1;
	private final UiComponent sibling2;
	private final int padding;


	/**
	 * @param sibling1 The first sibling component, to the left or above the component.
	 * @param sibling2 The second sibling component, to the right or below the component.
	 * @param padding The padding in pixels between the component and the siblings on either side.
	 */
	public BetweenConstraint(UiComponent sibling1, UiComponent sibling2, int padding) {
		super.setScaleOnly();
		this.sibling1 = sibling1;
		this.sibling2 = sibling2;
		this.padding = padding;
		super.setScaleOnly();
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {

	}

	@Override
	public float getRelativeValue() {
		float relPaddingTotal = super.pixelsToRelative(padding * 2);
		float leftSide = sibling1.positioning.getConstraints().getX().getRelativeValue() + sibling1.positioning.getConstraints().getWidth().getRelativeValue();
		float rightSide = sibling2.positioning.getConstraints().getX().getRelativeValue();
		return (rightSide - leftSide) - relPaddingTotal;
	}

	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Can't set a pixel scale value for a BetweenConstraint UI component!");
	}

	@Override
	public void setRelativeValue(float value) {
		System.err.println("Can't set a relative scale value for a BetweenConstraint UI component!");
	}

}
