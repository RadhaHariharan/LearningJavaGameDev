package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.loading.VarLoading;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class GravityParticleCompLoader implements ParticleComponentLoader {

	@Override
	public Id getId() {
		return Id.gen("GRAVITY");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		GravityParticleComp component = new GravityParticleComp();
		VarLoading.loadVar(component.gravity, data);
		return component;
	}
	

}
