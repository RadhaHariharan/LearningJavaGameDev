package thinmatrix.lowPolyEngine.particles.particleEffects.components;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.MeshParticle;
import thinmatrix.lowPolyEngine.particles.Particle;
import thinmatrix.lowPolyEngine.particles.particleEffects.ParticleEffectComponent;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ColourVar;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.ParticleEffectParams;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.math3d.Maths;

public class ColourParticleComp implements ParticleEffectComponent{
	
	protected final ColourVar colour = new ColourVar("colour", new Colour());
	private final float brightnessVariance;
	private final Vector3f colourVariance;
	
	public ColourParticleComp(float brightnessVariance, Vector3f colourVariance) {
		this.brightnessVariance = brightnessVariance;
		this.colourVariance = colourVariance;
	}
	
	public ColourParticleComp(Colour colour, float brightnessVariance, Vector3f colourVariance) {
		this.colour.value = colour;
		this.brightnessVariance = brightnessVariance;
		this.colourVariance = colourVariance;
	}

	@Override
	public void initParticle(Particle particle, ParticleEffectParams params) {
		if(!(particle instanceof MeshParticle))
			return;
		MeshParticle meshParticle = (MeshParticle) particle;
		meshParticle.colour.set(colour.get(params));
		meshParticle.colour.setR(Maths.RAND.varyFloat(meshParticle.colour.getR(), colourVariance.x));
		meshParticle.colour.setG(Maths.RAND.varyFloat(meshParticle.colour.getG(), colourVariance.y));
		meshParticle.colour.setB(Maths.RAND.varyFloat(meshParticle.colour.getB(), colourVariance.z));
		meshParticle.colour.scale(Maths.RAND.varyFloat(1, brightnessVariance));
	}

	@Override
	public void updateParticle(Particle particle) {

	}

}
