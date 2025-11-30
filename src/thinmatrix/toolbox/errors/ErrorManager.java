package thinmatrix.toolbox.errors;

import thinmatrix.lowPolyEngine.engineMain.master.EngineFiles;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.math3d.Maths;

import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread.UncaughtExceptionHandler;

public class ErrorManager {

	public static final String STANDARD_TITLE = "Error!";
	public static final String STANDARD_MESSAGE = "An error has caused the program to crash. Please email the dev at thinmatrix@gmail.com and copy-paste the error message below:";

	private static File logFolder = new File(EngineFiles.ROOT_FOLDER, "DefaultErrorLogs");
	
	public static void init(File folder) {
		logFolder = folder;
		Thread.setDefaultUncaughtExceptionHandler(new UncaughtExceptionHandler() {

			@Override
			public void uncaughtException(Thread t, Throwable e) {
				crashWithUserAlert(e);
			}
		});
	}

	/**Crashes the game with a user alert. Uses the standard title and message. Also creates a log file.
	 * @param error The error that caused the crash.
	 */
	public static void crashWithUserAlert(Throwable error) {
		crashWithUserAlert(STANDARD_TITLE, STANDARD_MESSAGE, error);
	}

	/**Crashes the game and notifies the user, as well as creating a log file.
	 * @param title The title of the pop-up and also appears in the name of the log file.
	 * @param message A user-friendly message to display in the pop-up, explaining the error and possible fixes. Doesn't appear in the log file.
	 * @param error The error that caused the crash. The stack trace will be printed to the log file and shown in the pop-up.
	 */
	public static void crashWithUserAlert(String title, String message, Throwable error) {
		crashWithUserAlert(title, message, errorToString(error));
	}

	/**
	 * Crashes the game and notifies the user, as well as creating a log file.
	 * @param title The title of the pop-up and also appears in the name of the log file.
	 * @param message A user-friendly message to display in the pop-up, explaining the error and possible fixes. Doesn't appear in the log file.
	 * @param error Stack trace of the error that caused the crash. The user is asked to copy and paste this message.
	 */
	public static void crashWithUserAlert(String title, String message, String error) {
		ErrorPopUp.showPopUp(title, message, error);
		createErrorLog(title, error);
		try {
			/*
			 * Must be a better way of doing this. Basically I want the main
			 * thread to stop here seeing as a serious error has occurred. I
			 * would do System.exit(0) but that kills the pop-up as well. How do
			 * I stop the main thread without killing the pop-up thread?
			 */
			Thread.sleep(100000000);
		} catch (Exception e) {
		}
	}

	/**
	 * Creates an error log.
	 * @param name The name of the log file. This will be appended with the current date and time.
	 * @param error The error that caused the crash. The stack trace will be printed to the log file.
	 */
	public static void createErrorLog(String name, Throwable error) {
		//error.printStackTrace();
		createErrorLog(name, errorToString(error));
	}

	/**
	 * Creates an error log (and prints the error to the console).
	 * @param name The name of the log file. This will be appended with the current date and time.
	 * @param description An explanation of the error, to be printed at the start of the log file.
	 * @param error The error that caused the crash. The stack trace will be printed to the log file.
	 */
	public static void createErrorLog(String name, String description, Throwable error) {
		createErrorLog(name, description + System.lineSeparator() + errorToString(error));
	}

	/**
	 * Creates an error log.
	 * @param errorType The name of the log file. This will be appended with the current date and time.
	 * @param errorMessage The error message that will be printed in the log file.
	 */
	public static void createErrorLog(String errorType, String errorMessage) {
		try {
			System.err.println(errorMessage);
			File textFile = createErrorLogFile(errorType);
			writeErrorLog(textFile, errorType, errorMessage);
		} catch (Exception e) {
			System.err.println("Failed to create error log.");
			e.printStackTrace();
		}
	}

	public static String errorToString(Throwable error) {
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		error.printStackTrace(pw);
		return sw.toString();
	}
	
	private static File createErrorLogFile(String errorType) throws Exception{
		String name = errorType.replaceAll("[^a-zA-Z0-9]", "");
		File textFile = new File(logFolder, FileUtils.generateTimeStampString() + " "+name+"_"+Maths.RAND.randInt(9999) + ".txt");
		if (!logFolder.exists()) {
			logFolder.mkdir();
		}
		textFile.createNewFile();
		return textFile;
	}
	
	private static void writeErrorLog(File textFile, String name, String errorMessage) throws Exception{
		PrintWriter printWriter = new PrintWriter(textFile);
		printWriter.println(name);
		printWriter.println(errorMessage);
		printWriter.close();
	}

}
