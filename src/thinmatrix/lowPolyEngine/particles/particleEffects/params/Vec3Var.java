package thinmatrix.lowPolyEngine.particles.particleEffects.params;

import org.lwjgl.util.vector.Vector3f;

public class Vec3Var extends CustomVariable{
	
	public Vector3f value = new Vector3f();
	
	public Vec3Var(String defaultName, Vector3f defaultValue) {
		super(defaultName);
		this.value.set(defaultValue);
	}
	
	public Vector3f get(ParticleEffectParams params) {
		Vec3Param param = params.getParam(super.name, Vec3Param.class);
		return param == null ? value : param.value;
	}

}
