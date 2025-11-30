package thinmatrix.lowPolyEngine.guis.uiResources;

import thinmatrix.lowPolyEngine.engineMain.master.EngineFiles;
import thinmatrix.lowPolyEngine.guis.text.basics.Font;
import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.toolbox.hashIds.HashRegistry;
import thinmatrix.toolbox.hashIds.SimpleHashRegistry;

public class UiResourceManager {

	private final UiResources resources;

	private final ValueSheetRepositoryLoader valueSheetLoader;

	public UiResourceManager(UiResources resources, boolean enableHotloading){
		this.resources = resources;
		this.valueSheetLoader = new ValueSheetRepositoryLoader(resources, enableHotloading);
	}

	public void loadResourceRepository(UiStyleConfigs styleConfigs){//would be a load mod UI method, taking in mod root
		loadFonts(resources.getFontRepository());
		loadTextures(resources.getTextureRepository());
		resources.setStyle(new UiStyle(styleConfigs));
		loadValueSheets();
	}

	public void update(){
		valueSheetLoader.updateHotLoader();
	}

	private void loadFonts(HashRegistry<Font> fontRepository){
		//TODO mod support, each mod can provide its own font folder
		FontRepositoryLoader fontLoader = new FontRepositoryLoader(fontRepository);
		fontLoader.loadFontsFolder(EngineFiles.FONT_FOLDER);
	}

	private void loadTextures(SimpleHashRegistry<Texture> textureRepository){
		//TODO mod support, each mod can provide its own texture folder
		UiTextureRepositoryLoader textureLoader = new UiTextureRepositoryLoader(textureRepository);
		textureLoader.loadTextureFolder(EngineFiles.GUI_FOLDER);
		//for (Mod mod : mods){
			//textureLoader.loadTextureFolder(mod.resources.getUiTextureFolder());
		//}
	}

	private void loadValueSheets(){
		valueSheetLoader.loadValueSheetsFolder(EngineFiles.VALUE_SHEETS_FOLDER);

	}

}
