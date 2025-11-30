package thinmatrix.lowPolyEngine.particles.particleEffects;

import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParam;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.transforms.Transform;

public class ParticleEffectVariant implements ParticleEffect{
	
	private ParticleEffect effect;
	private ParticleEffectParams params;
	
	protected ParticleEffectVariant(ParticleEffect effect, ParticleEffectParams params) {
		this.effect = effect;
		this.params = params;
	}
	
	@Override
	public void pulse(Transform transform) {
		effect.pulse(transform, params);
	}
	
	@Override
	public void update(Transform transform) {
		effect.update(transform, params);
	}
	
	@Override
	public void copySettings(ParticleEffect other) {
		this.effect = ((ParticleEffectVariant)other).effect;
		this.params = ((ParticleEffectVariant)other).params;
	}
	
	@Override
	public ParticleEffect createVariant(ParticleEffectParams newParams) {
		ParticleEffectParams combinedParams = params.combineWith(newParams);
		return new ParticleEffectVariant(effect, combinedParams);
	}

	@Override
	public void pulse(Transform transform, ParticleEffectParams additionalParams) {
		ParticleEffectParams parameters = getParams(additionalParams);
		effect.pulse(transform, parameters);
	}

	@Override
	public void update(Transform transform, ParticleEffectParams additionalParams) {
		ParticleEffectParams parameters = getParams(additionalParams);
		effect.update(transform, parameters);
	}
	
	private ParticleEffectParams getParams(ParticleEffectParams additionalParams) {
		ParticleEffectParams parameters = this.params;
		if(additionalParams != null) {
			parameters = params.combineWith(additionalParams);
		}
		return parameters;
	}

	@Override
	public ParticleEffect createVariant(ParticleEffectParam... params) {
		return createVariant(new ParticleEffectParams(params));
	}


}
