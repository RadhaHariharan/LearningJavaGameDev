package thinmatrix.lowPolyEngine.particles.particleEffects.params;

import thinmatrix.toolbox.colours.Colour;

public class ColourParam extends ParticleEffectParam{

	public final Colour colour;
	
	public ColourParam(String id, Colour colour) {
		super(id);
		this.colour = colour;
	}

}
