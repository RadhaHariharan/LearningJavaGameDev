package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import org.lwjgl.util.vector.Vector2f;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class Vec2Data extends PrimitiveData {
	
	private Vector2f value;
	
	public Vec2Data() {
		super(PrimitiveType.VEC2);
	}

	@Override
	public Vector2f getAsVec2() {
		return value;
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		value = reader.readVec2();
	}

	@Override
	public void write(Writer writer) throws Exception {
		writer.writeVec2(value);
	}
}
