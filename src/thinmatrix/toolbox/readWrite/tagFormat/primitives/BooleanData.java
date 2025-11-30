package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class BooleanData extends PrimitiveData {

	private boolean value;
	
	public BooleanData() {
		super(PrimitiveType.BOOLEAN);
	}

	public BooleanData(boolean value) {
		super(PrimitiveType.BOOLEAN);
		this.value = value;
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		value = reader.readBoolean();
	}

	@Override
	public void write(Writer writer) throws Exception {
		writer.writeBoolean(value);
	}

	@Override
	public boolean getAsBoolean() {
		return value;
	}

}
