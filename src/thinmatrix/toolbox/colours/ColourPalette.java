package thinmatrix.toolbox.colours;

import thinmatrix.toolbox.images.ImageData;

import java.io.File;

/**
 * Represents a colour palette of colours. These colours are in LINEAR space.
 *
 */
public class ColourPalette {

	public final String id;
	private final Colour[][] colours;

	public ColourPalette(String id, Colour[][] colours) {
		this.id = id;
		this.colours = colours;
	}

	public Colour get(int x, int y) {
		return colours[x][y];
	}
	
	//***********INIT***********

	public static ColourPalette load(File file) throws Exception {
		String id = file.getName().split("\\.")[0];
		ImageData image = ImageData.load(file);
		Colour[][] colours = image.getPixelColours(true);
		return new ColourPalette(id, colours);
	}

}
