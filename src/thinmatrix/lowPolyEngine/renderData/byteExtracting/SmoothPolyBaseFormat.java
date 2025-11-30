package thinmatrix.lowPolyEngine.renderData.byteExtracting;

import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.meshBuilding.IntArrayBuilder;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyMaterial;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyModel;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyModelSection;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyVertex;

public abstract class SmoothPolyBaseFormat implements ByteFormat {

	static final int MAX_INDICATOR_VAL = 2*2-1;//2 bits for the indicator
	static final float LOWEST_ALPHA = 0.4f;//change in shader as well for decoding!
	private static final float MAX_SHINY = 100;

	public void extract(SmoothPolyModel model, ByteArrayBuilder byteData, IntArrayBuilder indices, int indexOffset) {
		extractModelData(model, byteData);
		extractIndices(model, indices, indexOffset);
	}

	public void extractIndices(SmoothPolyModel model, IntArrayBuilder indices, int indexOffset) {
		for (int index : model.getIndices()) {
			indices.addInt(index + indexOffset);
		}
	}

	public void extractModelData(SmoothPolyModel model, ByteArrayBuilder byteData) {
		for (SmoothPolyModelSection section : model.getModelSections()) {
			extractSectionData(section, byteData, model.usesMultipleCustomColours());
		}
	}

	private void extractSectionData(SmoothPolyModelSection section, ByteArrayBuilder byteData, boolean multipleCustomMats) {
		SmoothPolyMaterial material = section.material;
		float shinyness0to1 = getShinyness0to1(material.shinyness);
		for (SmoothPolyVertex vertex : section.vertices) {
			extractVertexData(vertex, material, shinyness0to1, byteData, multipleCustomMats);
		}
	}

	private float getShinyness0to1(float shinyness) {
		return (float) Math.sqrt(shinyness / MAX_SHINY);
	}

	protected abstract void extractVertexData(SmoothPolyVertex vertex, SmoothPolyMaterial material, float shinyness0to1,
	                               ByteArrayBuilder byteData, boolean multipleCustomMats);


}
