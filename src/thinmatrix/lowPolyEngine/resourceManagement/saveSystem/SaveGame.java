package thinmatrix.lowPolyEngine.resourceManagement.saveSystem;

import thinmatrix.toolbox.readWrite.binary.BinaryReader;

import java.io.File;

public class SaveGame implements Comparable<SaveGame> {

	private final SaveSystem saveSystem;

	public final int id;
	public final MetaData metaData;

	private File currentFile = null;

	private SaveGame(int id, MetaData metaData, File file, SaveSystem saveSystem) {
		this.id = id;
		this.metaData = metaData;
		this.currentFile = file;
		this.saveSystem = saveSystem;
	}

	public byte[] loadGameData() throws Exception {
		BinaryReader reader = new BinaryReader(currentFile);
		reader.skipByteArray();// skip meta data
		byte[] gameData = reader.readByteArray();
		reader.close();
		return gameData;
	}

	public void save(byte[] gameData) throws Exception {
		metaData.updateInfo(saveSystem.latestVersion);
		this.currentFile =  SavingProcess.save(this, gameData, saveSystem.savesFolder);
	}

	@Override
	public String toString() {
		String name = "Slot " + id;
		if (currentFile != null)
			name += ": " + currentFile.getPath();
		return name;
	}

	@Override
	public int compareTo(SaveGame o) {
		return o.metaData.getLastPlayed().compareTo(metaData.getLastPlayed());
	}

	protected void delete() {
		File[] saves = saveSystem.savesFolder.listFiles((dir, name) -> name.startsWith(id + "_"));
		for (File file : saves) {
			try {
				file.delete();
			} catch (Exception e) {
				System.err.println("Issue deleting save file: "+file.getPath());
				e.printStackTrace();
			}
		}
	}

	// ********INIT***************

	protected static SaveGame newSave(int id, String name, SaveSystem saveSystem) {
		MetaData metaData = MetaData.init(saveSystem.latestVersion, name, saveSystem.gameVersion);
		return new SaveGame(id, metaData, null, saveSystem);
	}

	protected static SaveGame load(File file, SaveSystem saveSystem) throws Exception {
		int slotId = getIdFromFileName(file.getName());
		MetaData metaData = loadMetaData(file);
		return new SaveGame(slotId, metaData, file, saveSystem);
	}

	private static int getIdFromFileName(String name) {
		String idPart = name.split("_")[0];
		return Integer.parseInt(idPart);
	}

	private static MetaData loadMetaData(File file) throws Exception {
		BinaryReader reader = new BinaryReader(file);
		byte[] metaDataBytes = reader.readByteArray();
		reader.close();
		return MetaData.deserialize(metaDataBytes);
	}

}
