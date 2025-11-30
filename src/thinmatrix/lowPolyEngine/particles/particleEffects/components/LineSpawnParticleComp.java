package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.Vec3Var;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.objectPools.Vec3Pool;

public class LineSpawnParticleComp implements ParticleEffectComponent{

	protected final Vec3Var lineVector = new Vec3Var("line", new Vector3f(0,1,0));
	
	public LineSpawnParticleComp() {}
	
	public LineSpawnParticleComp(Vector3f lineVector) {
		this.lineVector.value.set(lineVector);
	}
	
	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		Vector3f offset = Vec3Pool.get(lineVector.get(params));
		offset.scale(Maths.RAND.randFloat());
		Maths.translateVec3(particle.position, offset);
		Vec3Pool.release(offset);	
	}

	@Override
	public void updateParticle(Particle particle) {

	}
	
	

}
