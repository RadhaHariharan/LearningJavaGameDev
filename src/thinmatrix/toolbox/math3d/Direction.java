package thinmatrix.toolbox.math3d;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.objectPools.Vec2Pool;

public enum Direction {
	
	NORTH_WEST(-1, -1, 3.5f),
	NORTH(0, -1, 0f),
	NORTH_EAST(1, -1, 0.5f),
	WEST(-1, 0, 3f),
	EAST(1, 0, 1f),
	SOUTH_WEST(-1, 1, 2.5f),
	SOUTH(0, 1, 2f),
	SOUTH_EAST(1, 1, 1.5f);

	private static final Direction[] VALUES = Direction.values();
	public static final Direction[] CARDINALS = new Direction[] {NORTH, EAST, SOUTH, WEST};
	
	private final int relativeX, relativeZ;
	private final float cardinalId;
	
	private Direction(int relX, int relZ, float cardinal) {
		this.relativeX = relX;
		this.relativeZ = relZ;
		this.cardinalId = cardinal;
	}

	public Direction opposite() {
		int index = 7 - this.ordinal();
		return Direction.values()[index];
	}
	
	public float getCardinalId() {
		return cardinalId;
	}

	public boolean hasXComponent() {
		return relativeX != 0;
	}

	public boolean hasZComponent() {
		return relativeZ != 0;
	}

	public boolean isPositive(){
		return relativeX >= 0 && relativeZ >= 0;
	}
	
	public Vector3f getVector() {
		return new Vector3f(relativeX, 0, relativeZ);
	}

	public Vector2f getVector2d() {
		return new Vector2f(relativeX, relativeZ);
	}
	
	public int getRelativeX() {
		return relativeX;
	}
	
	public int getRelativeZ() {
		return relativeZ;
	}
	
	/**
	 * @param id - ID of the cardinal direction. 0 is North, 1 is East, 2 is South, 3 is West. Must be above or equal to 0. If above 3, will loop around using modulo.
	 * @return The cardinal direction represented by the number.
	 */
	public static Direction getCardinalDirection(int id) {
		if(id >= Direction.CARDINALS.length)
			id %= Direction.CARDINALS.length;
		return CARDINALS[id];
	}
	
	public Vector2f translate(Vector2f point, float distance) {
		Vector2f translation = Vec2Pool.get(relativeX, relativeZ);
		translation.scale(distance);
		Vector2f.add(point, translation, point);
		Vec2Pool.release(translation);
		return point;
	}	
	
	public Vector3f translate(Vector3f point, float distance) {
		point.x += distance * relativeX;
		point.z += distance * relativeZ;
		return point;
	}
	
	public static Direction randomCardinal() {
		return CARDINALS[Maths.RAND.randInt(4)];
	}
	
	public static Direction random() {
		return Direction.values()[Maths.RAND.randInt(Direction.values().length)];
	}

	/**
	 * Same as doing Direction.values()[ordinal] but without generating new array each time.
	 * @param ordinal - The ordinal of the direction enum.
	 * @return The direction represented by the ordinal.
	 */
	public static Direction getByOrdinal(int ordinal) {
		return VALUES[ordinal];
	}

	/**
	 * @return The number of directions (like Direction.values().length but without generating new array).
	 */
	public static int getCount(){
		return VALUES.length;
	}

	public static Direction getDirection(int relativeX, int relativeZ) {
		int index = (relativeZ + 1) * 3 + (relativeX + 1);
		if(index > 4) {
			index--;
		}
		return Direction.values()[index];
	}
	
}
