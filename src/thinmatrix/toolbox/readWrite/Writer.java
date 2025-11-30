package thinmatrix.toolbox.readWrite;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collection;

public interface Writer extends AutoCloseable{
	
	public void writeBytesData(byte[] data) throws IOException ;
	
	public void writeByteArray(byte[] data) throws IOException;

	public void writeInt(int value) throws IOException ;
	
	public void writeBoolean(boolean bool) throws IOException;

	public void writeFloat(float value) throws IOException;
	
	public void writeByte(byte value) throws IOException;

	public void writeLong(long value) throws IOException ;
	
	public void writeShort(short value) throws IOException;

	public void writeString(String value) throws IOException;

	public void writeVec3(Vector3f vector)throws IOException;
	
	public void writeVec2(Vector2f vector)throws IOException;
	
	public void writeObject(Exportable exportable) throws Exception;

	void writeObjectList(Collection<? extends Exportable> exportables) throws Exception;
	
	public void writeAsynchronousChunk(ByteArrayOutputStream stream) throws IOException;

	@Override
	public void close() throws IOException;

}
