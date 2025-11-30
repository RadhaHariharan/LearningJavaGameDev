package thinmatrix.lowPolyEngine.rendering.entityRenderer;

import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.math3d.transforms.Transform;

public interface EntityRenderData {

	public Transform getTransform();
	public int getStartIndex();
	public int getVertexCount();
	public Colour getTint() ;
	public boolean hasTint();
	
}
