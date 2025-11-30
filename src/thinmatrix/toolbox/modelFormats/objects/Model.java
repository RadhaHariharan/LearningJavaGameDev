package thinmatrix.toolbox.modelFormats.objects;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

import java.util.ArrayList;
import java.util.List;

public class Model {
	
	private List<ModelSection> sections = new ArrayList<ModelSection>();
	private Vector3f mins;
	private Vector3f maxs;
	
	public Model() {
	}
	
	public Model(List<ModelSection> sections) {
		this.sections = sections;
	}

	
	public void addSection(ModelSection section){
		sections.add(section);
	}

	public Colour[] getSectionColours(Colour[] colourArray) {
		for(ModelSection section : sections) {
			if(section.getId() >= colourArray.length) {
				continue;
			}
			colourArray[section.getId()] = section.materialInfo.getColour();
		}
		return colourArray;
	}
	
	public List<ModelSection> getSections() {
		return sections;
	}
	
	public int getSectionsCount(){
		return sections.size();
	}
	
	public void setMinMaxs(Vector3f mins, Vector3f maxs){
		this.mins = new Vector3f(mins);
		this.maxs = new Vector3f(maxs);
	}
	
	public Vector3f getMins() {
		return mins;
	}

	public Vector3f getMaxs() {
		return maxs;
	}

	public int getTotalVertexCount(){
		int total = 0;
		for(ModelSection section : sections){
			total += section.getVertexCount();
		}
		return total;
	}

}
