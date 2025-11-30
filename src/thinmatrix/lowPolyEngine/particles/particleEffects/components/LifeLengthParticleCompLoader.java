package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class LifeLengthParticleCompLoader implements ParticleComponentLoader{

	@Override
	public Id getId() {
		return Id.gen("LIFE_LENGTH");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		float averageLife = data.getFloat("averageLife");
		float std = data.getFloat("std", 0);
		return new LifeLengthParticleComp(averageLife, std);
	}

}
