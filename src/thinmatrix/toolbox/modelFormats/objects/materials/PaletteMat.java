package thinmatrix.toolbox.modelFormats.objects.materials;

import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.colours.ColourPalette;
import thinmatrix.toolbox.modelFormats.objects.MaterialInfo;

public class PaletteMat implements MaterialInfo {
	
	public final ColourPalette palette;
	
	public final int uvX, uvY;
	
	public PaletteMat(ColourPalette palette, int x, int y) {
		this.palette = palette;
		this.uvX = x;
		this.uvY = y;
	}

	@Override
	public Colour getColour() {
		return palette.get(uvX, uvY);
	}

}
