package thinmatrix.lowPolyEngine.renderData.byteExtracting;

import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.ColourAttribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.NormalAttribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.Vec3Attribute;
import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyMaterial;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyVertex;

public class SmoothPolyMatFormat extends SmoothPolyBaseFormat {

	public static final int BYTES_PER_VERTEX = 3 * 4 + 4 + 4 + 4;// pos, normal, colour, matData
	public static final int BYTES_PER_VERTEX_NO_MAT = 3 * 4 + 4;// pos, normal

	private final boolean includeMaterial;

	public SmoothPolyMatFormat() {
		this.includeMaterial = true;
	}

	public SmoothPolyMatFormat(boolean includeMaterial) {
		this.includeMaterial = includeMaterial;
	}

	@Override
	public Attribute[] getVboAttributes() {
		if (includeMaterial)
			return new Attribute[]{new Vec3Attribute(0), new NormalAttribute(1),
					new ColourAttribute(2), new ColourAttribute(3)};
		else
			return new Attribute[]{new Vec3Attribute(0), new NormalAttribute(1)};
	}

	@Override
	public int getBytesPerVertex() {
		return includeMaterial ? BYTES_PER_VERTEX : BYTES_PER_VERTEX_NO_MAT;
	}

	@Override
	protected void extractVertexData(SmoothPolyVertex vertex, SmoothPolyMaterial material, float shinyness0to1,
			ByteArrayBuilder byteData, boolean multipleCustomMats) {
		byteData.storeFloatVector(vertex.position);
		int indicator = encodeIndicator(material, multipleCustomMats);
		byteData.store_10_10_10_2_Vector(vertex.normal, indicator);
		if (includeMaterial) {
			byteData.storeRgb(material.colour);
			byteData.store0to1AsByte(material.customMatFactor);
			byteData.store0to1AsByte(material.specularFactor.x);
			byteData.store0to1AsByte(shinyness0to1);
			byteData.store0to1AsByte(Maths.clamp(material.flexAnchorHeight / SmoothPolyMaterial.MAX_ANCHOR_HEIGHT, 0, 1));
			byteData.store0to1AsByte(material.flexibility);
		}
	}

	private int encodeIndicator(SmoothPolyMaterial material, boolean multipleCustomMats){
		if(multipleCustomMats){
			return material.customMaterialIndex;
		}else{
			float alpha = Maths.map0to1RangeClamped(LOWEST_ALPHA, 1f, material.colour.getA());
			return DataUtils.quantizeNormalized(alpha, MAX_INDICATOR_VAL, false);
		}
	}

}
