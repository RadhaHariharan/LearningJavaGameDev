package thinmatrix.lowPolyEngine.particles.particleEffects.params;

import thinmatrix.toolbox.colours.Colour;

public class ColourVar extends CustomVariable {

	public Colour value;
	
	public ColourVar(String defaultName, Colour defaultColour) {
		super(defaultName);
		this.value = defaultColour;
	}
	
	public Colour get(ParticleEffectParams params) {
		ColourParam param = params.getParam(super.name, ColourParam.class);
		return param == null ? value : param.colour;
	}

}
