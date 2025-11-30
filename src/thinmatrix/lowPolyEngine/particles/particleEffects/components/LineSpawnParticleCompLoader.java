package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.loading.VarLoading;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class LineSpawnParticleCompLoader implements ParticleComponentLoader{

	@Override
	public Id getId() {
		return Id.gen("LINE_SPAWN");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		LineSpawnParticleComp component = new LineSpawnParticleComp();
		VarLoading.loadVar(component.lineVector, data);
		return component;
	}

}
