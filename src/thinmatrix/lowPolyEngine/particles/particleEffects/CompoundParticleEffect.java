package thinmatrix.lowPolyEngine.particles.particleEffects;

import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParam;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.transforms.Transform;

public class CompoundParticleEffect implements ParticleEffect{
	
	private ParticleEffect[] subEffects;
	
	public CompoundParticleEffect(ParticleEffect... subEffects) {
		this.subEffects = subEffects;
	}

	@Override
	public void pulse(Transform transform, ParticleEffectParams params) {
		for(ParticleEffect effect : subEffects) {
			effect.pulse(transform, params);
		}
	}

	@Override
	public void update(Transform transform, ParticleEffectParams params) {
		for(ParticleEffect effect : subEffects) {
			effect.update(transform, params);
		}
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
		this.subEffects = ((CompoundParticleEffect)other).subEffects;
	}
	
	

}
