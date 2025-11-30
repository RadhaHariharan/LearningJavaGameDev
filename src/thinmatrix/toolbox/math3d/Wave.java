package thinmatrix.toolbox.math3d;

public abstract class Wave {

	protected final float period;
	protected final float speed;
	protected final float min;
	protected final float max;

	private float time = 0;
	private float value = 0;

	protected Wave(float period, float min, float max){
		this.period = period;
		this.speed = 1/period;
		this.min = min;
		this.max = max;
	}

	public Wave randomize(){
		this.time = Maths.RAND.randFloat();
		this.value = recalculate(time);
		return this;
	}

	public float update(float delta){
		time += delta * speed;
		time %= 1;
		this.value = recalculate(time);
		return value;
	}


	/**
	 *
	 * @param time 0 to 1, indicating how far into this period.
	 * @return The value at the given time.
	 */
	protected abstract float recalculate(float time);
}
