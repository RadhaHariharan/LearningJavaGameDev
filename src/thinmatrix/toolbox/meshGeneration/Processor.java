package thinmatrix.toolbox.meshGeneration;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

public interface Processor {
	
	public void processVertex(Vector3f pos, Vector3f normal, Colour colour);

}
