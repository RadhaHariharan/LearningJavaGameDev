package thinmatrix.lowPolyEngine.shadows;

import org.lwjgl.util.vector.Matrix4f;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Light;
import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.openglWrapper.fbos.Fbo;
import thinmatrix.lowPolyEngine.openglWrapper.fbos.TextureAttachment;
import thinmatrix.lowPolyEngine.renderData.SmoothPolyDynamicBatch;
import thinmatrix.lowPolyEngine.shadows.rendering.ShadowMapMasterRenderer;
import thinmatrix.lowPolyEngine.shadows.shadowBox.ShadowBox;
import thinmatrix.toolbox.colours.Colour;

import java.util.Set;

public class ShadowMaster {
	
	public final Fbo shadowMap;
	private final ShadowMapMasterRenderer renderer;
	private final ShadowBox shadowBox;
	
	private ShadowMaster(Fbo shadowMap, ShadowMapMasterRenderer renderer, ShadowBox shadowBox) {
		this.shadowMap = shadowMap;
		this.renderer = renderer;
		this.shadowBox = shadowBox;
	}
	
	public Matrix4f getShadowMapSpace() {
		return shadowBox.getShadowMapSpace();
	}
	
	public void setShadowDistance(float distance) {
		shadowBox.setShadowDistance(distance);
	}
	
	public void updateShadowMap(Set<SmoothPolyDynamicBatch<?>> batches, Camera camera, Light sun) {
		shadowBox.update(camera, sun);
		shadowMap.bindForRender();
		renderer.render(batches, shadowBox.getShadowBoxSpace());
		shadowMap.unbindAfterRender();
	}
	
	public void cleanUp() {
		shadowMap.delete();
		renderer.cleanUp();
	}
	
	//*****************INIT************************
	
	public static ShadowMaster init() {
		return init(new ShadowConfigs());//default settings
	}
	
	public static ShadowMaster init(ShadowConfigs configs) {
		Fbo shadowMap = createFbo(configs.shadowMapSize, configs.depthBufferFormat);
		ShadowMapMasterRenderer renderer = ShadowMapMasterRenderer.init();
		ShadowBox shadowBox = new ShadowBox(configs.shadowDistance, configs.shadowBoxClampHeight, configs.shadowBoxZOffset);
		return new ShadowMaster(shadowMap, renderer, shadowBox);
	}

	private static Fbo createFbo(int mapSize, int depthFormat) {
		return Fbo.newFbo(Engine.instance().window, mapSize, mapSize).addDepthAttachment(new TextureAttachment(depthFormat, true, new Colour(1f,1f,1f))).init();
	}

}
