package thinmatrix.lowPolyEngine.rendering.smoothPolyRenderer;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL32;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Environment;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Light;
import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.GlRenderConfigs;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.OpenglUtils;
import thinmatrix.lowPolyEngine.renderData.MeshData;
import thinmatrix.lowPolyEngine.renderData.SmoothPolyDynamicBatch;
import thinmatrix.lowPolyEngine.renderData.SmoothPolyRenderData;
import thinmatrix.lowPolyEngine.rendering.LightingSettings;
import thinmatrix.lowPolyEngine.rendering.RenderConfigs;
import thinmatrix.lowPolyEngine.shadows.ShadowMaster;
import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyMaterial;

import java.util.Iterator;

public class SmoothPolyDynamicRenderer {

	private final GlRenderConfigs glConfigs = new GlRenderConfigs();
	private final SmoothPolyDynamicShader shader;

	public SmoothPolyDynamicRenderer(SmoothPolyDynamicShader shader) {
		this.shader = shader;
		initShaderUniforms();
		glConfigs.depthTesting = true;
		glConfigs.antialiasing = true;
		glConfigs.backfaceCulling = true;
	}

	public void render(SmoothPolyDynamicBatch<?> batch, Camera camera, Environment environment, ShadowMaster shadows) {
		if(batch.isEmpty())
			return;
		startRenderer(camera, environment.sun, shadows, environment.fogDensity);
		// for(SmoothPolyDynamicBatch batch : batches) {
		renderBatch(camera, batch);
		// }
		stopRenderer();
	}

	public void cleanUp() {
		shader.cleanUp();
	}

	private void startRenderer(Camera camera, Light light, ShadowMaster shadows, float fog) {
		glConfigs.apply();
		shader.start();
		int shadowMapId = shadows == null ? 0 : shadows.shadowMap.getDepthBuffer();//was just for testing, can remove now
		OpenglUtils.bindTextureToBank(shadowMapId, SmoothPolyDynamicShader.SHADOW_MAP_BANK);
		loadShaderSettings(camera, light, shadows, fog);
	}

	private void renderBatch(Camera camera, SmoothPolyDynamicBatch<?> batch) {
		batch.getVao().bind();
		Iterator<? extends SmoothPolyRenderData> iterator = batch.getIterator(camera);
		while (iterator.hasNext()) {
			SmoothPolyRenderData entity = iterator.next();
			Engine.instance().debug.dynamicEntities.incrementTotal();
			if (entity.isVisible()) {
				Engine.instance().debug.dynamicEntities.incrementCount();
				prepareEntity(entity);
				renderEntity(entity);
			}
			
		}
		batch.getVao().unbind();
	}

	private void initShaderUniforms() {
		shader.start();
		shader.maxAnchorHeight.loadFloat(SmoothPolyMaterial.MAX_ANCHOR_HEIGHT);
		shader.stop();
	}

	protected void prepareEntity(SmoothPolyRenderData entity) {
		shader.modelMatrix.loadMatrix(entity.getTransform().getModelMatrix());
		OpenglUtils.enableAlphaBlending(true);
		shader.alpha.loadFloat(entity.getAlpha());
		if (entity.hasTint()) {
			Colour tint = entity.getTintColour();
			shader.tintColour.loadVec4(tint.getR(), tint.getG(), tint.getB(), tint.getA());
		} else {
			shader.tintColour.loadVec4(0, 0, 0, 0);// TODO every time?
		}
		updateCustomMatUniforms(entity);
	}

	private void updateCustomMatUniforms(SmoothPolyRenderData entity){
		boolean multipleMats = entity.hasMultipleCustomCols();
		shader.useAlphaIndicator.loadBoolean(!multipleMats);
		float matFactor = entity.getMaterialFactor();
		shader.materialFactor.loadFloat(matFactor);
		Colour[] matColours = entity.getMaterialColours();
		if(matFactor <= 0)
			return;
		for(int i=0;i<matColours.length;i++){
			Colour col = matColours[i];
			if(col != null){
				shader.materialColours[i].loadVec3(col.getVector());
			}
		}
	}

	private void renderEntity(SmoothPolyRenderData entity) {
		MeshData meshData = entity.getCurrentMesh();
		Engine.instance().debug.entityTris.increase(meshData.getIndexCount()/3);
		GL32.glDrawElements(GL11.GL_TRIANGLES, meshData.getIndexCount(), GL11.GL_UNSIGNED_INT,
				(long) meshData.getStartIndex() * DataUtils.BYTES_IN_INT);
	}

	private void stopRenderer() {
		shader.stop();
	}

	private void loadShaderSettings(Camera camera, Light light, ShadowMaster shadows, float fog) {
		shader.projectionViewMatrix.loadMatrix(camera.getProjectionViewMatrix());
		shader.lightColour.loadVec3(light.getLightColour().getVector());
		shader.lightDirection.loadVec3(light.getLightDirection());
		shader.fogDensity.loadFloat(fog);
		double windTime = (Engine.instance().getCurrentTime() * RenderConfigs.WIND_SPEED) % 1;
		shader.time.loadFloat((float) windTime);
		shader.cameraPosition.loadVec3(camera.getPosition());
		loadLightingSettings(LightingSettings.TEMP_GLOBAL_LIGHT);//DO get from somewhere proper
		if(shadows != null)
			shader.shadowMapSpace.loadMatrix(shadows.getShadowMapSpace());
	}

	private void loadLightingSettings(LightingSettings settings){//DO just on game init, not every frame
		shader.sunDiffuseStrength.loadFloat(settings.sunDiffuseStrength);
		shader.ambientStrength.loadFloat(settings.ambientStrength);
		shader.ambientDirectionalBias.loadFloat(settings.ambientDirectionalBias);
		shader.skyReflectionStrength.loadFloat(settings.skyReflectionStrength);
		shader.rimLightStrength.loadFloat(settings.rimLightStrength);
		shader.sunSpecularStrength.loadFloat(settings.sunSpecularStrength);
		shader.specularShinyness.loadFloat(settings.specularShinyness);
		shader.brightness.loadFloat(settings.brightness);
		shader.contrast.loadFloat(settings.contrast);
		shader.saturation.loadFloat(settings.saturation);
		shader.filmicValue.loadFloat(settings.filmicValue);
		shader.rrtValue.loadFloat(settings.rrtValue);
		shader.basicValue.loadFloat(settings.basicValue);
	}

	public static SmoothPolyDynamicRenderer initDefault() {
		return new SmoothPolyDynamicRenderer(new SmoothPolyDynamicShader());
	}

}
