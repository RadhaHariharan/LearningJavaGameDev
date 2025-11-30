package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.Vec3Var;
import thinmatrix.toolbox.math3d.Maths;

public class OffsetParticleComp implements ParticleEffectComponent {
	
	protected final Vec3Var offset = new Vec3Var("offset", new Vector3f(0,0,0));
	
	public OffsetParticleComp() {}
	
	public OffsetParticleComp(Vector3f offset) {
		this.offset.value.set(offset);
	}

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		Maths.translateVec3(particle.position, offset.get(params));
	}

	@Override
	public void updateParticle(Particle particle) {

	}

}
