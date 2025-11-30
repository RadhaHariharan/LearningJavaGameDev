package thinmatrix.lowPolyEngine.particles.rendering.quadParticleRenderer;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL31;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Light;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.GlRenderConfigs;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.OpenglUtils;
import thinmatrix.lowPolyEngine.particles.batches.quadParticleBatching.InstancedParticleQuadVao;
import thinmatrix.lowPolyEngine.particles.batches.quadParticleBatching.QuadParticleBatch;
import thinmatrix.lowPolyEngine.particles.batches.quadParticleBatching.QuadParticleBundle;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.objectPools.Vec3Pool;

public class QuadParticleRenderer {
	
	private final QuadParticleShader shader;
	
	protected final GlRenderConfigs glConfigs = initGlConfigs();
	
	public QuadParticleRenderer(QuadParticleShader shader) {
		this.shader = shader;
	}

	public void render(QuadParticleBundle particleBundle, Camera camera, Light light) {	
		prepareRender(particleBundle.mesh, camera, light);	
		for(QuadParticleBatch batch : particleBundle.getBatches()) {
			prepareBatch(batch, particleBundle.mesh, camera.getViewMatrix());
			GL31.glDrawArraysInstanced(GL11.GL_TRIANGLES, 0, particleBundle.mesh.vertexCount, batch.getParticleCount());
		}
		endRender(particleBundle.mesh);		
	}
	
	public void cleanUp() {
		shader.cleanUp();
	}
	
	private void prepareRender(InstancedParticleQuadVao mesh, Camera camera, Light light) {
		mesh.vao.bind();
		shader.start();
		glConfigs.apply();
		loadShaderSettings(camera, light);
	}
	
	private void endRender(InstancedParticleQuadVao meshData) {
		OpenglUtils.enableDepthWriting(true);//TODO shouldn't be necessary, if everything uses glConfigs (but not everything does)
		meshData.vao.unbind();
		shader.stop();
	}

	private void prepareBatch(QuadParticleBatch batch, InstancedParticleQuadVao meshData, Matrix4f viewMatrix) {
		meshData.setViewMatrix(viewMatrix);
		meshData.updateInstanceData(batch.getParticles());
		shader.numberOfRows.loadFloat(batch.particleTexture.numberOfRows);
		batch.particleTexture.texture.bindToBank(0);
	}
	
	private void loadShaderSettings(Camera camera, Light light) {
		shader.projectionMatrix.loadMatrix(camera.getProjectionMatrix());
		calcLighting(light);
	}
	
	private static GlRenderConfigs initGlConfigs() {
		GlRenderConfigs glConfigs = new GlRenderConfigs();
		glConfigs.antialiasing = false;
		glConfigs.depthTesting = true;
		glConfigs.backfaceCulling = false;
		glConfigs.alphaBlending = true;
		glConfigs.depthWriting = false;
		return glConfigs;
	}

	public static QuadParticleRenderer init() {
		return new QuadParticleRenderer(new QuadParticleShader());
	}
	
	public static Vector3f SKY_COL = new Vector3f(0.74f, 0.7f, 1.0f);
	
	public void calcLighting(Light light) {
		//TODO needs some work
		Vector3f lighting = Vec3Pool.get();
		Vector3f skyLighting = Vec3Pool.get(SKY_COL);
		skyLighting.scale(0.9f);
		Maths.translateVec3(lighting, skyLighting);
		Vector3f sunLight = Vec3Pool.get(light.getLightColour().getVector());
		sunLight.scale(0.55f * -light.getLightDirection().y);
		Maths.translateVec3(lighting, sunLight);
		shader.lighting.loadVec3(lighting);
		Vec3Pool.release(skyLighting, sunLight);
	}

}
