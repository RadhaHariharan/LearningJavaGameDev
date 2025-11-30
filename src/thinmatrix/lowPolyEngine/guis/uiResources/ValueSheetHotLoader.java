package thinmatrix.lowPolyEngine.guis.uiResources;

import thinmatrix.lowPolyEngine.guis.layout.ValueSheet;
import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.fileWatcher.FileChangeWatcher;
import thinmatrix.toolbox.readWrite.tagFormat.DataObject;
import thinmatrix.toolbox.readWrite.tagFormat.tagReadWrite.TagReader;

import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ValueSheetHotLoader {

	private final FileChangeWatcher watcher;
	private final UiResources resources;

	private final Map<File, Set<ValueSheet>> loadedSheets = new HashMap<>();
	private boolean reloading = false;

	private ValueSheetHotLoader(FileChangeWatcher watcher, UiResources resources) {
		this.watcher = watcher;
		this.resources = resources;
	}

	public void register(File file, ValueSheet effect) {
		if(reloading)
			return;
		Set<ValueSheet> valueSheets = loadedSheets.get(file);
		if (valueSheets == null) {
			valueSheets = new HashSet<>();
			loadedSheets.put(file, valueSheets);
			watcher.registerFileToWatch(file);
		}
		valueSheets.add(effect);
	}

	public void update() {
		reloading = true;
		for (File changedFile : watcher.getChangedFiles()) {
			System.out.println("Value sheet file - Update detected: " + changedFile);
			Set<ValueSheet> valueSheets = loadedSheets.get(changedFile);
			reloadValues(changedFile, valueSheets);
		}
		reloading = false;
	}

	private void reloadValues(File changedFile, Set<ValueSheet> valueSheets){
		try(TagReader reader = TagReader.open(changedFile, resources.getStyle().getData())) {
			DataObject object = reader.readObject();
			for (ValueSheet valueSheet : valueSheets) {
				valueSheet.setDataObject(object);
			}
		}catch(Exception e){
			ErrorManager.createErrorLog("Value Sheet Load Fail", "The value sheet file " + changedFile.getName() + " could not be hot-loaded.", e);
		}
	}

	public static ValueSheetHotLoader init(UiResources resources) {
		FileChangeWatcher watcher = FileChangeWatcher.init();
		return new ValueSheetHotLoader(watcher, resources);
	}
}
