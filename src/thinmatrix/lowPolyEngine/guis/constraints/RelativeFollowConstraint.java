package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Positions the component after a sibling component, with a chosen relative gap.
 */
public class RelativeFollowConstraint extends AbstractRelativeConstraint {

	private final UiComponent component;

	private float gap;


	/**Positions the component after a sibling component, with a chosen relative gap.
	 * @param siblingComponent A sibling component to follow.
	 * @param relGap The gap between the two components, relative to the parent size.
	 */
	public RelativeFollowConstraint(UiComponent siblingComponent, float relGap) {
		this.gap = relGap;
		this.component = siblingComponent;
		super.setPosOnly();
	}

	@Override
	public void completeSetUp(UiConstraints otherConstraints) {

	}

	@Override
	public float getRelativeValue() {
		if(component == null)
			return gap;
		UiConstraints cons = component.positioning.getConstraints();
		float siblingRelPos = isXAxis() ? cons.getX().getRelativeValue() : cons.getY().getRelativeValue();
		float siblingSize = isXAxis() ? cons.getWidth().getRelativeValue() : cons.getHeight().getRelativeValue();
		return siblingRelPos + siblingSize + gap * super.getAspectLockedFactor();
	}


	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Cannot set pixel value for relative follow constraint");
	}

	@Override
	public void setRelativeValue(float value) {
		this.gap = value;
		notifyDimensionChange(false);
	}


}
