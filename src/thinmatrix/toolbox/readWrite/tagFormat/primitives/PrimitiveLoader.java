package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import thinmatrix.toolbox.readWrite.Reader;

public class PrimitiveLoader {

	public static PrimitiveData load(Reader reader)throws Exception{
		byte identifier = reader.readByte();
		PrimitiveType type = PrimitiveType.values()[identifier];
		PrimitiveData data = type.createNew();
		data.loadValue(reader);
		return data;
	}

}
