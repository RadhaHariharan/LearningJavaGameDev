package thinmatrix.lowPolyEngine.particles.particleEffects;

import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParam;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.transforms.Transform;

public interface ParticleEffect {
	
	public void pulse(Transform transform, ParticleEffectParams params);
	public void update(Transform transform, ParticleEffectParams params);
	public void pulse(Transform transform);
	public void update(Transform transform);
	public ParticleEffect createVariant(ParticleEffectParams params);
	public ParticleEffect createVariant(ParticleEffectParam... params);
	public void copySettings(ParticleEffect other);

}
