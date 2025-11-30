package thinmatrix.toolbox.smoothValues;

/**
 * Used to smoothly change a float value over time. The value will move linearly towards a target value at a chosen
 * speed.
 */
public class LinearSmoothFloat {//TODO could extend some base class, as could smoothfloat. Just update method is different

	private final float speed;

	private float value;
	private float target;

	public LinearSmoothFloat(float startValue, float speed){
		this.value = startValue;
		this.target = startValue;
		this.speed = speed;
	}

	public void setTarget(float target){
		this.target = target;
	}

	/**
	 * Cancels the current target. The actual value stays where it is.
	 */
	public void cancel(){
		this.target = value;
	}

	/**
	 * Forces the actual value instantly to a certain value, where it then stays until a new target is set.
	 * @param value The value to force the actual value to.
	 */
	public void force(float value){
		this.value = value;
		this.target = value;
	}

	public float get(){
		return value;
	}

	public void update(float delta){
		if(target == value)
			return;
		if (value < target) {
			value += speed * delta;
			if (value > target) {
				value = target;
			}
		} else {
			value -= speed * delta;
			if (value < target) {
				value = target;
			}
		}

	}


}
