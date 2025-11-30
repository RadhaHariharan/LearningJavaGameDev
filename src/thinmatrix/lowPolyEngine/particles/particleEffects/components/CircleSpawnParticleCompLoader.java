package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class CircleSpawnParticleCompLoader implements ParticleComponentLoader{

	@Override
	public Id getId() {
		return Id.gen("CIRCLE_SPAWN");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		Vector3f normal = data.getVector3f("normal");
		float radius = data.getFloat("radius");
		return new CircleSpawnParticleComp(normal, radius);
	}
	
	

}
