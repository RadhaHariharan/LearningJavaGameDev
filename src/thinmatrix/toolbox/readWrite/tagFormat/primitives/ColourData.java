package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class ColourData extends PrimitiveData{

	private Colour colour;

	public ColourData() {
		super(PrimitiveType.COLOUR);
	}

	public ColourData(Colour colour) {
		super(PrimitiveType.COLOUR);
		this.colour = colour;
	}

	@Override
	public Colour getAsColour() {
		return colour;
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		throw new ProgramError("Not yet implemented");
	}

	@Override
	public void write(Writer writer) throws Exception {
		throw new ProgramError("Not yet implemented");
	}
}
