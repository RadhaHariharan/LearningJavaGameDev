package thinmatrix.toolbox.readWrite.cbaFiles;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.LineSplitter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CbaObject {

	private static final String SEPARATOR = ";";

	private final Map<String, String> valueAttributes = new HashMap<>();
	private final Map<String, CbaObject> objectAttributes = new HashMap<>();
	private final Map<String, List<CbaObject>> arrayAttributes = new HashMap<>();
	private final Map<String, List<String>> bigStringArrayAttributes = new HashMap<>();

	public final String objectId;

	public CbaObject(String name) {
		this.objectId = name;
	}

	public void add(String name, String value) {
		valueAttributes.put(name, value);
	}

	public void add(String name, CbaObject value) {
		objectAttributes.put(name, value);
	}

	public void add(String name, List<CbaObject> value) {
		arrayAttributes.put(name, value);
	}

	public void addBigStringArray(String name, List<String> value) {
		bigStringArrayAttributes.put(name, value);
	}

	public CbaObject getObject(String name) throws Exception {
		CbaObject object = objectAttributes.get(name);
		if (object == null)
			throw new Exception();
		return object;
	}

	public CbaObject getObjectOrNull(String name) {
		return objectAttributes.get(name);
	}

	public List<CbaObject> getObjectArray(String name) throws Exception {
		List<CbaObject> array = arrayAttributes.get(name);
		if (array == null)
			throw new Exception();
		return array;
	}


	/**Gets an array of objects with the given name, or null if the attribute doesn't exist. No exception is thrown here.
	 * @param name The name of the array attribute
	 * @return The array of objects, or null if the array doesn't exist.
	 */
	public List<CbaObject> getObjectArrayOrNull(String name){
		return arrayAttributes.get(name);
	}

	public List<CbaObject> getObjectArrayEmptyIfNull(String name) throws Exception {
		List<CbaObject> array = arrayAttributes.get(name);
		if (array == null)
			return new ArrayList<>();
		return array;
	}

	public List<String> getBigStringArray(String name) throws Exception {
		List<String> array = bigStringArrayAttributes.get(name);
		if (array == null)
			throw new Exception();
		return array;
	}

	public String getString(String name) throws Exception {
		String value = valueAttributes.get(name);
		if (value == null)
			throw new Exception("No attribute in CBA object called \"" + name + "\".");
		return value;
	}

	public Id getId(String name) throws Exception{
		return Id.gen(getString(name));
	}

	public Id getIdOrNull(String name){
		String idString = getString(name, null);
		if (idString == null)
			return null;
		return Id.gen(idString);
	}

	public String getString(String name, String defaultValue) {
		String value = valueAttributes.get(name);
		if (value == null)
			return defaultValue;
		return value;
	}

	public Colour getColour(String name) throws Exception {
		String value = getString(name);
		if (value.startsWith("#")) {
			return Colour.hex(value);
		} else {
			return new Colour(getVector3f(name));
		}
	}

	public Colour getColour(String name, Colour defaultCol) {
		try {
			return getColour(name);
		} catch (Exception e) {
			return defaultCol == null ? null : new Colour(defaultCol);
		}
	}

	public int getInt(String name) throws Exception {
		String valueString = getString(name);
		return Integer.parseInt(valueString);
	}

	public int getInt(String name, int defaultValue) {
		try {
			return getInt(name);
		} catch (Exception e) {
			return defaultValue;
		}
	}

	public Vector3f getVector3f(String name, Vector3f defaultValue) {
		try {
			return getVector3f(name);
		} catch (Exception e) {
			return defaultValue;
		}
	}



	public Vector3f getVector3f(String name) throws Exception {
		String value = getString(name);
		LineSplitter splitter = new LineSplitter(value, SEPARATOR);
		float x = splitter.getNextFloat();
		float y = splitter.getNextFloat();
		float z = splitter.getNextFloat();
		return new Vector3f(x, y, z);
	}

	public Vector2f getVector2f(String name) throws Exception {
		String value = getString(name);
		LineSplitter splitter = new LineSplitter(value, SEPARATOR);
		float x = splitter.getNextFloat();
		float y = splitter.getNextFloat();
		return new Vector2f(x, y);
	}

	public Vector2f[] getVec2Array(String name) throws Exception {
		String value = getString(name);
		LineSplitter splitter = new LineSplitter(value, SEPARATOR);
		Vector2f[] array = new Vector2f[splitter.getDataCount() / 2];
		for (int i = 0; i < array.length; i++) {
			float x = splitter.getNextFloat();
			float y = splitter.getNextFloat();
			array[i] = new Vector2f(x, y);
		}
		return array;
	}

	public Vector3f[] getVec3Array(String name) throws Exception {
		String value = getString(name);
		LineSplitter splitter = new LineSplitter(value, SEPARATOR);
		Vector3f[] array = new Vector3f[splitter.getDataCount() / 3];
		for (int i = 0; i < array.length; i++) {
			float x = splitter.getNextFloat();
			float y = splitter.getNextFloat();
			float z = splitter.getNextFloat();
			array[i] = new Vector3f(x, y, z);
		}
		return array;
	}

	public Vector3f[] getVec3ArrayOrNull(String name) {
		try {
			return getVec3Array(name);
		} catch (Exception e) {
			return null;
		}
	}

	public String[] getStringArrayOrNull(String name) {
		String value = getString(name, null);
		if(value == null)
			return null;
		LineSplitter splitter = new LineSplitter(value, SEPARATOR);
		String[] array = new String[splitter.getDataCount()];
		for (int i = 0; i < array.length; i++) {
			array[i] = splitter.getNextString();
		}
		return array;
	}

	public String[] getStringArray(String name) throws Exception {
		String[] array = getStringArrayOrNull(name);
		if(array == null)
			throw new ProgramError("No attribute in CBA object called \"" + name + "\".");
		return array;
	}

	public int[] getIntArrayOrNull(String name) {
		try {
			return getIntArray(name);
		} catch (Exception e) {
			return null;
		}
	}

	public int[] getIntArray(String name) throws Exception {
		String value = getString(name);
		LineSplitter splitter = new LineSplitter(value, SEPARATOR);
		int[] array = new int[splitter.getDataCount()];
		for (int i = 0; i < array.length; i++) {
			array[i] = splitter.getNextInt();
		}
		return array;
	}

	/**Gets an array of integers. The word "null" is also valid, and will store a null object in the array.
	 * @param name The name of the attribute
	 * @return The array of integers.
	 * @throws Exception If an error occurs.
	 */
	public Integer[] getIntegerArray(String name) throws Exception{
		String value = getString(name);
		LineSplitter splitter = new LineSplitter(value, SEPARATOR);
		Integer[] array = new Integer[splitter.getDataCount()];
		for (int i = 0; i < array.length; i++) {
			String nextString = splitter.getNextString();
			if(nextString.equals("null")) {
				array[i] = null;
			}else {
				array[i] = Integer.parseInt(nextString);
			}
		}
		return array;
	}

	/**
	 * Gets an array of colours. The colour must be written as hex values - it won't work with rgb vectors. The word
	 * "null" is also valid, and will store a null object in the array.
	 *
	 * @param name The name of the attribute
	 * @return The array of colours.
	 * @throws Exception If the attribute doesn't exist or if the colours are not written as hex values.
	 */
	public Colour[] getHexColourArray(String name) throws Exception {
		String value = getString(name);
		LineSplitter splitter = new LineSplitter(value, SEPARATOR);
		Colour[] array = new Colour[splitter.getDataCount()];
		for (int i = 0; i < array.length; i++) {
			String nextString = splitter.getNextString();
			if(nextString.equals("null")) {
				array[i] = null;
			}else {
				array[i] = Colour.hex(nextString);
			}
		}
		return array;
	}

	public float[] getFloatArray(String name) throws Exception {
		String value = getString(name);
		LineSplitter splitter = new LineSplitter(value, SEPARATOR);
		float[] array = new float[splitter.getDataCount()];
		for (int i = 0; i < array.length; i++) {
			array[i] = splitter.getNextFloat();
		}
		return array;
	}

	public boolean getBoolean(String name) throws Exception {
		String value = getString(name);
		return value.equals("true");
	}

	public boolean getBoolean(String name, boolean defaultValue) throws Exception {
		try {
			return getBoolean(name);
		} catch (Exception e) {
			return defaultValue;
		}
	}

	public float getFloat(String name) throws Exception {
		String value = getString(name);
		return Float.parseFloat(value);
	}

	public float getFloat(String name, float defaultValue) {
		try {
			return getFloat(name);
		} catch (Exception e) {
			return defaultValue;
		}
	}

	public Float getObjectFloat(String name, Float defaultValue) {
		try {
			return getFloat(name);
		} catch (Exception e) {
			return defaultValue;
		}
	}
}
