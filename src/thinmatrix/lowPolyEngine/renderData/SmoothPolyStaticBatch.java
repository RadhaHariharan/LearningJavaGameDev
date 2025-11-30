package thinmatrix.lowPolyEngine.renderData;

import thinmatrix.lowPolyEngine.renderData.vboMemoryMapping.MeshData;

public interface SmoothPolyStaticBatch {
	
	public boolean isVisible();
	
	public MeshData getMeshData();

}
