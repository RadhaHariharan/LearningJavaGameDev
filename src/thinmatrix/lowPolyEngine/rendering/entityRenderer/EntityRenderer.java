package thinmatrix.lowPolyEngine.rendering.entityRenderer;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Light;
import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.GlRenderConfigs;
import thinmatrix.toolbox.colours.Colour;

import java.util.Set;

public class EntityRenderer<T extends EntityRenderData> {

	protected final GlRenderConfigs glConfigs = new GlRenderConfigs();
	protected final EntityShader shader;
	
	private float time = 0;

	protected EntityRenderer(EntityShader shader) {
		this.shader = shader;
		glConfigs.depthTesting = true;
		glConfigs.antialiasing = true;
		glConfigs.backfaceCulling = true;
	}

	public final void render(Vao modelAtlas, Set<T> entities, Camera camera, Light light) {
		startRenderer(camera, light, modelAtlas);
		for (T entity : entities) {
			prepareEntity(entity);
			renderEntity(entity);
		}
		stopRenderer(modelAtlas);
	}

	public void cleanUp() {
		shader.cleanUp();
	}

	protected void startRenderer(Camera camera, Light light, Vao modelAtlas) {
		glConfigs.apply();
		shader.start();
		loadShaderSettings(camera, light);
		modelAtlas.bind();
	}
	
	protected void prepareEntity(T entity) {
		shader.modelMatrix.loadMatrix(entity.getTransform().getModelMatrix());
		if(entity.hasTint()) {
			Colour tint = entity.getTint();
			shader.tintColour.loadVec4(tint.getR(), tint.getG(), tint.getB(), tint.getA());
		}else {
			shader.tintColour.loadVec4(0,0,0,0);//TODO every time?
		}
	}

	protected void renderEntity(T entity) {		
		GL11.glDrawArrays(GL11.GL_TRIANGLES, entity.getStartIndex(), entity.getVertexCount());
	}

	protected void stopRenderer(Vao modelAtlas) {
		modelAtlas.unbind();
		shader.stop();
	}

	private void loadShaderSettings(Camera camera, Light light) {
		shader.projectionViewMatrix.loadMatrix(camera.getProjectionViewMatrix());
		shader.lightSettings.loadVec3(light.getLightSettings());
		shader.lightColour.loadVec3(light.getLightColour().getVector());
		shader.lightDirection.loadVec3(light.getLightDirection());
		time += Engine.instance().getDelta() * 0.2f;
		time %= 1;
		shader.time.loadFloat(time);
	}

	public static EntityRenderer<EntityRenderData> createDefault() {
		EntityShader shader = EntityShader.createDefault();
		return new EntityRenderer<EntityRenderData>(shader);
	}

}
