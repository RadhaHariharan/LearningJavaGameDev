package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class FadeParticleCompLoader implements ParticleComponentLoader {

	@Override
	public Id getId() {
		return Id.gen("FADE");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		float baseAlpha = data.getFloat("baseAlpha", 1);
		float fadeOut = data.getFloat("fadeOutStart", 1);
		float fadeInPeriod = data.getFloat("fadeInEnd", 0);
		return new FadeParticleComp(baseAlpha, fadeInPeriod, fadeOut);
	}

}
