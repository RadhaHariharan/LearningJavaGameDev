package thinmatrix.toolbox.modelFormats.objImporter;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

import java.util.ArrayList;
import java.util.List;

public class RawObjData {

	public final List<Vector3f> positions = new ArrayList<>();
	public final List<Vector3f> normals = new ArrayList<>();
	public final List<Vector2f> textureCoords = new ArrayList<>();
	
}
