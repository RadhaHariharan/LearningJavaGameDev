package thinmatrix.toolbox.modelFormats.smoothPoly.importers;

import java.util.HashMap;
import java.util.Map;

/**
 * Extra data attributes associated with a model or material, usually extracted from the "name" string of the object.
 */
public class AttributeData {

	private final Map<String, String> attributes = new HashMap<>();

	public void addAttribute(String key, String value) {
		attributes.put(key, value);
	}

	public String getString(String key) {
		return attributes.get(key);
	}

	public String getString(String key, String defaultString) {
		String value = attributes.get(key);
		return value == null ? defaultString : value;
	}

	public int getInt(String key, int defaultInt) {
		try {
			return Integer.parseInt(attributes.get(key));
		}catch(Exception e){
			return defaultInt;
		}
	}

	public boolean getBoolean(String key, boolean defaultBoolean) {
		try {
			return Boolean.parseBoolean(attributes.get(key));
		}catch(Exception e){
			return defaultBoolean;
		}
	}

	public float getFloat(String key, float defaultFloat) {
		try {
			return Float.parseFloat(attributes.get(key));
		}catch(Exception e){
			return defaultFloat;
		}
	}


}
