package thinmatrix.lowPolyEngine.particles.batches.meshParticleBatching;

import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.particles.MeshParticle;
import thinmatrix.lowPolyEngine.particles.ParticleMesh;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * All the mesh particles currently in the world, stored in batches based on what mesh they use.
 */
public class MeshParticleBundle implements Iterable<MeshParticleBatch>{
	
	public final InstancedParticleMeshVao meshAtlasVao;//not actually used in here, so is this the best place for it?
	private final Map<ParticleMesh, MeshParticleBatch> opaqueBatches = new HashMap<>();
	private final Map<ParticleMesh, MeshParticleBatch> alphaBatches = new HashMap<>();
	
	private MeshParticleBundle(InstancedParticleMeshVao meshAtlasVao) {
		this.meshAtlasVao = meshAtlasVao;
	}
	
	public void addParticle(MeshParticle particle) {
		Map<ParticleMesh, MeshParticleBatch> batches = particle.mesh.opaque ? opaqueBatches : alphaBatches;
		MeshParticleBatch batch = batches.get(particle.mesh);
		if(batch == null) {
			batch = new MeshParticleBatch(particle.mesh);
			batches.put(batch.mesh, batch);
		}
		batch.addParticle(particle);
	}

	public void update(Camera camera) {
		updateBatches(opaqueBatches, camera);
		//could sort alpha batches on distance from cam
		updateBatches(alphaBatches, camera);
	}
	
	public void clear() {
		opaqueBatches.clear();
		alphaBatches.clear();
	}
	
	private void updateBatches(Map<ParticleMesh, MeshParticleBatch> batches, Camera camera) {
		Iterator<MeshParticleBatch> iterator = batches.values().iterator();
		while(iterator.hasNext()) {
			MeshParticleBatch batch = iterator.next();
			batch.update(camera);
			if(batch.isEmpty()) {
				iterator.remove();
			}
		}
	}
	
	public void cleanUp() {
		meshAtlasVao.cleanUp();
	}
	
	public static MeshParticleBundle initEmpty() {
		InstancedParticleMeshVao meshVao = InstancedParticleMeshVao.initEmpty();
		return new MeshParticleBundle(meshVao);
	}

	@Override
	public Iterator<MeshParticleBatch> iterator() {
		return new MeshParticleBundleIterator(opaqueBatches, alphaBatches);
	}

}
