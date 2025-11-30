package thinmatrix.lowPolyEngine.features.frustumCulling;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector4f;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.toolbox.math3d.Maths;

public class FrustumCreator {
	
	public static Frustum create(Camera camera) {
		Dimensions dimensions = calculateWidthsAndHeights(camera);
		Vector4f[] vertices = calculateOriginalVertices(dimensions);
		Matrix4f cameraTransform = calcCameraTransform(camera);
		transformVertices(cameraTransform, vertices);
		return Frustum.create(vertices);
	}
	
	private static Dimensions calculateWidthsAndHeights(Camera camera) {
		float nearZ = - camera.getNearPlane();
		float farZ = -camera.getFarPlane();
		float farHeight = (float) (camera.getFarPlane() * Math.tan(Math.toRadians(camera.getVerticalFov()/2f)));
		float nearHeight = (float) (camera.getNearPlane() * Math.tan(Math.toRadians(camera.getVerticalFov()/2f)));
		float farWidth = farHeight * camera.getAspectRatio();
		float nearWidth = nearHeight * camera.getAspectRatio();
		return new Dimensions(nearZ, farZ, nearWidth, nearHeight, farWidth, farHeight);
	}

	private static Vector4f[] calculateOriginalVertices(Dimensions dimensions) {	
		Vector4f[] vertices = new Vector4f[Frustum.VERTEX_COUNT];
		for (int i = 0; i < vertices.length; i++) {
			vertices[i] = getVertex(dimensions, (i / 4) % 2 == 0, i % 2 == 0, (i / 2) % 2 == 0);
		}
		return vertices;
	}

	private static Vector4f getVertex(Dimensions dimensions, boolean isNear, boolean positiveX, boolean positiveY) {
		Vector4f vertex = new Vector4f();
		vertex.z = isNear ? dimensions.nearZ : dimensions.farZ;
		Vector2f planeSize = isNear ? dimensions.nearPlaneSize : dimensions.farPlaneSize;
		vertex.x = positiveX ? planeSize.x : -planeSize.x;
		vertex.y = positiveY ? planeSize.y : -planeSize.y;
		vertex.w = 1;
		return vertex;
	}
	
	private static Matrix4f calcCameraTransform(Camera camera) {
		Matrix4f cameraTransform = new Matrix4f();
		cameraTransform.setIdentity();
		cameraTransform.translate(camera.getPosition(), cameraTransform);
		cameraTransform.rotate((float) Math.toRadians(-camera.getYaw()), Maths.Y_AXIS);
		cameraTransform.rotate((float) Math.toRadians(-camera.getPitch()), Maths.X_AXIS);
		return cameraTransform;
	}
	
	private static void transformVertices(Matrix4f cameraTransform, Vector4f[] vertices) {
		for(int i=0;i<vertices.length;i++) {
			Matrix4f.transform(cameraTransform, vertices[i], vertices[i]);
		}
	}
	
	private static class Dimensions{

		private final float nearZ, farZ;
		private final Vector2f nearPlaneSize, farPlaneSize;
		
		public Dimensions(float nearZ, float farZ, float nearWidth, float nearHeight, float farWidth, float farHeight) {
			this.nearZ = nearZ;
			this.farZ = farZ;
			this.nearPlaneSize = new Vector2f(nearWidth, nearHeight);
			this.farPlaneSize = new Vector2f(farWidth, farHeight);
		}

		
	}

}
