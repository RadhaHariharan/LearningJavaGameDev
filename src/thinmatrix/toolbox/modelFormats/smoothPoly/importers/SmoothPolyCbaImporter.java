package thinmatrix.toolbox.modelFormats.smoothPoly.importers;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.*;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObjectReader;

import java.io.File;
import java.util.List;

public class SmoothPolyCbaImporter {

	public static SmoothPolyModel importModel(File cbaFile, float scale) throws Exception {
		try (CbaObjectReader reader = CbaObjectReader.open(cbaFile)) {
			CbaObject modelData = reader.readObject();
			BoundsProcessor boundsProcessor = loadBoundingInfo(modelData.getObjectOrNull("bounds"), scale);
			String id = cbaFile.getName();
			SmoothPolyModelSection[] sections = loadSections(modelData, scale, boundsProcessor);
			int[] indices = modelData.getIntArray("indices");
			BoundingInfo bounds = boundsProcessor.getBounds();
			SmoothPolyModel model = new SmoothPolyModel(id, sections, indices, bounds);
			loadModelVariables(model, modelData);
			return model;
		}
	}

	public static SmoothPolyModel importModel(File cbaFile) throws Exception {
		return importModel(cbaFile, 1);
	}
	
	private static BoundsProcessor loadBoundingInfo(CbaObject boundingData, float scale){
		if(boundingData == null)
			return new BoundsProcessor();
		try {
			float xzRadius = scale * boundingData.getFloat("xzRadius");
			float height = scale * boundingData.getFloat("height");
			return new BoundsProcessor(new BoundingInfo(xzRadius, height));
		}catch(Exception e){
			return new BoundsProcessor();
		}
	}

	private static SmoothPolyModelSection[] loadSections(CbaObject modelData, float scale, BoundsProcessor bounds) throws Exception {
		List<CbaObject> sectionsData = modelData.getObjectArray("sections");
		SmoothPolyModelSection[] sections = new SmoothPolyModelSection[sectionsData.size()];
		for (int i = 0; i < sections.length; i++) {
			sections[i] = loadSection(sectionsData.get(i), scale, bounds);
		}
		return sections;
	}

	private static SmoothPolyModelSection loadSection(CbaObject sectionData, float scale, BoundsProcessor bounds) throws Exception {
		String id = sectionData.getString("id");
		boolean hasUvs = sectionData.getBoolean("has_texture_coords", false);
		SmoothPolyVertex[] vertices = loadVertices(sectionData, scale, bounds, hasUvs);
		SmoothPolyMaterial material = loadMaterial(sectionData);
		return new SmoothPolyModelSection(id, material, vertices, hasUvs);
	}

	private static SmoothPolyVertex[] loadVertices(CbaObject sectionData, float scale, BoundsProcessor bounds, boolean hasUvs) throws Exception {
		float[] vertexData = sectionData.getFloatArray("vertices");
		int vertexSize = hasUvs ? 8 : 6;
		SmoothPolyVertex[] vertices = new SmoothPolyVertex[vertexData.length / vertexSize];
		int pointer = 0;
		for (int i = 0; i < vertices.length; i++) {
			float x = vertexData[pointer++] * scale;
			float y = vertexData[pointer++] * scale;
			float z = vertexData[pointer++] * scale;
			float nx = vertexData[pointer++];
			float ny = vertexData[pointer++];
			float nz = vertexData[pointer++];
			Vector3f vertex = new Vector3f(x, y, z);
			bounds.processVertex(vertex);
			if(hasUvs){
				float u = vertexData[pointer++];
				float v = vertexData[pointer++];
				vertices[i] = new SmoothPolyUvVertex(vertex, new Vector3f(nx, ny, nz), new Vector2f(u, v));
			}else{
				vertices[i] = new SmoothPolyVertex(vertex, new Vector3f(nx, ny, nz));
			}
		}
		return vertices;
	}

	private static SmoothPolyMaterial loadMaterial(CbaObject data) {
		Colour colour = data.getColour("colour", Colour.WHITE);
		float alpha = data.getFloat("alpha", 1);
		colour.setAlpha(alpha);
		float customMatFactor = data.getFloat("materialFactor", 0);
		float specular = data.getFloat("specularFactor", 0);
		Vector3f specularFactor = new Vector3f(specular, specular, specular);
		float shinyness = data.getFloat("shinyness", 100);
		float flexibility = data.getFloat("flexibility", 0);
		float anchorHeight = data.getFloat("anchorHeight", 0);
		int customMaterialIndex = data.getInt("custom_mat_id", 0);
		if(customMaterialIndex < 0 || customMaterialIndex > 3){
			System.err.println("Custom Material ID out of range 0-3: " + customMaterialIndex);
			customMaterialIndex = 0;
		}
		return new SmoothPolyMaterial(colour, customMatFactor, specularFactor, shinyness, flexibility, anchorHeight, customMaterialIndex);
	}
	
	private static void loadModelVariables(SmoothPolyModel model, CbaObject modelData) throws Exception {
		if(modelData.getBoolean("forceTransparency", false)){
			model.setTransparencyFlag();
		}
		model.setHasShadow(modelData.getBoolean("hasShadow", true));
	}

}
