package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class SpeedParticleCompLoader implements ParticleComponentLoader{

	@Override
	public Id getId() {
		return Id.gen("SPEED");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		Vector3f initialDirection = data.getVector3f("initialDirection", new Vector3f(0,1,0));
		float angle = data.getFloat("angle", 0);
		float initialSpeed = data.getFloat("initialSpeed", 0);
		float speedStd = data.getFloat("speedStd", 0);
		boolean isLinkedToOffset = data.getBoolean("isLinkedToOffset", false);
		boolean isHorizontalOnly = data.getBoolean("isHorizontalOnly", false);
		if(isLinkedToOffset){
			return new SpeedParticleComp(isHorizontalOnly, angle, initialSpeed, speedStd);
		}else {
			return new SpeedParticleComp(initialDirection, angle, initialSpeed, speedStd);
		}
	}
	
	

}
