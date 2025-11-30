package thinmatrix.toolbox.valueDrivers;

public class SinWaveDriver extends ValueDriver{
	
	private final float min;
	private final float amplitude;

	public SinWaveDriver(float min, float max, float length) {
		super(length);
		this.min = min;
		this.amplitude = max - min;
	}
	
	public SinWaveDriver(float min, float max, float length, float delay) {
		super(delay, length, false);
		this.min = min;
		this.amplitude = max - min;
	}

	@Override
	protected float calculateValue(float time) {
		float value = 0.5f + (float) Math.sin(time * Math.PI * 2)*0.5f;		
		return min + (value * amplitude);
	}
	
	public static SinWaveDriver createWaver(float standardValue, float changeAmount, float onePeriodDuration) {
		float min = standardValue - changeAmount;
		float max = standardValue + changeAmount;
		return new SinWaveDriver(min, max, onePeriodDuration);
	}
	
	

}
