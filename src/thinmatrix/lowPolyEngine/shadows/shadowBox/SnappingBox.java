package thinmatrix.lowPolyEngine.shadows.shadowBox;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.toolbox.math3d.Aabb;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.objectPools.Vec3Pool;
import thinmatrix.toolbox.objectPools.Vec4Pool;

public class SnappingBox {

	private static final float CONTAIN_OFFSET = 2;//TODO where are these set?
	private static final float TOO_SMALL = 0.3f;
	
	protected final Vector3f dimensions = new Vector3f();
	protected final Vector3f center = new Vector3f();
	
	private Aabb aabb = null;
	
	private float shadowDistance;
	private float clampHeight;
	private float zOffset;

	private Matrix4f cameraRotation = new Matrix4f();
	private Vector3f up = new Vector3f();
	private Vector3f forward = new Vector3f();
	private Vector3f right = new Vector3f();
	private Vector3f farPlaneCenter = new Vector3f();
	private Vector3f farPlaneTop = new Vector3f();
	private Vector3f farPlaneBottom = new Vector3f();
	private float farPlaneWidth;// half-width, really
	private float farPlaneHeight;// half-height, really
	private Vector3f[] frustumPoints = initPoints();// camPos, topLeft, topRight, bottomRight, bottomLeft
	
	protected SnappingBox(float shadowDistance, float clampHeight, float zOffset) {
		this.shadowDistance = shadowDistance;
		this.clampHeight = clampHeight;
		this.zOffset = zOffset;
	}

	public float getShadowDistance() {
		return shadowDistance;
	}

	public void setShadowDistance(float shadowDistance) {
		this.shadowDistance = shadowDistance;
	}

	protected void recalculateBox(Matrix4f lightRotationMatrix, Camera camera) {
		calculateCameraRotationMatrix(camera);
		calculateDirections();
		calculateWidthAndHeight(camera.getVerticalFov(), camera.getAspectRatio());
		calculateFarPlaneCenter(camera);
		calculateTopAndBottomPoint();
		calculateFrustumPoints(camera);
		new FrustumTerrainClamper(frustumPoints, shadowDistance, clampHeight).clamp(camera.getPosition());
		frustumPointToLightSpace(lightRotationMatrix);
		Aabb tightAabb = createBoundingBox(lightRotationMatrix);
		if(this.aabb != null && this.aabb.completelyContains(tightAabb) && tightAabb.getPercentageVolumeOf(aabb) > TOO_SMALL)
			return;
		enlargeAabb(tightAabb);
		setOutput(tightAabb, lightRotationMatrix);
	}

	private Matrix4f calculateCameraRotationMatrix(Camera camera) {
		cameraRotation.setIdentity();
		cameraRotation.rotate((float) Math.toRadians(-camera.getYaw()), Maths.Y_AXIS);
		cameraRotation.rotate((float) Math.toRadians(-camera.getPitch()), Maths.X_AXIS);
		return cameraRotation;
	}

	private void calculateDirections() {
		Vector4f res = Vec4Pool.get();
		up.set(Matrix4f.transform(cameraRotation, Maths.UP_4f, res));
		forward.set(Matrix4f.transform(cameraRotation, Maths.FORWARD_4f, res));
		right.set(Matrix4f.transform(cameraRotation, Maths.RIGHT_4f, res));
		Vec4Pool.release(res);
	}

	private void calculateWidthAndHeight(float verticalFov, float aspectRatio) {
		this.farPlaneHeight = (float) (shadowDistance * Math.tan(Math.toRadians(verticalFov / 2f)));
		this.farPlaneWidth = farPlaneHeight * aspectRatio;
	}

	private void calculateFarPlaneCenter(Camera camera) {
		Vector3f toFarPlaneCenter = Vec3Pool.get(forward);
		toFarPlaneCenter.scale(shadowDistance);
		Vector3f.add(camera.getPosition(), toFarPlaneCenter, farPlaneCenter);
		Vec3Pool.release(toFarPlaneCenter);
	}

	private void calculateTopAndBottomPoint() {
		Vector3f dir = Vec3Pool.get();
		dir.set(up);
		dir.scale(farPlaneHeight);
		Vector3f.add(farPlaneCenter, dir, farPlaneTop);
		Vector3f.sub(farPlaneCenter, dir, farPlaneBottom);
		Vec3Pool.release(dir);
	}

	private void calculateFrustumPoints(Camera camera) {
		frustumPoints[0].set(camera.getPosition());
		Vector3f toRight = Vec3Pool.get(right);
		toRight.scale(farPlaneWidth);
		Vector3f.sub(farPlaneTop, toRight, frustumPoints[1]);
		Vector3f.add(farPlaneTop, toRight, frustumPoints[2]);
		Vector3f.add(farPlaneBottom, toRight, frustumPoints[3]);
		Vector3f.sub(farPlaneBottom, toRight, frustumPoints[4]);
		Vec3Pool.release(toRight);
	}
	
	private void frustumPointToLightSpace(Matrix4f lightSpace) {
		Vector4f temp = Vec4Pool.get();
		for(Vector3f point : frustumPoints) {
			temp.set(point.x, point.y, point.z, 0);
			Matrix4f.transform(lightSpace, temp, temp);
			point.set(temp);
		}
		Vec4Pool.release(temp);
	}

	private void clampFrustumPointsToTerrain(Vector3f camPos) {
		for (int i = 1; i < frustumPoints.length; i++) {//point[0] is camera pos
			clampFrustumPointToTerrain(camPos, frustumPoints[i]);
		}
	}

	private void clampFrustumPointToTerrain(Vector3f camPos, Vector3f point) {
		Vector3f direction = Vector3f.sub(point, camPos, Vec3Pool.get());
		direction.normalise();
		float length = -(camPos.y - clampHeight) / direction.y;
		length = Math.min(length, shadowDistance);
		direction.scale(length);
		Vector3f.add(camPos, direction, point);
		Vec3Pool.release(direction);
	}

	private Aabb createBoundingBox(Matrix4f lightRotationMatrix) {
		Aabb aabb = Aabb.calculate(frustumPoints);
		aabb.maxs.z += zOffset;
		return aabb;
	}
	
	private void enlargeAabb(Aabb aabb) {
		aabb.maxs.x += CONTAIN_OFFSET;
		aabb.maxs.y += CONTAIN_OFFSET;
		aabb.maxs.z += CONTAIN_OFFSET;
		aabb.mins.x -= CONTAIN_OFFSET;
		aabb.mins.y -= CONTAIN_OFFSET;
		aabb.mins.z -= CONTAIN_OFFSET;
	}
	
	private void setOutput(Aabb aabb, Matrix4f lightRotationMatrix) {
		this.aabb = aabb;
		dimensions.x = aabb.getWidth();
		dimensions.y = aabb.getHeight();
		dimensions.z = aabb.getDepth();
		setWorldSpaceCenter(aabb.calculateCenter(), lightRotationMatrix);
	}
	
	private void setWorldSpaceCenter(Vector3f centerLightSpace, Matrix4f lightRotationMatrix) {
		Matrix4f toWorldSpace = new Matrix4f();
		Matrix4f.invert(lightRotationMatrix, toWorldSpace);
		Vector4f center4f = Vec4Pool.get(centerLightSpace.x, centerLightSpace.y, centerLightSpace.z, 0.0f);
		Matrix4f.transform(toWorldSpace, center4f, center4f);
		center.set(center4f);
		Vec4Pool.release(center4f);
	}
	
	private static Vector3f[] initPoints() {
		Vector3f[] points = new Vector3f[5];
		for (int i = 0; i < points.length; i++) {
			points[i] = new Vector3f();
		}
		return points;
	}
	
}
