package thinmatrix.lowPolyEngine.particles.loading;

import thinmatrix.lowPolyEngine.particles.ParticleMaster;
import thinmatrix.lowPolyEngine.particles.ParticleMesh;
import thinmatrix.lowPolyEngine.particles.ParticleTexture;
import thinmatrix.lowPolyEngine.particles.particleEffects.MeshParticleEmitter;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEmitter;
import thinmatrix.lowPolyEngine.particles.particleEffects.QuadParticleEmitter;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.hashIds.HashRegistry;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

import java.util.ArrayList;
import java.util.List;

public class ParticleEmitterLoader {
	
	public static ParticleEmitter load(CbaObject data, HashRegistry<ParticleComponentLoader> componentLoaders) throws Exception{
		String type = data.getString("type");
		float pps = data.getFloat("pps");
		List<ParticleEffectComponent> components = loadComponents(data, componentLoaders);
		return initSystem(type, data, pps, components);
	}
	
	private static List<ParticleEffectComponent> loadComponents(CbaObject data, HashRegistry<ParticleComponentLoader> componentLoaders) throws Exception{
		List<ParticleEffectComponent> components = new ArrayList<>();
		List<CbaObject> componentObjects = data.getObjectArray("components");
		for(CbaObject componentData : componentObjects) {	
			components.add(loadComponent(componentData, componentLoaders));//TODO could skip component if fails to load, rather than failing entire system
		}
		return components;
	}
	
	private static ParticleEffectComponent loadComponent(CbaObject data, HashRegistry<ParticleComponentLoader> componentLoaders) throws Exception{
		String typeId = data.getString("type");
		ParticleComponentLoader componentLoader = componentLoaders.get(typeId);
		if(componentLoader == null)
			throw new ProgramError("No particle component loader found for type: "+typeId);
		return componentLoader.load(data);
	}
	
	private static ParticleEmitter initSystem(String typeId, CbaObject data, float pps, List<ParticleEffectComponent> components) throws Exception{
		if(typeId.equals("mesh")) {
			return loadMeshSystem(data, pps, components);
		}else if(typeId.equals("quad")) {
			return loadQuadSystem(data, pps, components);
		}else {
			throw new ProgramError("Unknown particle system type: "+typeId);
		}
	}
	
	private static ParticleEmitter loadMeshSystem(CbaObject data, float pps, List<ParticleEffectComponent> components) throws Exception{
		String modelId = data.getString("model");
		ParticleMesh meshData = ParticleMaster.instance().repository.getParticleMesh(modelId);
		if(meshData == null)
			throw new ProgramError("No particle model found with id: "+modelId);
		return new MeshParticleEmitter(meshData, pps, components);
	}
	
	private static ParticleEmitter loadQuadSystem(CbaObject data, float pps, List<ParticleEffectComponent> components) throws Exception{
		String textureId = data.getString("texture");
		ParticleTexture texture = ParticleMaster.instance().repository.getParticleTexture(textureId);
		return new QuadParticleEmitter(texture, pps, components);
	}
	


}
