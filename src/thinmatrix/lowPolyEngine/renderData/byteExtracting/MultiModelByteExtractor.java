package thinmatrix.lowPolyEngine.renderData.byteExtracting;

import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.meshBuilding.IntArrayBuilder;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyModel;

import java.util.Collection;

public class MultiModelByteExtractor {
	
	public final byte[] vertexData;
	public final int[] indices;
	
	private MultiModelByteExtractor(byte[] vertexData, int[] indices) {
		this.vertexData = vertexData;
		this.indices = indices;
	}
	
	public static MultiModelByteExtractor extract(Collection<SmoothPolyModel> models, int totalVertexCount, int totalIndexCount, int indexOffset, ByteFormat extractor) {
		ByteArrayBuilder byteData = ByteArrayBuilder.createEmpty(totalVertexCount * extractor.getBytesPerVertex());
		IntArrayBuilder indices = IntArrayBuilder.init(totalIndexCount);
		for (SmoothPolyModel model : models) {
			extractor.extract(model, byteData, indices, indexOffset);
			indexOffset += model.getVertexCount();
		}
		return new MultiModelByteExtractor(byteData.getByteArray(), indices.getArray());
	}

}
