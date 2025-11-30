package thinmatrix.lowPolyEngine.rendering.simpleMeshRenderer;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Light;
import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.GlRenderConfigs;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.OpenglUtils;
import thinmatrix.lowPolyEngine.renderData.SmoothPolyStaticBatch;
import thinmatrix.lowPolyEngine.renderData.vboMemoryMapping.MeshData;
import thinmatrix.lowPolyEngine.rendering.LightingSettings;
import thinmatrix.lowPolyEngine.shadows.ShadowMaster;

import java.util.Collection;

public class SimpleMeshRenderer {
	
	protected final GlRenderConfigs glConfigs = new GlRenderConfigs();
	protected final SimpleMeshShader shader;
	
	protected SimpleMeshRenderer(SimpleMeshShader shader) {
		this.shader = shader;
		glConfigs.depthTesting = true;
		glConfigs.antialiasing = true;
		glConfigs.backfaceCulling = true;
	}
	
	public final void render(Collection<? extends SmoothPolyStaticBatch> chunks, Camera camera, Light light, ShadowMaster shadows) {
		startRenderer(camera, light, shadows);
		Engine.instance().debug.staticBatches.setTotal(chunks.size());
		for(SmoothPolyStaticBatch chunk : chunks) {
			if(!chunk.isVisible())
				continue;
			Engine.instance().debug.staticBatches.incrementCount();
			MeshData meshData = chunk.getMeshData();
			Engine.instance().debug.terrainTris.increase(meshData.getVertexCount()/3);
			if(meshData.getVertexCount() == 0)
				continue;
			renderMesh(meshData.getVao(), meshData.getVertexCount());
		}
		stopRenderer();
	}
	
	public final void render(Vao vao, int vertexCount, Camera camera, Light light, ShadowMaster shadows) {
		startRenderer(camera, light, shadows);
		renderMesh(vao, vertexCount);
		stopRenderer();
	}
	
	public void cleanUp() {
		shader.cleanUp();
	}
	
	protected void startRenderer(Camera camera, Light light, ShadowMaster shadows) {
		glConfigs.apply();
		shader.start();
		loadShaderSettings(camera, light, shadows);
		OpenglUtils.bindTextureToBank(shadows.shadowMap.getDepthBuffer(), 0);
	}
	
	protected void renderMesh(Vao vao, int vertexCount) {
		vao.bind();
		GL11.glDrawArrays(GL11.GL_TRIANGLES, 0, vertexCount);
		vao.unbind();
	}
	
	protected void stopRenderer() {
		shader.stop();
	}
	
	private void loadShaderSettings(Camera camera, Light light, ShadowMaster shadows) {
		shader.shadowMapSpace.loadMatrix(shadows.getShadowMapSpace());
		shader.projectionViewMatrix.loadMatrix(camera.getProjectionViewMatrix());
		shader.cameraPosition.loadVec3(camera.getPosition());
		shader.lightColour.loadVec3(light.getLightColour().getVector());
		shader.lightDirection.loadVec3(light.getLightDirection());
		loadLightingSettings(LightingSettings.TEMP_GLOBAL_LIGHT);
	}

	private void loadLightingSettings(LightingSettings settings){
		shader.ambientStrength.loadFloat(settings.ambientStrength);
		shader.sunDiffuseStrength.loadFloat(settings.sunDiffuseStrength);
		shader.sunSpecularStrength.loadFloat(settings.sunSpecularStrength);
		shader.specularShinyness.loadFloat(settings.specularShinyness);
		shader.rimLightStrength.loadFloat(settings.rimLightStrength);
		shader.brightness.loadFloat(settings.brightness);
		shader.contrast.loadFloat(settings.contrast);
		shader.saturation.loadFloat(settings.saturation);
		shader.filmicValue.loadFloat(settings.filmicValue);
		shader.rrtValue.loadFloat(settings.rrtValue);
		shader.basicValue.loadFloat(settings.basicValue);
		shader.ambientDirectionalBias.loadFloat(settings.ambientDirectionalBias);
	}

	public static SimpleMeshRenderer createDefault() {
		SimpleMeshShader shader = SimpleMeshShader.createDefault();
		return new SimpleMeshRenderer(shader);
	}


}
