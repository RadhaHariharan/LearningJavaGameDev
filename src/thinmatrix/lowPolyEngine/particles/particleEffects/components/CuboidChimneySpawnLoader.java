package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.loading.VarLoading;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class CuboidChimneySpawnLoader implements ParticleComponentLoader {

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		CuboidChimneySpawn spawnShape = new CuboidChimneySpawn();
		VarLoading.loadVar(spawnShape.xLength, data);
		VarLoading.loadVar(spawnShape.yLength, data);
		VarLoading.loadVar(spawnShape.zLength, data);
		return spawnShape;
	}

	@Override
	public Id getId() {
		return Id.gen("CUBOID_CHIMNEY_SPAWN");
	}
}
