package thinmatrix.lowPolyEngine.guis.text.basics;

import thinmatrix.lowPolyEngine.guis.text.loading.TextGenerator;
import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.hashIds.Registrable;

public class Font implements Registrable {

	private final Id id;
	private final Texture fontAtlas;
	private final TextGenerator generator;
	
	public Font(Id id, Texture fontAtlas, TextGenerator generator) {
		this.id = id;
		this.fontAtlas = fontAtlas;
		this.generator = generator;
	}

	@Override
	public Id getId() {
		return id;
	}
	
	public Texture getFontAtlas() {
		return fontAtlas;
	}
	
	public TextMesh initText(Text text, float maxLineLengthPix) {
		return generator.initializeText(text, maxLineLengthPix);
	}

}
