package thinmatrix.lowPolyEngine.particles.rendering.meshParticleRenderer;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL32;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Light;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.GlRenderConfigs;
import thinmatrix.lowPolyEngine.particles.batches.meshParticleBatching.InstancedParticleMeshVao;
import thinmatrix.lowPolyEngine.particles.batches.meshParticleBatching.MeshParticleBatch;
import thinmatrix.lowPolyEngine.particles.batches.meshParticleBatching.MeshParticleBundle;
import thinmatrix.lowPolyEngine.renderData.MeshData;

public class MeshParticleRenderer {
	
	private final MeshParticleShader shader;
	
	protected final GlRenderConfigs glConfigs = initGlConfigs();
	
	public MeshParticleRenderer(MeshParticleShader shader) {
		this.shader = shader;
	}

	public void render(MeshParticleBundle particleBundle, Camera camera, Light light) {	
		prepareRender(particleBundle.meshAtlasVao, camera, light);
		for(MeshParticleBatch batch : particleBundle) {
			particleBundle.meshAtlasVao.updateInstanceData(batch.getParticles());
			MeshData meshData = batch.mesh.meshData;
			GL32.glDrawElementsInstanced(GL11.GL_TRIANGLES, meshData.getIndexCount(), GL11.GL_UNSIGNED_INT, meshData.getStartIndexBytes(), batch.getParticleCount());
		}
		endRender(particleBundle.meshAtlasVao);		
	}
	
	public void cleanUp() {
		shader.cleanUp();
	}
	
	private void prepareRender(InstancedParticleMeshVao meshData, Camera camera, Light light) {
		meshData.vao.bind();
		shader.start();
		glConfigs.apply();
		loadShaderSettings(camera, light);
	}
	
	private void endRender(InstancedParticleMeshVao meshData) {
		meshData.vao.unbind();
		shader.stop();
	}

	private void loadShaderSettings(Camera camera, Light light) {
		shader.projectionViewMatrix.loadMatrix(camera.getProjectionViewMatrix());
		shader.lightColour.loadVec3(light.getLightColour().getVector());
		shader.lightDirection.loadVec3(light.getLightDirection());
	}
	
	private static GlRenderConfigs initGlConfigs() {
		GlRenderConfigs glConfigs = new GlRenderConfigs();
		glConfigs.antialiasing = true;
		glConfigs.depthTesting = true;
		glConfigs.backfaceCulling = true;
		glConfigs.alphaBlending = true;
		//glConfigs.depthWriting = false;
		return glConfigs;
	}

	public static MeshParticleRenderer init() {
		return new MeshParticleRenderer(new MeshParticleShader());
	}

}
