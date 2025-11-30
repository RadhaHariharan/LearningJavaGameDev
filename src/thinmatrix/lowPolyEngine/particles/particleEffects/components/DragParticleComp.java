package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.objectPools.Vec3Pool;

public class DragParticleComp implements ParticleEffectComponent{
	
	private final float dragCoefficient;

	public DragParticleComp(float dragCoefficient) {
		this.dragCoefficient = dragCoefficient;
	}
	
	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {

	}

	@Override
	public void updateParticle(Particle particle) {
		float particleSpeedSquared = particle.velocity.length();
		float airResistance = particleSpeedSquared * dragCoefficient * Engine.instance().getDelta();
		Vector3f airResistanceVector = Vec3Pool.get(particle.velocity);
		airResistanceVector.negate();
		airResistanceVector.normalise();
		airResistanceVector.scale(airResistance);
		Vector3f.add(particle.velocity, airResistanceVector, particle.velocity);
		Vec3Pool.release(airResistanceVector);
	}

}
