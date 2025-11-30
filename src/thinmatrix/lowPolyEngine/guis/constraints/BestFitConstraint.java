package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class BestFitConstraint extends UiConstraint{
	
	//TODO scale only
	
	private final float aspectRatio;
	
	public BestFitConstraint(float aspectRatio) {
		this.aspectRatio = aspectRatio;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {

	}

	@Override
	public float getRelativeValue() {
		UiComponent parent = super.getParent();
		float otherLength = super.isXAxis() ? parent.positioning.getRelativeWidthCoords(1) : parent.positioning.getRelativeHeightCoords(1);
		otherLength = super.isXAxis() ? otherLength * aspectRatio : otherLength / aspectRatio;
		return Math.max(1, otherLength);
	}

	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Can't set a pixel scale value for a best fit UI component!");
	}

	@Override
	public void setRelativeValue(float value) {
		System.err.println("Can't set a relative scale value for a best fit UI component!");
	}
	
	

}
