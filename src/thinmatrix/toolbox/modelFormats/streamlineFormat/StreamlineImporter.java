package thinmatrix.toolbox.modelFormats.streamlineFormat;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.colours.ColourRepository;
import thinmatrix.toolbox.math3d.Triangle;
import thinmatrix.toolbox.math3d.Vertex;
import thinmatrix.toolbox.modelFormats.objects.MaterialInfo;
import thinmatrix.toolbox.modelFormats.objects.Model;
import thinmatrix.toolbox.modelFormats.objects.ModelSection;
import thinmatrix.toolbox.modelFormats.objects.materials.ColourMat;
import thinmatrix.toolbox.modelFormats.objects.materials.PaletteMat;
import thinmatrix.toolbox.readWrite.csvSimplified.CsvReader;

import java.util.ArrayList;
import java.util.List;

public class StreamlineImporter {
	
	public static Model importModel(CsvReader reader, ColourRepository colours) {
		reader.nextLine();
		reader.readInt();//vertex count
		int sectionCount = reader.readInt();
		reader.nextLine();
		List<ModelSection> sections = loadSections(reader, sectionCount, colours);
		return new Model(sections);
	}
	
	private static List<ModelSection> loadSections(CsvReader reader, int count, ColourRepository colours) {
		List<ModelSection> sections = new ArrayList<ModelSection>();
		for(int i=0;i<count;i++) {
			sections.add(loadSection(reader, colours));
			reader.nextLine();
		}
		return sections;
	}
	
	private static ModelSection loadSection(CsvReader reader, ColourRepository colours) {
		int sectionId = reader.readInt();
		int vertexCount = reader.readInt();
		MaterialInfo material = loadMaterial(reader, colours);
		reader.nextLine();
		ModelSection section = new ModelSection(sectionId, material);
		for(int i=0;i<vertexCount/3;i++) {
			section.addTriangle(loadTriangle(reader));
		}
		return section;
	}
	
	private static Triangle loadTriangle(CsvReader reader) {
		Vertex v0 = loadVertex(reader);
		Vertex v1 = loadVertex(reader);
		Vertex v2 = loadVertex(reader);
		return new Triangle(v0, v1, v2);
	}

	private static Vertex loadVertex(CsvReader reader) {
		Vector3f position = reader.readVec3();
		Vector3f normal = reader.readVec3();
		return new Vertex(position, normal);
	}
	
	private static MaterialInfo loadMaterial(CsvReader reader, ColourRepository colours) {
		String matType = reader.readString();
		if(matType.equals("$")) {
			return new ColourMat(new Colour(reader.readVec3()));
		}else if(matType.equals("*")) {
			return new ColourMat(new Colour(reader.readVec3(), reader.readFloat()));
		}else if(matType.equals("&")) {
			return loadPaletteMaterial(reader, colours);
		}
		return null;
	}
	
	private static MaterialInfo loadPaletteMaterial(CsvReader reader, ColourRepository colours) {
		String id = reader.readString();
		int x = reader.readInt();
		int y = reader.readInt();
		return new PaletteMat(colours.getColourPalette(id), x, y);
	}

}
