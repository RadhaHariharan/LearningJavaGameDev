package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class LongData extends PrimitiveData{

	private long value;

	public LongData() {
		super(PrimitiveType.LONG);
	}

	public LongData(long longValue) {
		super(PrimitiveType.LONG);
		this.value = longValue;
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		value = reader.readLong();
	}

	@Override
	public void write(Writer writer) throws Exception {
		writer.writeLong(value);
	}

	@Override
	public long getAsLong() {
		return value;
	}

}
