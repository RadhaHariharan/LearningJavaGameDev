package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class ByteData extends PrimitiveData{

	private byte value;
	
	public ByteData() {
		super(PrimitiveType.BYTE);
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		value = reader.readByte();
	}

	@Override
	public void write(Writer writer) throws Exception {
		writer.writeByte(value);
	}

	@Override
	public byte getAsByte() {
		return value;
	}



}
