package thinmatrix.toolbox.modelFormats.streamlineFormat;

import thinmatrix.toolbox.math3d.Triangle;
import thinmatrix.toolbox.meshBuilding.VertexByteArrayBuilder;
import thinmatrix.toolbox.modelFormats.objects.Model;
import thinmatrix.toolbox.modelFormats.objects.ModelSection;

public class ByteDataExtractor {
	
	public static byte[] extract(Model model) {
		VertexByteArrayBuilder byteArray = VertexByteArrayBuilder.createEmpty(model.getTotalVertexCount());
		for(ModelSection section : model.getSections()) {
			storeModelSection(model, section, byteArray);
		}
		return byteArray.getByteArray();
	}
	
	private static void storeModelSection(Model model, ModelSection section, VertexByteArrayBuilder byteArray) {
		for(Triangle triangle : section.getTriangles()) {
			storeTriangle(model, section, triangle, byteArray);
		}
	}
	
	private static void storeTriangle(Model model, ModelSection section, Triangle triangle, VertexByteArrayBuilder byteArray) {
		byteArray.storeVertex(triangle.getP0().getPosition(), triangle.getP0().getNormal(), section.materialInfo.getColour());
		byteArray.storeVertex(triangle.getP1().getPosition(), triangle.getP1().getNormal(), section.materialInfo.getColour());
		byteArray.storeVertex(triangle.getP2().getPosition(), triangle.getP2().getNormal(), section.materialInfo.getColour());

	}
	


}
