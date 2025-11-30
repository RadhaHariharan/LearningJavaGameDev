package thinmatrix.toolbox.modelFormats.objImporter.model;

import java.util.ArrayList;
import java.util.List;

public class ObjModelSection {

	public final String id;
	public final ObjMaterial material;
	public final int indicesOffset;

	public final List<ObjVertex> vertices = new ArrayList<>();
	public final List<Integer> indices = new ArrayList<>();

	public ObjModelSection(String id, ObjMaterial material, int indicesOffset) {
		this.id = id;
		this.material = material;
		this.indicesOffset = indicesOffset;
	}
	
	public int getVertexCount() {
		return vertices.size();
	}

	public int getIndicesCount() {
		return indices.size();
	}

}
