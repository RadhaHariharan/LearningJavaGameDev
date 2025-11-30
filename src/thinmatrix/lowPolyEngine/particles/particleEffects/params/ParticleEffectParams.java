package thinmatrix.lowPolyEngine.particles.particleEffects.params;

import java.util.HashMap;
import java.util.Map;

public class ParticleEffectParams {

	private final Map<String, ParticleEffectParam> params = new HashMap<>();
	
	public ParticleEffectParams(ParticleEffectParam... parameters) {
		for(ParticleEffectParam param : parameters) {
			addParam(param);
		}
	}

	public ParticleEffectParams addParam(ParticleEffectParam param) {
		params.put(param.id, param);
		return this;
	}

	public <T extends ParticleEffectParam> T getParam(String id, Class<T> type) {
		try {
			return type.cast(params.get(id));
		} catch (ClassCastException e) {
			return null;
		}
	}

	public ParticleEffectParams combineWith(ParticleEffectParams newParams) {
		ParticleEffectParams combinedParams = new ParticleEffectParams();
		for (ParticleEffectParam param : this.params.values()) {
			combinedParams.addParam(param);
		}
		for (ParticleEffectParam param : newParams.params.values()) {
			combinedParams.addParam(param);
		}
		return combinedParams;
	}

}
