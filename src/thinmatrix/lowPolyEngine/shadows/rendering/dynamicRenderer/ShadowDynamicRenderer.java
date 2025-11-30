package thinmatrix.lowPolyEngine.shadows.rendering.dynamicRenderer;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL32;
import org.lwjgl.util.vector.Matrix4f;
import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.GlRenderConfigs;
import thinmatrix.lowPolyEngine.renderData.MeshData;
import thinmatrix.lowPolyEngine.renderData.SmoothPolyDynamicBatch;
import thinmatrix.lowPolyEngine.renderData.SmoothPolyRenderData;
import thinmatrix.lowPolyEngine.rendering.RenderConfigs;
import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyMaterial;

import java.util.Iterator;
import java.util.Set;

public class ShadowDynamicRenderer {

	private ShadowDynamicShader shader;
	private final GlRenderConfigs glConfigs = new GlRenderConfigs();
	
	public ShadowDynamicRenderer(ShadowDynamicShader shader) {
		this.shader = shader;
		glConfigs.depthTesting = true;
		glConfigs.frontFaceCulling = true;
		initShaderUniforms();
	}
	
	public void setShaderProgram(ShadowDynamicShader newShader) {
		shader.cleanUp();
		this.shader = newShader;
	}
	
	public void render(Set<SmoothPolyDynamicBatch<?>> batches, Matrix4f projViewMatrix) {
		startRenderer(projViewMatrix);
		for(SmoothPolyDynamicBatch<?> batch : batches) {
			renderBatch(batch);
		}
		stopRenderer();
	}
	
	public void cleanUp() {
		shader.cleanUp();
	}

	private void renderBatch(SmoothPolyDynamicBatch<?> batch) {
		if(batch.isEmpty())
			return;
		batch.getVao().bind();
		Iterator<? extends SmoothPolyRenderData> iterator = batch.getIterator(null);
		while(iterator.hasNext()) {
			SmoothPolyRenderData entity = iterator.next();
			if(!entity.isShadowVisible())//TODO would need to be a different check from if visible to camera
				continue;
			prepareEntity(entity);
			renderEntity(entity);
		}
		batch.getVao().unbind();
	}
	
	private void prepareEntity(SmoothPolyRenderData entity) {
		shader.modelMatrix.loadMatrix(entity.getTransform().getModelMatrix());
		shader.useAlphaIndicator.loadBoolean(!entity.hasMultipleCustomCols());
	}
	
	private void renderEntity(SmoothPolyRenderData entity) {
		MeshData meshData = entity.getCurrentMesh();
		GL32.glDrawElements(GL11.GL_TRIANGLES, meshData.getIndexCount(), GL11.GL_UNSIGNED_INT, (long) meshData.getStartIndex() *DataUtils.BYTES_IN_INT);
	}
	
	private void initShaderUniforms() {
		shader.start();
		shader.maxAnchorHeight.loadFloat(SmoothPolyMaterial.MAX_ANCHOR_HEIGHT);
		shader.stop();
	}
	
	private void startRenderer(Matrix4f projViewMatrix) {
		glConfigs.apply();
		shader.start();
		shader.projectionViewMatrix.loadMatrix(projViewMatrix);
		double windTime = (Engine.instance().getCurrentTime() * RenderConfigs.WIND_SPEED) % 1;
		shader.time.loadFloat((float) windTime);
	}

	
	private void stopRenderer() {
		shader.stop();
	}
	
	public static ShadowDynamicRenderer initDefault() {
		ShadowDynamicShader shader = new ShadowDynamicShader();
		return new ShadowDynamicRenderer(shader);
	}
}
