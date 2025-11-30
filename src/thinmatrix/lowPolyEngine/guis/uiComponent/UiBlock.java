package thinmatrix.lowPolyEngine.guis.uiComponent;

import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.toolbox.colours.Colour;

public class UiBlock extends UiComponent{
	
	private static final int NOT_ROUNDED = -1;
	
	
	private ImageTexture imageTexture;
	private Colour overrideColour = null;
	private float rotation = 0;
	
	private boolean blurry = false;
	private boolean flipTexture = false;
	private float roundedCornerRadius = NOT_ROUNDED;
	private UiScaling cornerScaling = UiScaling.FIXED;

	public UiBlock(Texture texture){
		this.imageTexture = new ImageTexture(texture);
	}

	public UiBlock(ImageTexture imageTexture){
		this.imageTexture = imageTexture;
	}

	/**Create a new UiBlock with a texture with its colour overridden.
	 * @param texture The texture.
	 * @param colour The colour to render the texture with.
	 */
	public UiBlock(Texture texture, Colour colour){
		this.imageTexture = new ImageTexture(texture);
		this.overrideColour = colour.duplicate();
	}
	
	public UiBlock(Colour colour){
		this.imageTexture = new ImageTexture(null);
		this.overrideColour = colour.duplicate();
	}

	public void setRotation(float rotation) {
		this.rotation = rotation;
	}

	public float getRotation() {
		return rotation;
	}

	public void setRoundedCorners(float radius) {
		this.roundedCornerRadius = radius;
	}

	public UiBlock withRoundedCorners(float radius) {
		this.roundedCornerRadius = radius;
		return this;
	}

	public UiBlock withAlpha(float alpha){
		this.alpha.set(alpha);
		return this;
	}

	public UiBlock withMaxRoundedCorners() {
		setMaxRoundCorners();
		return this;
	}
	
	//TODO could have UiScaling take in radius and apply it itself. Then it would just be setRoundedCorners(UiScaling scaling)
	public void setRoundedCorners(float radius, UiScaling scaling) {
		this.roundedCornerRadius = radius;
		this.cornerScaling = scaling;
	}
	
	public void setMaxRoundCorners() {
		this.roundedCornerRadius = 1;
		this.cornerScaling = PercentScaling.width(this);
	}
	
	public void setTexture(Texture texture) {
		this.imageTexture = new ImageTexture(texture);
	}

	public Texture getTexture(){
		return imageTexture.getTexture();
	}
	
	public Colour getOverrideColour(){
		return overrideColour;
	}
	
	public boolean isBlurry(){
		return blurry;
	}
	
	public void setFlipTexture() {
		this.flipTexture = true;
	}
	
	public boolean isFlippedTexture(){
		return flipTexture;
	}
	
	public int[] getPixelClippingBounds(){
		ClippingBounds bounds = super.getClippingBounds();
		if(bounds == null)
			return null;
		return bounds.getPixelBounds();
	}
	
	public float getRoundedCornerRadius() {
		return roundedCornerRadius * cornerScaling.getSizeMultiplier();
	}
	
	public void setColour(Colour colour) {
		if(colour == null) {
			this.overrideColour = null;
			return;
		}
		if(overrideColour==null) {
			overrideColour = new Colour();
		}
		this.overrideColour.set(colour);
	}
	

	protected void getRenderData(UiRenderBundle renderData) {
		renderData.addUiRenderData(this);
	}

	@Override
	protected void init() {
	
	}

	@Override
	protected void updateSelf() {
		
	}

}
