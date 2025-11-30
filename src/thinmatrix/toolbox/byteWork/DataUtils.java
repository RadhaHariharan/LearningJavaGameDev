package thinmatrix.toolbox.byteWork;

import org.lwjgl.system.MemoryUtil;
import thinmatrix.toolbox.math3d.Maths;

import java.nio.*;
import java.util.List;

public class DataUtils {
	
	private static final int TEN_BITS_MAX = (int) (Math.pow(2, 10) - 1);
	private static final int TWO_BITS_MAX = (int) (Math.pow(2, 2) - 1);
	public static final int BYTE_MAX = (int) (Math.pow(2, 8) - 1);

	public static final int BYTES_IN_FLOAT = 4, BYTES_IN_INT = 4, BYTES_IN_SHORT = 2;

	/**
	 * @param x - Float between -1 and 1. Will get stored in 10 bits so will lose some precision.
	 * @param y - Float between -1 and 1. Will get stored in 10 bits so will lose some precision.
	 * @param z - Float between -1 and 1. Will get stored in 10 bits so will lose some precision.
	 * @param w - Float between 0 and 1. Will get stored in 2 bits so will end up being one of: 0, 0.333, 0.666, or 1.
	 * @return 4 byte of data (presented as an int) containing the 4 float inputs in the 2_10_10_10_Rev format.
	 */
	public static int pack_2_10_10_10_REV_int(float x, float y, float z, float w) {
		int val = 0;
		val = val | (quantizeNormalized(w, TWO_BITS_MAX, false) << 30);
		val = val | (quantizeNormalized(z, TEN_BITS_MAX, true) << 20);
		val = val | (quantizeNormalized(y, TEN_BITS_MAX, true) << 10);
		val = val | quantizeNormalized(x, TEN_BITS_MAX, true);
		return val;
	}
	
	/**
	 * @param x - Float between -1 and 1. Will get stored in 10 bits so will lose some precision.
	 * @param y - Float between -1 and 1. Will get stored in 10 bits so will lose some precision.
	 * @param z - Float between -1 and 1. Will get stored in 10 bits so will lose some precision.
	 * @param indicator - Int indicator, one of 0, 1, 2, or 3. Will get stored in 2 bits so will arrive in shader as: 0, 0.333, 0.666, or 1.
	 * @return 4 byte of data (presented as an int) containing the inputs in the 2_10_10_10_Rev format.
	 */
	public static int pack_2_10_10_10_REV_int(float x, float y, float z, int indicator) {
		return pack_2_10_10_10_REV_int(x,y,z, (1f/3) * indicator);
	}
	
	/**
	 * NOT for loading up to a VBO. This is only for convenient filling of 
	 * @param sizeInBytes
	 * @return
	 */
	public static ByteBuffer createSimpleByteBuffer(int sizeInBytes) {
		return ByteBuffer.allocate(sizeInBytes).order(ByteOrder.nativeOrder());
	}

	/**
	 * @param original Float between 0 and 1 (or -1 and 1, depending on signed param) to quantize.
	 * @param highestLevel The highest possible value that the quantized int can be (e.g. 255 for 8 bit, when input is 1).
	 * @param signed Whether the original float is signed (between -1 and 1) or not.
	 * @return The quantized int. This will be a number between 0 and highestLevel.
	 */
	public static int quantizeNormalized(float original, int highestLevel, boolean signed) {
		if (signed) {
			original = original * 0.5f + 0.5f;
		}
		return Math.round(original * highestLevel);
	}
	
	public static int quantize(float original, float max, int highestLevel, boolean signed){
		float minValue = signed ? -1 : 0;
		float normalized = Maths.clamp(original/max, minValue, 1);
		return quantizeNormalized(normalized, highestLevel, signed);
	}
	
	public static byte quantizeToByte(float original, float max, boolean signed){
		float minValue = signed ? -1 : 0;
		float normalized = Maths.clamp(original/max, minValue, 1);
		return quantizeNormalizedToByte(normalized, signed);
	}
	
	public static byte quantizeNormalizedToByte(float original, boolean signed){
		return (byte) quantizeNormalized(original, BYTE_MAX, signed);
	}

	
	public static ByteBuffer createNormalByteBuffer(int size) {
		return ByteBuffer.allocate(size).order(ByteOrder.nativeOrder());
	}
	
	public static ByteBuffer createDirectByteBuffer(int size) {
		return MemoryUtil.memAlloc(size);
	}

	public static FloatBuffer createDirectFloatBuffer(int floatCount) {
		return MemoryUtil.memAllocFloat(floatCount);
	}
	
	public static IntBuffer createDirectIntBuffer(int sizeInInts) {
		return MemoryUtil.memAllocInt(sizeInInts);
	}
	
	/**
	 * @param data
	 * @return The ByteBuffer, flipped and ready to be read.
	 */
	public static ByteBuffer storeDataInDirectByteBuffer(byte[] data) {
		ByteBuffer buffer = createDirectByteBuffer(data.length);
		buffer.put(data);
		buffer.flip();
		return buffer;
	}
	
	public static IntBuffer storeDataInDirectByteBuffer(int[] data) {
		IntBuffer buffer = createDirectIntBuffer(data.length);
		buffer.put(data);
		buffer.flip();
		return buffer;
	}
	
	public static void releaseBuffer(Buffer finishedBuffer) {
		MemoryUtil.memFree(finishedBuffer);
	}
	
	public static ByteBuffer createDirectByteBuffer(List<byte[]> allData, int byteSize) {
		ByteBuffer buffer = MemoryUtil.memAlloc(byteSize);
		for(byte[] data : allData) {
			buffer.put(data);
		}
		buffer.flip();
		return buffer;
	}
	
	public static byte[] subData(byte[] data, int startIndex, int length) {
		byte[] subData = new byte[length];
		for(int i=0;i<subData.length;i++) {
			subData[i] = data[startIndex + i];
		}
		return subData;
	}
	
	public static byte[] combine(byte[]... arrays) {
		int totalSize = 0;
		for(byte[] array : arrays) {
			totalSize += array.length;
		}
		byte[] fullData = new byte[totalSize];
		int pointer = 0;
		for(byte[] array : arrays) {
			for(byte b : array) {
				fullData[pointer++] = b;
			}
		}
		return fullData;
	}
	
	public static int storeBytesInArray(byte[] mainArray, byte[] dataToStore, int startIndex) {
		for(int i=0;i<dataToStore.length;i++) {
			mainArray[startIndex + i] = dataToStore[i];
		}
		return startIndex + dataToStore.length;
	}

	public static short packNormalizedFloatInShort(float val0to1){
		int intValue = quantizeNormalized(val0to1, 65535, false);
		return (short) intValue;
	}
	
	public static byte[] intToByteArray(int data) {
	    return new byte[] {
	        (byte)((data >> 24) & 0xff),
	        (byte)((data >> 16) & 0xff),
	        (byte)((data >> 8) & 0xff),
	        (byte)((data >> 0) & 0xff),
	    };
	}
	
	public static int byteArrayToInt(byte[] data) {
	    if (data == null || data.length != 4) return 0x0;
	    return 
	            (0xff & data[0]) << 24|
	            (0xff & data[1]) << 16|
	            (0xff & data[2]) << 8|
	            (0xff & data[3]) << 0;
	}

}
