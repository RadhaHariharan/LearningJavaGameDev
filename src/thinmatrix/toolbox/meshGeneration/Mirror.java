package thinmatrix.toolbox.meshGeneration;

import org.lwjgl.util.vector.Vector2f;

public enum Mirror {
	
	X_AXIS(true, false),
	Z_AXIS(false, true),
	BOTH(true, true),
	NONE(false, false);
	
	private final boolean mirrorX;
	private final boolean mirrorZ;
	
	private Mirror(boolean mirrorX, boolean mirrorZ) {
		this.mirrorX = mirrorX;
		this.mirrorZ = mirrorZ;
	}
	
	public Vector2f mirrorVec2(Vector2f pos) {
		pos.x = getPosX(pos.x);
		pos.y = getPosZ(pos.y);
		if(this == BOTH) {
			swapCoords(pos);
		}
		return pos;
	}
	
	private float getPosX(float originalX) {
		if(mirrorX) {
			return 1 - originalX;
		}else {
			return originalX;
		}
	}
	private float getPosZ(float originalZ) {
		if(mirrorZ) {
			return 1 - originalZ;
		}else {
			return originalZ;
		}
	}
	
	private void swapCoords(Vector2f coords) {
		float temp = coords.x;
		coords.x = coords.y;
		coords.y = temp;
	}

	

}
