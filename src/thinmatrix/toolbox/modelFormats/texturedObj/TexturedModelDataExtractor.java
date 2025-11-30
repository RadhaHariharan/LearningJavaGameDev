package thinmatrix.toolbox.modelFormats.texturedObj;

import thinmatrix.toolbox.byteWork.ByteArrayBuilder;


public class TexturedModelDataExtractor {
	
	private static final int BYTES_PER_VERTEX = 4*3 + 4*2;

	public final byte[] extract(TexturedModel model) {
		ByteArrayBuilder byteArray = ByteArrayBuilder.createEmpty(model.getVertexCount() * BYTES_PER_VERTEX);
		for(Triangle triangle : model.getTriangles()) {
			storeTriangle(triangle, byteArray);
		}
		return byteArray.getByteArray();
	}
	
	private void storeTriangle(Triangle triangle, ByteArrayBuilder byteArray) {
		storeVertex(triangle.p0, byteArray);
		storeVertex(triangle.p1, byteArray);
		storeVertex(triangle.p2, byteArray);
	}
	
	private void storeVertex(Vertex vertex, ByteArrayBuilder byteArray) {
		byteArray.storeFloatVector(vertex.position);
		byteArray.storeFloat(vertex.textureCoords.x);
		byteArray.storeFloat(vertex.textureCoords.y);
	}
	
}
