package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class FloatData extends PrimitiveData{

	private float value;
	
	public FloatData() {
		super(PrimitiveType.FLOAT);
	}

	public FloatData(float value) {
		super(PrimitiveType.FLOAT);
		this.value = value;
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		value = reader.readFloat();
	}

	@Override
	public void write(Writer writer) throws Exception {
		writer.writeFloat(value);
	}

	@Override
	public float getAsFloat() {
		return value;
	}

}
