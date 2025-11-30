package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.loading.ParticleComponentLoader;
import thinmatrix.lowPolyEngine.particles.loading.VarLoading;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class ColourParticleCompLoader implements ParticleComponentLoader{

	@Override
	public Id getId() {
		return Id.gen("COLOUR");
	}

	@Override
	public ParticleEffectComponent load(CbaObject data) throws Exception {
		float brightnessVariance = data.getFloat("brightnessVariance", 0);
		Vector3f colourVariance = data.getVector3f("colourVariance", new Vector3f(0,0,0));
		ColourParticleComp component = new ColourParticleComp(brightnessVariance, colourVariance);
		VarLoading.loadVar(component.colour, data);
		return component;
	}

}
