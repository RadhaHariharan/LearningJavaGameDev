package thinmatrix.lowPolyEngine.particles;

import thinmatrix.lowPolyEngine.particles.batches.meshParticleBatching.InstancedParticleMeshVao;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffect;
import thinmatrix.lowPolyEngine.renderData.MeshData;
import thinmatrix.lowPolyEngine.renderData.byteExtracting.SmoothPolyMatFormat;
import thinmatrix.lowPolyEngine.renderData.meshAtlas.MeshDataAtlasUpdater;
import thinmatrix.toolbox.hashIds.HashRegistry;
import thinmatrix.toolbox.hashIds.SimpleHashRegistry;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyModel;

public class ParticleResourceRepository {
	
	public final SimpleHashRegistry<ParticleEffect> globalParticleEffects = new SimpleHashRegistry<>();
	private final MeshDataAtlasUpdater atlasUpdater;
	private final HashRegistry<ParticleMesh> meshRegistry = new HashRegistry<>();
	private final HashRegistry<ParticleTexture> textureRegistry = new HashRegistry<>();//TODO need to delete?

	private ParticleResourceRepository(MeshDataAtlasUpdater atlasUpdater) {
		this.atlasUpdater = atlasUpdater;
	}
	
	public void applyChangesToModelAtlas() {
		atlasUpdater.updateAtlas();
	}
	
	public ParticleMesh getParticleMesh(String id) {
		return meshRegistry.get(id);
	}
	
	public ParticleTexture getParticleTexture(String id) {
		return textureRegistry.get(id);
	}
	
	public ParticleMesh registerModel(SmoothPolyModel model) {
		MeshData mesh = atlasUpdater.queue(model);
		ParticleMesh particleMesh = new ParticleMesh(model.id, mesh, !model.hasTransparency());
		meshRegistry.register(particleMesh);
		return particleMesh;
	}

	public void registerParticleTexture(ParticleTexture texture) {
		textureRegistry.register(texture);
	}
	
	public static ParticleResourceRepository initEmpty(InstancedParticleMeshVao modelAtlas) {
		MeshDataAtlasUpdater atlas = new MeshDataAtlasUpdater(modelAtlas.vertexDataVbo, modelAtlas.indexBuffer, new SmoothPolyMatFormat(false));
		return new ParticleResourceRepository(atlas);
	}

}
