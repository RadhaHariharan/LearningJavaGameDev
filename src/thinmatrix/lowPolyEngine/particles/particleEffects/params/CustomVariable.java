package thinmatrix.lowPolyEngine.particles.particleEffects.params;

public abstract class CustomVariable {
	
	public final String defaultName;
	public String name;
	
	public CustomVariable(String defaultName) {
		this.defaultName = defaultName;
		this.name = defaultName;
	}

}
