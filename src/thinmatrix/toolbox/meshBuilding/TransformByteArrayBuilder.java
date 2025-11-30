package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.math3d.Rotation;
import thinmatrix.toolbox.objectPools.Vec3Pool;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Provides an easy way to store transformed positions and normals in a byte buffer.
 *
 */
public class TransformByteArrayBuilder extends ByteArrayBuilder{
	
	private final Vector3f globalPos;
	private final Rotation globalRot;
	
	public TransformByteArrayBuilder(Vector3f modelPosition, Rotation rotation, ByteBuffer buffer) {
		super(buffer);
		this.globalPos = modelPosition;
		this.globalRot = rotation;
	}
	
	public void storeTransformedPosition(Vector3f position) {
		Vector3f transformPos = Vec3Pool.get(position);
		transformPosition(transformPos);
		super.storeFloatVector(transformPos);
		Vec3Pool.release(transformPos);
	}
	
	public void storeTransformedNormal(Vector3f normal, float indicator) {
		Vector3f transformNormal = Vec3Pool.get(normal);
		globalRot.applyRotationToVec3(transformNormal);
		super.store_10_10_10_2_Vector(transformNormal, indicator);
		Vec3Pool.release(transformNormal);
	}
	
	private void transformPosition(Vector3f position) {
		globalRot.applyTileRotation(position);
		Vector3f.add(position, globalPos, position);
	}
	
	public static TransformByteArrayBuilder createEmpty(int size, Vector3f modelPosition, Rotation rotation) {
		ByteBuffer buffer = ByteBuffer.allocate(size).order(ByteOrder.nativeOrder());
		return new TransformByteArrayBuilder(modelPosition, rotation, buffer);
	}

}
