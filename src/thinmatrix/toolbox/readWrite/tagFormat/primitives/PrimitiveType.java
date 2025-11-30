package thinmatrix.toolbox.readWrite.tagFormat.primitives;

public enum PrimitiveType {
	//ORDER MATTERS! DON'T CHANGE!
	
	FLOAT(FloatData::new),
	INT(IntData::new),
	SHORT(ShortData::new),
	BOOLEAN(BooleanData::new),
	STRING(StringData::new),
	VEC2(Vec2Data::new),
	VEC3(Vec3Data::new),
	BYTE(ByteData::new),
	LONG(LongData::new),
	INT_ARRAY(IntArrayData::new),
	BYTE_ARRAY(ByteArrayData::new),
	COLOUR(ColourData::new);
	
	private final PrimitiveCreator creator;
	
	PrimitiveType(PrimitiveCreator creator) {
		this.creator = creator;
	}

	public byte getIdentifier(){
		return (byte) ordinal();
	}

	public PrimitiveData createNew(){
		return creator.create();
	}
	
	public interface PrimitiveCreator {
		
		PrimitiveData create();

	}

}
