package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class HeightFadeLoader implements ParticleComponentLoader {
	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		float radius = data.getFloat("radius", 0.1f);
		float fadeHeightStart = data.getFloat("fade_height_start", 0.1f);
		float fadeHeightEnd = data.getFloat("fade_height_end", 0);
		return new HeightFadeParticleComp(radius, fadeHeightStart, fadeHeightEnd);
	}

	@Override
	public Id getId() {
		return Id.gen("HEIGHT_FADE");
	}
}
