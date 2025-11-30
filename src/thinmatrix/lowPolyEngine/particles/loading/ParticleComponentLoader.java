package thinmatrix.lowPolyEngine.particles.loading;

import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Registrable;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public interface ParticleComponentLoader extends Registrable {
	
	public ParticleEffectComponent load(CbaObject data) throws Exception;

}
