package thinmatrix.lowPolyEngine.guis.text.basics;

import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Vao;

public class TextMesh {
	
	private final Vao vao;
	private final int vertexCount;
	private final int lineCount;
	public final float lastLinePixelWidth;
	public final float lastLinePixelStart;
	
	public TextMesh(Vao vao, int vertexCount, int lineCount, double lastLinePixelStart, double lastLinePixelWidth) {
		this.vao = vao;
		this.vertexCount = vertexCount;
		this.lineCount = lineCount;
		this.lastLinePixelWidth = (float) lastLinePixelWidth;
		this.lastLinePixelStart = (float) lastLinePixelStart;
	}

	public Vao getVao() {
		return vao;
	}

	public int getVertexCount() {
		return vertexCount;
	}

	public int getLineCount() {
		return lineCount;
	}
	
	public float getLastLinePixelWidth() {
		return lastLinePixelWidth;
	}
	
	public void delete() {
		vao.delete(true);
	}

}
