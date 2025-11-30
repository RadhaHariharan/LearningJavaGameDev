package thinmatrix.toolbox.byteWork;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.math3d.Maths;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Facilitates the conversion of model data into an array of bytes.
 *
 */
public class ByteArrayBuilder {//TODO couldn't this just extend ByteBuffer?
	
	private final ByteBuffer buffer;
	
	protected ByteArrayBuilder(ByteBuffer buffer) {
		this.buffer = buffer;
	}
	
	public int getTotalCapacity() {
		return buffer.capacity();
	}
	
	public int getRemainingFree() {
		return buffer.remaining();
	}
	
	public int getCurrentSize() {
		return buffer.position();
	}
	
	public boolean isFull() {
		return buffer.position() == buffer.capacity();
	}
	
	public void clear() {
		buffer.clear();
	}
	
	public void store0to1AsByte(float value) {
		storeByte(DataUtils.quantizeNormalizedToByte(value, false));
	}
	
	public void storeFloat(float f) {
		buffer.putFloat(f);
	}
	
	public void storeFloatVector(Vector2f vector) {
		buffer.putFloat(vector.x);
		buffer.putFloat(vector.y);
	}
	
	public void storeFloatVector(Vector3f vector) {
		buffer.putFloat(vector.x);
		buffer.putFloat(vector.y);
		buffer.putFloat(vector.z);
	}
	
	public void storeShortTexCoords(short u, short v) {
		buffer.putShort(u);
		buffer.putShort(v);
	}

	public void storeShortTexCoords(Vector2f texCoords) {
		buffer.putShort((short) texCoords.x);
		buffer.putShort((short) texCoords.y);
	}
	
	public void storeFloatVector(Vector4f vector) {
		buffer.putFloat(vector.x);
		buffer.putFloat(vector.y);
		buffer.putFloat(vector.z);
		buffer.putFloat(vector.w);
	}
	
	public void storeMatrix(Matrix4f matrix) {
		buffer.putFloat(matrix.m00);
		buffer.putFloat(matrix.m01);
		buffer.putFloat(matrix.m02);
		buffer.putFloat(matrix.m03);
		buffer.putFloat(matrix.m10);
		buffer.putFloat(matrix.m11);
		buffer.putFloat(matrix.m12);
		buffer.putFloat(matrix.m13);
		buffer.putFloat(matrix.m20);
		buffer.putFloat(matrix.m21);
		buffer.putFloat(matrix.m22);
		buffer.putFloat(matrix.m23);
		buffer.putFloat(matrix.m30);
		buffer.putFloat(matrix.m31);
		buffer.putFloat(matrix.m32);
		buffer.putFloat(matrix.m33);
	}
	
	/**
	 * @param vector - The vector to store.
	 * @param indicator - indicator between 0-1. Will be stored in just 2 bits.
	 */
	public void store_10_10_10_2_Vector(Vector3f vector, float indicator) {
		int packedInt = DataUtils.pack_2_10_10_10_REV_int(vector.getX(), vector.getY(), vector.getZ(), indicator);
		buffer.putInt(packedInt);
	}
	
	/**
	 * @param vector - The 3D vector to be stored.
	 * @param indicator - between 0-3 inclusive.
	 */
	public void store_10_10_10_2_Vector(Vector3f vector, int indicator) {
		int packedInt = DataUtils.pack_2_10_10_10_REV_int(vector.getX(), vector.getY(), vector.getZ(), (1f/3) * indicator);
		buffer.putInt(packedInt);
	}
	
	public void storeByteArray(byte[] bytes) {
		buffer.put(bytes);
	}

	/**Stores UV coords as shorts. The stored shorts will be 0-1, and inputs outside that range will be clamped.
	 * @param coords The UV coords to store.
	 */
	public void storeShortUvCoords(Vector2f coords){
		float inputX = Maths.clamp0to1(coords.x);
		float inputY = Maths.clamp0to1(coords.y);
		short u = DataUtils.packNormalizedFloatInShort(inputX);
		short v = DataUtils.packNormalizedFloatInShort(inputY);
		buffer.putShort(u);
		buffer.putShort(v);
	}

	public void storeColour(Colour colour, byte alpha) {
		buffer.put(colour.asByteArrayNoAlpha());
		buffer.put(alpha);
	}
	
	public void storeColour(Colour colour, float alpha) {
		buffer.put(colour.asByteArrayNoAlpha());
		store0to1AsByte(alpha);
	}
	
	public void storeRgb(Colour colour) {
		buffer.put(colour.asByteArrayNoAlpha());
	}
	
	public void storeByte(byte value) {
		buffer.put(value);
	}
	
	public byte[] getByteArray() {
		return buffer.array();
	}
	
	//*********INIT*************

	public static ByteArrayBuilder createEmpty(int size) {
		ByteBuffer buffer = ByteBuffer.allocate(size).order(ByteOrder.nativeOrder());
		return new ByteArrayBuilder(buffer);
	}
	
	

}
