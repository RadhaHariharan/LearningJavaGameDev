package thinmatrix.toolbox.fileUtils;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Calendar;

public class FileUtils {

	public static final String SEPARATOR = ";";
	public static final String FILE_SEPARATOR = "/";
	public static final int TRUE = 1;
	public static final int FALSE = 0;

	public static boolean readBoolean(String value) {
		int boolValue = Integer.parseInt(value);
		return boolValue == TRUE;
	}

	public static String getNameNoExt(File file){
		return file.getName().split("\\.")[0];
	}

	public static int booleanToInt(boolean bool) {
		return bool ? TRUE : FALSE;
	}

	public static MyFile getClassLocationFile(Class<?> theClass) {
		String name = theClass.getPackage().getName();
		String fileName = name.replaceAll("\\.", "/");
		return new MyFile(fileName);
	}

	/**Deletes a file, if it exists. If the file is a folder, it deletes all the contents as well.
	 * @param file - The file to delete.
	 */
	public static void deleteFile(File file) {
		if (!file.exists()) {
			return;
		}
		if (file.isDirectory()) {
			for (File innerFile : file.listFiles()) {
				deleteFile(innerFile);
			}
		}
		file.delete();
	}

	public static DataOutputStream openOutputStream(File file) throws FileNotFoundException {
		return new DataOutputStream(new FileOutputStream(file));
	}

	public static DataInputStream openInputStream(File file) throws FileNotFoundException {
		return new DataInputStream(new FileInputStream(file));
	}

	public static void renameFile(File original, File newName) throws IOException {
		Files.move(original.toPath(), newName.toPath(), StandardCopyOption.REPLACE_EXISTING);
	}

	public static BufferedReader getReader(File file) throws FileNotFoundException {
		return new BufferedReader(new FileReader(file));
	}

	public static BufferedReader getReader(File file, Charset charset) throws FileNotFoundException {
		FileInputStream fis = new FileInputStream(file);
		InputStreamReader isr = new InputStreamReader(fis, charset);
		return new BufferedReader(isr);
	}

	/**
	 * @param testFile - a file that is known to exist in the root folder, allowing the code to test that the correct folder is found.
	 * @return The root folder of the game, where the resources are located.
	 */
	public static File getRootFolder(String testFile) {
		return RootFolderFinder.getRootFolder(testFile);

	}

	public static String generateTimeStampString() {
		Calendar calendar = Calendar.getInstance();
		String date = calendar.get(Calendar.YEAR) + "-" + format2d(calendar.get(Calendar.MONTH)) + "-"
				+ format2d(calendar.get(Calendar.DAY_OF_MONTH));
		String time = format2d(calendar.get(Calendar.HOUR_OF_DAY)) + "-" + format2d(calendar.get(Calendar.MINUTE)) + "-"
				+ format2d(calendar.get(Calendar.SECOND));
		return date + "_" + time;
	}

	private static String format2d(int n) {
		return String.format("%02d", n);
	}

}
