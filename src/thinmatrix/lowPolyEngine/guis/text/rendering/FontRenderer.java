package thinmatrix.lowPolyEngine.guis.text.rendering;

import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector2f;
import thinmatrix.lowPolyEngine.guis.text.basics.Font;
import thinmatrix.lowPolyEngine.guis.text.basics.Text;
import thinmatrix.lowPolyEngine.guis.text.basics.TextMesh;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.GlRenderConfigs;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.OpenglUtils;
import thinmatrix.toolbox.colours.Colour;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class FontRenderer {

	private final FontShader shader;
	private final GlRenderConfigs glConfigs = new GlRenderConfigs();

	public FontRenderer() {
		shader = new FontShader();
		glConfigs.alphaBlending = true;
	}

	public void render(Map<Font, List<Text>> texts, int displayWidth, int displayHeight) {
		prepare(displayWidth, displayHeight);
		for (Entry<Font, List<Text>> fontTexts : texts.entrySet()) {
			fontTexts.getKey().getFontAtlas().bindToBank(0);
			for(Text text : fontTexts.getValue()){
				renderText(text);
			}
		}
		endRendering();
	}
	
	public void cleanUp(){
		shader.cleanUp();
	}

	private void prepare(int displayWidth, int displayHeight){
		glConfigs.apply();
		shader.start();
		shader.displaySize.loadVec2(displayWidth, displayHeight);
	}
	
	private void endRendering(){
		shader.stop();
		OpenglUtils.disableScissorTest();
	}
	
	private void renderText(Text text) {
		if(text.isEmpty()){
			return;
		}
		TextMesh mesh = text.getMesh();
		mesh.getVao().bind();
		setScissorTest(text.getPixelClippingBounds());
		Vector2f scale = text.positioning.getTotalScaleModifier();
		shader.transform.loadVec4(text.positioning.screenSpace.getX(), text.positioning.screenSpace.getY(), scale.x, scale.y);
		Colour colour = text.getColour();
		shader.colour.loadVec4(colour.getR(), colour.getG(), colour.getB(), text.alpha.getTotalValue());
		GL11.glDrawArrays(GL11.GL_TRIANGLES, 0, mesh.getVertexCount());
		mesh.getVao().unbind();
	}

	private void setScissorTest(int[] bounds){
		if(bounds==null){
			OpenglUtils.disableScissorTest();
		}else{
			OpenglUtils.enableScissorTest(bounds[0], bounds[1], bounds[2], bounds[3]);
		}
	}

}
