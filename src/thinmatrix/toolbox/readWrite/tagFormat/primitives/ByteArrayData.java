package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class ByteArrayData extends PrimitiveData{

	private byte[] array;

	public ByteArrayData() {
		super(PrimitiveType.BYTE_ARRAY);
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		this.array = reader.readByteArray();
	}

	@Override
	public void write(Writer writer) throws Exception {
		writer.writeByteArray(array);
	}

	@Override
	public byte[] getAsByteArray() {
		return array;
	}
}
