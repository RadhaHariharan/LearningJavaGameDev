package thinmatrix.toolbox.modelFormats.objImporter.model;

import java.util.ArrayList;
import java.util.List;

public class ObjModel {
	
	public final List<ObjModelSection> modelSections = new ArrayList<>();
	public final String id;
	
	public ObjModel(String id) {
		this.id = id;
	}
	
	public int getSectionCount() {
		return modelSections.size();
	}
	
	public int getVertexCount() {
		int count = 0;
		for(ObjModelSection section : modelSections) {
			count += section.getVertexCount();
		}
		return count;
	}

	public int getIndicesCount() {
		int count = 0;
		for(ObjModelSection section : modelSections) {
			count += section.getIndicesCount();
		}
		return count;
	}
	
}
