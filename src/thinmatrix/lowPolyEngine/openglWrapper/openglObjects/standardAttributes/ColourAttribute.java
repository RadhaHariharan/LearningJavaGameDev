package thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;

public class ColourAttribute extends Attribute {

	public ColourAttribute(int attrNumber) {
		super(attrNumber, GL11.GL_UNSIGNED_BYTE, 4, true);
	}

}
