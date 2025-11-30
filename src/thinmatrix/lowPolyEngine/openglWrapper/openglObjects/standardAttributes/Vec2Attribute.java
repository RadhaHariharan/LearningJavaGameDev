package thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;

public class Vec2Attribute extends Attribute {

	public Vec2Attribute(int attrNumber) {
		super(attrNumber, GL11.GL_FLOAT, 2);
	}
}
