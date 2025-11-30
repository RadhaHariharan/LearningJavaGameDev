package thinmatrix.toolbox.smoothValues;

import thinmatrix.toolbox.math3d.Maths;

public class SmoothAngle {
	
	private final float agility;
	
	private float target;
	private float actual;
	
	public SmoothAngle(float initialValue, float agility){
		this.target = initialValue;
		this.actual = initialValue;
		this.agility = agility;
	}
	
	public void force(float rotation) {
		this.target = rotation;
		this.actual = rotation;
	}
	
	public boolean reachedTarget(float margin) {
		float diff = Maths.angleDifference(actual, target);
		return Math.abs(diff) < margin;
	}

	public float update(float target, float delta){
		setTarget(target);
		update(delta);
		return actual;
	}
	
	public void update(float delta){
		float diff = Maths.angleDifference(actual, target);
		float absDiff = Math.abs(diff);
		float change = Maths.clamp(diff * delta * agility, -absDiff, absDiff);
		actual += change;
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
