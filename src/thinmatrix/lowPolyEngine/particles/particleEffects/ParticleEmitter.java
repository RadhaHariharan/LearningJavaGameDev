package thinmatrix.lowPolyEngine.particles.particleEffects;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector4f;
import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParam;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.transforms.Transform;
import thinmatrix.toolbox.objectPools.Vec4Pool;

import java.util.List;

public abstract class ParticleEmitter implements ParticleEffect{

	private float pps;

	//something for determining particle count
	private List<ParticleEffectComponent> components;

	public ParticleEmitter(float pps, List<ParticleEffectComponent> components) {
		this.pps = pps;
		this.components = components;
	}
	
	@Override
	public ParticleEffect createVariant(ParticleEffectParams params) {
		return new ParticleEffectVariant(this, params);
	}
	
	@Override
	public ParticleEffect createVariant(ParticleEffectParam... params) {
		return createVariant(new ParticleEffectParams(params));
	}
	
	@Override
	public void pulse(Transform transform) {
		pulse(transform, new ParticleEffectParams());
	}

	@Override
	public void update(Transform transform) {
		update(transform, new ParticleEffectParams());
	}
	
	@Override
	public void copySettings(ParticleEffect other) {
		this.pps = ((ParticleEmitter)other).pps;
		this.components = ((ParticleEmitter)other).components;
	}
	
	@Override
	public void pulse(Transform transform, ParticleEffectParams params) {
		for (int i = 0; i < pps; i++) {
			Particle particle = generateParticle();
			initParticle(particle, transform, params);
		}
	}
	
	@Override
	public void update(Transform transform, ParticleEffectParams params) {
		int newParticleCount = calcParticleCount();
		for (int i = 0; i < newParticleCount; i++) {
			Particle particle = generateParticle();
			initParticle(particle, transform, params);
		}
	}

	private void initParticle(Particle particle, Transform transform, ParticleEffectParams params) {
		for (ParticleEffectComponent component : components) {
			component.initParticle(particle, params);
		}
		applyTransformToParticle(particle, transform);
	}

	public void updateParticle(Particle particle) {
		for (ParticleEffectComponent component : components) {
			component.updateParticle(particle);
		}
	}
	
	private int calcParticleCount() {
		float delta = Engine.instance().getDelta();
		float particlesToCreate = pps * delta;
		int count = (int) Math.floor(particlesToCreate);
		float partialParticle = particlesToCreate % 1;
		return count + (Math.random() < partialParticle ? 1 : 0);
	}

	private void applyTransformToParticle(Particle particle, Transform transform) {
		transformParticlePosition(particle, transform);
		transformParticleVelocity(particle, transform);
		particle.baseScale *= transform.getScale();
	}

	private void transformParticlePosition(Particle particle, Transform transform) {
		Vector4f pos4d = Vec4Pool.get(particle.position, 1f);
		Matrix4f.transform(transform.getModelMatrix(), pos4d, pos4d);
		particle.position.set(pos4d);
		Vec4Pool.release(pos4d);
	}
	
	private void transformParticleVelocity(Particle particle, Transform transform) {
		Vector4f vec = Vec4Pool.get(particle.velocity, 0f);
		Matrix4f.transform(transform.getModelMatrix(), vec, vec);
		particle.velocity.set(vec);
		Vec4Pool.release(vec);
	}

	protected abstract Particle generateParticle();

}
