package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector2f;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.QuadParticle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;

public class TextureAnimateParticleComp implements ParticleEffectComponent{

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		updateParticle(particle);
	}

	@Override
	public void updateParticle(Particle particle) {
		if(!(particle instanceof QuadParticle)) {
			System.err.println("TextureAnimate component added to non-2d particle emitter!");
			return;
		}
		QuadParticle quadParticle = (QuadParticle) particle;
		int stageCount = quadParticle.texture.getStageCount();
		float atlasProgression = particle.getProgress() * stageCount;
		int index1 = (int) Math.floor(atlasProgression);
		int index2 = index1 < stageCount - 1 ? index1 + 1 : index1;
		quadParticle.blendFactor = atlasProgression % 1;
		int numberOfRows = quadParticle.texture.numberOfRows;
		setTextureOffset(numberOfRows, quadParticle.texOffset1, index1);
		setTextureOffset(numberOfRows, quadParticle.texOffset2, index2);
	}


	private void setTextureOffset(int numberOfRows, Vector2f offset, int index) {
		int column = index % numberOfRows;
		int row = index / numberOfRows;
		offset.x = (float) column / numberOfRows;
		offset.y = (float) row / numberOfRows;
	}

}
