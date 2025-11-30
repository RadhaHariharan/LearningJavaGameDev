package thinmatrix.toolbox.readWrite.binary;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.readWrite.Reader;

import java.io.*;

public class BinaryReader implements Reader {

	private DataInputStream reader;

	public BinaryReader(File file) {
		try {
			reader = new DataInputStream(new FileInputStream(file));
		} catch (Exception e) {
			System.err.println("Couldn't open read file " + file);
		}
	}

	public BinaryReader(FileInputStream fis) {
		try {
			reader = new DataInputStream(fis);
		} catch (Exception e) {
			System.err.println("Couldn't open read file");
		}
	}
	
	public BinaryReader(byte[] data) {
		try {
			reader = new DataInputStream(new ByteArrayInputStream(data));
		} catch (Exception e) {
			System.err.println("Couldn't open data stream");
		}
	}

	@Override
	public void skipBytes(int byteCount) throws Exception {
		long skippedBytes = reader.skip(byteCount);
		if (skippedBytes < byteCount) {
			throw new Exception();
		}
	}
	
	@Override
	public void skipByteArray() throws Exception {
		int count = readInt();
		skipBytes(count);
	}
	
	@Override
	public byte[] readByteArray() throws Exception {
		int byteCount = readInt();
		return readBytes(byteCount);
	}

	@Override
	public int readInt() throws Exception {
		return reader.readInt();
	}

	@Override
	public float readFloat() throws Exception {
		return reader.readFloat();
	}

	@Override
	public boolean readBoolean() throws Exception {
		return reader.readBoolean();
	}

	@Override
	public String readString() throws Exception {
		return reader.readUTF();
	}

	@Override
	public long readLong() throws Exception {
		return reader.readLong();
	}

	@Override
	public short readShort() throws Exception {
		return reader.readShort();
	}

	@Override
	public byte[] readBytes(int count) throws Exception {
		byte[] data = new byte[count];
		reader.readFully(data);
		return data;
	}

	@Override
	public Vector3f readVec3() throws Exception {
		float x = readFloat();
		float y = readFloat();
		float z = readFloat();
		return new Vector3f(x, y, z);
	}

	@Override
	public void close() {
		try {
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Vector2f readVec2() throws Exception {
		float x = readFloat();
		float y = readFloat();
		return new Vector2f(x, y);
	}

	@Override
	public byte readByte() throws Exception {
		return reader.readByte();
	}

}
