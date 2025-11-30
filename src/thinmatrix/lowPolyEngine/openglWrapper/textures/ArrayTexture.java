package thinmatrix.lowPolyEngine.openglWrapper.textures;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL30;
import thinmatrix.lowPolyEngine.resourceManagement.requestProcessing.BackgroundLoader;

import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;

public class ArrayTexture extends Texture{

	private int arrayCount;

	protected ArrayTexture() {
		super(GL30.GL_TEXTURE_2D_ARRAY);
	}

	public int getArrayCount(){
		return arrayCount;
	}

	public void storeImageData(TexData[] texData) {
		this.arrayCount = texData.length;
		GL11.glPixelStorei(GL11.GL_UNPACK_ALIGNMENT, 1);
		GL13.glTexImage3D(GL30.GL_TEXTURE_2D_ARRAY, 0, GL11.GL_RGBA8, texData[0].width, texData[0].height, texData.length, 0, texData[0].format, GL11.GL_UNSIGNED_BYTE, (ByteBuffer)null);
		for(int i=0;i<texData.length;i++) {
			GL13.glTexSubImage3D(GL30.GL_TEXTURE_2D_ARRAY, 0, 0, 0, i, texData[i].width, texData[i].height, 1, texData[i].format, GL11.GL_UNSIGNED_BYTE, texData[i].data);
		}
	}

	//****************************************INIT****************************************

	public static ArrayTexture fromFiles(File... images) throws Exception {
		TexData[] data = TexData.decodeMany(images);
		return newArrayTexture(data);
	}
	
	public static ArrayTexture newArrayTexture(TexData[] data){
		ArrayTexture emptyTexture = new ArrayTexture();
		BackgroundLoader.addOpenGlRequest(()->initTexture(emptyTexture, data));
		return emptyTexture;
	}
	
	public static ArrayTexture newArrayTexture(List<TexData> data) {
		return newArrayTexture(data.toArray(new TexData[data.size()]));
	}

	public static void initTexture(ArrayTexture texture, TexData[] texData) {
		texture.init();
		texture.storeImageData(texData);
		texture.setMipmapParams(true, true, 0);
		texture.setClampedEdges(false);
	}
	
}
