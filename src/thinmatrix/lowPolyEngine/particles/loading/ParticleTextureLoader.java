package thinmatrix.lowPolyEngine.particles.loading;

import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.lowPolyEngine.particles.ParticleTexture;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObjectReader;

import java.io.File;

public class ParticleTextureLoader {
	
	private static final String TEXTURE_NAME = "_texture.png";
	private static final String INFO_NAME = "_info.cba";
	
	public static ParticleTexture load(File folder) throws Exception{
		String name = folder.getName();
		Texture texture = loadTexture(new File(folder, name + TEXTURE_NAME));
		CbaObject info = loadInfo(new File(folder, name + INFO_NAME));
		return initParticleTexture(name, texture, info);
	}
	
	private static Texture loadTexture(File textureFile) throws Exception {
		return Texture.loadFromFile(textureFile).create();
	}
	
	private static CbaObject loadInfo(File infoFile)  throws Exception{
		try(CbaObjectReader reader = CbaObjectReader.open(infoFile)){
			return reader.readObject();
		}
	}
	
	private static ParticleTexture initParticleTexture(String id, Texture texture, CbaObject info) throws Exception {
		int numberOfRows = info.getInt("numberOfRows");
		return new ParticleTexture(Id.gen(id), texture, numberOfRows);
	}

}
