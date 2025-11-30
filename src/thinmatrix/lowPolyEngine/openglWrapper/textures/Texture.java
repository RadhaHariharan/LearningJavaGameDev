package thinmatrix.lowPolyEngine.openglWrapper.textures;

import org.lwjgl.opengl.*;
import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.colours.Colour;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

public class Texture {

	private final int type;

	private int textureID;
	private int width, height;


	private boolean initialized = false;

	protected Texture(int type) {
		this.type = type;
	}

	public int getTextureId() {
		return textureID;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	protected void init() {
		if (initialized)
			throw new IllegalStateException("Texture has already been initialized!");
		this.textureID = GL11.glGenTextures();
		this.initialized = true;
		bind();
	}

	/**
	 * Initializes the texture image with the provided data. The internal format is RGBA8.
	 *
	 * @param textureData The texture data to store.
	 */
	public void storeDataRgba(TexData textureData) {//TODO maybe should be in a texture2d sub class, as can't be used by array texture
		this.width = textureData.width;
		this.height = textureData.height;
		GL11.glPixelStorei(GL11.GL_UNPACK_ALIGNMENT, 1);
		GL11.glTexImage2D(type, 0, GL11.GL_RGBA8, width, height, 0, textureData.format, GL11.GL_UNSIGNED_BYTE, textureData.data);
	}

	/**
	 * Initializes the texture memory. The texture will be empty, but will have the specified width and height. The
	 * texture will be RGBA.
	 *
	 * @param width          The texture width.
	 * @param height         The texture height.
	 * @param internalFormat The chosen colour precision. For example, GL11.GL_RGBA8, or other rgba formats.
	 */
	public void initRgbaStorage(int width, int height, int internalFormat) {
		this.width = width;
		this.height = height;
		GL11.glTexImage2D(type, 0, internalFormat, width, height, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, (ByteBuffer) null);
	}

	/**
	 * Initialize the texture memory and indicate that it will be used to store depth information.
	 *
	 * @param width          The texture width.
	 * @param height         The texture height.
	 * @param depthPrecision For example, GL14.GL_DEPTH_COMPONENT24, or other depth precision formats.
	 */
	public void initDepthStorage(int width, int height, int depthPrecision) {
		this.width = width;
		this.height = height;
		GL11.glTexImage2D(type, 0, depthPrecision, width, height, 0, GL11.GL_DEPTH_COMPONENT, GL11.GL_FLOAT, (ByteBuffer) null);
	}

	public void bind() {
		bindToBank(0);
	}

	public void bindToBank(int bankNumber) {
		checkInitialized();
		GL13.glActiveTexture(GL13.GL_TEXTURE0 + bankNumber);
		GL11.glBindTexture(type, textureID);
	}

	public void setNearestFiltering() {
		setFilters(GL11.GL_NEAREST, GL11.GL_NEAREST);
	}

	public void setLinearFiltering() {
		setFilters(GL11.GL_LINEAR, GL11.GL_LINEAR);
	}

	public void setClampedEdges(boolean clamp) {
		int wrapType = clamp ? GL12.GL_CLAMP_TO_EDGE : GL11.GL_REPEAT;
		GL11.glTexParameteri(type, GL11.GL_TEXTURE_WRAP_S, wrapType);
		GL11.glTexParameteri(type, GL11.GL_TEXTURE_WRAP_T, wrapType);
	}

	public void setClampToBorder(Colour colour) {
		FloatBuffer colourBuffer = colour.getAsDirectFloatBuffer();
		GL11.glTexParameterfv(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_BORDER_COLOR, colourBuffer);
		DataUtils.releaseBuffer(colourBuffer);
		GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL13.GL_CLAMP_TO_BORDER);
		GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL13.GL_CLAMP_TO_BORDER);
	}

	public void setMipmapParams(boolean generateMipmap, boolean anisotropic, float bias) {
		if (generateMipmap) {
			GL30.glGenerateMipmap(type);
		}
		setFilters(GL11.GL_LINEAR_MIPMAP_LINEAR, GL11.GL_LINEAR);
		GL11.glTexParameterf(type, GL14.GL_TEXTURE_LOD_BIAS, bias);
		if (anisotropic) {
			GL11.glTexParameterf(type, EXTTextureFilterAnisotropic.GL_TEXTURE_MAX_ANISOTROPY_EXT,
					4.0f);
		}
	}

	public void generateMipmaps() {
		GL30.glGenerateMipmap(type);
	}

	public void setFilters(int minFilterType, int magFilterType) {
		GL11.glTexParameteri(type, GL11.GL_TEXTURE_MIN_FILTER, minFilterType);
		GL11.glTexParameteri(type, GL11.GL_TEXTURE_MAG_FILTER, magFilterType);
	}

	private void checkInitialized() {
		if (!initialized)
			throw new IllegalStateException("Texture has not been initialized!");
	}

	public boolean isInitialized() {
		return initialized;
	}

	public void delete() {
		if (!initialized)
			return;
		GL11.glDeleteTextures(textureID);
	}

	/**Immediately initializes a 2D texture. The texture storage will be empty. This calls OpenGL so only do this in the main thread.
	 * @return The initialized texture.
	 */
	public static Texture init2d() {
		Texture texture = new Texture(GL11.GL_TEXTURE_2D);
		texture.init();
		return texture;
	}

	/**
	 * Allows you to load a texture from a file. When the texture is created the image data will be decoded in the
	 * current thread, but the OpenGL loading will happen in an OpenGL request. Therefore, the texture returned may not
	 * yet have been initialized if this is called in the loading thread.
	 *
	 * @param file The image file.
	 * @return The texture builder.
	 */
	public static TextureBuilder loadFromFile(File file) {
		return new TextureBuilder(file);
	}

}
