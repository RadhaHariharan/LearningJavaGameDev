package thinmatrix.lowPolyEngine.guis.transitions.blueprints;

import thinmatrix.lowPolyEngine.guis.transitions.ValueDriverBlueprint;
import thinmatrix.toolbox.valueDrivers.ValueDriver;

public class EaseDriverBlueprint  implements ValueDriverBlueprint {

	private final EasingFunction function;
	private final float targetValue;
	private final float duration;
	private final float selfDelay;

	public EaseDriverBlueprint(EasingFunction function, float offset, float duration) {
		this.function = function;
		this.targetValue = offset;
		this.duration = duration;
		this.selfDelay = 0;
	}

	public EaseDriverBlueprint(EasingFunction function, float offset, float duration, float selfDelay) {
		this.function = function;
		this.targetValue = offset;
		this.duration = duration;
		this.selfDelay = selfDelay;
	}

	@Override
	public ValueDriver initDriver(float startValue, float endValue, float duration, float delay) {
		return new EaseDriver(function, startValue, endValue, duration, delay);
	}

	@Override
	public float getTargetValue() {
		return targetValue;
	}

	@Override
	public float getTotalDuration() {
		return duration + selfDelay;
	}

	@Override
	public float getSelfDelay() {
		return selfDelay;
	}

	@Override
	public float getDuration() {
		return duration;
	}
}
