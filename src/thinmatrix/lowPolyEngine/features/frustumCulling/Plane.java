package thinmatrix.lowPolyEngine.features.frustumCulling;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.math3d.Maths;

public class Plane {

	public final Vector3f normal;
	public final float distance;//distance from origin in normal's direction
	
	public Plane(Vector3f normal, float constant){
		this.normal = normal;
		this.distance = constant;
	}
	
	public float getSignedDistance(Vector3f point){
		return Vector3f.dot(normal, point) - distance;
	}
	
	
	
	@Override
	public String toString() {
		return normal.x + ", "+normal.y+", "+normal.z + " : "+distance;
	}

	/**
	 * Calculates the plane on which the triangle lies. The points should have anti-clockwise winding (when looking at the from face).
	 * @param point0
	 * @param point1
	 * @param point2
	 * @return The plane on which the three given points lie.
	 */
	public static Plane getFromTriangle(Vector3f point0, Vector3f point1, Vector3f point2) {
		Vector3f normal = Maths.calcNormalOfTriangle(point0, point1, point2);
		float disFromOrigin = Vector3f.dot(normal, point0);
		return new Plane(normal, disFromOrigin);
	}
	
}
