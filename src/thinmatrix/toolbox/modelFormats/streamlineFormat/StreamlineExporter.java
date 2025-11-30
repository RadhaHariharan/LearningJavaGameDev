package thinmatrix.toolbox.modelFormats.streamlineFormat;

import thinmatrix.toolbox.math3d.Triangle;
import thinmatrix.toolbox.math3d.Vertex;
import thinmatrix.toolbox.modelFormats.objects.MaterialInfo;
import thinmatrix.toolbox.modelFormats.objects.Model;
import thinmatrix.toolbox.modelFormats.objects.ModelSection;
import thinmatrix.toolbox.modelFormats.objects.materials.ColourMat;
import thinmatrix.toolbox.modelFormats.objects.materials.PaletteMat;
import thinmatrix.toolbox.readWrite.csvSimplified.CsvWriter;

public class StreamlineExporter {
	
	public static void export(CsvWriter writer, Model model) {
		exportModelMetaData(writer, model);
		for (ModelSection section : model.getSections()) {
			exportSection(writer, section);
		}
	}
	
	private static void exportModelMetaData(CsvWriter writer, Model model) {
		writer.writeInt(model.getTotalVertexCount());
		writer.writeInt(model.getSectionsCount());
		writer.nextLine();
	}

	private static void exportSection(CsvWriter writer, ModelSection section) {
		exportSectionMetaData(writer, section);
		for(Triangle triangle : section.getTriangles()) {
			exportTriangle(writer, triangle);
		}
		writer.nextLine();
	}
	
	private static void exportSectionMetaData(CsvWriter writer, ModelSection section) {
		writer.writeInt(section.getId());
		writer.writeInt(section.getVertexCount());
		exportMaterialInfo(writer, section.materialInfo);
		writer.nextLine();
	}

	public static void exportTriangle(CsvWriter writer, Triangle triangle) {
		exportVertex(writer, triangle.getP0());
		exportVertex(writer, triangle.getP1());
		exportVertex(writer, triangle.getP2());
	}

	private static void exportVertex(CsvWriter writer, Vertex vertex) {
		writer.writeVec3(vertex.getPosition());
		writer.writeVec3(vertex.getNormal());
	}
	
	private static void exportMaterialInfo(CsvWriter writer, MaterialInfo material) {
		if(material instanceof ColourMat) {
			ColourMat colourMat = (ColourMat) material;
			writer.writeString("$");
			writer.writeVec3(colourMat.getColour().getVector());
		}else if(material instanceof PaletteMat) {
			PaletteMat paletteMat = (PaletteMat) material;
			writer.writeString("&");
			writer.writeString(paletteMat.palette.id);
			writer.writeInt(paletteMat.uvX);
			writer.writeInt(paletteMat.uvY);
		}else {
			System.err.println("Unsupported material type.");
			//writer group
		}
	}

}
