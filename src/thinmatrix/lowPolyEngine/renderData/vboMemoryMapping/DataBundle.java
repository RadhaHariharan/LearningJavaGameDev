package thinmatrix.lowPolyEngine.renderData.vboMemoryMapping;

import java.util.HashMap;
import java.util.Map;

public class DataBundle <T>{

	private int byteCount = 0;
	private Map<T, byte[]> data = new HashMap<>();
	
	public void add(T key, byte[] byteData) {
		if(byteData.length == 0)
			return;
		data.put(key, byteData);
		byteCount += byteData.length;
	}

	public int getByteCount() {
		return byteCount;
	}

	public Map<T, byte[]> getData() {
		return data;
	}
	
}
