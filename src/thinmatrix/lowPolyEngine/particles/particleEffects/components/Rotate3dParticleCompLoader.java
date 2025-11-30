package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class Rotate3dParticleCompLoader implements ParticleComponentLoader {

	@Override
	public Id getId() {
		return Id.gen("ROTATE_3D");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		float rotSpeed = data.getFloat("rotateSpeed");
		return new Rotate3dParticleComp(rotSpeed);
	}

}
