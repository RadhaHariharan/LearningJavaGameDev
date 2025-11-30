package thinmatrix.toolbox.modelFormats.smoothPoly.exporters;

import thinmatrix.toolbox.modelFormats.smoothPoly.model.*;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaWriter;

import java.io.File;

public class SmoothPolyCbaExporter {
	
	public void export(SmoothPolyModel model, File outputFile)throws Exception {
		try (CbaWriter writer = CbaWriter.open(outputFile)){
			writer.writeObjectStart("mesh");
			exportModelInfo(model, writer);
			exportSections(model, writer);
			writer.writeObjectEnd();
		}
	}
	
	private void exportModelInfo(SmoothPolyModel model, CbaWriter writer) {
		writeBoundsData(model.getBoundingInfo(), writer);
		writer.writeInt("vertexCount", model.getVertexCount());
		writer.writeInt("polyCount", model.getIndicesCount() / 3);
		writer.writeIntArray("indices", model.getIndices());
	}
	
	private void exportSections(SmoothPolyModel model, CbaWriter writer) {
		writer.writeObjectArrayStart("sections");
		for(SmoothPolyModelSection section : model.getModelSections()) {
			writeSection(model, section, writer);
		}
		writer.writeObjectArrayEnd();
	}
	
	private void writeBoundsData(BoundingInfo boundingInfo, CbaWriter writer) {
		writer.writeObjectStart("bounds");
		writer.writeFloat("xzRadius", boundingInfo.xzRadius);
		writer.writeFloat("height", boundingInfo.height);
		writer.writeObjectEnd();
	}
	
	private void writeSection(SmoothPolyModel model, SmoothPolyModelSection section, CbaWriter writer) {
		writer.writeObjectStart();
		writer.writeString("id", section.id);
		if(section.hasUvCoords){
			writer.writeBoolean("has_texture_coords", true);
		}
		writeMaterial(model, section.material, writer);
		writer.writeFloatArray("vertices", getAllVertexData(section.vertices, section.hasUvCoords));
		writer.writeObjectEnd();
	}

	private void writeMaterial(SmoothPolyModel model, SmoothPolyMaterial material, CbaWriter writer){
		if(model.usesMultipleCustomColours()){
			writer.writeInt("custom_mat_id", material.customMaterialIndex);
		}else if(material.hasTransparency()){
			writer.writeFloat("alpha", material.colour.getA());
		}
		writer.writeColour("colour", material.colour);
		writer.writeFloat("materialFactor", material.customMatFactor);
		writer.writeFloat("specularFactor", material.specularFactor.x);
		writer.writeFloat("shinyness", material.shinyness);
		writer.writeFloat("flexibility", material.flexibility);
		if(material.flexAnchorHeight != 0){
			writer.writeFloat("anchorHeight", material.flexAnchorHeight);
		}
	}
	private float[] getAllVertexData(SmoothPolyVertex[] vertices, boolean includeUvs) {
		int vertexSize = includeUvs ? 8 : 6;
		float[] array = new float[vertices.length * vertexSize];
		int pointer = 0;
		for(SmoothPolyVertex vertex : vertices) {
			array[pointer++] = vertex.position.x;
			array[pointer++] = vertex.position.y;
			array[pointer++] = vertex.position.z;
			array[pointer++] = vertex.normal.x;
			array[pointer++] = vertex.normal.y;
			array[pointer++] = vertex.normal.z;
			if(includeUvs){
				array[pointer++] = vertex.getTextureCoords().x;
				array[pointer++] = vertex.getTextureCoords().y;
			}
		}
		return array;
	}

}
