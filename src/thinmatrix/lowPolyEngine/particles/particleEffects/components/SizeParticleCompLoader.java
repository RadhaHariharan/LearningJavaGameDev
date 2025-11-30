package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.loading.VarLoading;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class SizeParticleCompLoader implements ParticleComponentLoader {

	@Override
	public Id getId() {
		return Id.gen("SIZE");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		SizeParticleComp component = new SizeParticleComp();
		VarLoading.loadVar(component.scale, data);
		VarLoading.loadVar(component.std, data);
		return component;
	}
	

}
