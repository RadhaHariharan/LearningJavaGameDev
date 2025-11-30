package thinmatrix.lowPolyEngine.particles.batches.quadParticleBatching;

import thinmatrix.lowPolyEngine.particles.ParticleTexture;
import thinmatrix.lowPolyEngine.particles.QuadParticle;
import thinmatrix.lowPolyEngine.particles.batches.ParticleBatch;

public class QuadParticleBatch extends ParticleBatch<QuadParticle> {
	
	public final ParticleTexture particleTexture;
	
	public QuadParticleBatch(ParticleTexture texture) {
		this.particleTexture = texture;
	}

}
