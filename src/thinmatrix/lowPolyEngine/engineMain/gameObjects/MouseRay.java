package thinmatrix.lowPolyEngine.engineMain.gameObjects;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Mouse;
import thinmatrix.toolbox.objectPools.Vec3Pool;

public class MouseRay {

	// TODO object pools!

	private final Mouse mouse;
	private final Camera camera;

	private Vector3f ray;

	public MouseRay(Mouse mouse, Camera cam) {
		this.mouse = mouse;
		this.camera = cam;
	}

	public Vector3f getStartPoint() {
		return camera.getPosition();
	}

	public Vector3f getIntersectionWithYPlane(float planeHeight) {
		float dis = -(camera.getPosition().y-planeHeight) / getRay().y;
		return this.getPointOnRay(dis);
	}

	public Vector3f getPointOnRay(float distance) {
		Vector3f currentRay = getRay();
		Vector3f camPos = camera.getPosition();
		Vector3f start = Vec3Pool.get(camPos.x, camPos.y, camPos.z);
		Vector3f scaledRay = Vec3Pool.get(currentRay.x * distance, currentRay.y * distance, currentRay.z * distance);
		Vector3f point = Vector3f.add(start, scaledRay, null);
		Vec3Pool.release(start, scaledRay);
		return point;
	}

	public Vector3f getRay() {
		return ray;
	}

	public void updateMouseRay() {
		float mouseX = mouse.getX();
		float mouseY = mouse.getY();
		Vector2f normalizedCoords = getNormalisedDeviceCoordinates(mouseX, mouseY);
		Vector4f clipCoords = new Vector4f(normalizedCoords.x, normalizedCoords.y, -1.0f, 1.0f);
		Vector4f eyeCoords = toEyeCoords(clipCoords);
		this.ray = toWorldCoords(eyeCoords);
	}

	private Vector3f toWorldCoords(Vector4f eyeCoords) {
		Matrix4f invertedView = Matrix4f.invert(camera.getViewMatrix(), null);
		Vector4f rayWorld = Matrix4f.transform(invertedView, eyeCoords, null);
		Vector3f mouseRay = new Vector3f(rayWorld.x, rayWorld.y, rayWorld.z);
		mouseRay.normalise();
		return mouseRay;
	}

	private Vector4f toEyeCoords(Vector4f clipCoords) {
		Matrix4f invertedProjection = Matrix4f.invert(camera.getProjectionMatrix(), null);
		Vector4f eyeCoords = Matrix4f.transform(invertedProjection, clipCoords, null);
		return new Vector4f(eyeCoords.x, eyeCoords.y, -1f, 0f);
	}

	private Vector2f getNormalisedDeviceCoordinates(float mouseX, float mouseY) {
		float x = (2.0f * mouseX) - 1f;
		float y = -((2.0f * mouseY) - 1f);
		return new Vector2f(x, y);
	}

}
