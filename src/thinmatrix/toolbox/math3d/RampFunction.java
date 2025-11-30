package thinmatrix.toolbox.math3d;

/**
 * When activated, the output slowly ramps up to 1 and then stays there. When deactivated, the output slowly ramps back
 * down to 0. Great for multiplying with other functions to create smooth start/stops to frame based animations.
 */
public class RampFunction {

	private final float gradient;
	private boolean active = false;

	private float value = 0;

	public RampFunction(float timeToPeak){
		this.gradient = 1f / timeToPeak;
	}

	/**
	 * Call every frame while the ramp should be active. When you stop calling this, the value will ramp back down to 0.
	 */
	public void activate(){
		this.active = true;
	}

	public void reset(){
		this.value = 0;
	}

	public float update(float delta){
		if (active){
			value += gradient * delta;
		} else {
			value -= gradient * delta;
		}
		value = Maths.clamp0to1(value);
		this.active = false;
		return value;
	}

	public float get(){
		return value;
	}

}
