package thinmatrix.lowPolyEngine.resourceManagement.languageSystem;

import thinmatrix.lowPolyEngine.engineMain.master.EngineFiles;
import thinmatrix.lowPolyEngine.engineMain.master.EngineMod;
import thinmatrix.toolbox.hashIds.Id;

import java.io.File;
import java.util.Locale;

public class GameText {
	
	private static final Locale FALLBACK_LOCALE = Locale.forLanguageTag("en");
	private static final String FILE_EXT = ".csv";
	
	private static LangRepository langRepository;
	
	public static void init(Locale currentLocale, EngineMod[] mods) {
		LangRepositoryLoader loader = new LangRepositoryLoader();
		for(EngineMod mod : mods) {
			File langFolder = EngineFiles.getLangFolder(mod);
			if(!langFolder.exists()) {
				System.err.println("No lang folder found for: "+mod.getNamespace());
				continue;
			}
			loader.load(mod.getNamespace(), new File(langFolder, FALLBACK_LOCALE.getLanguage()+FILE_EXT));
			if(!currentLocale.equals(FALLBACK_LOCALE)) {
				loader.load(mod.getNamespace(), new File(langFolder, currentLocale.getLanguage()+FILE_EXT));
			}
		}
		langRepository = loader.getRepository();
	}
	
	public static String get(String id) {
		if(id == null)
			return null;
		return langRepository.getString(Id.gen(id.toLowerCase()));
	}
	
	public static String get(int id) {//TEMP while switching over
		return get(Integer.toString(id));
	}
	
	public static ComplexString getComplex(String id) {
		return langRepository.getComplexString(Id.gen(id.toLowerCase()));
	}

}
