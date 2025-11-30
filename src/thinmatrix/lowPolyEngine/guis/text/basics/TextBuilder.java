package thinmatrix.lowPolyEngine.guis.text.basics;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiScaling;
import thinmatrix.lowPolyEngine.guis.uiMain.Ui;
import thinmatrix.toolbox.colours.Colour;

public class TextBuilder {

	private final String text;

	private float fontSize = Ui.res.getStyle().fontSize;
	private Colour colour = Ui.res.getStyle().textCol;
	private Align alignment = Align.LEFT;
	private Font font = Ui.res.getStyle().basicFont;
	private UiScaling scaling = UiScaling.FIXED;
	private boolean singleLine = false;

	protected TextBuilder(String text) {
		this.text = text;
	}

	public TextBuilder align(Align alignment) {
		this.alignment = alignment;
		return this;
	}

	public TextBuilder colour(Colour colour) {
		this.colour = colour;
		return this;
	}

	public TextBuilder singleLine() {
		this.singleLine = true;
		return this;
	}
	
	public TextBuilder singleLine(boolean single) {
		this.singleLine = single;
		return this;
	}

	public TextBuilder setFont(Font font) {
		this.font = font;
		return this;
	}

	/**
	 * Determines how the text scales relative to the parent. FIXED means it will have a fixed pixel size and therefore
	 * won't change if the parent changes, PARENT_HEIGHT_RELATIVE means that the font size is the height of the text
	 * relative to the height of the parent and will therefore scale when the parent height changes.
	 * PARENT_WIDTH_RELATIVE is the same but for width (a font size of 1 would mean the height of a line is the same as
	 * the width of the parent, so smaller font sizes will probably be needed in this case). HEIGHT_RELATIVE and
	 * WIDTH_RELATIVE are relative to the height/width of the display - therefore won't change if parent size changes,
	 * but will scale with the display.
	 *
	 * @param scaling Can be FIXED, PARENT_HEIGHT_RELATIVE, PARENT_WIDTH_RELATIVE, HEIGHT_RELATIVE or WIDTH_RELATIVE.
	 * @return this.
	 */
	public TextBuilder scale(UiScaling scaling) {
		this.scaling = scaling;
		return this;
	}

	public TextBuilder setFontSize(float size) {
		this.fontSize = size;
		return this;
	}

	public Text create() {
		return new Text(text, font, fontSize, alignment, colour, scaling, singleLine);
	}

}
