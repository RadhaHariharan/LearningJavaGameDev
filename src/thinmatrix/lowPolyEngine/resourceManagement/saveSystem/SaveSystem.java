package thinmatrix.lowPolyEngine.resourceManagement.saveSystem;

import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.version.Version;

import java.io.File;
import java.util.*;

public class SaveSystem {
	
	private static final String SAVE_FILT_EXT = ".dat";
	private static final String TEMP_FILE_ID = "TEMP";
	private static final String SAVE_FILE_ID = "SAVE";

	private static final int MAX_ID = 10000;
	
	protected final Version gameVersion;
	protected final File savesFolder;
	protected final int latestVersion;

	private final List<SaveGame> saves = new ArrayList<>();

	private SaveSystem(File savesFolder, int latestVersion, Version gameVersion) {
		this.savesFolder = savesFolder;
		this.latestVersion = latestVersion;
		this.gameVersion = gameVersion;
		loadSaveFiles();
	}

	/**
	 * @return A list of the saves in order of when they were last played (most recent first).
	 */
	public List<SaveGame> getListOfSaves() {
		List<SaveGame> savesClone = new ArrayList<>(saves);
		Collections.sort(savesClone);
		return savesClone;
	}
	
	public SaveGame getMostRecentSave() {
		return getListOfSaves().get(0);
	}
	
	public boolean hasSavesAvailable() {
		return !saves.isEmpty();
	}

	public SaveGame createNewSave(String name){
		int id = getNewId();
		SaveGame save = SaveGame.newSave(id, name, this);
		saves.add(save);
		return save;
	}
	
	public void deleteSave(SaveGame save) {
		saves.remove(save);
		save.delete();
	}
	
	private int getNewId() {
		int id;
		do {
			id = Maths.RAND.randInt(MAX_ID);
		}while(isIdTaken(id));
		return id;
	}

	private boolean isIdTaken(int id) {
		for(SaveGame save : saves) {
			if(save.id == id)
				return true;
		}
		return false;
	}

	private void loadSaveFiles() {
		if (!savesFolder.exists())
			createFolder();
		Collection<File> saveFiles = SaveFileFinder.getActiveFiles(savesFolder);
		initSaves(saveFiles);
	}

	private void createFolder() {
		boolean folderCreated = savesFolder.mkdir();
		if (!folderCreated) {
			ErrorManager.crashWithUserAlert("Save System Issue!",
					"The game has failed to create a folder for save files.", "No error message.");
		}
	}

	private void initSaves(Collection<File> files) {
		for (File file : files) {
			try {
				SaveGame save = SaveGame.load(file, this);
				saves.add(save);
			} catch (Exception e) {
				System.err.println("Failed to init save "+file.getName());
				ErrorManager.createErrorLog("Couldn't init the save file " + file.getName() + ". ", e);
			}
		}
	}
	
	//***************UTILS***************
	
	protected static String generateFileName(boolean temporary, int id, String saveName) {
		Calendar calendar = Calendar.getInstance();
		String name = saveName.replace(" ", "_");
		String date = calendar.get(Calendar.YEAR) + "-" + format2d(calendar.get(Calendar.MONTH)) + "-"
				+ format2d(calendar.get(Calendar.DAY_OF_MONTH));
		String time = format2d(calendar.get(Calendar.HOUR_OF_DAY)) + "-" + format2d(calendar.get(Calendar.MINUTE)) + "-"
				+ format2d(calendar.get(Calendar.SECOND));
		String prefix = temporary ? TEMP_FILE_ID : SAVE_FILE_ID;
		return id + "_" + prefix + "_" + date + "_" + time + "_" + name + SAVE_FILT_EXT;
	}
	
	private static String format2d(int n) {
		return String.format("%02d", n);
	}
	
	//***************INIT**************

	public static SaveSystem init(File savesFolder, int version, Version gameVersion) {
		SaveSystem saveSystem = new SaveSystem(savesFolder, version, gameVersion);
		return saveSystem;
	}
}
