package thinmatrix.lowPolyEngine.renderData;

import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.math3d.transforms.Transform;

public interface SmoothPolyRenderData {

	MeshData getCurrentMesh();
	
	Transform getTransform();

	boolean hasTint() ;
	
	float getMaterialFactor();
	
	Colour[] getMaterialColours();
	
	Colour getTintColour();
	
	boolean isVisible();

	float getAlpha();

	boolean hasMultipleCustomCols();

	boolean isShadowVisible();

	Texture getTexture();

}
