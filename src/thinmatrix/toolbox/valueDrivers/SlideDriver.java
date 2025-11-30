package thinmatrix.toolbox.valueDrivers;

import thinmatrix.toolbox.math3d.Maths;

public class SlideDriver extends ValueDriver {

	private final float startValue;
	private final float endValue;

	public SlideDriver(float start, float end, float length) {
		super(length, true);
		this.startValue = start;
		this.endValue = end;
	}

	public SlideDriver(float start, float end, float length, float timeDelay) {
		super(timeDelay, length, true);
		this.startValue = start;
		this.endValue = end;
	}

	@Override
	protected float calculateValue(float time) {
		if (super.isFinished())
			return endValue;
		return Maths.smoothInterpolate(startValue, endValue, time);
	}

}
