package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class BounceParticleCompLoader implements ParticleComponentLoader{

	@Override
	public Id getId() {
		return Id.gen("BOUNCE");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		float damping = data.getFloat("damping", 1);
		float radius = data.getFloat("particleRadius", 1);
		float bounceHeight = data.getFloat("floorHeight", 0);
		return new BounceParticleComp(damping, radius, bounceHeight);
	}

}
