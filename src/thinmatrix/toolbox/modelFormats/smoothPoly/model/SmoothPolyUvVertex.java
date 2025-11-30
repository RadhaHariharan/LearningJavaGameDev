package thinmatrix.toolbox.modelFormats.smoothPoly.model;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

public class SmoothPolyUvVertex extends SmoothPolyVertex{

	private final Vector2f uvCoords;

	public SmoothPolyUvVertex(Vector3f position, Vector3f normal, Vector2f uvCoords) {
		super(position, normal);
		this.uvCoords = uvCoords;
	}

	@Override
	public Vector2f getTextureCoords(){
		return uvCoords;
	}
}
