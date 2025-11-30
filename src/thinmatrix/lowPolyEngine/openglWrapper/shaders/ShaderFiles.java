package thinmatrix.lowPolyEngine.openglWrapper.shaders;

import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.fileUtils.MyFile;

public class ShaderFiles {

	public final MyFile vertexFile;
	public final MyFile fragmentFile;

	private ShaderFiles(MyFile vertexFile, MyFile fragmentFile) {
		this.vertexFile = vertexFile;
		this.fragmentFile = fragmentFile;
	}

	/**
	 * @param shaderClass The shader class, located in the same source folder as the shader files.
	 * @param vertFileName The name of the vertex shader file, including extension.
	 * @param fragFileName The name of the fragment shader file, including extension.
	 * @return The shader files, which contains the vertex and fragment shader files as MyFiles.
	 */
	public static ShaderFiles get(Class<?> shaderClass, String vertFileName, String fragFileName) {
		MyFile folder = FileUtils.getClassLocationFile(shaderClass);
		MyFile vertexFile = new MyFile(folder, vertFileName);
		MyFile fragmentFile = new MyFile(folder, fragFileName);
		//TODO check they exist here?
		return new ShaderFiles(vertexFile, fragmentFile);
	}

}
