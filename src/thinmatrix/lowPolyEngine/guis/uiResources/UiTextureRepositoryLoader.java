package thinmatrix.lowPolyEngine.guis.uiResources;

import thinmatrix.lowPolyEngine.engineMain.master.EngineFiles;
import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.hashIds.SimpleHashRegistry;

import java.io.File;

class UiTextureRepositoryLoader {

	private static final float LOD_BIAS = -0.5f;
	
	private final SimpleHashRegistry<Texture> textures;

	public UiTextureRepositoryLoader(SimpleHashRegistry<Texture> textures) {
		this.textures = textures;
	}
	
	public void loadTextureFolders(File[] folders) {
		for(File folder : folders) {
			loadTextureFolder(folder);
		}
	}

	public void loadTextureFolder(File folder) {
		loadBasicTextureFolder(new File(folder, EngineFiles.UI_BASIC_TEXTURE));
		loadPixelPerfectTextureFolder(new File(folder, EngineFiles.UI_PIXEL_TEXTURE));
	}
	
	private void loadBasicTextureFolder(File textureFolder) {
		File[] files = textureFolder.listFiles();
		if(files == null)
			return;
		for(File file : files) {
			if(file.isDirectory()) {
				loadBasicTextureFolder(file);
				continue;
			}
			String id = file.getName().split("\\.")[0];
			textures.register(Id.gen(id), Texture.loadFromFile(file).lodBias(LOD_BIAS).noAnisotropicFiltering().clampEdges().create());
		}
	}
	
	private void loadPixelPerfectTextureFolder(File textureFolder) {
		File[] files = textureFolder.listFiles();
		if(files == null)
			return;
		for(File file : files) {
			if(file.isDirectory()) {
				loadPixelPerfectTextureFolder(file);
				continue;
			}
			Id id = Id.gen(file.getName().split("\\.")[0]);
			textures.register(id, Texture.loadFromFile(file).nearestFiltering().create());
		}
	}


}
