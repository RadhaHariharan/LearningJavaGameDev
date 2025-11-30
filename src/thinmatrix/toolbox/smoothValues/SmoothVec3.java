package thinmatrix.toolbox.smoothValues;

import org.lwjgl.util.vector.Vector3f;

public class SmoothVec3 {
	
	private final float agility;
	
	private final Vector3f current = new Vector3f();
	private final Vector3f target = new Vector3f();
	
	public SmoothVec3(Vector3f initial, float agility){
		this.target.set(initial);
		this.current.set(initial);
		this.agility = agility;
	}

	public SmoothVec3(float agility){
		this.agility = agility;
	}
	
	public void update(float delta) {
		Vector3f diff = Vector3f.sub(target, current, null);
		float factor = delta * agility;
		if (factor > 1) {
			current.set(target);
		} else {
			diff.scale(factor);
			Vector3f.add(current, diff, current);
		}
	}
	
	public void cancelTarget(){
		this.target.set(current);
	}
	
	public void invertCurrent(float waterHeight){
		current.y -= 2 * (current.y - waterHeight);
	}
	
	public Vector3f getTarget(){
		return target;
	}

	public void setTarget(Vector3f newTarget) {
		this.target.set(newTarget);
	}
	
	public void setTarget(float x, float y, float z) {
		this.target.set(x, y, z);
	}

	public void increaseTarget(float dx, float dy, float dz) {
		target.x += dx;
		target.y += dy;
		target.z += dz;
	}

	public void force(Vector3f newValue) {
		this.current.set(newValue);
		this.target.set(newValue);
	}
	
	public void force(float x, float y, float z) {
		this.current.set(x, y, z);
		this.target.set(x, y, z);
	}
	
	public void forceOnlyActualValue(Vector3f newValue){
		Vector3f difference = Vector3f.sub(target, current, null);
		this.current.set(newValue);
		Vector3f.add(current, difference, target);
	}
	
	public boolean reached(){
		float diffSquared = Vector3f.sub(target, current, null).lengthSquared();
		return diffSquared < 0.00001f;
	}

	public void increaseAll(float dx, float dy, float dz) {
		current.x += dx;
		current.y += dy;
		current.z += dz;
		target.x += dx;
		target.y += dy;
		target.z += dz;
	}

	public Vector3f get() {
		return current;
	}
	

}
