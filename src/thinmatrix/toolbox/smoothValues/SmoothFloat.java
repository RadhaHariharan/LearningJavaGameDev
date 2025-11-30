package thinmatrix.toolbox.smoothValues;

public class SmoothFloat {
	
	private final float agility;
	
	private float target;
	private float actual;
	
	public SmoothFloat(float initialValue, float agility){
		this.target = initialValue;
		this.actual = initialValue;
		this.agility = agility;
	}
	
	public void update(float delta){
		float offset = target - actual;
		float changeFactor = Math.min(delta * agility, 1.0f);
		actual += offset * changeFactor;
	}
	
	public void cancelTarget() {
		this.target = actual;
	}
	
	public void force(float value) {
		this.target = value;
		this.actual = value;
	}
	
	public void increaseTarget(float dT){
		this.target += dT;
	}
	
	public void setTarget(float target){
		this.target = target;
	}
	
	public float get(){
		return actual;
	}
	
	public float getTarget(){
		return target;
	}

}
