package thinmatrix.toolbox.math3d;

public class TriangleWave extends Wave{

	protected TriangleWave(float period, float min, float max) {
		super(period, min, max);
	}

	@Override
	protected float recalculate(float time) {
		return (Math.abs(time*2-1)) * (max-min) + min;
	}

	/**
	 * Create a new TriangleWave with the given period. Output is between -1 and 1.
	 * @param period The period of the wave.
	 * @return The new TriangleWave.
	 */
	public static TriangleWave create(float period){
		return new TriangleWave(period, -1, 1);
	}

	public static TriangleWave create(float period, float amplitude){
		return new TriangleWave(period, -amplitude, amplitude);
	}

	public static TriangleWave create(float period, float min, float max){
		return new TriangleWave(period, min, max);
	}

	public static TriangleWave create0to1(float period){
		return new TriangleWave(period, 0, 1);
	}
}
