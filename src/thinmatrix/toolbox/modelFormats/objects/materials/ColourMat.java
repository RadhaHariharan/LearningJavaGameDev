package thinmatrix.toolbox.modelFormats.objects.materials;

import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.modelFormats.objects.MaterialInfo;

public class ColourMat implements MaterialInfo{

	private final Colour colour;
	
	public ColourMat(Colour colour) {
		this.colour = colour;
	}
	
	@Override
	public Colour getColour() {
		return colour;
	}

}
