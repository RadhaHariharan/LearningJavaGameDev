package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class IntData extends PrimitiveData {
	
	private int value;
	
	public IntData() {
		super(PrimitiveType.INT);
	}

	public IntData(int value) {
		super(PrimitiveType.INT);
		this.value = value;
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		value = reader.readInt();
	}

	@Override
	public void write(Writer writer) throws Exception {
		writer.writeInt(value);
	}

	@Override
	public float getAsFloat() {
		return value;
	}

	@Override
	public int getAsInt() {
		return value;
	}

}
