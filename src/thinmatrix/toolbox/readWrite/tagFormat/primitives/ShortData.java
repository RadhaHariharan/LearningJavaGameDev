package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class ShortData extends PrimitiveData {

	private short value;
	
	public ShortData() {
		super(PrimitiveType.SHORT);
	}
	
	@Override
	public short getAsShort() {
		return value;
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		value = reader.readShort();
	}

	@Override
	public void write(Writer writer) throws Exception {
		writer.writeShort(value);
	}
}
