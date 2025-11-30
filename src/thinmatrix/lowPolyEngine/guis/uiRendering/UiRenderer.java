package thinmatrix.lowPolyEngine.guis.uiRendering;

import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix2f;
import thinmatrix.lowPolyEngine.guis.uiComponent.Dimensions;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiBlock;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.GlRenderConfigs;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.OpenglUtils;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.VaoUtils;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.math3d.Maths;

public class UiRenderer {

	private static final float[] POSITIONS = { 0, 0, 0, 1, 1, 0, 1, 1 };

	private final UiShader shader;
	private final Vao vao;
	private final GlRenderConfigs glConfigs = new GlRenderConfigs();

	public UiRenderer() {
		this.shader = new UiShader();
		this.vao = VaoUtils.createVao(POSITIONS, new Attribute(0, GL11.GL_FLOAT, 2));
		glConfigs.alphaBlending = true;
	}

	public void render(Iterable<UiBlock> uiData, int displayWidth, int displayHeight, float uiSize,
			int blurredSceneTexture) {
		prepare(blurredSceneTexture);
		for (UiBlock ui : uiData) {
			renderUi(ui, displayWidth, displayHeight, uiSize);
		}
		endRendering();
	}

	public void cleanUp() {
		shader.cleanUp();
	}


	private void prepare(int blurryImage) {
		glConfigs.apply();
		shader.start();
		OpenglUtils.bindTextureToBank(blurryImage, 1);
		vao.bind();
	}

	private void renderUi(UiBlock ui, int displayWidth, int displayHeight, float uiSize) {
		if (ui.getTexture() != null) {
			ui.getTexture().bindToBank(0);
		}
		setScissorTest(ui.getPixelClippingBounds());
		setUniformValues(ui, displayWidth, displayHeight, uiSize);
		GL11.glDrawArrays(GL11.GL_TRIANGLE_STRIP, 0, 4);
	}

	private void setUniformValues(UiBlock ui, int displayWidth, int displayHeight, float uiSize) {
		Dimensions pos = ui.positioning.screenSpace;
		shader.transform.loadVec4(pos.getX(), pos.getY(), pos.getWidth(), pos.getHeight());
		setTextureUniforms(ui);
		setRoationMatrix(ui.getRotation());
		setColourUniforms(ui.getOverrideColour());
		setRoundedCornerUniforms(ui, displayWidth, displayHeight, uiSize);
	}

	private void endRendering() {
		disableOpenglSettings();
		vao.unbind();
		shader.stop();
	}

	private void disableOpenglSettings() {
		OpenglUtils.disableScissorTest();
	}

	private final Matrix2f MATRIX = new Matrix2f();

	private void setRoationMatrix(float rotation){
		Maths.createRotationMatrix(rotation, MATRIX);
		shader.rotation.loadMatrix(MATRIX);
	}

	private void setTextureUniforms(UiBlock ui) {
		shader.alpha.loadFloat(ui.alpha.getTotalValue());
		shader.useBlur.loadBoolean(ui.isBlurry());
		shader.flipTexture.loadBoolean(ui.isFlippedTexture());
		shader.useTexture.loadBoolean(ui.getTexture() != null);
	}

	private void setColourUniforms(Colour colour) {
		shader.useOverrideColour.loadBoolean(colour != null);
		if (colour != null) {
			shader.overrideColour.loadVec3(colour.getR(), colour.getG(), colour.getB());
		}
	}

	private void setRoundedCornerUniforms(UiBlock ui, int displayWidth, int displayHeight, float uiSize) {
		float roundedRadius = ui.getRoundedCornerRadius()*uiSize;
		if (roundedRadius <= 0) {
			shader.radius.loadFloat(-1);
			return;
		}
		float pixelWidth = ui.positioning.screenSpace.getWidth() * displayWidth;
		shader.uiWidth.loadFloat(pixelWidth);
		float pixelHeight = ui.positioning.screenSpace.getHeight() * displayHeight;
		shader.uiHeight.loadFloat(pixelHeight);
		float maxRadius = Math.min(pixelWidth, pixelHeight) / 2f;
		roundedRadius = Math.min(maxRadius, roundedRadius);
		shader.radius.loadFloat(roundedRadius);
	}

	private void setScissorTest(int[] bounds) {
		if (bounds == null) {
			OpenglUtils.disableScissorTest();
		} else {
			OpenglUtils.enableScissorTest(bounds[0], bounds[1], bounds[2], bounds[3]);
		}
	}

}
