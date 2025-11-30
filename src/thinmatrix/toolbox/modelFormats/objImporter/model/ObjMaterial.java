package thinmatrix.toolbox.modelFormats.objImporter.model;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

public class ObjMaterial {
	
	public final String name;
	public final Colour colour;
	public final float alpha;
	public final Vector3f specularFactor;
	public final float shinyness;
	public final float iqr;
	
	public ObjMaterial(String name, Colour colour, float alpha, Vector3f specularFactor, float shinyness, float iqr) {
		this.name = name;
		this.colour = colour;
		this.alpha = alpha;
		this.specularFactor = specularFactor;
		this.shinyness = shinyness;
		this.iqr = iqr;
	}
	
}
