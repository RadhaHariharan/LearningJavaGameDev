package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class ScaleUpParticleCompLoader implements ParticleComponentLoader{

	@Override
	public Id getId() {
		return Id.gen("SCALE_UP");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		float startScale = data.getFloat("startScale");
		return new ScaleUpParticleComp(startScale);
	}
	
	

}
