package thinmatrix.lowPolyEngine.particles.loading;

import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffect;
import thinmatrix.toolbox.fileWatcher.FileChangeWatcher;

import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ParticleFxHotLoader {

	private final FileChangeWatcher watcher;
	private final ParticleEffectLoader loader;

	private final Map<File, Set<ParticleEffect>> loadedEffects = new HashMap<>();
	private boolean reloading = false;

	private ParticleFxHotLoader(FileChangeWatcher watcher, ParticleEffectLoader loader) {
		this.watcher = watcher;
		this.loader = loader;
	}

	public void register(File file, ParticleEffect effect) {
		if(reloading)
			return;
		Set<ParticleEffect> particleEffects = loadedEffects.get(file);
		if (particleEffects == null) {
			particleEffects = new HashSet<>();
			loadedEffects.put(file, particleEffects);
			watcher.registerFileToWatch(file);
		}
		particleEffects.add(effect);
	}

	public void updateEffects() {
		reloading = true;
		for (File changedFile : watcher.getChangedFiles()) {
			Set<ParticleEffect> effects = loadedEffects.get(changedFile);
			System.out.println("Particle effect file - Update detected: " + changedFile);
			try {
				ParticleEffect newEffect = loader.load(changedFile);
				for (ParticleEffect effect : effects) {
					effect.copySettings(newEffect);
				}
			} catch (Exception e) {
				System.err.println("Error reloading particle file: " + changedFile);
				e.printStackTrace();
			}
		}
		reloading = false;
	}

	public static ParticleFxHotLoader init(ParticleEffectLoader loader) {
		FileChangeWatcher watcher = FileChangeWatcher.init();
		return new ParticleFxHotLoader(watcher, loader);
	}

}
