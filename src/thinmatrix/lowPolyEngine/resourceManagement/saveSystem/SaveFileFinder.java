package thinmatrix.lowPolyEngine.resourceManagement.saveSystem;

import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class SaveFileFinder {
	
	private static final String VALID_FILE_REGEX = "\\d+_SAVE_.*";

	public static Collection<File> getActiveFiles(File savesFolder){
		File[] allSaveFiles = getAllSaveFiles(savesFolder);
		Map<Integer, File> activeSaves = getActiveSaveFiles(allSaveFiles);
		return activeSaves.values();
	}
	
	private static File[] getAllSaveFiles(File savesFolder){
		return savesFolder.listFiles((dir, name) -> {
			return name.matches(VALID_FILE_REGEX);
		});
	}
	
	private static Map<Integer, File> getActiveSaveFiles(File[] allSaveFiles){
		Map<Integer, File> activeSaves = new HashMap<>();
		for(File file : allSaveFiles) {
			checkIfActiveFile(file, activeSaves);
		}
		return activeSaves;
	}
	
	private static void checkIfActiveFile(File file, Map<Integer, File> activeSaves) {
		int id = getIdFromFileName(file.getName());
		File currentFile = activeSaves.get(id);
		if(currentFile == null || currentFile.compareTo(file) < 0) {
			activeSaves.put(id, file);
		}
	}

	private static int getIdFromFileName(String name) {
		String idPart = name.split("_")[0];
		return Integer.parseInt(idPart);
	}
}
