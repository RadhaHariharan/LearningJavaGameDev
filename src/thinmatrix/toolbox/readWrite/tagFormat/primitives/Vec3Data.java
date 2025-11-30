package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Writer;

public class Vec3Data  extends PrimitiveData {
	
	private Vector3f value;
	
	public Vec3Data() {
		super(PrimitiveType.VEC3);
	}

	@Override
	public Vector3f getAsVec3() {
		return value;
	}

	@Override
	public void loadValue(Reader reader) throws Exception {
		value = reader.readVec3();
	}

	@Override
	public void write(Writer writer) throws Exception {
		writer.writeVec3(value);
	}
}
