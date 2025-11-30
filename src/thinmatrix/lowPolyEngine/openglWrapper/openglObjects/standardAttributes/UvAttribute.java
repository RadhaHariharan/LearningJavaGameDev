package thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;

public class UvAttribute extends Attribute {

	public UvAttribute(int attrNumber) {
		super(attrNumber, GL11.GL_UNSIGNED_SHORT, 2, true);
	}


}
