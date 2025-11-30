package thinmatrix.toolbox.modelFormats.smoothPoly.importers;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.modelFormats.objImporter.ObjImporter;
import thinmatrix.toolbox.modelFormats.objImporter.model.ObjMaterial;
import thinmatrix.toolbox.modelFormats.objImporter.model.ObjModel;
import thinmatrix.toolbox.modelFormats.objImporter.model.ObjModelSection;
import thinmatrix.toolbox.modelFormats.objImporter.model.ObjVertex;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class SmoothPolyObjImporter {

	private static final String FLEXIBILITY = "flex";
	private static final String HAS_UVS = "uvs";
	private static final String MATERIAL_FACTOR = "mat";
	private static final String PART_ID = "part";
	private static final String ALPHA = "alpha";
	private static final String ANCHOR = "anchor";

	private static final int MAX_SHINYNESS = 100;
	private static final int SHINY_CONVERSION_FACTOR = 32;

	public static final String SEPARATOR = "!";

	private final AttributeExtractor attributeExtractor = new AttributeExtractor();

	public SmoothPolyObjImporter() {
	}
	
	public List<SmoothPolyModel> importModels(File objFile) throws Exception{
		List<SmoothPolyModel> models = new ArrayList<>();
		List<ObjModel> objModels = ObjImporter.importModels(objFile);
		for(ObjModel objModel : objModels) {
			models.add(convertModel(objModel));
		}
		return models;
	}
	
	private SmoothPolyModel convertModel(ObjModel objModel) {
		int[] indices = new int[objModel.getIndicesCount()];
		SmoothPolyModelSection[] sections = new SmoothPolyModelSection[objModel.getSectionCount()];
		BoundsProcessor bounds = new BoundsProcessor();
		int pointer = 0;
		for(int i=0;i<objModel.getSectionCount();i++) {
			ObjModelSection objSection = objModel.modelSections.get(i);
			sections[i] = processModelSection(objSection, indices, pointer, bounds);
			pointer += objSection.getIndicesCount();
		}
		return new SmoothPolyModel(objModel.id, sections, indices, bounds.getBounds());
	}
	
	private SmoothPolyModelSection processModelSection(ObjModelSection objModelSection, int[] indices, int pointer, BoundsProcessor bounds) {
		AttributeData data = attributeExtractor.extract(objModelSection.material.name);
		SmoothPolyMaterial material = convertMaterial(objModelSection.material, data);
		boolean hasUvCoords = data.getBoolean(HAS_UVS, false);
		for(Integer index : objModelSection.indices) {
			indices[pointer++] = index + objModelSection.indicesOffset;
		}
		SmoothPolyVertex[] vertices = new SmoothPolyVertex[objModelSection.vertices.size()];
		for(int i=0;i<vertices.length;i++) {
			SmoothPolyVertex vertex = convertVertex(objModelSection.vertices.get(i), hasUvCoords);
			vertices[i] = vertex;
			bounds.processVertex(vertex.position);
		}
		String sectionName = objModelSection.id.split(SEPARATOR)[0];
		return new SmoothPolyModelSection(sectionName, material, vertices, hasUvCoords);
	}
	
	private SmoothPolyMaterial convertMaterial(ObjMaterial objMat, AttributeData data) {
		float phongShinyness = Math.min(MAX_SHINYNESS, objMat.shinyness/SHINY_CONVERSION_FACTOR);
		float flex = data.getFloat(FLEXIBILITY, 0);
		float matFactor = data.getFloat(MATERIAL_FACTOR, 1f - objMat.alpha);
		float anchor = data.getFloat(ANCHOR, 0);
		int partId = data.getInt(PART_ID, 0);
		float alpha = data.getFloat(ALPHA, 1f);
		if(partId < 0 || partId > 3){
			System.out.println("Part ID out of range 0-3: " + partId + " for material: " + objMat.name);
			partId = 0;
		}
		Colour smoothPolyColour = new Colour(objMat.colour, alpha);
		return new SmoothPolyMaterial(smoothPolyColour, matFactor, objMat.specularFactor, phongShinyness, flex, anchor, partId);
	}
	
	private SmoothPolyVertex convertVertex(ObjVertex vertex, boolean includeUvs) {
		if(includeUvs){
			try {
				return new SmoothPolyUvVertex(new Vector3f(vertex.position), new Vector3f(vertex.normal), new Vector2f(vertex.uvCoords));
			}catch(NullPointerException e){
				throw new ProgramError("UVs not found for vertex but material requires them.");
			}
		}else {
			return new SmoothPolyVertex(new Vector3f(vertex.position), new Vector3f(vertex.normal));//make new object as some positions/normals are shared between faces
		}
	}

}
