package thinmatrix.toolbox.math3d;

import org.lwjgl.util.vector.Vector3f;

public class Aabb {
	
	public final Vector3f mins = new Vector3f();
	public final Vector3f maxs = new Vector3f();
	
	public Aabb() {
		maxs.set(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
		mins.set(Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE);
	}
	
	public Aabb(Vector3f mins, Vector3f maxs) {
		this.mins.set(mins);
		this.maxs.set(maxs);
	}
	
	public float getWidth() {
		return maxs.x - mins.x;
	}
	
	public float getHeight() {
		return maxs.y - mins.y;
	}
	
	public float getDepth() {
		return maxs.z - mins.z;
	}
	
	public Vector3f[] generateVertices() {
		Vector3f[] vertices = new Vector3f[8];
		vertices[0] = new Vector3f(mins.x, mins.y, mins.z);
		vertices[1] = new Vector3f(maxs.x, mins.y, mins.z);
		vertices[2] = new Vector3f(mins.x, maxs.y, mins.z);
		vertices[3] = new Vector3f(maxs.x, maxs.y, mins.z);
		vertices[4] = new Vector3f(mins.x, mins.y, maxs.z);
		vertices[5] = new Vector3f(maxs.x, mins.y, maxs.z);
		vertices[6] = new Vector3f(mins.x, maxs.y, maxs.z);
		vertices[7] = new Vector3f(maxs.x, maxs.y, maxs.z);
		return vertices;
	}
	
	public float getPercentageVolumeOf(Aabb largerParent) {
		float thisVolume = getVolume();
		float parentVolume = largerParent.getVolume();
		return thisVolume/parentVolume;
	}
	
	public float getVolume() {
		return getWidth() * getHeight() * getDepth();
	}
	
	public boolean completelyContains(Aabb other) {
		if(other.mins.x < this.mins.x || other.maxs.x > this.maxs.x)
			return false;
		if(other.mins.y < this.mins.y || other.maxs.y > this.maxs.y)
			return false;
		if(other.mins.z < this.mins.z || other.maxs.z > this.maxs.z)
			return false;
		return true;
	}
	
	public Vector3f calculateCenter() {
		float x = mins.x + 0.5f * getWidth();
		float y = mins.y + 0.5f * getHeight();
		float z = mins.z + 0.5f * getDepth();
		return new Vector3f(x, y, z);
	}
	
	public void recalculate(Vector3f[] vertices) {
		reset();
		includeVertices(vertices);
	}

	public void includeVertices(Vector3f[] vertices) {
		for(Vector3f vertex : vertices) {
			includeVertex(vertex);
		}
	}
	
	public void includeVertex(Vector3f vertex) {
		this.mins.x = Math.min(vertex.x, mins.x);
		this.mins.y = Math.min(vertex.y, mins.y);
		this.mins.z = Math.min(vertex.z, mins.z);
		this.maxs.x = Math.max(vertex.x, maxs.x);
		this.maxs.y = Math.max(vertex.y, maxs.y);
		this.maxs.z = Math.max(vertex.z, maxs.z);
	}

	public void includeVertex(float x, float y, float z) {
		this.mins.x = Math.min(x, mins.x);
		this.mins.y = Math.min(y, mins.y);
		this.mins.z = Math.min(z, mins.z);
		this.maxs.x = Math.max(x, maxs.x);
		this.maxs.y = Math.max(y, maxs.y);
		this.maxs.z = Math.max(z, maxs.z);
	}
	
	private void reset() {
		mins.x = Float.MAX_VALUE;
		mins.y = Float.MAX_VALUE;
		mins.z = Float.MAX_VALUE;
		maxs.x = Float.NEGATIVE_INFINITY;
		maxs.y = Float.NEGATIVE_INFINITY;
		maxs.z = Float.NEGATIVE_INFINITY;
	}
	
	public static Aabb calculate(Vector3f[] vertices) {
		Aabb aabb = new Aabb();
		for(Vector3f vertex : vertices) {
			aabb.includeVertex(vertex);
		}
		return aabb;
	}

	public static Aabb fromBoxes(BoundingBox[] boxes){
		Aabb aabb = new Aabb();
		for(BoundingBox box : boxes){
			aabb.includeVertices(box.getVertices());
		}
		return aabb;
	}

}
