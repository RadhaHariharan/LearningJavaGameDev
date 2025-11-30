package thinmatrix.lowPolyEngine.shadows.shadowBox;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Light;
import thinmatrix.toolbox.math3d.Maths;

public class ShadowMatrixManager {

	protected Matrix4f shadowBoxSpace = new Matrix4f();
	protected Matrix4f shadowMapSpace = new Matrix4f();
	protected Matrix4f lightRotationMatrix = new Matrix4f();
	
	private Matrix4f orthoProjectionMatrix = new Matrix4f();
	private Matrix4f toTextureSpace = createOffset();
	
	protected void updateProjectionViewMatrices(Vector3f boxCenter, float width, float height, float depth) {
		calcOrthoProjection(orthoProjectionMatrix, width, height, depth);
		Matrix4f.mul(orthoProjectionMatrix, lightRotationMatrix, shadowBoxSpace);
		shadowBoxSpace.translate(new Vector3f(-boxCenter.x, -boxCenter.y, -boxCenter.z));	
		Matrix4f.mul(toTextureSpace, shadowBoxSpace, shadowMapSpace);
	}
	
	protected void updateLightRotationMatrix(Light sun) {
		Vector3f direction = sun.getLightDirection();
				lightRotationMatrix.setIdentity();
		float pitch = (float) Math.acos(new Vector2f(direction.x, direction.z).length());
		float yaw = (float) Math.toDegrees(((float) Math.atan(direction.x / direction.z)));
		yaw = direction.z > 0 ? yaw - 180 : yaw;
		Matrix4f.rotate(pitch, Maths.X_AXIS, lightRotationMatrix, lightRotationMatrix);
		Matrix4f.rotate((float) -Math.toRadians(yaw), Maths.Y_AXIS, lightRotationMatrix, lightRotationMatrix);
	}
	
	private static void calcOrthoProjection(Matrix4f projectionMatrix, float width, float height, float length) {
		projectionMatrix.setIdentity();
		projectionMatrix.m00 = 2f / width;
		projectionMatrix.m11 = 2f / height;
		projectionMatrix.m22 = -2f / length;
		projectionMatrix.m33 = 1;
	}
	
	private static Matrix4f createOffset() {
		Matrix4f offset = new Matrix4f();
		offset.translate(new Vector3f(0.5f, 0.5f, 0.5f));
		offset.scale(new Vector3f(0.5f, 0.5f, 0.5f));
		return offset;
	}
	
}
