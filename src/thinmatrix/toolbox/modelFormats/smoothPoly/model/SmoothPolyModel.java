package thinmatrix.toolbox.modelFormats.smoothPoly.model;

import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.hashIds.Registrable;

public class SmoothPolyModel implements Registrable{
	
	public final Id id;
	private SmoothPolyModelSection[] modelSections;
	private int[] indices;
	private BoundingInfo boundingInfo;
	
	private boolean hasTransparency;
	private final boolean usesMultipleCustomColours;
	private boolean hasShadow = true;
	
	public SmoothPolyModel(String stringId, SmoothPolyModelSection[] modelSections, int[] indices, BoundingInfo boundingInfo) {
		this.id = Id.gen(stringId);
		this.modelSections = modelSections;
		this.indices = indices;
		this.boundingInfo = boundingInfo;
		this.usesMultipleCustomColours = determineIfMultipleCustomMatsUsed(modelSections);
		this.hasTransparency = determineTransparency(modelSections);
		if(usesMultipleCustomColours && hasTransparency){
			System.err.println("Smooth poly model uses both transparency and multiple custom colours, this is not supported. Model ID: "+id);
		}
	}
	
	public int getIndicesCount() {
		return indices.length;
	}
	
	public int[] getIndices() {
		return indices;
	}

	public boolean usesMultipleCustomColours(){
		return usesMultipleCustomColours;
	}

	public boolean hasTransparency(){
		return hasTransparency;
	}
	
	public SmoothPolyModelSection[] getModelSections() {
		return modelSections;
	}
	
	public BoundingInfo getBoundingInfo() {
		return boundingInfo;
	}

	public void setBoundingInfo(BoundingInfo boundingInfo) {
		this.boundingInfo = boundingInfo;
	}

	public void merge(SmoothPolyModel otherModel) {
		int vertexOffset = getVertexCount();
		SmoothPolyModelSection[] newModelSections = new SmoothPolyModelSection[this.modelSections.length + otherModel.modelSections.length];
		int pointer = 0;
		for (SmoothPolyModelSection modelSection : modelSections) {
			newModelSections[pointer++] = modelSection;
		}
		for(SmoothPolyModelSection modelSection : otherModel.modelSections) {
			newModelSections[pointer++] = modelSection;
		}
		int[] newIndices = new int[this.indices.length + otherModel.indices.length];
		pointer = 0;
		for (int index : indices) {
			newIndices[pointer++] = index;
		}
		for(int i=0;i<otherModel.indices.length;i++) {
			newIndices[pointer++] = otherModel.indices[i]+vertexOffset;
		}
		this.modelSections = newModelSections;
		this.indices = newIndices;
	}
	
	public int getVertexCount() {
		int count = 0;
		for(SmoothPolyModelSection section : modelSections) {
			count += section.vertices.length;
		}
		return count;
	}

	@Override
	public Id getId() {
		return id;
	}

	public void setTransparencyFlag() {
		this.hasTransparency = true;
	}

	public boolean isHasShadow() {
		return hasShadow;
	}

	public void setHasShadow(boolean hasShadow) {
		this.hasShadow = hasShadow;
	}

	private static boolean determineTransparency(SmoothPolyModelSection[] modelSections){
		for(SmoothPolyModelSection section : modelSections){
			if(section.material.hasTransparency()){
				return true;
			}
		}
		return false;
	}

	private static boolean determineIfMultipleCustomMatsUsed(SmoothPolyModelSection[] modelSections){
		for(SmoothPolyModelSection section : modelSections){
			if(section.material.usesMultipleCustomColours()){
				return true;
			}
		}
		return false;
	}
	
}
