package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class FanOutParticleCompLoader implements ParticleComponentLoader {

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		float speed = data.getFloat("speed", 0);
		float xConstant = data.getFloat("x_constant", 0);
		float yConstant = data.getFloat("y_constant", 0);
		return new FanOutParticleComp(speed, xConstant, yConstant);
	}

	@Override
	public Id getId() {
		return Id.gen("FAN_OUT");
	}
}
