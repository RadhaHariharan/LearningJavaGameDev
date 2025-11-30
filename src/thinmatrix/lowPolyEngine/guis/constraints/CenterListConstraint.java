package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class CenterListConstraint extends UiConstraint{

	private final int pixelGap;
	private final int listSize;
	private final int index;
	
	private UiConstraint sizeConstraint;
	
	public CenterListConstraint(int index, int listSize, int pixelGap) {
		this.index= index;
		this.listSize = listSize;
		this.pixelGap = pixelGap;
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.sizeConstraint = isXAxis() ? otherConstraints.getWidth() : otherConstraints.getHeight();
	}

	@Override
	public float getRelativeValue() {
		float gapSize = (float)pixelGap/super.getParentPixelSize();
		float itemSize = sizeConstraint.getRelativeValue();
		float step = (itemSize + gapSize);
		float totalSize = itemSize + (listSize-1) * step;
		float startPos = 0.5f - (0.5f * totalSize);
		return startPos + index * step;
	}

	@Override
	public void setPixelValue(int pixels) {

	}

	@Override
	public void setRelativeValue(float value) {

	}
	
}
