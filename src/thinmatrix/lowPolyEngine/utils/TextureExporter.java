package thinmatrix.lowPolyEngine.utils;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.toolbox.byteWork.DataUtils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

public class TextureExporter {

	public static void exportTexture(Texture texture, File outputFile){
		ByteBuffer imageData = getImageData(texture);
		BufferedImage image = createBufferedImage(imageData, texture.getWidth(), texture.getHeight());
		saveImage(image, outputFile);
		DataUtils.releaseBuffer(imageData);
	}


	private static void saveImage(BufferedImage image, File outputFile) {
		try {
			File parentFolder = outputFile.getParentFile();
			if (!parentFolder.exists()) {
				parentFolder.mkdirs();
			}
			ImageIO.write(image, "PNG", outputFile);
		} catch (IOException e) {
			System.err.println("Failed to save FBO image: " + outputFile.getAbsolutePath());
			e.printStackTrace();
		}
	}

	private static BufferedImage createBufferedImage(ByteBuffer imageData, int width, int height) {
		BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
		for (int x = 0; x < width; x++) {
			for (int y = 0; y < height; y++) {
				int i = (x + (width * y)) * 4;
				int r = imageData.get(i) & 0xFF;
				int g = imageData.get(i + 1) & 0xFF;
				int b = imageData.get(i + 2) & 0xFF;
				int a = imageData.get(i + 3) & 0xFF;
				image.setRGB(x, y, (a << 24) | (r << 16) | (g << 8) | b);
			}
		}
		return image;
	}

	private static ByteBuffer getImageData(Texture texture) {
		ByteBuffer buffer = DataUtils.createDirectByteBuffer(texture.getWidth() * texture.getHeight() * 4);
		texture.bind();
		GL11.glGetTexImage(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buffer);
		return buffer;
	}

}
