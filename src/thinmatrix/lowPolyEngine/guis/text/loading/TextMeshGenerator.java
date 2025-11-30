package thinmatrix.lowPolyEngine.guis.text.loading;

import org.lwjgl.opengl.GL11;
import thinmatrix.lowPolyEngine.guis.text.basics.Align;
import thinmatrix.lowPolyEngine.guis.text.basics.Text;
import thinmatrix.lowPolyEngine.guis.text.basics.TextMesh;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;
import thinmatrix.lowPolyEngine.openglWrapper.openglUtils.VaoUtils;

import java.util.List;

public class TextMeshGenerator {
	
	private static final int VERTS_PER_CHAR = 6;
	private static final int FLOATS_PER_VERT= 4 ;

	private final float spaceWidth;//size 1, pixels

	private double cursorX;
	private double cursorY;
	private double extraSpace;
	private int pointer;
	
	public TextMeshGenerator(float spaceWidth) {
		this.spaceWidth = spaceWidth;
	}
	
	public TextMesh generateTextMesh(Text text, List<Line> lines) {
		int vertexCount = calcVertexCount(lines);
		float[] data = new float[vertexCount * FLOATS_PER_VERT];
		resetCursors();
		double lineWidth = 0;
		double lineStartPx = 0;
		for (int i = 0; i < lines.size(); i++) {
			Line line = lines.get(i);
			applyTextPositioning(text, line, i == lines.size()-1);	
			lineStartPx = cursorX;
			processLine(text, line, data);
			cursorY += Text.LINE_HEIGHT_PIXELS * text.getFontSize();
			lineWidth = line.getPixelLength();
		}
		Vao vao = VaoUtils.createVao(data, new Attribute(0, GL11.GL_FLOAT, 2), new Attribute(1, GL11.GL_FLOAT, 2));
		return new TextMesh(vao, vertexCount, lines.size(), lineStartPx, lineWidth);
	}
	
	private void resetCursors() {
		this.cursorX = 0f;
		this.cursorY = 0f;
		pointer = 0;
	}

	private void processLine(Text text, Line line, float[] data) {
		for (Word word : line.getWords()) {
			processWord(word, text.getFontSize()*text.getFontSquashFactor(), data);
			cursorX += spaceWidth * text.getFontSize() * text.getFontSquashFactor() + extraSpace;
		}
	}
	
	private void processWord(Word word, float fontSize, float[] data) {
		for (Character letter : word.getCharacters()) {
			storeCharMeshData(letter, fontSize, data);
			cursorX += letter.xAdvance * fontSize;
		}
	}
	
	private void applyTextPositioning(Text text, Line line, boolean lastLine) {
		this.cursorX = 0;
		if (text.alignment == Align.CENTER) {
			cursorX = (line.getMaxPixelLength() - line.getPixelLength()*text.getFontSquashFactor()) / 2;
		} else if (text.alignment == Align.RIGHT) {
			cursorX = line.getMaxPixelLength() - line.getPixelLength()*text.getFontSquashFactor();
		}
		if(text.alignment == Align.JUSTIFY && !lastLine) {
			this.extraSpace = (line.getMaxPixelLength() - line.getPixelLength()*text.getFontSquashFactor()) / (line.getWords().size() - 1);
		}else {
			this.extraSpace = 0;
		}
	}

	private void storeCharMeshData(Character character, float fontSize, float[] data) {
		double x = cursorX + character.xOffset * fontSize;
		double y = cursorY + character.yOffset * fontSize;
		double maxX = x + character.sizeX * fontSize;
		double maxY = y + character.sizeY * fontSize;
		storeVertexData(data, x, y, character.xTextureCoord, character.yTextureCoord);
		storeVertexData(data, x, maxY, character.xTextureCoord, character.yMaxTextureCoord);
		storeVertexData(data, maxX, maxY, character.xMaxTextureCoord, character.yMaxTextureCoord);
		storeVertexData(data, maxX, maxY, character.xMaxTextureCoord, character.yMaxTextureCoord);
		storeVertexData(data, maxX, y, character.xMaxTextureCoord, character.yTextureCoord);
		storeVertexData(data, x, y, character.xTextureCoord, character.yTextureCoord);
	}
	
	private int calcVertexCount(List<Line> lines) {
		int charCount = 0;
		for(Line line : lines) {
			charCount += line.getCharCount();
		}
		return charCount * VERTS_PER_CHAR;
	}
	
	private void storeVertexData(float[] data, double x, double y, double texX, double texY) {
		data[pointer++] = (float) x;
		data[pointer++] = (float) y;
		data[pointer++] = (float) texX;
		data[pointer++] = (float) texY;
	}

}
