package thinmatrix.toolbox.modelFormats.smoothPoly.model;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

public class SmoothPolyMaterial {

	public static final float MAX_ANCHOR_HEIGHT = 2;//TODO Bit specific to my use of this. Maybe should be defined elsewhere - in engine code.
	
	public final Colour colour;
	public final float customMatFactor;//0-1, with 1 being fully taking the custom material
	public final int customMaterialIndex;//if taking a custom material, this is the index of the custom material
	public final Vector3f specularFactor;//0-1
	public final float shinyness;//phong shinyness, 1 -> 100+, value used in the lighting calc
	public final float flexibility;
	public final float flexAnchorHeight;//anchor height for flexibility calcs
	
	public SmoothPolyMaterial(Colour colour, float customMatFactor, Vector3f specularFactor, float shinyness, float flex, float anchorHeight, int customMaterialIndex) {
		this.colour = colour;
		this.customMatFactor = customMatFactor;
		this.specularFactor = specularFactor;
		this.shinyness = shinyness;
		this.flexibility = flex;
		this.flexAnchorHeight = anchorHeight;
		this.customMaterialIndex = customMaterialIndex;
	}

	public boolean usesMultipleCustomColours(){
		return customMatFactor > 0 && customMaterialIndex > 0;
	}

	public boolean hasTransparency(){
		return colour.getA() < 1;
	}

}
