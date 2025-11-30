package thinmatrix.toolbox.meshGeneration;

import org.lwjgl.util.vector.Vector2f;

/**
 * Generates a curve of 2D vertices, based on a given radius and length for each
 * line segment.
 *
 */
public class CurveGenerator {

	private static final float RIGHT_ANGLE = (float) (0.5f * Math.PI);

	/**
	 * Generates the corner coordinates of a 2D box with a rounded bottom right
	 * corner. Doesn't include the 3 vertices at the other corners.
	 * 
	 * @param cornerSize   - The width and height of the box.
	 * @param curveRadius  - the radius of the rounded corner
	 * @param segmentCount - Number of line segments in the curved part (so only
	 *                     includes line segments that are not perpendicular)
	 * @return The 2d coordinates of a rounded corner, generated in the positive x
	 *         and z direction away from 0,0. Returned in clockwise order. The
	 *         number of vertices returned is segmentCount + 1
	 */
	public static Vector2f[] calculateRoundedCorner(float cornerSize, float curveRadius, int segmentCount) {
		Vector2f[] curveVerts = calculateCurveVertices(curveRadius, segmentCount);
		float offset = cornerSize - curveRadius;
		Vector2f[] allVerts = new Vector2f[curveVerts.length];
		for (int i = 0; i < curveVerts.length; i++) {
			Vector2f pos = curveVerts[i];
			pos.x += offset;
			pos.y += offset;
			allVerts[i] = pos;
		}
		return allVerts;
	}

	public static Vector2f[] calculateCurveVertices(float radius, int segmentCount) {
		float segmentAngle = RIGHT_ANGLE / segmentCount;
		return generateAllCurvePoints(segmentCount, segmentAngle, radius);
	}

	private static Vector2f[] generateAllCurvePoints(int segmentCount, float segmentAngle, float radius) {
		Vector2f[] points = new Vector2f[segmentCount + 1];
		points[0] = new Vector2f(radius, 0);
		for (int i = 1; i <= segmentCount; i++) {
			points[i] = generateCurvePoint(i, segmentAngle, radius);
		}
		points[points.length - 1] = new Vector2f(0, radius);
		return points;
	}

	private static Vector2f generateCurvePoint(int index, float angle, float radius) {
		float theta = index * angle;
		float x = (float) (radius * Math.cos(theta));
		float z = (float) (radius * Math.sin(theta));
		return new Vector2f(x, z);
	}

}
