package thinmatrix.toolbox.modelFormats.objImporter;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.modelFormats.objImporter.model.ObjMaterial;

import java.io.BufferedReader;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class MtlFileImporter implements AutoCloseable{
	
	private final BufferedReader reader;
	private final Map<String, ObjMaterial> materials = new HashMap<>();
	
	private MtlFileImporter(BufferedReader reader) {
		this.reader = reader;
	}

	public Map<String, ObjMaterial> load() throws Exception{
		String line;
		while((line = reader.readLine())!=null) {
			if(line.startsWith("newmtl ")) {
				loadMaterial(line);
			}
		}
		return materials;
	}
	
	private void loadMaterial(String firstLine) throws Exception {
		String matId = firstLine.split(" ")[1];
		float shinyness = Float.parseFloat(reader.readLine().split(" ")[1]);
		reader.readLine();
		Colour colour = new Colour(parseVector(reader.readLine()));
		Vector3f specularFactor = parseVector(reader.readLine());
		reader.readLine();
		float iqr = Float.parseFloat(reader.readLine().split(" ")[1]);
		float alpha = Float.parseFloat(reader.readLine().split(" ")[1]);
		ObjMaterial material = new ObjMaterial(matId, colour, alpha, specularFactor, shinyness, iqr);
		materials.put(matId, material);
	}
	
	private Vector3f parseVector(String line) {
		String[] values = line.split(" ");
		float x = Float.parseFloat(values[1]);
		float y = Float.parseFloat(values[2]);
		float z = Float.parseFloat(values[3]);
		return new Vector3f(x, y, z);
	}
	
	@Override
	public void close() throws Exception {
		reader.close();
	}
	
	public static MtlFileImporter open(File mtlFile) throws Exception{
		return new MtlFileImporter(FileUtils.getReader(mtlFile));
	}
	
	public static Map<String, ObjMaterial> loadMaterials(File mtlFile) throws Exception {
		try(MtlFileImporter importer = open(mtlFile)){
			return importer.load();
		}
	}

}
