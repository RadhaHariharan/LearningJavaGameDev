package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class CenterOffsetConstraint extends UiConstraint{
	
	private UiConstraint sizeConstraint;
	
	private final int pixelOffset;
	
	public CenterOffsetConstraint(int pixelOffset) {
		this.pixelOffset = pixelOffset;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		//TODO check pos value
		this.sizeConstraint = isXAxis() ? otherConstraints.getWidth() : otherConstraints.getHeight();
	}

	@Override
	public float getRelativeValue() {
		float relSize = sizeConstraint.getRelativeValue();
		float offset = pixelOffset/super.getParentPixelSize();
		return ((1 - relSize) / 2f) + offset;
	}

	@Override
	public void setPixelValue(int pixels) {
		System.err.println("Can't set a pixel position value for a centered UI component!");
	}

	@Override
	public void setRelativeValue(float value) {
		System.err.println("Can't set a relative position value for a centered UI component!");
	}
	
}