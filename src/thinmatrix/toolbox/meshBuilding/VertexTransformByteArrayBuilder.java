package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.math3d.Rotation;
import thinmatrix.toolbox.objectPools.Vec3Pool;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class VertexTransformByteArrayBuilder extends VertexByteArrayBuilder  {
	
	private final Vector3f globalPos;
	private final Rotation globalRot;

	protected VertexTransformByteArrayBuilder(ByteBuffer buffer, Vector3f globalPos, Rotation globalRot) {
		super(buffer);
		this.globalPos = globalPos;
		this.globalRot = globalRot;
	}
	
	@Override
	public void storeVertex(Vector3f position, Vector3f normal, Colour colour) {
		storeTransformedPosition(position);
		storeTransformedNormal(normal, 0);
		super.storeColour(colour, colour.getAlphaByte());
	}

	private void storeTransformedPosition(Vector3f position) {
		Vector3f transformPos = Vec3Pool.get(position);
		globalRot.applyTileRotation(transformPos);
		Vector3f.add(transformPos, globalPos, transformPos);
		super.storeFloatVector(transformPos);
		Vec3Pool.release(transformPos);
	}
	
	private void storeTransformedNormal(Vector3f normal, float indicator) {
		Vector3f transformNormal = Vec3Pool.get(normal);
		globalRot.applyRotationToVec3(transformNormal);
		super.store_10_10_10_2_Vector(transformNormal, indicator);
		Vec3Pool.release(transformNormal);
	}
	
	public static VertexTransformByteArrayBuilder createEmpty(int vertexCount, Vector3f globalPos, Rotation globalRot) {
		ByteBuffer buffer = ByteBuffer.allocate(vertexCount * BYTES_PER_VERTEX).order(ByteOrder.nativeOrder());
		return new VertexTransformByteArrayBuilder(buffer, globalPos, globalRot);
	}
	

}
