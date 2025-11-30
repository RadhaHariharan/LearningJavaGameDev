package thinmatrix.toolbox.smoothValues;

import org.lwjgl.util.vector.Vector2f;
import thinmatrix.toolbox.objectPools.Vec2Pool;

public class SmoothVector2f {
	
	private final float agility;
	
	private Vector2f current = new Vector2f();
	private Vector2f target = new Vector2f();
	
	public SmoothVector2f(Vector2f target, float agility){
		this.target.set(target);
		this.current.set(target);
		this.agility = agility;
	}
	
	public SmoothVector2f(float agility){
		this(new Vector2f(), agility);
	}
	
	public float getDistanceToTarget() {
		Vector2f diff = Vector2f.sub(target, current, Vec2Pool.get());
		float dis =  diff.length();
		Vec2Pool.release(diff);
		return dis;
	}
	
	public void update(float delta) {
		Vector2f diff = Vector2f.sub(target, current, null);
		float factor = delta * agility;
		if (factor > 1) {
			current.set(target);
		} else {
			diff.scale(factor);
			Vector2f.add(current, diff, current);
		}
	}
	
	public void cancelTarget(){
		this.target.set(current);
	}
	
	public Vector2f getTarget(){
		return target;
	}

	public void setTarget(Vector2f newTarget) {
		this.target.set(newTarget);
	}
	
	public void setTarget(float x, float y) {
		this.target.set(x, y);
	}

	public void increaseTarget(float dx, float dy) {
		target.x += dx;
		target.y += dy;
	}

	public void force(Vector2f newValue) {
		this.current.set(newValue);
		this.target.set(newValue);
	}
	
	public void force(float x, float y) {
		this.current.set(x, y);
		this.target.set(x, y);
	}
	
	public void forcePreserveTarget(Vector2f newValue){
		Vector2f difference = Vector2f.sub(target, current, null);
		this.current.set(newValue);
		Vector2f.add(current, difference, target);
	}
	
	public boolean reached(){
		float diffSquared = Vector2f.sub(target, current, null).lengthSquared();
		return diffSquared < 0.00001f;
	}

	public void increaseAll(float dx, float dy) {
		current.x += dx;
		current.y += dy;
		target.x += dx;
		target.y += dy;
	}

	public Vector2f get() {
		return current;
	}

}
