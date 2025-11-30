package thinmatrix.lowPolyEngine.guis.uiResources;

import thinmatrix.lowPolyEngine.guis.text.basics.Font;
import thinmatrix.lowPolyEngine.guis.text.loading.FontLoader;
import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.hashIds.HashRegistry;

import java.io.File;

class FontRepositoryLoader {

	private final HashRegistry<Font> repository;

	public FontRepositoryLoader(HashRegistry<Font> repository) {
		this.repository = repository;
	}
	
	public void loadFontFolders(File[] folders) {
		for(File folder : folders) {
			loadFontsFolder(folder);
		}
	}

	public void loadFontsFolder(File folder){
		File[] files = folder.listFiles();
		if(files == null){
			ErrorManager.createErrorLog("Font Folder Error", "The font folder " + folder.getName() + " could not be opened.");
			return;
		}
		for(File fontFile : files){
			if(!isFontFile(fontFile))
				continue;
			try {
				Font font = FontLoader.load(fontFile);
				repository.register(font);
			}catch(Exception e){
				ErrorManager.createErrorLog("Font Load Fail", "The font file " + fontFile.getName() + " could not be loaded.", e);
			}
		}
	}

	private static boolean isFontFile(File file){
		return file.getName().endsWith(".fnt");
	}

}
