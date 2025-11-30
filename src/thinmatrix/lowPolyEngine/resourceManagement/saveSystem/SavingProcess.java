package thinmatrix.lowPolyEngine.resourceManagement.saveSystem;

import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.readWrite.binary.BinaryWriter;

import java.io.File;

/**
 * The process of saving data to a SaveGame. Handles the lowest level part of
 * the save process - dealing with the actual files.
 */
public class SavingProcess {

	private static final int RENAME_RETRIES = 3;
	private static final int RENAME_RETRY_PAUSE = 50;

	public static File save(SaveGame save, byte[] gameData, File savesFolder) throws Exception {
		File newFile = saveToNewFile(save, gameData, savesFolder);
		deleteAllOtherFiles(save, newFile, savesFolder);
		return newFile;
	}

	private static File saveToNewFile(SaveGame save, byte[] data, File savesFolder) throws Exception {
		File tempFile = null;
		try {
			tempFile = createTempFile(save, savesFolder);
			writeDataToFile(tempFile, save, data);
		} catch (Exception e) {
			deleteTempFile(tempFile);
			throw e;
		}
		return makeCurrentSaveFile(tempFile, save, savesFolder);
	}

	private static void writeDataToFile(File tempFile, SaveGame save, byte[] gameData) throws Exception {
		BinaryWriter writer = null;
		try {
			writer = new BinaryWriter(tempFile);
			writer.writeByteArray(save.metaData.toByteData());
			writer.writeByteArray(gameData);
		} finally {
			try {
				if (writer != null)
					writer.close();
			} catch (Exception e) {
			}
		}
	}

	private static void deleteAllOtherFiles(SaveGame save, File newFile, File savesFolder) {
		File[] saves = getSaveFiles(save.id, savesFolder);
		for (File file : saves) {
			if (file.equals(newFile))
				continue;
			try {
				file.delete();
			} catch (Exception e) {
				// oh well
			}
		}
	}

	private static File createTempFile(SaveGame save, File savesFolder) throws Exception {
		File temporaryFile = getFile(true, save.id, save.metaData.getName(), savesFolder);
		boolean created = temporaryFile.createNewFile();
		if (!created)
			throw new Exception();
		return temporaryFile;
	}

	private static File makeCurrentSaveFile(File tempSave, SaveGame save, File savesFolder) throws Exception {
		File currentSaveFile = getFile(false, save.id, save.metaData.getName(), savesFolder);
		renameFile(tempSave, currentSaveFile);
		return currentSaveFile;
	}

	private static void renameFile(File tempSave, File currentSaveFile) throws Exception {
		int count = 0;
		while (true) {
			try {
				FileUtils.renameFile(tempSave, currentSaveFile);
				return;
			} catch (Exception e) {
				if (count++ >= RENAME_RETRIES)
					throw e;
				System.err.println("Retrying save file renaming...");
				Thread.sleep(RENAME_RETRY_PAUSE);
			}
		}
	}

	private static void deleteTempFile(File tempFile) {
		if (tempFile == null)
			return;
		try {
			tempFile.delete();
		} catch (Exception e) {
			e.printStackTrace();
			// Oh well
		}
	}

	private static File getFile(boolean temporary, int id, String saveName, File savesFolder) {
		String fileName = SaveSystem.generateFileName(temporary, id, saveName);
		return new File(savesFolder, fileName);
	}

	private static File[] getSaveFiles(int id, File savesFolder) {
		return savesFolder.listFiles((dir, name) -> {
			return name.startsWith(id + "_");
		});
	}

}
