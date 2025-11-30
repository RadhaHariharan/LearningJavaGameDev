package thinmatrix.toolbox.modelFormats.objImporter;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.modelFormats.objImporter.model.ObjMaterial;
import thinmatrix.toolbox.modelFormats.objImporter.model.ObjModel;
import thinmatrix.toolbox.modelFormats.objImporter.model.ObjModelSection;
import thinmatrix.toolbox.modelFormats.objImporter.model.ObjVertex;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ObjImporter implements AutoCloseable{

	private final File objFile;
	private final BufferedReader reader;
	
	private final RawObjData vertexData = new RawObjData();
	private Map<String, ObjMaterial> materials;
	private ObjModelSection currentModelSection;
	private final Map<String, ObjVertex> vertexMapping = new HashMap<>();
	private final List<ObjModel> models = new ArrayList<>();
	
	private ObjImporter(File objFile, BufferedReader reader) {
		this.objFile = objFile;
		this.reader = reader;
	}
	
	private List<ObjModel> importModels() throws Exception {
		this.materials = loadMaterials();
		readInMeshData();
		return models;
	}
	
	@Override
	public void close() throws Exception {
		reader.close();
	}

	private Map<String, ObjMaterial> loadMaterials() throws Exception{
		String line;
		while (!(line = reader.readLine()).startsWith("mtllib")) {
			continue;
		}
		String fileName = line.split(" ")[1];
		File mtlFile = new File(objFile.getParentFile(), fileName);
		return MtlFileImporter.loadMaterials(mtlFile);
	}

	private void readInMeshData() throws Exception {
		String line;
		while ((line = reader.readLine()) != null) {
			if(line.startsWith("o ")) {
				startNewModel(line);
			}else if (line.startsWith("v ")) {
				vertexData.positions.add(readVec3(line));
			} else if (line.startsWith("vn ")) {
				vertexData.normals.add(readVec3(line));
			} else if (line.startsWith("vt ")) {
				readInTexCoord(line);
			}else if(line.startsWith("usemtl")) {
				startNewModelSection(line);
			}else if(line.startsWith("f ")) {
				processTriangle(line);
			}
		}
	}

	private void readInTexCoord(String line){
		Vector2f texCoord = readVec2(line);
		texCoord.y = 1 - texCoord.y;
		vertexData.textureCoords.add(texCoord);
	}
	
	private void startNewModel(String line) {
		String name = line.split(" ")[1].replace('.', '_');
		models.add(new ObjModel(name));
	}

	private void startNewModelSection(String line) {
		String sectionName = line.split(" ")[1];
		ObjMaterial material = materials.get(sectionName);
		this.currentModelSection = new ObjModelSection(sectionName, material, getCurrentModel().getVertexCount());
		vertexMapping.clear();
		getCurrentModel().modelSections.add(currentModelSection);
	}
	
	private ObjModel getCurrentModel() {
		return models.get(models.size()-1);
	}
	
	private void processTriangle(String line) {
		String[] vertexStrings = line.split(" ");
		processVertex(vertexStrings[1]);
		processVertex(vertexStrings[2]);
		processVertex(vertexStrings[3]);
	}
	
	private void processVertex(String vertexString) {
		ObjVertex vertex;
		if(vertexMapping.containsKey(vertexString)) {
			vertex =  vertexMapping.get(vertexString);
		}else {
			vertex = createNewVertex(vertexString);
		}
		currentModelSection.indices.add(vertex.index);
	}
	
	private ObjVertex createNewVertex(String vertexString) {
		String[] vals = vertexString.split("/");
		Vector3f position = vertexData.positions.get(Integer.parseInt(vals[0]) -1);
		Vector3f normal = vertexData.normals.get(Integer.parseInt(vals[2]) -1);
		Vector2f texCoord = vals[1].isEmpty() ? null : vertexData.textureCoords.get(Integer.parseInt(vals[1]) -1);
		int index = currentModelSection.vertices.size();
		ObjVertex vertex = new ObjVertex(index, position, normal, texCoord);
		currentModelSection.vertices.add(vertex);
		vertexMapping.put(vertexString, vertex);
		return vertex;
	}
	
	private Vector3f readVec3(String line) {
		String[] parts = line.split(" ");
		Vector3f vector = new Vector3f();
		vector.x = Float.parseFloat(parts[1]);
		vector.y = Float.parseFloat(parts[2]);
		vector.z = Float.parseFloat(parts[3]);
		return vector;
	}
	
	private Vector2f readVec2(String line) {
		String[] parts = line.split(" ");
		Vector2f vector = new Vector2f();
		vector.x = Float.parseFloat(parts[1]);
		vector.y = Float.parseFloat(parts[2]);
		return vector;
	}
	
	private static ObjImporter open(File objFile) throws FileNotFoundException{
		BufferedReader reader = FileUtils.getReader(objFile);
		return new ObjImporter(objFile, reader);
	}
	
	public static List<ObjModel> importModels(File objFile) throws Exception{
		try(ObjImporter importer = open(objFile)){
			return importer.importModels();
		}
	}

}
