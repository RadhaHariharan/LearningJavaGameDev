package thinmatrix.toolbox.math3d;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

public enum Rotation {

	UP(0, false, false, false), 
	RIGHT(270, true, true, false), 
	DOWN(180, false, true, true),
	LEFT(90, true, false, true);

	private final boolean swapCoords;
	private final boolean negateX;
	private final boolean negateZ;
	private final float degrees;

	private Rotation(float degrees, boolean swapCoords, boolean negateX, boolean negateZ) {
		this.swapCoords = swapCoords;
		this.negateX = negateX;
		this.negateZ = negateZ;
		this.degrees = degrees;
	}

	public static Rotation getRotationFromNorth(Direction dir) {
		int ordinalNumber = (int) dir.getCardinalId();
		return values()[ordinalNumber];
	}
	
	public Rotation opposite() {
		int index = this.ordinal()+2;
		index %= 4;
		return values()[index];
	}
	
	public Rotation next() {
		int ordinal = ordinal();
		ordinal++;
		ordinal %= values().length;
		return values()[ordinal];
	}
	
	public float getDegrees() {
		return degrees;
	}

	public boolean isSwapCoords() {
		return swapCoords;
	}

	public boolean isNegateX() {
		return negateX;
	}

	public boolean isNegateZ() {
		return negateZ;
	}

	public Direction applyRotation(Direction direction) {
		int x = swapCoords ? direction.getRelativeZ() : direction.getRelativeX();
		int z = swapCoords ? direction.getRelativeX() : direction.getRelativeZ();
		x = negateX ? -x : x;
		z = negateZ ? -z : z;
		return Direction.getDirection(x, z);
	}

	public Direction undoRotation(Direction direction) {
		int x = negateX ? -direction.getRelativeX() : direction.getRelativeX();
		int z = negateZ ? -direction.getRelativeZ() : direction.getRelativeZ();
		if (swapCoords) {
			return Direction.getDirection(z, x);
		} else {
			return Direction.getDirection(x, z);
		}
	}

	public void undoRotation(Vector2f pos) {
		if (negateX) {
			pos.x = 1 - pos.x;
		}
		if (negateZ) {
			pos.y = 1 - pos.y;
		}
		if (swapCoords) {
			swapCoords(pos);
		}
	}

	/**Rotates a point on a 1x1 tile according to the tile's rotation. i.e. rotates around (0.5, 0.5).
	 * @param pos The point
	 */
	public void applyTileRotation(Vector3f pos) {
		if (swapCoords) {
			swapCoords(pos);
		}
		if (negateX) {
			pos.x = 1 - pos.x;
		}
		if (negateZ) {
			pos.z = 1 - pos.z;
		}
	}

	/**Rotates a point on a 1x1 tile according to the tile's rotation. i.e. rotates around (0.5, 0.5).
	 * @param pos The point
	 */
	public void applyTileRotation(Vector2f pos) {
		if (swapCoords) {
			swapCoords(pos);
		}
		if (negateX) {
			pos.x = 1 - pos.x;
		}
		if (negateZ) {
			pos.y = 1 - pos.y;
		}
	}

	/**Rotates a 3D point (or normal) around the origin (0,0) using this rotation. Height (y) stays the same.
	 * @param point The point to rotate.
	 */
	public void applyRotationToVec3(Vector3f point) {
		if (swapCoords) {
			swapCoords(point);
		}
		if (negateX) {
			point.x = -point.x;
		}
		if (negateZ) {
			point.z = -point.z;
		}
	}

	/**Rotates a 2D point (or normal) around the origin (0,0) using this rotation. Height (y) stays the same.
	 * @param point The point to rotate.
	 */
	public void applyRotationToVec2(Vector2f point) {
		if (swapCoords) {
			swapCoords(point);
		}
		point.x = negateX ? -point.x : point.x;
		point.y = negateZ ? -point.y : point.y;
	}

	private void swapCoords(Vector3f vec) {
		float oldX = vec.x;
		vec.x = vec.z;
		vec.z = oldX;
	}

	private void swapCoords(Vector2f vec) {
		float oldX = vec.x;
		vec.x = vec.y;
		vec.y = oldX;
	}

}
