package thinmatrix.lowPolyEngine.guis.transitions.blueprints;

import thinmatrix.toolbox.math3d.Easing;
import thinmatrix.toolbox.valueDrivers.ValueDriver;

public class EaseDriver extends ValueDriver {

	private final float startValue;
	private final float endValue;
	private final EasingFunction easingFunction;

	public EaseDriver(EasingFunction easingFunction, float start, float end, float length) {
		super(length, true);
		this.easingFunction = easingFunction;
		this.startValue = start;
		this.endValue = end;
	}

	public EaseDriver(EasingFunction easingFunction, float start, float end, float length, float timeDelay) {
		super(timeDelay, length, true);
		this.easingFunction = easingFunction;
		this.startValue = start;
		this.endValue = end;
	}

	@Override
	protected float calculateValue(float time) {
		if (super.isFinished())
			return endValue;
		return Easing.mix(startValue, endValue, easingFunction.doFunction(time));
	}

}
