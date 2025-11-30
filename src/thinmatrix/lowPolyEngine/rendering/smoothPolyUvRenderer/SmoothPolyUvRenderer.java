package thinmatrix.lowPolyEngine.rendering.smoothPolyUvRenderer;

import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.lowPolyEngine.renderData.SmoothPolyRenderData;
import thinmatrix.lowPolyEngine.rendering.smoothPolyRenderer.SmoothPolyDynamicRenderer;

public class SmoothPolyUvRenderer extends SmoothPolyDynamicRenderer {

	private final SmoothPolyUvShader uvShader;

	protected SmoothPolyUvRenderer(SmoothPolyUvShader shader) {
		super(shader);
		this.uvShader = shader;
	}

	@Override
	protected void prepareEntity(SmoothPolyRenderData entity) {
		super.prepareEntity(entity);
		Texture texture = entity.getTexture();
		uvShader.useTexture.loadBoolean(texture != null);
		if(texture != null){
			entity.getTexture().bindToBank(SmoothPolyUvShader.TEXTURE_MAP_BANK);
		}
	}

	public static SmoothPolyUvRenderer init() {
		return new SmoothPolyUvRenderer(new SmoothPolyUvShader());
	}

}
