package thinmatrix.lowPolyEngine.guis.text.loading;

import thinmatrix.lowPolyEngine.guis.text.basics.Font;
import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.hashIds.Id;

import java.io.File;

public class FontLoader {

	private static final float LOD_BIAS = -0.15f;

	public static Font load(File fontMetaFile){
		TextGenerator generator = new MetaDataLoader(fontMetaFile).loadMetaData();
		Texture texture = Texture.loadFromFile(generator.textureFile).noAnisotropicFiltering().lodBias(LOD_BIAS).create();
		Id id  = Id.gen(FileUtils.getNameNoExt(fontMetaFile));
		return new Font(id, texture, generator);
	}

}
