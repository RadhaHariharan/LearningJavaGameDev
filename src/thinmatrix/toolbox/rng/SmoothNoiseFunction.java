package thinmatrix.toolbox.rng;

public class SmoothNoiseFunction {

	private final Noise noise = new Noise();

	private final float roughness;
	private final float amplitude;

	private float time = 0;

	public SmoothNoiseFunction() {
		this.roughness = 1;
		this.amplitude = 1;
	}

	public SmoothNoiseFunction(float amplitude, float roughness) {
		this.amplitude = amplitude;
		this.roughness = roughness;
	}

	public float update(float delta) {
		time += delta * roughness;
		return noise.smoothNoise(time);
	}

}
