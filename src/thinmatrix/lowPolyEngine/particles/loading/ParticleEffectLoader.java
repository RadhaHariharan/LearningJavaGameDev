package thinmatrix.lowPolyEngine.particles.loading;

import thinmatrix.lowPolyEngine.particles.ParticleMaster;
import thinmatrix.lowPolyEngine.particles.particleEffects.CompoundParticleEffect;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffect;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.hashIds.HashRegistry;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObjectReader;

import java.io.File;
import java.util.List;

public class ParticleEffectLoader {

	public final HashRegistry<ParticleComponentLoader> componentLoaders;
	private final ParticleFxHotLoader hotLoader;
	private final boolean allowHotloading;

	protected ParticleEffectLoader(HashRegistry<ParticleComponentLoader> componentLoaders, boolean allowHotloading) {
		this.componentLoaders = componentLoaders;
		this.allowHotloading = allowHotloading;
		this.hotLoader = allowHotloading ? ParticleFxHotLoader.init(this) : null;
	}

	public ParticleEffect load(File cbaFile) throws Exception {
		try (CbaObjectReader reader = CbaObjectReader.open(cbaFile)) {
			CbaObject data = reader.readObject();
			ParticleEffect effect = load(data, cbaFile.getParentFile());
			if (allowHotloading) {
				hotLoader.register(cbaFile, effect);
			}
			return effect;
		}
	}

	public void updateHotloader() {
		if (allowHotloading) {
			hotLoader.updateEffects();
		}
	}

	public ParticleEffect load(CbaObject data, File localFolder) throws Exception {
		String type = data.getString("type");
		if (type.equals("emitter")) {
			return loadEmitter(data);
		} else if (type.equals("compound")) {
			return loadCompoundEffect(data, localFolder);
		} else if (type.equals("variant")) {
			return loadVariantEffect(data, localFolder);
		} else if (type.equals("reference")) {
			return loadReferencedEffect(data, localFolder);
		} else {
			throw new ProgramError("No particle effect type: " + type);
		}
	}

	private ParticleEffect loadEmitter(CbaObject data) throws Exception {
		CbaObject emitterData = data.getObject("settings");
		return ParticleEmitterLoader.load(emitterData, componentLoaders);
	}

	private ParticleEffect loadCompoundEffect(CbaObject data, File localFolder) throws Exception {
		List<CbaObject> effects = data.getObjectArray("effects");
		ParticleEffect[] effectArray = new ParticleEffect[effects.size()];
		for (int i = 0; i < effectArray.length; i++) {
			effectArray[i] = load(effects.get(i), localFolder);
		}
		return new CompoundParticleEffect(effectArray);
	}

	private ParticleEffect loadVariantEffect(CbaObject data, File localFolder) throws Exception {
		ParticleEffect effect = load(data.getObject("effect"), localFolder);
		List<CbaObject> parametersData = data.getObjectArray("params");
		ParticleEffectParams params = ParticleParamLoader.loadParams(parametersData);
		return effect.createVariant(params);
	}

	private ParticleEffect loadReferencedEffect(CbaObject data, File localFolder) throws Exception {
		String effectName = data.getString("id");
		boolean local = effectName.startsWith("$");
		if(local){
			effectName = effectName.substring(1) + ".cba";
		}
		if (!local) {
			ParticleEffect effect = ParticleMaster.instance().repository.globalParticleEffects.get(effectName);
			if (effect != null)
				return effect;
		}
		return load(new File(localFolder, effectName));
	}

}
