package thinmatrix.toolbox.valueDrivers;

import thinmatrix.toolbox.math3d.Maths;

public class BounceDriver extends ValueDriver {

	private final float startValue;
	private final float endValue;
	private final float peakValue;

	public BounceDriver(float start, float peak, float length) {
		super(length, true);
		this.startValue = start;
		this.endValue = startValue;
		this.peakValue = peak;
	}

	public BounceDriver(float start, float peak, float end, float length) {
		super(length, true);
		this.startValue = start;
		this.endValue = end;
		this.peakValue = peak;
	}
	
	public BounceDriver(float start, float peak, float end, float length, float delay) {
		super(delay, length, true);
		this.startValue = start;
		this.endValue = end;
		this.peakValue = peak;
	}

	@Override
	protected float calculateValue(float time) {
		if (super.isFinished())
			return endValue;
		
		if (time < 0.5f) {
			return Maths.smoothInterpolate(startValue, peakValue, time * 2f);
		} else {
			return Maths.smoothInterpolate(peakValue, endValue, (time - 0.5f) * 2f);
		}
	}
}
