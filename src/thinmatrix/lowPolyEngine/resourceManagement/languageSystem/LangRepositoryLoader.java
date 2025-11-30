package thinmatrix.lowPolyEngine.resourceManagement.languageSystem;

import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.csvSimplified.CsvReader;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;

/**
 * Extracts the strings from provided lang files and uses them to build the
 * string repository.
 *
 */
class LangRepositoryLoader {

	private final Map<Id, String> strings = new HashMap<>();

	LangRepository getRepository() {
		return new LangRepository(strings);
	}

	/**
	 * Loads all the strings from a lang file into the repository that is being
	 * built. Overwrites any strings already in the repository. If the lang file
	 * isn't found, an little error message is printed to the console. If there is
	 * an issue with the file which means it can't be read, an error log is created.
	 * 
	 * @param namespace The namespace/mod ID of the lang file.
	 * @param langFile  The lang file to read from.
	 * 
	 */
	void load(String namespace, File langFile) {
		Map<Id, String> langFileStrings = new HashMap<>();
		try (CsvReader reader = CsvReader.open(langFile)) {
			while (reader.nextLine() != null) {
				storeNextString(reader, namespace, langFileStrings);
			}
			strings.putAll(langFileStrings);
		} catch (FileNotFoundException e) {
			System.err.println("Lang file not found: " + langFile);
		} catch (Exception e) {
			ErrorManager.createErrorLog("Lang File Load Error", e);
		}
	}

	private void storeNextString(CsvReader reader, String namespace, Map<Id, String> langFileStrings) {
		Id id = Id.gen(namespace.toLowerCase(), reader.readString().toLowerCase());
		String text = reader.readString();
		String previousString = langFileStrings.put(id, text);
		if (previousString != null) {
			System.err.println("Duplicate text ID: " + id);
		}
	}

}
