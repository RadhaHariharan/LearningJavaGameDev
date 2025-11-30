package thinmatrix.lowPolyEngine.guis.text.loading;

import thinmatrix.lowPolyEngine.guis.text.basics.Text;
import thinmatrix.lowPolyEngine.guis.text.basics.TextMesh;

import java.io.File;
import java.util.List;

public class TextGenerator {

	public final File textureFile;
	private final TextStructureGenerator structureGenerator;
	private final TextMeshGenerator meshGenerator;
	
	protected TextGenerator(File textureFile, TextStructureGenerator structureGenerator, TextMeshGenerator meshGenerator) {
		this.textureFile = textureFile;
		this.structureGenerator = structureGenerator;
		this.meshGenerator = meshGenerator;
	}
	
	public synchronized TextMesh initializeText(Text text, float maxLineLengthPx) {
		List<Line> textStructure = structureGenerator.createStructure(text.getString(), text.getFontSize(), maxLineLengthPx, text.singleLine);
		if(text.singleLine && textStructure.get(0).getPixelLength() > maxLineLengthPx){
			float squash = (float) (maxLineLengthPx / textStructure.get(0).getPixelLength());
			System.out.println("TextGenerator.initializeText(): Squashing text to fit in one line: " + text.getString());
			text.setSingleLineSquashFactor(squash);
		}else{
			text.setSingleLineSquashFactor(1);
		}
		return meshGenerator.generateTextMesh(text, textStructure);
	}


}
