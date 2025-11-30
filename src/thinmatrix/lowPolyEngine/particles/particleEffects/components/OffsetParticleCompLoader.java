package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.loading.VarLoading;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class OffsetParticleCompLoader implements ParticleComponentLoader{

	@Override
	public Id getId() {
		return Id.gen("OFFSET");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		OffsetParticleComp component = new OffsetParticleComp();
		VarLoading.loadVar(component.offset, data);
		return component;
	}

}
