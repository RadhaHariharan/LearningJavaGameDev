package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * This constraint makes sure that the component's scale matches the preferred aspect ratio of the component. If both
 * width and height are DefaultScale constraints, then the component's dimensions will also match its preferred sizes.
 */
public class DefaultScale extends UiConstraint {

	private static final int NOT_SET = -1;

	private UiConstraint otherConstraint;
	private int overridePixelSize = NOT_SET;
	private float overrideRelSize = NOT_SET;

	public DefaultScale() {
		super.setScaleOnly();
	}

	@Override
	protected void completeSetUp(UiConstraints otherConstraints) {
		this.otherConstraint = super.getOtherAxisConstraint(otherConstraints);
	}

	@Override
	public float getRelativeValue() {
		if(overrideRelSize != NOT_SET) {
			return overrideRelSize;
		}else if(overridePixelSize != NOT_SET) {
			return pixelsToRelative(overridePixelSize);
		}
		if (otherConstraint instanceof DefaultScale) {//if both scales are default, then take preferred size
			float pixelSize = isXAxis() ? getComponent().positioning.preferredSize.getWidth() : getComponent().positioning.preferredSize.getHeight();
			return pixelSize / super.getParentPixelSize();
		} else {//else just match the preferred aspect ratio
			float otherRelValue = otherConstraint.getRelativeValue();
			float relValue = isXAxis() ? getParent().positioning.getRelativeWidthCoords(otherRelValue)
					: getParent().positioning.getRelativeHeightCoords(otherRelValue);
			float ratio = isXAxis() ? getComponent().positioning.preferredSize.getAspectRatio() : 1f / getComponent().positioning.preferredSize.getAspectRatio();
			return relValue * ratio;
		}
	}

	@Override
	public void setPixelValue(int pixels) {
		this.overridePixelSize = pixels;
		this.overrideRelSize = NOT_SET;
		super.notifyDimensionChange(true);
	}

	@Override
	public void setRelativeValue(float value) {
		this.overrideRelSize = value;
		this.overridePixelSize = NOT_SET;
		super.notifyDimensionChange(true);
	}
}
