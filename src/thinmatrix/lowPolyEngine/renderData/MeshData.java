package thinmatrix.lowPolyEngine.renderData;

import thinmatrix.toolbox.byteWork.DataUtils;

public class MeshData {
	
	private int startIndex;
	private int indexCount;
	
	public MeshData(int startIndex, int indexCount) {
		this.startIndex = startIndex;
		this.indexCount = indexCount;
	}
	
	public void extendMesh(MeshData previousMesh) {
		this.startIndex = previousMesh.startIndex;
		this.indexCount += previousMesh.indexCount;
	}

	public int getStartIndex() {
		return startIndex;
	}
	
	public int getStartIndexBytes() {
		return startIndex * DataUtils.BYTES_IN_INT;
	}

	public int getIndexCount() {
		return indexCount;
	}
	
}
