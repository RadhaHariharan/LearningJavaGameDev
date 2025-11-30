package thinmatrix.lowPolyEngine.guis.uiComponent;

import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;

public class ImageTexture {

	private Texture texture;

	public ImageTexture(Texture texture){
		this.texture = texture;
	}

	public Texture getTexture(){
		return texture;
	}

	/**
	 * Sets the texture of this image to the given texture. Does not delete the current texture.
	 * @param texture The texture to set this image's texture to.
	 */
	public void setTexture(Texture texture){
		this.texture = texture;
	}

	/**
	 * Replaces the current texture with the given texture. This deletes the current texture.
	 * @param texture The texture to replace the current texture with.
	 */
	public void replaceTexture(Texture texture){
		if(this.texture != null) {
			this.texture.delete();
		}
		this.texture = texture;
	}

}
