package thinmatrix.toolbox.meshGeneration;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;

public class ModelUtils {

	private static final int[] QUAD_INDICES = { 0, 1, 3, 3, 1, 2 };

	public static final Vector3f UP = new Vector3f(0, 1, 0);
	public static final Vector3f RIGHT = new Vector3f(1, 0, 0);
	public static final Vector3f LEFT = new Vector3f(-1, 0, 0);
	public static final Vector3f FORWARD = new Vector3f(0, 0, 1);
	public static final Vector3f BACKWARD = new Vector3f(0, 0, -1);

	public static Vector2f[] copyVertices(Vector2f[] vertices) {
		Vector2f[] newVertices = new Vector2f[vertices.length];
		for(int i=0;i<vertices.length;i++) {
			newVertices[i] = new Vector2f(vertices[i]);
		}
		return newVertices;
	}

	public static Vector2f[] reverseOrder(Vector2f[] vertices) {
		Vector2f[] newVertices = new Vector2f[vertices.length];
		for (int i = 0; i < newVertices.length; i++) {
			newVertices[i] = vertices[vertices.length - (i + 1)];
		}
		return newVertices;
	}

	public static Vector2f[] mirror(Vector2f[] vertices, Mirror mirrorAxis) {
		Vector2f[] mirroredVerts = new Vector2f[vertices.length];
		for (int i = 0; i < mirroredVerts.length; i++) {
			mirroredVerts[i] = mirrorAxis.mirrorVec2(vertices[i]);
		}
		return mirroredVerts;
	}

	public static void processQuad(Vector3f[] positions, Vector3f normal, Colour col, Processor processor) {
		for (int i : QUAD_INDICES) {
			processor.processVertex(positions[i], normal, col);
		}
	}

	public static void generateFlatQuad(float xMin, float xMax, float zMin, float zMax, Colour col,
			Processor processor) {
		Vector3f[] positions = new Vector3f[4];
		positions[0] = new Vector3f(xMin, 0, zMin);
		positions[1] = new Vector3f(xMin, 0, zMax);
		positions[2] = new Vector3f(xMax, 0, zMax);
		positions[3] = new Vector3f(xMax, 0, zMin);
		processQuad(positions, UP, col, processor);
	}

	public static boolean canReduceInnerRoadCurve(float roadWidth, float paveWidth) {
		float roadEdgeLeft = 0.5f - 0.5f * roadWidth;
		float pathEdgeLeft = roadEdgeLeft - paveWidth;
		return (roadEdgeLeft * roadEdgeLeft) * 0.5f > pathEdgeLeft * pathEdgeLeft;
	}

}
