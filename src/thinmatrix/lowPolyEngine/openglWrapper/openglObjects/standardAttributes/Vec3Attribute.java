package thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;

public class Vec3Attribute extends Attribute {

	public Vec3Attribute(int attrNumber) {
		super(attrNumber, GL11.GL_FLOAT, 3);
	}
}
