package thinmatrix.toolbox.modelFormats.objImporter.model;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

public class ObjVertex {
	
	public final int index;
	public final Vector3f position;	
	public final Vector3f normal;
	public final Vector2f uvCoords;
	
	public ObjVertex(int index, Vector3f position, Vector3f normal, Vector2f uvCoords) {
		this.index = index;
		this.position = position;
		this.normal = normal;
		this.uvCoords = uvCoords;
	}

}
