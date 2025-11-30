package thinmatrix.lowPolyEngine.guis.text.loading;

import thinmatrix.lowPolyEngine.guis.text.basics.Text;
import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.fileUtils.FileUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class MetaDataLoader {

	private static final char QUOTE_CHAR = '^';
	private static final int QUOTE_REPLACE = (int) QUOTE_CHAR;
	private static final int QUOTE_ASCII = 34;
	private static final int SPACE_ASCII = 32;

	private static final int PAD_TOP = 0;
	private static final int PAD_LEFT = 1;
	private static final int PAD_BOTTOM = 2;
	private static final int PAD_RIGHT = 3;

	private static final int DESIRED_PADDING = 1;

	private static final String SPLITTER = " ";
	private static final String NUMBER_SEPARATOR = ",";

	private float scaleConvertion;
	private int[] padding;
	private int paddingWidth;
	private int paddingHeight;
	private int yAdjustment;
	private File textureFile;
	
	private float spaceWidth;

	private BufferedReader reader;
	private final Map<String, String> values = new HashMap<>();

	private final File metaFile;

	public MetaDataLoader(File metaDataFile) {
		this.metaFile = metaDataFile;
	}

	public TextGenerator loadMetaData() {
		openFile();
		loadPaddingData();
		loadLineSize();
		int imageWidth = getValueOfVariable("scaleW");
		loadTextureFileName();
		Map<Integer, Character> charData = loadCharacterData(imageWidth);
		close();
		return new TextGenerator(textureFile, new TextStructureGenerator(charData, spaceWidth), new TextMeshGenerator(spaceWidth));
	}

	/**
	 * Read in the next line and store the variable values.
	 * 
	 * @return {@code true} if the end of the file hasn't been reached.
	 */
	private boolean processNextLine() {
		values.clear();
		String line = null;
		try {
			line = reader.readLine();
		} catch (IOException e1) {
		}
		if (line == null) {
			return false;
		}
		for (String part : line.split(SPLITTER)) {
			String[] valuePairs = part.split("=");
			if (valuePairs.length == 2) {
				values.put(valuePairs[0], valuePairs[1].replaceAll("\"", ""));
			}
		}
		return true;
	}

	/**
	 * Gets the {@code int} value of the variable with a certain name on the current
	 * line.
	 * 
	 * @param variable - the name of the variable.
	 * @return The value of the variable.
	 */
	private int getValueOfVariable(String variable) {
		String value = values.get(variable);
		if(value == null)
			return 0;
		return Integer.parseInt(value);
	}

	/**
	 * Gets the array of ints associated with a variable on the current line.
	 * 
	 * @param variable - the name of the variable.
	 * @return The int array of values associated with the variable.
	 */
	private int[] getValuesOfVariable(String variable) {
		String[] numbers = values.get(variable).split(NUMBER_SEPARATOR);
		int[] actualValues = new int[numbers.length];
		for (int i = 0; i < actualValues.length; i++) {
			actualValues[i] = Integer.parseInt(numbers[i]);
		}
		return actualValues;
	}

	/**
	 * Closes the font file after finishing reading.
	 */
	private void close() {
		try {
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void openFile() {
		try {
			reader = FileUtils.getReader(metaFile);
		} catch (Exception e) {
			ErrorManager.crashWithUserAlert("Font Loading Error", "Couldn't load meta data for font.", e);
		}
	}

	private void loadPaddingData() {
		processNextLine();
		this.padding = getValuesOfVariable("padding");
		this.paddingWidth = padding[PAD_LEFT] + padding[PAD_RIGHT];
		this.paddingHeight = padding[PAD_TOP] + padding[PAD_BOTTOM];
	}

	private void loadLineSize() {
		processNextLine();
		int lineHeight = getValueOfVariable("lineHeight") - paddingHeight;
		this.scaleConvertion = Text.LINE_HEIGHT_PIXELS / (float)lineHeight;
		this.yAdjustment = getValueOfVariable("yAdjustment");//manually added, not part of normal BMFont. Moves all characters up or down in relation to line center
	}

	private void loadTextureFileName(){
		processNextLine();
		String texFileName = values.get("file");
		File parentFile = metaFile.getParentFile();
		this.textureFile = new File(parentFile, texFileName);
	}

	private Map<Integer, Character> loadCharacterData(int imageWidth) {
		processNextLine();
		int count = getValueOfVariable("count");
		Map<Integer, Character> charData = new HashMap<>();
		for(int i=0;i<count;i++){
			processNextLine();
			processNextCharacter(imageWidth, charData);
		}
		return charData;
	}
	
	private void processNextCharacter(int imageSize, Map<Integer, Character> charData) {
		Character c = loadCharacter(imageSize);
		if (c == null || c.id == QUOTE_REPLACE) {
			return;
		}
		if (c.id == QUOTE_ASCII) {
			charData.put(QUOTE_REPLACE, c);
		}
		charData.put(c.id, c);
	}

	private Character loadCharacter(int imageSize) {
		int id = getValueOfVariable("id");
		if (id == SPACE_ASCII) {
			this.spaceWidth = (getValueOfVariable("xadvance") - paddingWidth) * scaleConvertion;
			return null;
		}
		double xTex = ((double) getValueOfVariable("x") + (padding[PAD_LEFT] - DESIRED_PADDING)) / imageSize;
		double yTex = ((double) getValueOfVariable("y") + (padding[PAD_TOP] - DESIRED_PADDING)) / imageSize;
		int width = getValueOfVariable("width") - (paddingWidth - (2 * DESIRED_PADDING));
		int height = getValueOfVariable("height") - ((paddingHeight) - (2 * DESIRED_PADDING));
		double xTexSize = (double) width / imageSize;
		double yTexSize = (double) height / imageSize;
		
		double xOff = (getValueOfVariable("xoffset") + padding[PAD_LEFT] - DESIRED_PADDING) * scaleConvertion;
		double yOff = (getValueOfVariable("yoffset") + padding[PAD_TOP] - DESIRED_PADDING) * scaleConvertion;
		double quadWidth = width * scaleConvertion;
		double quadHeight = height * scaleConvertion;
		double xAdvance = (getValueOfVariable("xadvance") - paddingWidth) * scaleConvertion;
		double centerOffset = yAdjustment * scaleConvertion;
		return new Character(id, xTex, yTex, xTexSize, yTexSize, xOff, yOff-centerOffset, quadWidth, quadHeight, xAdvance);
	}

}
