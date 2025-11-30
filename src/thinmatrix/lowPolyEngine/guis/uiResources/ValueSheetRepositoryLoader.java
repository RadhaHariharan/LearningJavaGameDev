package thinmatrix.lowPolyEngine.guis.uiResources;

import thinmatrix.lowPolyEngine.guis.layout.ValueSheet;
import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.hashIds.HashRegistry;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.tagFormat.tagReadWrite.TagReader;

import java.io.File;

public class ValueSheetRepositoryLoader {

	private final UiResources resources;
	private final HashRegistry<ValueSheet> repository;
	private final ValueSheetHotLoader hotLoader;

	public ValueSheetRepositoryLoader(UiResources resources, boolean enableHotloading) {
		this.resources = resources;
		this.repository = resources.getValueSheetRepository();
		this.hotLoader = enableHotloading ? ValueSheetHotLoader.init(resources) : null;
	}

	public void updateHotLoader() {
		if(hotLoader != null) {
			hotLoader.update();
		}
	}

	public void loadValueSheetsFolder(File folder) {
		File[] files = folder.listFiles();
		if(files == null) {
			ErrorManager.createErrorLog("Value Sheet Folder Error", "The value sheet folder " + folder.getName() + " could not be opened.");
			return;
		}
		for(File valueSheetFile : files) {
			ValueSheet valueSheet = loadValueSheet(valueSheetFile);
			if(valueSheet != null) {
				repository.register(valueSheet);
				if(hotLoader != null) {
					hotLoader.register(valueSheetFile, valueSheet);
				}
			}
		}
	}

	private ValueSheet loadValueSheet(File valueSheetFile) {
		try(TagReader reader = TagReader.open(valueSheetFile, resources.getStyle().getData())) {
			Id id = Id.gen(FileUtils.getNameNoExt(valueSheetFile));//TODO need namespace for modding
			return new ValueSheet(id, reader.readObject(), hotLoader != null);
		}catch(Exception e){
			ErrorManager.createErrorLog("Value Sheet Load Fail", "The value sheet file " + valueSheetFile.getName() + " could not be loaded.", e);
			return null;
		}

	}
}
