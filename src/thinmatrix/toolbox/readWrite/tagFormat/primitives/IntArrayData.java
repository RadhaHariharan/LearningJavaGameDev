package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class IntArrayData extends PrimitiveData{

	private int[] array;

	public IntArrayData() {
		super(PrimitiveType.INT_ARRAY);
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		this.array = new int[reader.readInt()];
		for (int i = 0; i < array.length; i++) {
			array[i] = reader.readInt();
		}
	}

	@Override
	public void write(Writer writer) throws Exception {
		writer.writeInt(array.length);
		for (int j : array) {
			writer.writeInt(j);
		}
	}

	@Override
	public int[] getAsIntArray() {
		return array;
	}
}
