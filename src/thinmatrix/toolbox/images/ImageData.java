package thinmatrix.toolbox.images;

import thinmatrix.toolbox.colours.Colour;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class ImageData {

	private final BufferedImage image;

	private ImageData(BufferedImage image) {
		this.image = image;
	}

	public int getWidth() {
		return image.getWidth();
	}

	public int getHeight() {
		return image.getHeight();
	}

	public Colour getColour(int x, int y) {
		int colourInt = image.getRGB(x, y);
		int red = (colourInt & 0x00ff0000) >> 16;
		int green = (colourInt & 0x0000ff00) >> 8;
		int blue = colourInt & 0x000000ff;
		return new Colour(red, green, blue);
	}
	
	public Colour[][] getPixelColours(){
		return getPixelColours(false);
	}
	
	public Colour[][] getPixelColours(boolean convertToLinearSpace){
		Colour[][] colours = new Colour[getWidth()][getHeight()];
		for (int x = 0; x < getWidth(); x++) {
			for (int y = 0; y < getHeight(); y++) {
				Colour colour = getColour(x, y);
				if(convertToLinearSpace)
					colour.toLinearSpace();
				colours[x][y] = colour;
			}
		}
		return colours;
	}

	public static ImageData load(File file) throws Exception {
		return new ImageData(ImageIO.read(file));
	}

}
