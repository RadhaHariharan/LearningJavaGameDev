package thinmatrix.toolbox.valueDrivers;

public class WaveDriver extends ValueDriver{
	
	private final float baseValue;
	private final float amplitude;

	public WaveDriver(float baseValue, float otherValue, float duration, float delay) {
		super(delay, duration, false);
		this.baseValue = baseValue;
		this.amplitude = otherValue - baseValue;
	}

	@Override
	protected float calculateValue(float time) {
		float value = 0.5f + (float) Math.cos(time * Math.PI * 2)*(-0.5f);		
		return baseValue + (value * amplitude);
	}

}
