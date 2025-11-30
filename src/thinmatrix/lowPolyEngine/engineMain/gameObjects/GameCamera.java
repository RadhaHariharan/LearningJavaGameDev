package thinmatrix.lowPolyEngine.engineMain.gameObjects;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;
import thinmatrix.lowPolyEngine.audio.core.openAlObjects.AudioListener;
import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.features.frustumCulling.CameraFrustum;
import thinmatrix.lowPolyEngine.inputsOutputs.windowing.Window;
import thinmatrix.toolbox.objectPools.Vec3Pool;
import thinmatrix.toolbox.readWrite.Exportable;

public abstract class GameCamera extends Camera implements Exportable, AudioListener {

	public final MouseRay mouseRay;
	public final CameraFrustum frustumCuller;

	public GameCamera(Window window, float aspectRatio) {
		super(aspectRatio);
		window.addSizeChangeListener((width, height) -> setAspectRatio(window.getAspectRatio()));
		this.frustumCuller = new CameraFrustum(this);
		this.mouseRay = new MouseRay(Engine.instance().mouse, this);
		mouseRay.updateMouseRay();
	}

	public GameCamera(Window window, float fov, float nearPlane, float farPlane, float wideAspectThreshold) {
		super(fov, nearPlane, farPlane, window.getAspectRatio(), wideAspectThreshold);
		window.addSizeChangeListener((width, height) -> setAspectRatio(window.getAspectRatio()));
		this.frustumCuller = new CameraFrustum(this);
		this.mouseRay = new MouseRay(Engine.instance().mouse, this);
		mouseRay.updateMouseRay();
	}

	public void update() {
		move();
		mouseRay.updateMouseRay();
		frustumCuller.update();
		updateOrientationVectors();
	}

	private final Vector3f forward = new Vector3f();
	private final Vector3f right = new Vector3f();
	private final Vector3f up = new Vector3f();

	@Override
	public Vector3f getForwardVector() {
		return forward;
	}

	@Override
	public Vector3f getUpVector() {
		return up;
	}

	private void updateOrientationVectors() {
		double pitch = Math.toRadians(getPitch());
		double yaw = Math.toRadians(getYaw());
		forward.x = (float) (Math.cos(pitch) * Math.sin(yaw));
		forward.y = (float) -(Math.sin(pitch));
		forward.z = (float) (-Math.cos(yaw) * Math.cos(pitch));
		forward.normalise();
		right.x = (float) (Math.cos(yaw));
		right.y = 0f;
		right.z = (float) (Math.sin(yaw));
		right.normalise();
		Vector3f.cross(right, forward, up);
	}

	/**
	 * Called each frame when the camera is active. This is where the camera should be moved based on user input or other.
	 */
	protected abstract void move();

	/**
	 * Called when the camera is no longer active e.g. after a switch to a different scene. The camera should be set to
	 * a stable position and orientation, so that on return to this scene the camera is in a consistent state and not
	 * still moving to a target or anything like that.
	 */
	public abstract void cancelSmoothTargets();

	/**
	 * @param screenX 0-1, where 0 is the left edge of the screen and 1 is the right edge of the screen.
	 * @param screenY 0-1, where 0 is the top edge of the screen and 1 is the bottom edge of the screen.
	 * @param dis Distance from the camera to the point in world space.
	 * @return The position in world space that corresponds to the given screen coordinates and distance from the camera.
	 */
	public Vector3f convertToWorldPosition(float screenX, float screenY, float dis){//TODO feel like this should be elsewhere, and take in camera
		Vector2f normalizedCoords = getNormalisedDeviceCoordinates(screenX, screenY);
		Vector4f clipCoords = new Vector4f(normalizedCoords.x, normalizedCoords.y, -1.0f, 1.0f);
		Vector4f eyeCoords = toEyeCoords(clipCoords);
		Vector3f ray = toWorldCoords(eyeCoords);
		return getPointOnRay(ray, dis);
	}

	private Vector3f getPointOnRay(Vector3f ray, float distance) {
		Vector3f camPos = getPosition();
		Vector3f start = Vec3Pool.get(camPos.x, camPos.y, camPos.z);
		Vector3f scaledRay = Vec3Pool.get(ray.x * distance, ray.y * distance, ray.z * distance);
		Vector3f point = Vector3f.add(start, scaledRay, null);
		Vec3Pool.release(start, scaledRay);
		return point;
	}

	private Vector3f toWorldCoords(Vector4f eyeCoords) {
		Matrix4f invertedView = Matrix4f.invert(getViewMatrix(), null);
		Vector4f rayWorld = Matrix4f.transform(invertedView, eyeCoords, null);
		Vector3f mouseRay = new Vector3f(rayWorld.x, rayWorld.y, rayWorld.z);
		mouseRay.normalise();
		return mouseRay;
	}

	private Vector4f toEyeCoords(Vector4f clipCoords) {
		Matrix4f invertedProjection = Matrix4f.invert(getProjectionMatrix(), null);
		Vector4f eyeCoords = Matrix4f.transform(invertedProjection, clipCoords, null);
		return new Vector4f(eyeCoords.x, eyeCoords.y, -1f, 0f);
	}

	private Vector2f getNormalisedDeviceCoordinates(float mouseX, float mouseY) {
		float x = (2.0f * mouseX) - 1f;
		float y = -((2.0f * mouseY) - 1f);
		return new Vector2f(x, y);
	}

}
