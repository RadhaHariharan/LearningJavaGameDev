package thinmatrix.toolbox.modelFormats.texturedObj;

import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.fileUtils.FileUtils;

import java.io.BufferedReader;
import java.io.File;
import java.util.ArrayList;
import java.util.List;


public class TexturedObjLoader {
	
	private List<Vector3f> positions = new ArrayList<>();
	private List<Vector2f> textureCoords = new ArrayList<>();
	private TexturedModel model = new TexturedModel();
	
	public TexturedModel load(File file) throws Exception {
		try(BufferedReader reader = FileUtils.getReader(file)){
			loadMeshData(reader);
		}
		return model;
	}

	private void loadMeshData(BufferedReader reader) throws Exception {
		String line = null;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("v ")) {
				positions.add(readPosition(line));
			} else if (line.startsWith("vt ")) {
				textureCoords.add(readTexCoords(line));
			} else if (line.startsWith("f ")) {
				model.addTriangle(readTriangle(line));
			}
		}
	}
	
	private Vector3f readPosition(String line) {
		String[] parts = line.split(" ");
		Vector3f vector = new Vector3f();
		vector.x = Float.parseFloat(parts[1]);
		vector.y = Float.parseFloat(parts[2]);
		vector.z = Float.parseFloat(parts[3]);
		return vector;
	}
	
	private Vector2f readTexCoords(String line) {
		String[] parts = line.split(" ");
		Vector2f vector = new Vector2f();
		vector.x = Float.parseFloat(parts[1]);
		vector.y = 1-Float.parseFloat(parts[2]);
		return vector;
	}
	
	private Triangle readTriangle(String line) {
		String[] values = line.split(" ");
		String[] vertex1 = values[1].split("/");
		String[] vertex2 = values[2].split("/");
		String[] vertex3 = values[3].split("/");
		Vertex point1 = processVertex(vertex1);
		Vertex point2 = processVertex(vertex2);
		Vertex point3 = processVertex(vertex3);
		return new Triangle(point1, point2, point3);
	}

	private Vertex processVertex(String[] vertexData) {
		int currentVertexPointer = Integer.parseInt(vertexData[0]) - 1;
		Vector3f position = positions.get(currentVertexPointer);
		Vector2f texCoord = textureCoords.get(Integer.parseInt(vertexData[1]) - 1);
		return new Vertex(position, texCoord);
	}
	
	public static TexturedModel loadModel(File file) throws Exception {
		return new TexturedObjLoader().load(file);
	}
	
}
