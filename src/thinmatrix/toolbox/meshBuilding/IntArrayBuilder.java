package thinmatrix.toolbox.meshBuilding;

import java.nio.IntBuffer;

public class IntArrayBuilder {
	
	private IntBuffer buffer;
	
	private IntArrayBuilder(IntBuffer buffer) {
		this.buffer = buffer;
	}
	
	public void addInt(int i) {
		buffer.put(i);
	}
	
	public void putIntArray(int[] array) {
		buffer.put(array);
	}
	
	public int[] getArray() {
		if(buffer.hasRemaining())
			System.err.println("Int buffer still has remaining!");
		return buffer.array();
	}
	
	public static IntArrayBuilder init(int indexCount) {
		return new IntArrayBuilder(IntBuffer.allocate(indexCount));
	}

}
