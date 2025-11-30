package thinmatrix.lowPolyEngine.particles.batches.quadParticleBatching;

import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.particles.ParticleTexture;
import thinmatrix.lowPolyEngine.particles.QuadParticle;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class QuadParticleBundle {
	
	public final InstancedParticleQuadVao mesh;//not actually used in here, so is this the best place for it?
	private Map<ParticleTexture, QuadParticleBatch> batches = new HashMap<>();
	
	private QuadParticleBundle(InstancedParticleQuadVao vao) {
		this.mesh = vao;
	}
	
	public Collection<QuadParticleBatch> getBatches(){
		return batches.values();
	}
	
	public void addParticle(QuadParticle particle) {
		QuadParticleBatch batch = batches.get(particle.texture);
		if(batch == null) {
			batch = new QuadParticleBatch(particle.texture);
			batches.put(batch.particleTexture, batch);
		}
		batch.addParticle(particle);
	}

	public void update(Camera camera) {
		//sort if necessary
		Iterator<QuadParticleBatch> iterator = batches.values().iterator();
		while(iterator.hasNext()) {
			QuadParticleBatch batch = iterator.next();
			batch.update(camera);
			if(batch.isEmpty()) {
				iterator.remove();
			}
		}
	}
	
	public void clear() {
		batches.clear();
	}
	
	public void cleanUp() {
		mesh.cleanUp();
	}
	
	public static QuadParticleBundle initEmpty() {
		InstancedParticleQuadVao vao = InstancedParticleQuadVao.init();
		return new QuadParticleBundle(vao);
	}

}
