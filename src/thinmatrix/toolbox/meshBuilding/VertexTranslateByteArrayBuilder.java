package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.objectPools.Vec3Pool;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class VertexTranslateByteArrayBuilder extends VertexByteArrayBuilder {

	private final Vector3f globalPos;
	
	protected VertexTranslateByteArrayBuilder(ByteBuffer buffer, Vector3f globalPos) {
		super(buffer);
		this.globalPos = globalPos;
	}

	@Override
	public void storeVertex(Vector3f position, Vector3f normal, Colour colour) {
		storeTransformedPosition(position);
		super.store_10_10_10_2_Vector(normal, 0);
		super.storeColour(colour, colour.getAlphaByte());
	}

	private void storeTransformedPosition(Vector3f position) {
		Vector3f transformPos = Vec3Pool.get(position);
		Vector3f.add(transformPos, globalPos, transformPos);
		super.storeFloatVector(transformPos);
		Vec3Pool.release(transformPos);
	}
	
	public static VertexTranslateByteArrayBuilder createEmpty(int vertexCount, Vector3f globalPos) {
		ByteBuffer buffer = ByteBuffer.allocate(vertexCount * BYTES_PER_VERTEX).order(ByteOrder.nativeOrder());
		return new VertexTranslateByteArrayBuilder(buffer, globalPos);
	}
}
