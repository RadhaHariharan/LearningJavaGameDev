package thinmatrix.toolbox.modelFormats.smoothPoly.importers;

import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyModel;

import java.io.File;

public class SmoothPolyModelImporter {

	/**Imports a smooth poly model.
	 * @param file The file to import the model from. Can be a .obj or .cba file.
	 * @return The imported model. In the case of multiple in an obj file, the first one is returned.
	 * @throws Exception If the file cannot be read or the file extension is not supported.
	 */
	public static SmoothPolyModel importModel(File file) throws Exception{
		String extension = getExtension(file);
		if(extension.equals("obj")){
			return new SmoothPolyObjImporter().importModels(file).get(0);
		}else if(extension.equals("cba")){
			return SmoothPolyCbaImporter.importModel(file);
		}else{
			throw new ProgramError("Unsupported smooth poly file extension: " + file.getPath());
		}
	}

	private static String getExtension(File file){
		String name = file.getName();
		int lastDot = name.lastIndexOf(".");
		if(lastDot == -1){
			return "";
		}
		return name.substring(lastDot+1);
	}

}
