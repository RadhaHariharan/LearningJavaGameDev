package thinmatrix.lowPolyEngine.guis.text.loading;

/**
 * Simple data structure class holding information about a certain glyph in the
 * font texture atlas. All sizes are for a font-size of 1. 
 * 
 * @author Karl
 *
 */
public class Character {

	protected final int id;
	protected final double xTextureCoord;
	protected final double yTextureCoord;
	protected final double xMaxTextureCoord;
	protected final double yMaxTextureCoord;
	protected final double xOffset;
	protected final double yOffset;
	protected final double sizeX;
	protected final double sizeY;
	protected final double xAdvance;

	/**
	 * @param id
	 *            - the ASCII value of the character.
	 * @param xTextureCoord
	 *            - the x texture coordinate for the top left corner of the
	 *            character in the texture atlas (UV coords).
	 * @param yTextureCoord
	 *            - the y texture coordinate for the top left corner of the
	 *            character in the texture atlas (UV coords).
	 * @param xTexSize
	 *            - the width of the character in the texture atlas (UV coords).
	 * @param yTexSize
	 *            - the height of the character in the texture atlas (UV coords).
	 * @param xOffset
	 *            - the x distance from the cursor to the left edge of the
	 *            character's quad in pixels.
	 * @param yOffset
	 *            - the y distance from the cursor to the top edge of the
	 *            character's quad in pixels.
	 * @param sizeX
	 *            - the width of the character's quad in pixels.
	 * @param sizeY
	 *            - the height of the character's quad in pixels.
	 * @param xAdvance - how far the cursor should advance after this character, in pixels.
	 */
	protected Character(int id, double xTextureCoord, double yTextureCoord, double xTexSize, double yTexSize,
			double xOffset, double yOffset, double sizeX, double sizeY, double xAdvance) {
		this.id = id;
		this.xTextureCoord = xTextureCoord;
		this.yTextureCoord = yTextureCoord;
		this.xOffset = xOffset;
		this.yOffset = yOffset;
		this.sizeX = sizeX;
		this.sizeY = sizeY;
		this.xMaxTextureCoord = xTexSize + xTextureCoord;
		this.yMaxTextureCoord = yTexSize + yTextureCoord;
		this.xAdvance = xAdvance;
	}

}
