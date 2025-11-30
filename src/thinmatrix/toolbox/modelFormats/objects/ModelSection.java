package thinmatrix.toolbox.modelFormats.objects;

import thinmatrix.toolbox.math3d.Triangle;

import java.util.ArrayList;
import java.util.List;

public class ModelSection {
	
	public final MaterialInfo materialInfo;
	private final int sectionId;
	
	private List<Triangle> triangles = new ArrayList<Triangle>();
	
	public ModelSection(int id, MaterialInfo materialInfo){
		this.sectionId = id;
		this.materialInfo = materialInfo;
	}
	
	public void addTriangle(Triangle triangle){
		triangles.add(triangle);
	}

	public List<Triangle> getTriangles() {
		return triangles;
	}
	
	public int getId() {
		return sectionId;
	}
	
	public int getVertexCount(){
		return triangles.size() * 3;
	}

}
