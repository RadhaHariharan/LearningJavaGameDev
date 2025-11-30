package thinmatrix.lowPolyEngine.openglWrapper.fbos;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.toolbox.colours.Colour;

/**Represents a texture attachment for an FBO.
 * @author Karl
 *
 */
public class TextureAttachment extends Attachment{
	
	private final int format;
	private final boolean nearestFiltering;
	private final boolean clampEdges;
	private final Colour clampedBorderColour;

	private Texture texture;
	
	/**
	 * @param format - check page 185/186 of red book for options. Common choices are GL11.GL_RGBA8, GL14.GL_DEPTH_COMPONENT24
	 */
	public TextureAttachment(int format){
		this.format = format;
		this.nearestFiltering = false;
		this.clampEdges = false;
		this.clampedBorderColour = null;
	}

	/**
	 * @param format - check page 185/186 of red book for options. Common choices are GL11.GL_RGBA8, GL14.GL_DEPTH_COMPONENT24
	 * @param nearestFiltering - whether to use nearest filtering or linear filtering.
	 * @param clampEdges - whether to clamp the edges of the texture. Wrapping will be set to GL_CLAMP_TO_BORDER.
	 */
	public TextureAttachment(int format, boolean nearestFiltering, boolean clampEdges){
		this.format = format;
		this.nearestFiltering = nearestFiltering;
		this.clampEdges = clampEdges;
		this.clampedBorderColour = null;
	}

	/**
	 * @param format - check page 185/186 of red book for options. Common choices are GL11.GL_RGBA8, GL14.GL_DEPTH_COMPONENT24
	 * @param nearestFiltering - whether to use nearest filtering or linear filtering.
	 * @param clampedBorderColour - the colour to use for the border.
	 */
	public TextureAttachment(int format, boolean nearestFiltering, Colour clampedBorderColour){
		this.format = format;
		this.nearestFiltering = nearestFiltering;
		this.clampEdges = true;
		this.clampedBorderColour = clampedBorderColour;
	}

	public Texture getTexture(){
		return texture;
	}

	@Override
	public void delete() {
		texture.delete();
	}

	@Override
	public void init(int attachment, int width, int height, int samples) {	
		this.texture = Texture.init2d();
		super.setBufferId(texture.getTextureId());
		if(isDepthAttachment()){
			texture.initDepthStorage(width, height, format);
		}else{
			texture.initRgbaStorage(width, height, format);
		}
		setTextureParams();
		GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, attachment, GL11.GL_TEXTURE_2D, texture.getTextureId(), 0);
	}

	
	private void setTextureParams(){
		int filterType = nearestFiltering ? GL11.GL_NEAREST : GL11.GL_LINEAR;
		texture.setFilters(filterType, filterType);
		if(clampedBorderColour != null){
			texture.setClampToBorder(clampedBorderColour);
		}else{
			texture.setClampedEdges(clampEdges);
		}
	}


}
