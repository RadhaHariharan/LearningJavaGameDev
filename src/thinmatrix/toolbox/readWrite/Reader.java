package thinmatrix.toolbox.readWrite;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

public interface Reader extends AutoCloseable{
	
	public void skipBytes(int byteCount) throws Exception;
	
	public void skipByteArray() throws Exception ;
	
	public byte[] readByteArray() throws Exception;

	public int readInt() throws Exception;

	public float readFloat() throws Exception;

	public boolean readBoolean() throws Exception;

	public String readString() throws Exception ;

	public long readLong() throws Exception ;

	public short readShort() throws Exception ;
	
	public byte readByte() throws Exception ;

	public byte[] readBytes(int count) throws Exception ;

	public Vector3f readVec3() throws Exception ;
	
	public Vector2f readVec2() throws Exception ;

	@Override
	public void close();

}
