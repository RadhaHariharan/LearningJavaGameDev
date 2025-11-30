package thinmatrix.toolbox.math3d.transforms;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.math3d.Maths;

public class Transform {

	private final Vector3f position = new Vector3f();
	private float rotation;
	private float pitch, roll;
	private final Vector3f scale = new Vector3f(1, 1, 1);

	private Vector3f pivotPoint = null;
	
	private float pivotHeight = 0;//deprecated, use pivot point instead

	private boolean dirtyMatrix = true;
	private final Matrix4f modelMatrix = new Matrix4f();

	public Transform() {
	}

	public Transform(float x, float z) {
		position.x = x;
		position.z = z;
	}

	public Transform(float x, float y, float z) {
		position.x = x;
		position.y = y;
		position.z = z;
	}

	public Transform(float x, float y, float z, float scale) {
		position.x = x;
		position.y = y;
		position.z = z;
		this.scale.set(scale, scale, scale);
	}
	
	public Transform(float x, float y, float z, float rot, float scale) {
		position.x = x;
		position.y = y;
		position.z = z;
		this.rotation = rot;
		this.scale.set(scale, scale, scale);
	}

	public Transform(Vector3f pos, float roty, float scale) {
		position.set(pos);
		this.rotation = roty;
		this.scale.set(scale, scale, scale);
	}
	
	public Transform(Transform transform) {
		position.set(transform.position);
		this.rotation = transform.rotation;
		this.pitch = transform.pitch;
		this.roll = transform.roll;
		this.scale.set(transform.scale);
		if(transform.pivotPoint != null){
			this.pivotPoint = new Vector3f(transform.pivotPoint);
		}
	}

	/**
	 * @return The world space model matrix.
	 */
	public Matrix4f getModelMatrix() {
		if (dirtyMatrix) {
			updateMatrix();
		}
		return modelMatrix;
	}

	public float getRotY() {
		return rotation;
	}

	public Vector3f getPosition() {
		return position;
	}

	public float getScale() {
		return Math.max(scale.x, Math.max(scale.y, scale.z));
	}
	
	public float getPitch() {
		return pitch;
	}
	
	public float getRoll() {
		return roll;
	}

	public void copyPosRotScale(Transform transform){
		position.set(transform.position);
		this.rotation = transform.rotation;
		this.pitch = transform.pitch;
		this.roll = transform.roll;
		this.scale.set(transform.scale);
		dirtyMatrix = true;
	}
	
	/**
	 * @return A newly created 2d vector, containing the x,y position.
	 */
	public Vector2f get2dPosition() {
		return new Vector2f(position.x, position.z);
	}


	@Deprecated
	public void resetPivotPoint() {
		pivotHeight = 0;
	}

	@Deprecated
	public void setPivotHeight(float height) {//replace use with pivot point
		pivotHeight = height;
		this.dirtyMatrix = true;
	}

	public void setPivotPoint(Vector3f pivotPoint) {
		this.pivotPoint = pivotPoint;
		this.dirtyMatrix = true;
	}
	
	public void setPitch(float pitch) {
		this.pitch = pitch;
		this.dirtyMatrix = true;
	}

	protected boolean isDirty(){
		return dirtyMatrix;
	}

	public Vector3f getScaleVector(){
		return scale;
	}

	public boolean isUniformScale(){
		return scale.x == scale.y && scale.x == scale.z;
	}
	
	public void setRoll(float roll) {
		this.roll = roll;
		this.dirtyMatrix = true;
	}
	
	public void setRotation(float rotX, float rotY, float rotZ) {//TODO maybe sort out rotation names, use vec3, same for scale
		this.rotation = rotY;
		this.pitch = rotX;
		this.roll = rotZ;
		dirtyMatrix = true;
	}

	public void increaseRotY(float dRot) {
		this.rotation += dRot;
		dirtyMatrix = true;
	}

	public void increaseRotX(float dRot) {
		this.roll += dRot;
		dirtyMatrix = true;
	}

	public void setPosition(float x, float y, float z) {
		position.set(x, y, z);
		dirtyMatrix = true;
	}

	public void setX(float x) {
		position.x = x;
		dirtyMatrix = true;
	}

	public void setY(float y) {
		position.y = y;
		dirtyMatrix = true;
	}

	public void setZ(float z) {
		position.z = z;
		dirtyMatrix = true;
	}

	public void setPosition(Vector3f pos) {
		position.set(pos);
		dirtyMatrix = true;
	}

	public void setScale(float scale) {
		this.scale.set(scale, scale, scale);
		this.dirtyMatrix = true;
	}

	public void setScale(Vector3f scale) {
		this.scale.set(scale);
		this.dirtyMatrix = true;
	}

	protected void setScale(Vector3f baseScale, float scale) {
		this.scale.set(baseScale);
		this.scale.scale(scale);
		this.dirtyMatrix = true;
	}

	public void setScaleX(float scaleX){
		this.scale.x = scaleX;
		this.dirtyMatrix = true;
	}

	public void setScaleY(float scaleY){
		this.scale.y = scaleY;
		this.dirtyMatrix = true;
	}

	public void setScaleZ(float scaleZ){
		this.scale.z = scaleZ;
		this.dirtyMatrix = true;
	}

	public void increasePosition(float dx, float dy, float dz) {
		position.x += dx;
		position.y += dy;
		position.z += dz;
		dirtyMatrix = true;
	}
	
	public void reset() {
		position.set(0, 0, 0);
		this.rotation = 0;
		this.pitch = 0;
		this.roll = 0;
		this.scale.set(1, 1, 1);
		dirtyMatrix = true;
	}

	public void increasePosition(Vector2f velocity, float deltaTime) {
		position.x += velocity.x * deltaTime;
		position.z += velocity.y * deltaTime;
		dirtyMatrix = true;
	}

	public void increasePosition(Vector3f velocity, float deltaTime) {
		increasePosition(velocity.x * deltaTime, velocity.y * deltaTime, velocity.z * deltaTime);
	}

	public void setPosition(float x, float z) {
		position.x = x;
		position.z = z;
		dirtyMatrix = true;
	}
	
	public void setPosRot(float x, float z, float rotY) {
		position.x = x;
		position.z = z;
		this.rotation = rotY;
		dirtyMatrix = true;
	}
	
	public void setPosRotScale(float x, float y, float z, float rotY, float scale) {
		position.set(x, y, z);
		this.rotation = rotY;
		this.scale.set(scale, scale, scale);
		dirtyMatrix = true;
	}

	public void setHeight(float y) {
		position.y = y;
		dirtyMatrix = true;
	}

	public void setRotation(float rotation) {
		this.rotation = rotation;
		dirtyMatrix = true;
	}

	private void updateMatrix() {
		if(pivotPoint!=null){
			Maths.updateModelMatrix(modelMatrix, position, rotation, pitch, roll, scale, pivotPoint);
		}else {
			Maths.updateModelMatrix(modelMatrix, position, rotation, pitch, roll, scale, pivotHeight);
		}
		dirtyMatrix = false;
	}

	public void transformVector(Vector3f vector) {
		Maths.transform3dVector(getModelMatrix(), vector);
	}

}
