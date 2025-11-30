package thinmatrix.lowPolyEngine.particles;

import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.hashIds.Registrable;

public class ParticleTexture implements Registrable{
	
	private final Id id;
	public final Texture texture;
	public final int numberOfRows;
	
	public ParticleTexture(Id id, Texture texture, int numberOfRows) {
		this.id = id;
		this.texture = texture;
		this.numberOfRows = numberOfRows;
	}
	
	public int getStageCount() {
		return numberOfRows * numberOfRows;
	}

	@Override
	public Id getId() {
		return id;
	}

}
