package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * Used to position a component a certain amount of pixels after (to the right or below) another sibling component, with
 * a specified gap.
 */
public class FollowConstraint extends UiConstraint {

	private final UiComponent component;

	private int value;

	/**
	 * @param pixelGap  The gap in pixels between the two components.
	 * @param component The sibling component to follow.
	 */
	public FollowConstraint(int pixelGap, UiComponent component) {
		this.value = pixelGap;
		this.component = component;
		super.setPosOnly();
	}

	/**
	 * @param pixelGap        The gap in pixels between the two components.
	 * @param component       The sibling component to follow. If null, the gap will be relative to the parent
	 *                        component's zero.
	 * @param padFirstElement Whether to pad the first element. If false, a component with nothing to follow will use
	 *                        zero padding.
	 */
	public FollowConstraint(int pixelGap, UiComponent component, boolean padFirstElement) {
		this.value = (!padFirstElement && component == null) ? 0 : pixelGap;
		this.component = component;
		super.setPosOnly();
	}

	/**
	 * @param pixelGap            The gap in pixels between the two components.
	 * @param component           The sibling component to follow. If null, the gap will be relative to the parent
	 *                            component's zero.
	 * @param firstElementPadding The padding to use for the first element. If component is null, this will be used for
	 *                            the first element's padding. Ignored if component is not null.
	 */
	public FollowConstraint(int pixelGap, UiComponent component, int firstElementPadding) {
		this.value = (component == null) ? firstElementPadding : pixelGap;
		this.component = component;
		super.setPosOnly();
	}

	@Override
	public void completeSetUp(UiConstraints otherConstraints) {

	}

	@Override
	public float getRelativeValue() {
		float relValue = value / getParentPixelSize();
		if (component == null)
			return relValue;
		UiConstraints cons = component.positioning.getConstraints();
		float siblingRelPos = isXAxis() ? cons.getX().getRelativeValue() : cons.getY().getRelativeValue();
		float siblingSize = isXAxis() ? cons.getWidth().getRelativeValue() : cons.getHeight().getRelativeValue();
		return siblingRelPos + siblingSize + relValue;
	}


	@Override
	public void setPixelValue(int pixels) {
		if (value == pixels) {
			return;
		}
		this.value = pixels;
		notifyDimensionChange(false);
	}

	@Override
	public void setRelativeValue(float value) {
		this.value = Math.round(super.getParentPixelSize() * value);
		notifyDimensionChange(false);
	}

}
