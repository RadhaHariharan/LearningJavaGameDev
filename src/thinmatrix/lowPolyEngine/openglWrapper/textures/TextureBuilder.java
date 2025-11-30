package thinmatrix.lowPolyEngine.openglWrapper.textures;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.resourceManagement.requestProcessing.BackgroundLoader;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.errors.ProgramError;

import java.io.File;
import java.io.FileNotFoundException;

public class TextureBuilder {

	private final File file;
	
	private boolean clampEdges = false;
	private boolean mipmap = true;
	private boolean anisotropic = true;
	private boolean nearest = false;
	private boolean clampToBorder = false;
	private Colour borderColour = new Colour(0f, 0f, 0f);
	private float lodBias = 0f;

	protected TextureBuilder(File textureFile) {
		this.file = textureFile;
	}

	public TextureBuilder clampEdges() {
		this.clampEdges = true;
		clampToBorder = false;
		return this;
	}

	public TextureBuilder clampToBorder(float r, float g, float b, float a) {
		borderColour.set(r, g, b, a);
		clampToBorder = true;
		clampEdges = false;
		return this;
	}

	public TextureBuilder noMipMap() {
		this.mipmap = false;
		this.anisotropic = false;
		return this;
	}

	public TextureBuilder nearestFiltering() {
		this.mipmap = false;
		this.nearest = true;
		return this;
	}

	/**Only works if mipmapping is being used. Allows you to make the texture more or less blurry.
	 * @param bias Negative values will make the image sharper (but may introduce flickering), positive values will make the image blurrier.
	 * @return this.
	 */
	public TextureBuilder lodBias(float bias) {
		this.lodBias = bias;
		return this;
	}

	public TextureBuilder noAnisotropicFiltering() {
		this.anisotropic = false;
		return this;
	}

	protected boolean isClampEdges() {
		return clampEdges;
	}

	protected Colour getBorderColour() {
		return borderColour;
	}

	protected boolean isClampToBorder() {
		return clampToBorder;
	}

	protected boolean isMipmap() {
		return mipmap;
	}

	protected float getLodBias() {
		return lodBias;
	}

	protected boolean isAnisotropic() {
		return anisotropic;
	}

	protected boolean isNearest() {
		return nearest;
	}

	public Texture create() {
		Texture texture = new Texture(GL11.GL_TEXTURE_2D);
		TexData textureData;
		try {
			textureData = TexData.decode(file);
		}catch (FileNotFoundException e){
			throw new ProgramError("Failed to find texture file: " + file.getPath());
		}catch(Exception e){
			throw new RuntimeException("Failed to decode texture: " + file.getPath(), e);
		}
		BackgroundLoader.addOpenGlRequest(() -> initGlTexture(texture, textureData));
		return texture;
	}

	public void initGlTexture(Texture texture, TexData textureData) {
		texture.init();
		texture.storeDataRgba(textureData);
		setTextureParams(texture);
		textureData.releaseMemory();
	}

	private void setTextureParams(Texture texture){
		if (isMipmap()) {
			texture.setMipmapParams(true, isAnisotropic(), getLodBias());
		} else if (isNearest()) {
			texture.setFilters(GL11.GL_NEAREST, GL11.GL_NEAREST);
		} else {
			texture.setFilters(GL11.GL_LINEAR, GL11.GL_LINEAR);
		}
		texture.setClampedEdges(isClampEdges());
	}

}
