package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.objectPools.Vec3Pool;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class TranslateByteArrayBuilder extends ByteArrayBuilder{
	
	private final Vector3f globalPos;

	public TranslateByteArrayBuilder(Vector3f modelPosition, ByteBuffer buffer) {
		super(buffer);
		this.globalPos = modelPosition;
	}
	
	public void storeTransformedPosition(Vector3f position) {
		Vector3f transformPos = Vec3Pool.get(position);
		Vector3f.add(transformPos, globalPos, transformPos);
		super.storeFloatVector(transformPos);
		Vec3Pool.release(transformPos);
	}
	
	public static TranslateByteArrayBuilder createEmpty(int size, Vector3f modelPosition) {
		ByteBuffer buffer = ByteBuffer.allocate(size).order(ByteOrder.nativeOrder());
		return new TranslateByteArrayBuilder(modelPosition, buffer);
	}

}
