package thinmatrix.lowPolyEngine.particles.particleEffects.params;

import org.lwjgl.util.vector.Vector3f;

public class Vec3Param extends ParticleEffectParam{

	public final Vector3f value;
	
	public Vec3Param(String id, Vector3f value) {
		super(id);
		this.value = value;
	}
	
}
