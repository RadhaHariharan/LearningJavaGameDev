package thinmatrix.toolbox.math3d.transforms;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.objectPools.Vec3Pool;

/**
 * Allows the manipulation of a transform in a certain local space.
 * IMPORTANT: THE SCALE AND X,Z ROTATIONS ARE TREATED AS ALWAYS GLOBAL AND
 * AREN'T CONVERTED - THEY ARE HERE FOR EASE OF USE ONLY!! (BASED ON THE
 * ASSUMPTION THAT PARENTS WILL NEVER USE THESE VALUES)
 *
 */
public class LocalTransform {

	public final Transform globalTransform;
	private LocalTransform parent;

	public final Vector3f pos = new Vector3f(0, 0, 0);
	public final Vector3f rot = new Vector3f(0, 0, 0);//X,Z ROT IS ASSUMED GLOBAL
	public float scale = 1;//TODO support x,y,z scale
	
	public LocalTransform(float x, float y, float z, float rotY) {
		this.parent = null;
		this.globalTransform = null;
		pos.set(x, y, z);
		rot.y = rotY;
	}
	
	private LocalTransform(LocalTransform parent, Transform transform) {
		this.parent = parent;
		this.globalTransform = transform;
	}

	/**
	 * Sets the local transform values from the converted global positions and
	 * rotation in the related entity transform.

	 */
	public void setFromGlobalTransform() {
		Vector3f globalPoint = Vec3Pool.get(globalTransform.getPosition());
		Vector3f parentGlobal = parent.getGlobalPos(Vec3Pool.get());
		Vector3f localPoint = Vector3f.sub(globalPoint, parentGlobal, globalPoint);
		double theta = Math.toRadians(parent.getGlobalRotY());
		double cosTheta = Math.cos(theta);
		double sinTheta = Math.sin(theta);
		pos.x = (float) (localPoint.x * cosTheta - localPoint.z * sinTheta);
		pos.y = localPoint.y;
		pos.z = (float) (localPoint.x * sinTheta + localPoint.z * cosTheta);
		rot.y = globalTransform.getRotY() - parent.getGlobalRotY();
		Vec3Pool.release(localPoint, parentGlobal);
	}

	public void convertToGlobalSpace() {
		Vector3f globalPos = getGlobalPos(Vec3Pool.get());
		this.pos.set(globalPos);
		this.rot.y = getGlobalRotY();
		Vec3Pool.release(globalPos);
		this.parent = null;
	}

	public float getGlobalRotY() {
		if (parent == null)
			return rot.y;
		return parent.getGlobalRotY() + rot.y;
	}

	public Vector3f getGlobalPos(Vector3f globalPos) {
		if (parent == null)
			return globalPos.set(pos);
		double theta = Math.toRadians(parent.getGlobalRotY());
		double cosTheta = Math.cos(theta);
		double sinTheta = Math.sin(theta);
		Vector3f parentGlobalPos = parent.getGlobalPos(Vec3Pool.get());
		globalPos.x = (float) (parentGlobalPos.x + pos.x * cosTheta + pos.z * sinTheta);
		globalPos.y = parentGlobalPos.y + pos.y;
		globalPos.z = (float) (parentGlobalPos.z - pos.x * sinTheta + pos.z * cosTheta);
		Vec3Pool.release(parentGlobalPos);
		return globalPos;
	}

	public void apply() {
		Vector3f globalPos = getGlobalPos(Vec3Pool.get());
		globalTransform.setPosition(globalPos);
		Vec3Pool.release(globalPos);
		globalTransform.setRotation(rot.x, getGlobalRotY(), rot.z);
		globalTransform.setScale(scale);
	}
	
	public LocalTransform createChild(Transform childGlobalTransform) {
		return new LocalTransform(this, childGlobalTransform);
	}

	/**Allows you to manipulate an entity in local space, relative to its global transform at the time when this constructor is called.
	 * @param transform The global transform of the entity.
	 */
	public static LocalTransform createLocalSpaceTransform(Transform transform){
		Vector3f position = transform.getPosition();
		LocalTransform referenceSpace = new LocalTransform(position.x, position.y, position.z, transform.getRotY());
		return referenceSpace.createChild(transform);
	}


	// IDEA could consider dirty flags for x,z calcs?

}
