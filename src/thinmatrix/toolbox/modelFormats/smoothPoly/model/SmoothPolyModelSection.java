package thinmatrix.toolbox.modelFormats.smoothPoly.model;

public class SmoothPolyModelSection {

	public final String id;
	public final boolean hasUvCoords;
	public final SmoothPolyMaterial material;
	public final SmoothPolyVertex[] vertices;

	public SmoothPolyModelSection(String id, SmoothPolyMaterial material, SmoothPolyVertex[] vertices) {
		this.id = id;
		this.material = material;
		this.vertices = vertices;
		this.hasUvCoords = false;
	}

	public SmoothPolyModelSection(String id, SmoothPolyMaterial material, SmoothPolyVertex[] vertices, boolean hasUvCoords) {
		this.id = id;
		this.material = material;
		this.vertices = vertices;
		this.hasUvCoords = hasUvCoords;
	}
	
}
