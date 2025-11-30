package thinmatrix.toolbox.modelFormats.smoothPoly.model;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

public class SmoothPolyVertex {

	private static final Vector2f DEFAULT_UV = new Vector2f(0, 0);
	
	public final Vector3f position;	
	public final Vector3f normal;
	
	public SmoothPolyVertex(Vector3f position, Vector3f normal) {
		this.position = position;
		this.normal = normal;
	}

	public Vector2f getTextureCoords(){
		return DEFAULT_UV;
	}

}
