package thinmatrix.lowPolyEngine.particles.particleEffects.params;

public class FloatVar extends CustomVariable{
	
	public float value;
	
	public FloatVar(String defaultName, float defaultValue) {
		super(defaultName);
		this.value = defaultValue;
	}

	public FloatVar(String defaultName) {
		super(defaultName);
		this.value = 1;
	}
	
	public float get(ParticleEffectParams params) {
		FloatParam param = params.getParam(super.name, FloatParam.class);
		return param == null ? value : param.value;
	}
	
}
