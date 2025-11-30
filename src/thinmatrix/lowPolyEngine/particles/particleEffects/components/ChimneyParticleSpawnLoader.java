package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.loading.VarLoading;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class ChimneyParticleSpawnLoader  implements ParticleComponentLoader {

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		ChimneyParticleSpawn chimneySpawn = new ChimneyParticleSpawn();
		VarLoading.loadVar(chimneySpawn.radiusVar, data);
		VarLoading.loadVar(chimneySpawn.heightVar, data);
		return chimneySpawn;
	}

	@Override
	public Id getId() {
		return Id.gen("CHIMNEY_SPAWN");
	}
}
