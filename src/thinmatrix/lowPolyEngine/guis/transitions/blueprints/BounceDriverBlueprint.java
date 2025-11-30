package thinmatrix.lowPolyEngine.guis.transitions.blueprints;

import thinmatrix.lowPolyEngine.guis.transitions.ValueDriverBlueprint;
import thinmatrix.toolbox.valueDrivers.BounceDriver;
import thinmatrix.toolbox.valueDrivers.ValueDriver;

public class BounceDriverBlueprint implements ValueDriverBlueprint{
	
	private final float maxValue;
	private final float bounceDuration;
	private final float selfDelay;
	
	public BounceDriverBlueprint(float maxValue, float bounceDuration, float selfDelay) {
		this.maxValue = maxValue;
		this.bounceDuration = bounceDuration;
		this.selfDelay = selfDelay;
	}

	@Override
	public ValueDriver initDriver(float startValue, float endValue, float duration, float totalDelay) {
		return new BounceDriver(startValue, maxValue, endValue, duration, totalDelay);
	}
	
	@Override
	public float getTargetValue() {
		return maxValue;
	}

	@Override
	public float getTotalDuration() {
		return bounceDuration + selfDelay;
	}

	@Override
	public float getDuration() {
		return bounceDuration;
	}

	@Override
	public float getSelfDelay() {
		return selfDelay;
	}

}
