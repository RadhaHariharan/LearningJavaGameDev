package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.loading.VarLoading;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class SphereParticleSpawnLoader implements ParticleComponentLoader {

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		SphereParticleSpawn sphereSpawn = new SphereParticleSpawn();
		VarLoading.loadVar(sphereSpawn.radius, data);
		VarLoading.loadVar(sphereSpawn.height, data, sphereSpawn.radius.value);
		return sphereSpawn;
	}

	@Override
	public Id getId() {
		return Id.gen("SPHERE_SPAWN");
	}
}
