package thinmatrix.lowPolyEngine.openglWrapper.textures;

import de.matthiasmann.twl.utils.PNGDecoder;
import de.matthiasmann.twl.utils.PNGDecoder.Format;
import org.lwjgl.opengl.GL13;
import thinmatrix.toolbox.byteWork.DataUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

public class TexData {
	
	protected final ByteBuffer data;
	protected final int width;
	protected final int height;
	public final int format;
	
	public TexData(ByteBuffer data, int width, int height) {
		this.data = data;
		this.width = width;
		this.height = height;
		this.format = GL13.GL_BGRA;
	}
	
	public void releaseMemory() {
		DataUtils.releaseBuffer(data);
	}

	public static TexData decode(File file) throws Exception{
		InputStream inputStream = new FileInputStream(file);
		PNGDecoder decoder = new PNGDecoder(inputStream);
		int width = decoder.getWidth();
		int height = decoder.getHeight();
		ByteBuffer buffer = DataUtils.createDirectByteBuffer(4 * width * height);
		decoder.decode(buffer, width * 4, Format.BGRA);
		buffer.flip();
		inputStream.close();
		return new TexData(buffer, width, height);
	}
	
	public static TexData[] decodeMany(File[] files) throws Exception {
		TexData[] allTexData = new TexData[files.length];
		for(int i=0;i<allTexData.length;i++) {
			allTexData[i] = decode(files[i]);
		}
		return allTexData;
	}
	

}
