package thinmatrix.lowPolyEngine.guis.text.loading;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class TextStructureGenerator {
	
	private static final int SPACE_ASCII = 32;
	
	private final Map<Integer, Character> metaData;
	private final float spaceWidth;//font size 1, in pixels
	
	private List<Line> lines;
	private Line currentLine;
	private Word currentWord;
	
	public TextStructureGenerator(Map<Integer, Character> metaData, float spaceWidth) {
		this.metaData = metaData;
		this.spaceWidth = spaceWidth;
	}
	
	public List<Line> createStructure(String text, float fontSize, float maxLineLength, boolean singleLine){
		char[] chars = text.toCharArray();
		initStructure(fontSize, maxLineLength, singleLine);
		for(char c : chars) {
			processChar(c, fontSize, maxLineLength, singleLine);
		}
		completeStructure(fontSize, maxLineLength, singleLine);
		return lines;
	}

	private void initStructure(float fontSize, float maxLineLength, boolean singleLine) {
		this.lines = new ArrayList<>();
		this.currentLine = new Line(spaceWidth, fontSize, maxLineLength, singleLine);
		this.currentWord = new Word(fontSize);
	}
	
	private void processChar(char c, float fontSize, float maxLineLength, boolean singleLine) {
		int ascii = (int) c;
		if (ascii == SPACE_ASCII) {
			moveToNextWord(fontSize, maxLineLength, singleLine);
		}else {
			addCharToWord(ascii);
		}
	}
	
	private void moveToNextWord(float fontSize, float maxLineLength, boolean singleLine) {
		boolean added = currentLine.attemptToAddWord(currentWord);
		if (!added) {
			lines.add(currentLine);
			currentLine = new Line(spaceWidth, fontSize, maxLineLength, singleLine);
			currentLine.attemptToAddWord(currentWord);
		}
		currentWord = new Word(fontSize);
	}
	
	private void addCharToWord(int ascii) {
		Character character = metaData.get(ascii);
		if (character != null) {
			currentWord.addCharacter(character);
		}else{
			System.err.println("ERROR CHAR: " + ascii);
		}
	}
	
	private void completeStructure(float fontSize, float maxLineLength, boolean singleLine) {
		moveToNextWord(fontSize, maxLineLength, singleLine);
		lines.add(currentLine);
	}

	
}
