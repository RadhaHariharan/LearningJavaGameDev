package thinmatrix.toolbox.math3d;

public class SineWave extends Wave{

	private SineWave(float period, float min, float max) {
		super(period, min, max);
	}

	@Override
	protected float recalculate(float time) {
		return (Maths.sineWave(time)*0.5f+0.5f) * (max-min) + min;
	}

	/**
	 * Create a new SineWave with the given period. Output is between -1 and 1.
	 * @param period The period of the wave.
	 * @return The new SineWave.
	 */
	public static SineWave create(float period){
		return new SineWave(period, -1, 1);
	}

	public static SineWave create(float period, float amplitude){
		return new SineWave(period, -amplitude, amplitude);
	}

	public static SineWave create(float period, float min, float max){
		return new SineWave(period, min, max);
	}

	public static SineWave create0to1(float period){
		return new SineWave(period, 0, 1);
	}
}
