package thinmatrix.toolbox.mesh3d;

import org.lwjgl.util.vector.Vector2f;
import thinmatrix.toolbox.math3d.Rotation;

public enum Corner {
	
	TOP_LEFT(0,0),
	TOP_RIGHT(0.5f, 0),
	BOTTOM_RIGHT(0.5f, 0.5f),
	BOTTOM_LEFT(0, 0.5f);
	
	private final Vector2f offset = new Vector2f();
	
	private Corner(float x, float z) {
		offset.set(x, z);
	}
	
	public Rotation getCorrespondingRotation() {
		return Rotation.values()[this.ordinal()];
	}
	
	public Vector2f getTopLeftOffset() {
		return offset;
	}
	
	public static Corner fromRotation(Rotation rotFromTopLeft) {
		return values()[rotFromTopLeft.ordinal()];
	}

	public Corner opposite() {
		int index = this.ordinal()+2;
		index %= 4;
		return values()[index];
	}
	
}
