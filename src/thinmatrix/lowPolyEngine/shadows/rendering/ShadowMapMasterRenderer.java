package thinmatrix.lowPolyEngine.shadows.rendering;

import org.lwjgl.util.vector.Matrix4f;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.OpenglUtils;
import thinmatrix.lowPolyEngine.renderData.SmoothPolyDynamicBatch;
import thinmatrix.lowPolyEngine.shadows.rendering.dynamicRenderer.ShadowDynamicRenderer;

import java.util.Set;

/**
 * Renders the scene as a shadow pass, so only rendering vertex positions and depths.
 */
public class ShadowMapMasterRenderer {
	
	private ShadowDynamicRenderer dynamicRenderer;
	
	public ShadowMapMasterRenderer(ShadowDynamicRenderer dynamicRenderer) {
		this.dynamicRenderer = dynamicRenderer;
	}
	
	public void render(Set<SmoothPolyDynamicBatch<?>> batches, Matrix4f projViewMatrix) {//take in batches
		OpenglUtils.clearDepthBuffer();
		dynamicRenderer.render(batches, projViewMatrix);
	}
	
	public void cleanUp() {
		dynamicRenderer.cleanUp();
	}
	
	public static ShadowMapMasterRenderer init() {
		ShadowDynamicRenderer dynamicRenderer = ShadowDynamicRenderer.initDefault();
		return new ShadowMapMasterRenderer(dynamicRenderer);
	}

}
