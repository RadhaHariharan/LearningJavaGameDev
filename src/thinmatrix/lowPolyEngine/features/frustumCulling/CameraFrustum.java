package thinmatrix.lowPolyEngine.features.frustumCulling;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.toolbox.objectPools.Vec3Pool;

public class CameraFrustum {

	private final Camera camera;	
	private Frustum frustum;
	
	public CameraFrustum(Camera camera) {
		this.camera = camera;
		this.frustum = FrustumCreator.create(camera);
	}
	
	public void update() {
		this.frustum = FrustumCreator.create(camera);
	}
	
	/**
	 * @param center - the center of the sphere.
	 * @param radius - radius of the sphere.
	 * @return true if any part of the sphere is inside the frustum.
	 */
	public boolean containsSphere(Vector3f center, float radius) {
		for (Plane plane : frustum.planes) {
			if (plane.getSignedDistance(center) + radius < 0)
				return false;
		}
		return true;
	}
	
	public FrustumResult testSphere(Vector3f center, float radius) {
		FrustumResult result = FrustumResult.IN;
		for (Plane plane : frustum.planes) {
			float signedDistance = plane.getSignedDistance(center);
			if (signedDistance + radius < 0)
				return FrustumResult.OUT;
			if(signedDistance - radius < 0)
				result = FrustumResult.PARTIAL;
			
		}
		return result;
	}

	/**Tests whether an AABB is inside (or partially inside) the frustum. 
	 * @param mins
	 * @param maxs
	 * @return 
	 */
	public FrustumResult testAabb(Vector3f mins, Vector3f maxs) {
		Vector3f positivePoint = Vec3Pool.get();
		Vector3f negativePoint = Vec3Pool.get();
		FrustumResult result = FrustumResult.IN;
		for (Plane plane : frustum.planes) {
			updateClosestAndFurthestPoint(plane, positivePoint, negativePoint, mins, maxs);
			if (plane.getSignedDistance(positivePoint) < 0) {
				result = FrustumResult.OUT;
				break;
			} else if(plane.getSignedDistance(negativePoint) < 0) {
				result = FrustumResult.PARTIAL;
			}
		}
		//TODO need to check vertices?
		Vec3Pool.release(positivePoint, negativePoint);
		return result;
	}
	
	private void updateClosestAndFurthestPoint(Plane plane, Vector3f closestPoint, Vector3f furthestPoint, Vector3f mins, Vector3f maxs) {
		closestPoint.x = plane.normal.x > 0 ? maxs.x : mins.x;
		closestPoint.y = plane.normal.y > 0 ? maxs.y : mins.y;
		closestPoint.z = plane.normal.z > 0 ? maxs.z : mins.z;
		furthestPoint.x = plane.normal.x > 0 ? mins.x : maxs.x;
		furthestPoint.y = plane.normal.y > 0 ? mins.y : maxs.y;
		furthestPoint.z = plane.normal.z > 0 ? mins.z : maxs.z;
	}

}
