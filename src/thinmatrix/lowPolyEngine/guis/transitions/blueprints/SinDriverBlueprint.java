package thinmatrix.lowPolyEngine.guis.transitions.blueprints;

import thinmatrix.lowPolyEngine.guis.transitions.ValueDriverBlueprint;
import thinmatrix.toolbox.valueDrivers.SinWaveDriver;
import thinmatrix.toolbox.valueDrivers.ValueDriver;

public class SinDriverBlueprint implements ValueDriverBlueprint{
	
	private float changeAmount;
	private float duration;
	
	public SinDriverBlueprint(float changeAmount, float duration) {
		this.changeAmount = changeAmount;
		this.duration = duration;
	}

	@Override
	public ValueDriver initDriver(float startValue, float endValue, float duration, float delay) {
		return SinWaveDriver.createWaver(endValue, changeAmount, duration);
	}

	@Override
	public float getTargetValue() {
		return 0;
	}

	@Override
	public float getTotalDuration() {
		return duration;
	}

	@Override
	public float getDuration() {
		return duration;
	}

	@Override
	public float getSelfDelay() {
		return 0;
	}

}
