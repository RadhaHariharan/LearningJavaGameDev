package thinmatrix.lowPolyEngine.openglWrapper.shaders;

public class Uniforms {

	private final String programName;
	private final int programId;

	public Uniforms(String programName, int programId) {
		this.programName = programName;
		this.programId = programId;
	}

	public <T extends Uniform> T add(T uniform){
		//TODO could just get location in uniform constructor
		boolean success = uniform.storeUniformLocation(programId);
		if(!success) {
			System.err.println("Uniform with name '" + uniform.name + "' not found in shader program '" + programName + "'");
		}
		return uniform;
	}

	public UniformVec3 newVec3(String name){
		UniformVec3 uniform = new UniformVec3(name);
		add(uniform);
		return uniform;
	}

	public UniformVec4 newVec4(String name){
		UniformVec4 uniform = new UniformVec4(name);
		add(uniform);
		return uniform;
	}

	public UniformFloat newFloat(String name){
		UniformFloat uniform = new UniformFloat(name);
		add(uniform);
		return uniform;
	}

	public UniformBoolean newBoolean(String name){
		UniformBoolean uniform = new UniformBoolean(name);
		add(uniform);
		return uniform;
	}

	public UniformSampler newSampler(String name){
		UniformSampler uniform = new UniformSampler(name);
		add(uniform);
		return uniform;
	}

	public UniformMatrix newMatrix(String name){
		UniformMatrix uniform = new UniformMatrix(name);
		add(uniform);
		return uniform;
	}

}
