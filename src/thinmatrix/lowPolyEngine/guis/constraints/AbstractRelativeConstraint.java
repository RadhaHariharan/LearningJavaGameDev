package thinmatrix.lowPolyEngine.guis.constraints;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;

public abstract class AbstractRelativeConstraint extends UiConstraint {

	private float maxAspectRatio = -1f;

	public AbstractRelativeConstraint withThresholdAspect(float maxRatio){
		this.maxAspectRatio = maxRatio;
		return this;
	}

	protected float getAspectLockedFactor(){
		if(maxAspectRatio < 0)
			return 1;
		UiComponent parent = super.getParent();
		float otherLength = super.isXAxis() ? parent.positioning.getRelativeWidthCoords(1) : parent.positioning.getRelativeHeightCoords(1);
		float actualAspect = super.isXAxis() ? maxAspectRatio : 1f/maxAspectRatio;
		float maxRelLength = otherLength * actualAspect;
		return  Math.min(1, maxRelLength);
	}

}
