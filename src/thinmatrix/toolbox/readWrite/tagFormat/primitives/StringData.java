package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class StringData extends PrimitiveData{
	
	private String value;
	
	public StringData() {
		super(PrimitiveType.STRING);
	}

	public StringData(String value) {
		super(PrimitiveType.STRING);
		this.value = value;
	}

	@Override
	public String getAsString() {
		return value;
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		value = reader.readString();
	}

	@Override
	public void write(Writer writer) throws Exception {
		writer.writeString(value);
	}
}
