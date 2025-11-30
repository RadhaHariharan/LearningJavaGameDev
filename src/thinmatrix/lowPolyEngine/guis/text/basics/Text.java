package thinmatrix.lowPolyEngine.guis.text.basics;

import thinmatrix.lowPolyEngine.guis.uiComponent.ClippingBounds;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiRenderBundle;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiScaling;
import thinmatrix.toolbox.colours.Colour;

public class Text extends UiComponent {

	// height/width relative font sizes would be size 1 (fixed pixel) at this
	// display size.
	private static final float STANDARD_DISPLAY_WIDTH = 1280;
	private static final float STANDARD_DISPLAY_HEIGHT = 720;

	public static final int LINE_HEIGHT_PIXELS = 25;
	// height of a line of text at font size 1 (UI scale 1)

	public final Font font;
	private final float baseFontSize;
	public final Align alignment;
	public final UiScaling scaling;
	public final boolean singleLine;

	private float fontSquashFactor = 1;//for single line text that doesn't fit

	private String textString;
	private final Colour colour;

	private TextMesh mesh;

	protected Text(String text, Font font, float fontSize, Align alignment, Colour colour, UiScaling scaling,
			boolean singleLine) {
		this.textString = text;
		this.font = font;
		this.scaling = scaling;
		this.alignment = alignment;
		this.colour = colour.duplicate();
		this.baseFontSize = fontSize;
		this.singleLine = singleLine;
		super.setReloadOnSizeChange();
	}

	/**
	 * @return The length of the last line in pixels, from the start of the first
	 *         character (not necessarily from the start of the text component
	 *         unless left-aligned) to the end of the last.
	 */
	public float getLastLineLengthPx() {
		return mesh.getLastLinePixelWidth();
	}

	/**
	 * @return The length in pixels from the left side of the text component to the
	 *         end of the last line of text, in pixels.
	 */
	public float getLastLineEndPx() {
		return getLastLineStartPx() + getLastLineLengthPx();
	}

	public float getLastLineStartPx() {
		return mesh.lastLinePixelStart;
	}

	public String getString() {
		return textString;
	}

	public TextMesh getMesh() {
		return mesh;
	}

	public boolean isEmpty() {
		return textString.isEmpty();
	}

	public void setColour(Colour newCol) {
		this.colour.set(newCol);
	}

	public Colour getColour() {
		return colour;
	}

	public int[] getPixelClippingBounds() {
		ClippingBounds bounds = super.getClippingBounds();
		if (bounds == null)
			return null;
		return bounds.getPixelBounds();
	}

	@Override
	protected void getRenderData(UiRenderBundle renderData) {
		renderData.addText(this);
	}

	public float getFontSize() {
		return baseFontSize * scaling.getSizeMultiplier();
	}

	/**For reducing the size of a single line text that doesn't fit within its bounds.
	 * @param factor 1 is normal size, 0.5 is half size.
	 */
	public void setSingleLineSquashFactor(float factor) {
		this.fontSquashFactor = factor;
	}

	public float getFontSquashFactor() {
		return fontSquashFactor;
	}

	public int getPixelHeight() {
		return (int) (LINE_HEIGHT_PIXELS * getFontSize() * getFontSquashFactor() * mesh.getLineCount());
	}

	@Override
	protected void init() {
		if (mesh != null) {
			mesh.delete();
		}
		this.mesh = font.initText(this, super.positioning.getPixelWidth());
		super.positioning.getConstraints().getHeight().setPixelValue(getPixelHeight());
	}

	public void setText(String newText) {
		if (textString.equals(newText)) {
			return;
		}
		this.textString = newText;
		if(!super.isInitialized())
			return;
		this.init();
	}

	@Override
	public void delete() {
		if (mesh != null) {
			mesh.delete();
			this.mesh = null;
		}
		super.delete();
	}

	@Override
	protected void updateSelf() {

	}

	public static TextBuilder newText(String text) {
		return new TextBuilder(text);
	}

}
