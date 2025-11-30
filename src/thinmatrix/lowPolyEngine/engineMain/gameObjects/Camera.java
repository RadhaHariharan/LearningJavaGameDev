package thinmatrix.lowPolyEngine.engineMain.gameObjects;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.math3d.Maths;

public class Camera {

	private float maxVerticalFov;//when the aspect ratio is less than the wideAspectThreshold
	private float maxHorizontalFov;//when the aspect ratio is greater than the wideAspectThreshold
	private float nearPlane;
	private float farPlane;
	private float aspectRatio;
	private float wideAspectThreshold;

	private final Vector3f position = new Vector3f();
	private float pitch, yaw;

	private boolean dirtyProjection = true;
	private boolean dirtyView = true;

	private final Matrix4f projectionMatrix = new Matrix4f();
	private final Matrix4f viewMatrix = new Matrix4f();
	private final Matrix4f projectionViewMatrix = new Matrix4f();

	public Camera(float verticalFov, float nearPlane, float farPlane, float aspectRatio, float wideAspectThreshold) {
		this.maxVerticalFov = verticalFov;
		this.maxHorizontalFov = Maths.verticalFovToHorizontalFov(verticalFov, wideAspectThreshold);
		this.nearPlane = nearPlane;
		this.farPlane = farPlane;
		this.aspectRatio = aspectRatio;
		this.wideAspectThreshold = wideAspectThreshold;
	}

	public Camera(float aspectRatio) {
		this.maxVerticalFov = 60;
		this.nearPlane = 0.1f;
		this.farPlane = 1000;
		wideAspectThreshold = 2;
		this.aspectRatio = aspectRatio;
	}

	/**
	 * Set the max vertical fov angle (the full angle, not half). Will be used as long as the aspect ratio is less than
	 * the wideAspectThreshold.
	 *
	 * @param fov The new fov angle, in degrees.
	 */
	public void setMaxVerticalFov(float fov) {
		this.maxVerticalFov = fov;
		this.dirtyProjection = true;
	}

	/**
	 * @return The vertical fov angle (the full angle, not half). This will be equal to the provided vertical fov angle
	 * as long as the aspect ratio is less than the wideAspectThreshold. For wider aspect ratios, the horizontal fov
	 * becomes fixed and the vertical fov is allowed to drop, to stop the horizontal fov from becoming too crazy.
	 */
	public float getVerticalFov() {
		float verticalFov = maxVerticalFov;
		if (aspectRatio > wideAspectThreshold) {
			verticalFov = Maths.horizontalFovToVerticalFov(maxHorizontalFov, aspectRatio);
		}
		return verticalFov;
	}

	public Matrix4f getViewMatrix() {
		if (dirtyView) {
			updateViewMatrix();
		}
		return viewMatrix;
	}

	public Matrix4f getProjectionMatrix() {
		if (dirtyProjection) {
			updateProjectionMatrix();
		}
		return projectionMatrix;
	}

	public Vector3f getPosition() {
		return position;
	}

	public float getAspectRatio() {
		return aspectRatio;
	}

	public float getNearPlane() {
		return nearPlane;
	}

	public float getFarPlane() {
		return farPlane;
	}

	public Matrix4f getProjectionViewMatrix() {
		//TODO could avoid multiplication every time when matrices haven't changed
		Matrix4f.mul(getProjectionMatrix(), getViewMatrix(), projectionViewMatrix);
		return projectionViewMatrix;
	}

	public void setPosition(float x, float y, float z) {
		this.position.set(x, y, z);
		this.dirtyView = true;
	}

	public void increasePosition(float dx, float dy, float dz) {
		this.position.x += dx;
		this.position.y += dy;
		this.position.z += dz;
		this.dirtyView = true;
	}

	public void setPosition(Vector3f newPos) {
		this.position.set(newPos);
		this.dirtyView = true;
	}

	public void setAspectRatio(float aspectRatio) {
		this.aspectRatio = aspectRatio;
		this.dirtyProjection = true;
	}

	/**
	 * @param pitch The angle of the camera around the x axis. 0 is looking straight forward, positive 90 is looking
	 *              straight down.
	 */
	public void setPitch(float pitch) {
		this.pitch = pitch;
		this.dirtyView = true;
	}

	/**
	 * @param yaw The angle of the camera around the y axis. 0 is looking in the -z direction, positive 90 is looking
	 *            straight along the x axis.
	 */
	public void setYaw(float yaw) {
		this.yaw = yaw;
		this.dirtyView = true;
	}

	/**
	 * @return The angle of the camera around the y axis. 0 is looking in the -z direction, positive 90 is looking
	 * straight along the x axis.
	 */
	public float getYaw() {
		return yaw;
	}

	/**
	 * @return The angle of the camera around the x axis. 0 is looking straight forward, positive 90 is looking straight
	 * down.
	 */
	public float getPitch() {
		return pitch;
	}

	private void updateProjectionMatrix() {
		Maths.calculateProjectionMatrix(projectionMatrix, nearPlane, farPlane, getVerticalFov(), aspectRatio);
		//IDEA could allow for different projection matrix calculation (e.g. ortho)
		this.dirtyProjection = false;
	}

	private void updateViewMatrix() {
		Maths.updateViewMatrix(viewMatrix, position, pitch, yaw);
		this.dirtyView = false;
	}

}
