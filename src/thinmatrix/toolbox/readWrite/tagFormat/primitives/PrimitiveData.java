package thinmatrix.toolbox.readWrite.tagFormat.primitives;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Serializer;
import thinmatrix.toolbox.readWrite.Writer;

public abstract class PrimitiveData implements Exportable {

	public final PrimitiveType type;

	public PrimitiveData(PrimitiveType type) {
		this.type = type;
	}

	//TODO loading and writing shouldn't be in here - that's specific to the serializing format
	public abstract void loadValue(Reader reader) throws Exception;

	public abstract void write(Writer writer) throws Exception;

	public float getAsFloat() {
		throw new ProgramError("Can't get this primitive data as a float!");
	}

	public int[] getAsIntArray() {
		throw new ProgramError("Can't get this primitive data as an int array!");
	}
	
	public byte getAsByte() {
		throw new ProgramError("Can't get this primitive data as a byte!");
	}

	public byte[] getAsByteArray() {
		throw new ProgramError("Can't get this primitive data as a byte array!");
	}
	
	public int getAsInt() {
		throw new ProgramError("Can't get this primitive data as an int!");
	}
	
	public short getAsShort() {
		throw new ProgramError("Can't get this primitive data as a short!");
	}
	
	public boolean getAsBoolean() {
		throw new ProgramError("Can't get this primitive data as a boolean!");
	}
	
	public String getAsString() {
		throw new ProgramError("Can't get this primitive data as a string!");
	}
	
	public Vector2f getAsVec2() {
		throw new ProgramError("Can't get this primitive data as a vec2!");
	}
	
	public Vector3f getAsVec3() {
		throw new ProgramError("Can't get this primitive data as a vec3!");
	}

	public long getAsLong() {
		throw new ProgramError("Can't get this primitive data as a long!");
	}

	public Colour getAsColour() {
		throw new ProgramError("Can't get this primitive data as a colour!");
	}

	@Override
	public Serializer getSerializer() {
		return writer -> {
			writer.writeByte(type.getIdentifier());
			write(writer);
		};
	}

}
