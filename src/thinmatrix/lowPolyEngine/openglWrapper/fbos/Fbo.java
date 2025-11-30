package thinmatrix.lowPolyEngine.openglWrapper.fbos;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import thinmatrix.lowPolyEngine.inputsOutputs.windowing.Window;
import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;

import java.util.Map;

/**
 * Represents an Frame Buffer Object. Holds the ID of the object, and the
 * width/height of the FBO.
 * 
 * @author Karl
 *
 */
public class Fbo {

	private final Window window;
	private final int fboId;
	public final int width;
	public final int height;
	private final int samples;

	private final Map<Integer, Attachment> colourAttachments;
	private final Attachment depthAttachment;

	protected Fbo(Window window, int fboId, int width, int height, int samples, Map<Integer, Attachment> attachments, Attachment depthAttachment) {
		this.window = window;
		this.fboId = fboId;
		this.width = width;
		this.height = height;
		this.samples = samples;
		this.colourAttachments = attachments;
		this.depthAttachment = depthAttachment;
		if(!isComplete()){
			System.err.println("FBO not complete!");
		}
	}

	/**
	 * Copy the contents of a colour attachment of this FBO to the screen.
	 * 
	 * @param colourIndex - The index of the colour buffer that should be blitted.
	 */
	public void blitToScreen(int colourIndex, int displayWidth, int displayHeight) {
		GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, 0);
		GL11.glDrawBuffer(GL11.GL_BACK);
		GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, fboId);
		GL11.glReadBuffer(GL30.GL_COLOR_ATTACHMENT0 + colourIndex);
		GL30.glBlitFramebuffer(0, 0, width, height, 0, 0, displayWidth, displayHeight, GL11.GL_COLOR_BUFFER_BIT,
				GL11.GL_NEAREST);
		GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);
	}

	/**
	 * Copy the contents of this FBO to another FBO. This can be used to resolve
	 * multisampled FBOs.
	 * 
	 * @param srcColourIndex    - Index of the colour buffer in this (the source)
	 *                          FBO.
	 * @param target            - The target FBO.
	 * @param targetColourIndex - The index of the target colour buffer in the
	 *                          target FBO.
	 */
	public void blitToFbo(int srcColourIndex, Fbo target, int targetColourIndex) {
		GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, target.fboId);
		GL11.glDrawBuffer(GL30.GL_COLOR_ATTACHMENT0 + targetColourIndex);

		GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, fboId);
		GL11.glReadBuffer(GL30.GL_COLOR_ATTACHMENT0 + srcColourIndex);

		int bufferBit = depthAttachment != null && target.depthAttachment != null
				? GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT
				: GL11.GL_COLOR_BUFFER_BIT;
		GL30.glBlitFramebuffer(0, 0, width, height, 0, 0, target.width, target.height, bufferBit, GL11.GL_NEAREST);
		GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);
	}

	/**Re-initializes a colour attachment. This will cause it to create a new buffer/texture.
	 * @param index - The index of the colour attachment.
	 */
	public void reInitColourAttachment(int index){
		GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fboId);
		Attachment attachment = colourAttachments.get(index);
		attachment.init(GL30.GL_COLOR_ATTACHMENT0 + index, width, height, samples);
		GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);
	}

	/**
	 * Gets the ID of the buffer being used as the colour buffer (either a render
	 * buffer or a texture).
	 * 
	 * @param colourIndex - The index of the colour attachment.
	 * @return The ID of the buffer.
	 */
	public int getColourBuffer(int colourIndex) {
		return colourAttachments.get(colourIndex).getBufferId();
	}

	public Texture getFboTexture(int attachmentId){
		try {
			TextureAttachment textureAttachment = (TextureAttachment) colourAttachments.get(attachmentId);
			return textureAttachment.getTexture();
		} catch (ClassCastException e) {
			throw new IllegalStateException("Attachment" + attachmentId + " is not a texture attachment!");
		}
	}

	/**
	 * @return The ID of the buffer containing the depth buffer (either a render
	 *         buffer or a texture).
	 */
	public int getDepthBuffer() {
		return depthAttachment.getBufferId();
	}

	/**
	 * @return True if this framebuffer has been correctly set up and is complete.
	 */
	public boolean isComplete() {
		GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fboId);
		boolean complete = GL30.glCheckFramebufferStatus(GL30.GL_FRAMEBUFFER) == GL30.GL_FRAMEBUFFER_COMPLETE;
		GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, 0);
		return complete;
	}

	/**
	 * Bind the FBO so that it can be rendered to. Anything rendered while the FBO
	 * is bound will be rendered to the FBO.
	 * 
	 * @param colourIndex - The index of the colour buffer that should be drawn to.
	 */
	public void bindForRender(int colourIndex) {
		// should add support for binding multiple colour attachments
		GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, fboId);
		GL11.glDrawBuffer(GL30.GL_COLOR_ATTACHMENT0 + colourIndex);
		GL11.glViewport(0, 0, width, height);
	}

	/**
	 * Bind the FBO so that it can be rendered to. Anything rendered while the FBO
	 * is bound will be rendered to the FBO. The draw buffer is whatever draw buffer
	 * was last used for this FBO. If no draw buffer was explicitly set, then it
	 * uses color attachment 0, or GL_NONE if no color attachment is present.
	 */
	public void bindForRender() {
		// should add support for binding multiple colour attachments
		GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, fboId);
		GL11.glViewport(0, 0, width, height);
	}

	public void bindForReading(int colourIndex) {
		// should add support for binding multiple colour attachments
		GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, fboId);
		GL11.glReadBuffer(GL30.GL_COLOR_ATTACHMENT0 + colourIndex);
	}

	public void unbindAfterReading() {
		GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, 0);
	}


	/**
	 * Switch back to rendering to the default framebuffer.
	 */
	public void unbindAfterRender() {
		GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, 0);
		GL11.glDrawBuffer(GL11.GL_BACK);//TODO probably not necessary every time
		GL11.glViewport(0, 0, window.getPixelWidth(), window.getPixelHeight());
	}

	/**
	 * Delete the FBO and attachments.
	 */
	public void delete() {
		for (Attachment attachment : colourAttachments.values()) {
			attachment.delete();
		}
		if (depthAttachment != null) {
			depthAttachment.delete();
		}
	}

	/**
	 * Starts the creation of a new FBO (without multisampling)
	 *
	 * @param window - The window object, so that the FBO can switch back to it after rendering.
	 * @param width  - The width in pixels of the FBO.
	 * @param height - The height in pixels.
	 * @return The builder object for the FBO.
	 */
	public static FboBuilder newFbo(Window window, int width, int height) {
		return new FboBuilder(window, width, height, 0);
	}

	/**
	 * Starts the creation of a new multisampled FBO.
	 *
	 * @param window  - The window object, so that the FBO can switch back to it after rendering.
	 * @param width   - Width in pixels.
	 * @param height  - Height in pixels.
	 * @param samples - Number of samples being used for multisampling.
	 * @return The builder object.
	 */
	public static FboMsBuilder newMultisampledFbo(Window window, int width, int height, int samples) {
		return new FboMsBuilder(new FboBuilder(window, width, height, samples));
	}

}
