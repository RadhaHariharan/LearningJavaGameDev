package thinmatrix.lowPolyEngine.particles.batches.meshParticleBatching;

import thinmatrix.lowPolyEngine.particles.ParticleMesh;

import java.util.Iterator;
import java.util.Map;

public class MeshParticleBundleIterator implements Iterator<MeshParticleBatch>{
	
	private Iterator<MeshParticleBatch> opaqueBatchesIterator;
	private Iterator<MeshParticleBatch> alphaBatchesIterator;
	
	protected MeshParticleBundleIterator(Map<ParticleMesh, MeshParticleBatch> opaqueBatches, Map<ParticleMesh, MeshParticleBatch> alphaBatches) {
		this.opaqueBatchesIterator = opaqueBatches.values().iterator();
		this.alphaBatchesIterator = alphaBatches.values().iterator();
	}

	@Override
	public boolean hasNext() {
		return opaqueBatchesIterator.hasNext() || alphaBatchesIterator.hasNext();
	}

	@Override
	public MeshParticleBatch next() {
		return opaqueBatchesIterator.hasNext() ? opaqueBatchesIterator.next() : alphaBatchesIterator.next();
	}

}
