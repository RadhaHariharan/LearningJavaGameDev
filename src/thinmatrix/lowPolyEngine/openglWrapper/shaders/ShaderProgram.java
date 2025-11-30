package thinmatrix.lowPolyEngine.openglWrapper.shaders;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.fileUtils.MyFile;

import java.io.BufferedReader;

public abstract class ShaderProgram {

	protected final Uniforms uniforms;

	private final int programID;

	//TODO needs to handle attributes that take up more than one slot (eg. matrices)
	protected ShaderProgram(MyFile vertexFile, MyFile fragmentFile, String... attributes) {
		int vertexShaderID = loadShader(vertexFile, GL20.GL_VERTEX_SHADER);
		int fragmentShaderID = loadShader(fragmentFile, GL20.GL_FRAGMENT_SHADER);
		this.programID = GL20.glCreateProgram();
		GL20.glAttachShader(programID, vertexShaderID);
		GL20.glAttachShader(programID, fragmentShaderID);
		bindAttributes(attributes);
		GL20.glLinkProgram(programID);
		GL20.glDetachShader(programID, vertexShaderID);
		GL20.glDetachShader(programID, fragmentShaderID);
		GL20.glDeleteShader(vertexShaderID);
		GL20.glDeleteShader(fragmentShaderID);
		this.uniforms = new Uniforms(getNameFromVertexFile(vertexFile.getName()), programID);
	}

	private boolean needsVariablesInit = false;

	protected void indicateVariablesInitNeeded(){
		needsVariablesInit = true;
	}

	public void completeSetup(){
		GL20.glValidateProgram(programID);//TODO do properly, only if debug mode, print results
		if(needsVariablesInit){
			start();
			initVariables();
			stop();
		}
	}

	protected void initVariables(){
		//for overriding
	}

	protected void storeUniformArrayLocation(Uniform[] uniformArray){
		for(Uniform uniform : uniformArray){
			uniform.storeUniformLocation(programID);
		}
	}

	@Deprecated
	protected void storeSomeUniformLocations(Uniform... uniforms) {
		for (Uniform uniform : uniforms) {
			uniform.storeUniformLocation(programID);
		}
	}

	@Deprecated
	protected void storeAllUniformLocations(Uniform... uniforms) {
		for (Uniform uniform : uniforms) {
			uniform.storeUniformLocation(programID);
		}
		GL20.glValidateProgram(programID);
	}

	/**
	 * Must be called after storing all uniform locations. Links the samplers to texture banks, in the order they are
	 * passed in. E.g. if you pass in 3 samplers, they will be linked to texture banks 0, 1, 2.
	 *
	 * @param samplers The samplers to link to texture banks.
	 */
	protected void linkTextureSamplers(UniformSampler... samplers) {
		start();
		for (int i = 0; i < samplers.length; i++) {
			samplers[i].loadTexUnit(i);
		}
		stop();
	}

	public void start() {
		GL20.glUseProgram(programID);
	}

	public void stop() {
		GL20.glUseProgram(0);
	}

	public void cleanUp() {
		GL20.glUseProgram(0);
		GL20.glDeleteProgram(programID);
	}

	private void bindAttributes(String[] attributes) {
		for (int i = 0; i < attributes.length; i++) {
			GL20.glBindAttribLocation(programID, i, attributes[i]);
		}
	}

	private static int loadShader(MyFile file, int type) {
		StringBuilder shaderSource = loadSourceCode(file);
		return compileShader(type, shaderSource, file);
	}

	private static StringBuilder loadSourceCode(MyFile file) {
		StringBuilder shaderSource = new StringBuilder();
		try {
			BufferedReader reader = file.getReader();
			String line;
			while ((line = reader.readLine()) != null) {
				shaderSource.append(line).append(System.lineSeparator());
			}
			reader.close();
		} catch (Exception e) {
			ErrorManager.crashWithUserAlert("Shader Error!",
					"There was an error trying to load the following shader: " + file.getPath(), e);
		}
		return shaderSource;
	}

	private static int compileShader(int type, StringBuilder shaderSource, MyFile file) {
		int shaderID = GL20.glCreateShader(type);
		GL20.glShaderSource(shaderID, shaderSource);
		GL20.glCompileShader(shaderID);
		if (GL20.glGetShaderi(shaderID, GL20.GL_COMPILE_STATUS) == GL11.GL_FALSE) {
			ErrorManager.crashWithUserAlert("Shader Error", "Shader failed to compile. Please contact the dev at thinmatrix@gmail.com", "Error message: Could not compile shader " + file + System.lineSeparator() + GL20.glGetShaderInfoLog(shaderID, 500));
		}
		return shaderID;
	}

	private static String getNameFromVertexFile(String vertexFileName){
		String name = vertexFileName;
		if(name.endsWith(".glsl")){
			name = name.substring(0, name.length() - 5);
		}
		if(name.endsWith("Vertex")){
			name = name.substring(0, name.length() - 6);
		}
		return name;
	}

}
