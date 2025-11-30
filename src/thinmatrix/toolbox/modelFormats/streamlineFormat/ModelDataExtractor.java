package thinmatrix.toolbox.modelFormats.streamlineFormat;

import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.math3d.Triangle;
import thinmatrix.toolbox.math3d.Vertex;
import thinmatrix.toolbox.modelFormats.objects.Model;
import thinmatrix.toolbox.modelFormats.objects.ModelSection;

public abstract class ModelDataExtractor {
	
	private final int bytesPerVertex;
	
	public ModelDataExtractor(int bytesPerVertex) {
		this.bytesPerVertex = bytesPerVertex;
	}
	
	public final byte[] extract(Model model) {
		ByteArrayBuilder byteArray = ByteArrayBuilder.createEmpty(model.getTotalVertexCount() * bytesPerVertex);
		for(ModelSection section : model.getSections()) {
			storeModelSection(model, section, byteArray);
		}
		return byteArray.getByteArray();
	}
	
	private void storeModelSection(Model model, ModelSection section, ByteArrayBuilder byteArray) {
		for(Triangle triangle : section.getTriangles()) {
			storeTriangle(model, section, triangle, byteArray);
		}
	}
	
	private void storeTriangle(Model model, ModelSection section, Triangle triangle, ByteArrayBuilder byteArray) {
		storeVertex(model, section, triangle.getP0(), byteArray);
		storeVertex(model, section, triangle.getP1(), byteArray);
		storeVertex(model, section, triangle.getP2(), byteArray);
	}
	
	protected abstract void storeVertex(Model model, ModelSection section, Vertex vertex, ByteArrayBuilder byteArray);


}
