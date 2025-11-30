package thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes;

import org.lwjgl.opengl.GL12;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;

public class NormalAttribute extends Attribute {

	public NormalAttribute(int attrNumber) {
		super(attrNumber, GL12.GL_UNSIGNED_INT_2_10_10_10_REV, 4, true);
	}
}
