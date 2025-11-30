package thinmatrix.lowPolyEngine.particles;

import thinmatrix.lowPolyEngine.engineMain.gameObjects.Camera;
import thinmatrix.lowPolyEngine.engineMain.gameObjects.Light;
import thinmatrix.lowPolyEngine.particles.batches.meshParticleBatching.InstancedParticleMeshVao;
import thinmatrix.lowPolyEngine.particles.batches.meshParticleBatching.MeshParticleBundle;
import thinmatrix.lowPolyEngine.particles.batches.quadParticleBatching.QuadParticleBundle;
import thinmatrix.lowPolyEngine.particles.loading.EffectLoaderCreator;
import thinmatrix.lowPolyEngine.particles.loading.ParticleEffectLoader;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffect;
import thinmatrix.lowPolyEngine.particles.rendering.meshParticleRenderer.MeshParticleRenderer;
import thinmatrix.lowPolyEngine.particles.rendering.quadParticleRenderer.QuadParticleRenderer;
import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.errors.ProgramError;

public class ParticleMaster {

	private static ParticleMaster singleton;
	
	public final ParticleResourceRepository repository;
	public final ParticleEffectLoader loader;

	private final MeshParticleBundle meshParticles;
	private final QuadParticleBundle quadParticles;

	private final MeshParticleRenderer meshRenderer;
	private final QuadParticleRenderer quadRenderer;

	private ParticleMaster(MeshParticleBundle meshParticles, ParticleResourceRepository repository,
			MeshParticleRenderer meshRenderer, QuadParticleBundle quadParticles, QuadParticleRenderer quadRenderer, boolean hotLoading) {
		this.meshParticles = meshParticles;
		this.repository = repository;
		this.meshRenderer = meshRenderer;
		this.quadParticles = quadParticles;
		this.quadRenderer = quadRenderer;
		this.loader = EffectLoaderCreator.initDefaultLoader(hotLoading);
	}

	public void updateParticles(Camera camera) {//TODO decide where this gets called
		loader.updateHotloader();
		meshParticles.update(camera);
		quadParticles.update(camera);
	}
	
	/**
	 * Clears all current particles from the world.
	 */
	public void clearAllParticles() {
		meshParticles.clear();
		quadParticles.clear();
	}

	public void cleanUp() {
		meshParticles.cleanUp();
		quadParticles.cleanUp();
		quadRenderer.cleanUp();
		meshRenderer.cleanUp();
	}

	/**Gets a particle effect from the global repository.
	 * @param id The name of the particle effect, including the file extension.
	 * @return The particle effect.
	 */
	public ParticleEffect getGlobalEffect(String id) {
		ParticleEffect effect = repository.globalParticleEffects.get(id);
		if(effect == null)
			throw new ProgramError("No global particle effect with id: " + id);
		return effect;
	}

	public void renderParticles(Camera camera, Light light) {
		updateParticles(camera);
		meshRenderer.render(meshParticles, camera, light);
		quadRenderer.render(quadParticles, camera, light);
	}

	protected void registerMeshParticle(MeshParticle particle) {
		meshParticles.addParticle(particle);
	}

	protected void registerQuadParticle(QuadParticle particle) {
		quadParticles.addParticle(particle);
	}

	public static ParticleMaster init(boolean hotLoading) {
		MeshParticleBundle meshParticleBundle = MeshParticleBundle.initEmpty();
		InstancedParticleMeshVao vao = meshParticleBundle.meshAtlasVao;
		ParticleResourceRepository repos = ParticleResourceRepository.initEmpty(vao);
		MeshParticleRenderer meshRenderer = MeshParticleRenderer.init();
		QuadParticleBundle quadParticles = QuadParticleBundle.initEmpty();
		QuadParticleRenderer quadRenderer = QuadParticleRenderer.init();
		singleton = new ParticleMaster(meshParticleBundle, repos, meshRenderer, quadParticles, quadRenderer, hotLoading);
		return singleton;
	}

	public static ParticleMaster instance() {
		if (singleton == null)
			ErrorManager.crashWithUserAlert("Particle System Error!",
					"Tried to access the ParticleMaster class BEFORE it has been initialized.",
					new Throwable());
		return singleton;
	}

}
