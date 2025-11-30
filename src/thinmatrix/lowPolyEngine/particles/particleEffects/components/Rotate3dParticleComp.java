package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import thinmatrix.lowPolyEngine.engineMain.master.Engine;
import thinmatrix.lowPolyEngine.particles.MeshParticle;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.math3d.Maths;

public class Rotate3dParticleComp implements ParticleEffectComponent{
	
	private final float rotSpeed;

	public Rotate3dParticleComp(float rotSpeed) {
		this.rotSpeed = rotSpeed;
	}

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		if(!(particle instanceof MeshParticle))
			return;
		((MeshParticle)particle).rotX = Maths.RAND.randDegrees();
		((MeshParticle)particle).rotY = Maths.RAND.randDegrees();
	}

	@Override
	public void updateParticle(Particle particle) {
		if(!(particle instanceof MeshParticle))
			return;
		((MeshParticle)particle).rotZ += rotSpeed * Engine.instance().getDelta();

	}

}
