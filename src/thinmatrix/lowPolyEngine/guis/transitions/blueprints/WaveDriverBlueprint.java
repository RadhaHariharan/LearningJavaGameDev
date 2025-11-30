package thinmatrix.lowPolyEngine.guis.transitions.blueprints;

import thinmatrix.lowPolyEngine.guis.transitions.ValueDriverBlueprint;
import thinmatrix.toolbox.valueDrivers.ValueDriver;
import thinmatrix.toolbox.valueDrivers.WaveDriver;

public class WaveDriverBlueprint implements ValueDriverBlueprint{
	
	private final float duration;
	private final float otherValue;

	/**
	 * @param otherValue Amount the value will change by
	 * @param duration Period of the wave effect in seconds
	 */
	public WaveDriverBlueprint(float otherValue, float duration) {
		this.duration = duration;
		this.otherValue = otherValue;
	}

	@Override
	public ValueDriver initDriver(float startValue, float endValue, float duration, float totalDelay) {
		// TODO Auto-generated method stub
		return new WaveDriver(endValue, otherValue, duration, totalDelay);
	}

	@Override
	public float getTotalDuration() {
		return getDuration() + getSelfDelay();
	}

	@Override
	public float getDuration() {
		return duration;
	}

	@Override
	public float getSelfDelay() {
		return 0;
	}

	@Override
	public float getTargetValue() {
		return otherValue;
	}

}
