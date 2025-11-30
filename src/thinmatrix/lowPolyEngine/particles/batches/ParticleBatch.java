package thinmatrix.lowPolyEngine.particles.batches;

import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.particles.Particle;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ParticleBatch<T extends Particle> {
	
private List<T> particles = new ArrayList<>();
	
	public List<T> getParticles(){
		return particles;
	}
	
	public void addParticle(T particle) {
		particles.add(particle);
	}
	
	/**
	 * Update all the particles, removing any dead ones.
	 */
	public void update(Camera camera) {
		Iterator<T> iterator = particles.iterator();
		while(iterator.hasNext()) {
			T particle = iterator.next();
			particle.update(camera);
			if(particle.isDead()) {
				particle.cleanUp();
				iterator.remove();
			}
		}
		//TODO if needs sorting:
		InsertionSort.sortHighToLow(particles);
	}
	
	public boolean isEmpty() {
		return particles.isEmpty();
	}
	
	public int getParticleCount() {
		return particles.size();
	}

}
