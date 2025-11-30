package thinmatrix.lowPolyEngine.particles.batches.meshParticleBatching;

import thinmatrix.lowPolyEngine.particles.MeshParticle;
import thinmatrix.lowPolyEngine.particles.ParticleMesh;
import thinmatrix.lowPolyEngine.particles.batches.ParticleBatch;

/**
 * Contains and updates all the particles that use the specified mesh.
 */
public class MeshParticleBatch extends ParticleBatch<MeshParticle>{
	
	public final ParticleMesh mesh;
	
	public MeshParticleBatch(ParticleMesh mesh) {
		this.mesh = mesh;
	}

}
