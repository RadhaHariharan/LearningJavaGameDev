package thinmatrix.lowPolyEngine.engineMain.master;

import thinmatrix.toolbox.fileUtils.FileUtils;

import java.io.File;

public class EngineFiles {

	public static final String RES_FOLDER_NAME = "res";
	public static final File ROOT_FOLDER = FileUtils.getRootFolder(RES_FOLDER_NAME);
	public static final File RES_FOLDER = new File(ROOT_FOLDER, RES_FOLDER_NAME);
	public static final File ERROR_FOLDER = new File(ROOT_FOLDER, "ErrorLogsTM");
	
	public static final File GUI_FOLDER = new File(RES_FOLDER, "GUIs");
	public static final File VALUE_SHEETS_FOLDER = new File(GUI_FOLDER, "valueSheets");
	public static final File SOUND_FOLDER = new File(RES_FOLDER, "sounds");
	public static final File FONT_FOLDER = new File(RES_FOLDER, "fonts");
	public static final File DEFAULT_FONT_ATLAS = new File(FONT_FOLDER, "default.png");
	public static final File DEFAULT_FONT_META = new File(FONT_FOLDER, "default.fnt");
	public static final File ICON_FOLDER = new File(RES_FOLDER, "windowIcon");
	public static final File LANG_FILE = new File(RES_FOLDER, "languageFile.csv");
	public static final File MODS_FOLDER =  new File(ROOT_FOLDER, "mods");
	public static final File SPLASH_SCREEN_FOLDER = new File(RES_FOLDER, "Splash Screen");
	
	public static final String UI_BASIC_TEXTURE = "basic";
	public static final String UI_PIXEL_TEXTURE = "pixelPerfect";
	public static final String LANG_FOLDER = RES_FOLDER_NAME + FileUtils.FILE_SEPARATOR + "lang";
	
	public static File getLangFolder(EngineMod mod) {
		return new File(mod.getRootFolder(), LANG_FOLDER);
	}

}
