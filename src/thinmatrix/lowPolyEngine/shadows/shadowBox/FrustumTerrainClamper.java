package thinmatrix.lowPolyEngine.shadows.shadowBox;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.objectPools.Vec3Pool;

/**
 * Clamps the frustum points to a specified terrain height, as long as all the points are under the terrain. Otherwise
 * no clamping is done. This is so in the home area the shadows are clamped to the terrain, but in the town area they
 * aren't (as the frustum points in the town don't all go under the terrain).
 */
public class FrustumTerrainClamper {

	private final Vector3f[] frustumPoints;
	private final float shadowDistance;
	private final float clampHeight;

	private final Vector3f[] directions;
	private final float[] lengths;

	public FrustumTerrainClamper(Vector3f[] frustumPoints, float shadowDistance, float clampHeight) {
		this.frustumPoints = frustumPoints;
		this.shadowDistance = shadowDistance;
		this.clampHeight = clampHeight;
		this.directions = new Vector3f[4];
		this.lengths = new float[4];
	}

	public void clamp(Vector3f camPos) {
		boolean allUnderTerrain = calculateDistances(camPos);
		if (allUnderTerrain) {
			clampPoints(camPos);
		}
		releaseVectors();
	}

	private boolean calculateDistances(Vector3f camPos) {
		for (int i = 0; i < 4; i++) {
			directions[i] = Vector3f.sub(frustumPoints[i + 1], camPos, Vec3Pool.get());
			directions[i].normalise();
			lengths[i] = -(camPos.y - clampHeight) / directions[i].y;
			if (lengths[i] > shadowDistance || lengths[i] < 0) {
				return false;
			}
		}
		return true;
	}

	private void clampPoints(Vector3f camPos) {
		for (int i = 0; i < 4; i++) {
			directions[i].scale(lengths[i]);
			Vector3f.add(camPos, directions[i], frustumPoints[i + 1]);
		}
	}

	private void releaseVectors() {
		for (Vector3f direction : directions) {
			if (direction != null) {
				Vec3Pool.release(direction);
			}
		}
	}

}
