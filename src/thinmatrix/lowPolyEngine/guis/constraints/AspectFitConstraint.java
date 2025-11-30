package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * This is a scale only constraint. It allows the component to scale with the parent (filling it exactly) while
 * within the given aspect ratio bounds. When the aspect ratio of the parent gets too large or small, the component's aspect ratio is
 * fixed at the max or min and the component is scaled so that it fills the parent on one axis (the other axis will be smaller than the parent).
 * Good for filling a parent with content while ensuring that the content doesn't get too stretched or squashed.
 */
public class AspectFitConstraint extends UiConstraint {

	private final float maxAspectRatio;
	private final float normalRelSize;

	/**
	 * See @AspectFitConstraint for info on this constraint.
	 * @param maxAspectRatio This is the maximum aspect ratio for THIS axis, relative to the other axis. So for a y axis constraint, this would be the max y/x ratio.
	 */
	public AspectFitConstraint(float maxAspectRatio){
		this.maxAspectRatio = maxAspectRatio;
		this.normalRelSize = 1;
	}

	public AspectFitConstraint(float maxAspectRatio, float normalRelSize){
		this.maxAspectRatio = maxAspectRatio;
		this.normalRelSize = normalRelSize;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {

	}

	@Override
	public float getRelativeValue() {
		UiComponent parent = super.getParent();
		float otherLength = super.isXAxis() ? parent.positioning.getRelativeWidthCoords(1) : parent.positioning.getRelativeHeightCoords(1);
		float maxRelLength = otherLength * maxAspectRatio;
		return normalRelSize * Math.min(1, maxRelLength);
	}

	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Can't set a pixel scale value for a AspectFitConstraint component!");
	}

	@Override
	public void setRelativeValue(float value) {
		System.err.println("Can't set a pixel scale value for a AspectFitConstraint component!");
	}
}
