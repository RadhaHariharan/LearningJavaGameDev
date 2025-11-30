package thinmatrix.lowPolyEngine.shadows.shadowBox;

import org.lwjgl.util.vector.Matrix4f;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Light;

public class ShadowBox {
	
	private final SnappingBox box;
	private final ShadowMatrixManager matrices = new ShadowMatrixManager();
	
	public ShadowBox(float shadowDistance, float clampHeight, float zOffset) {
		this.box = new SnappingBox(shadowDistance, clampHeight, zOffset);
	}
	
	public Matrix4f getShadowBoxSpace() {
		return matrices.shadowBoxSpace;
	}
	
	public Matrix4f getShadowMapSpace() {
		return matrices.shadowMapSpace;
	}
	
	public void update(Camera camera, Light sun) {
		matrices.updateLightRotationMatrix(sun);
		box.recalculateBox(matrices.lightRotationMatrix, camera);	
		matrices.updateProjectionViewMatrices(box.center, box.dimensions.x, box.dimensions.y, box.dimensions.z);
	}
	
	public void setShadowDistance(float distance) {
		box.setShadowDistance(distance);
	}
	
}
