package thinmatrix.lowPolyEngine.renderData.byteExtracting;

import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.ColourAttribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.NormalAttribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.Vec2Attribute;
import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.standardAttributes.Vec3Attribute;
import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyMaterial;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyVertex;

public class SmoothPolyUvFormat extends SmoothPolyBaseFormat {

	private static final int BYTES_PER_VERTEX = (3 * 4) + 4 + 4 + 4 + (2 * 4);//pos, normal,colour, matData, uvs

	@Override
	public Attribute[] getVboAttributes() {
		return new Attribute[]{new Vec3Attribute(0), new NormalAttribute(1),
				new ColourAttribute(2), new ColourAttribute(3), new Vec2Attribute(4)};
	}

	@Override
	public int getBytesPerVertex() {
		return BYTES_PER_VERTEX;
	}

	@Override
	protected void extractVertexData(SmoothPolyVertex vertex, SmoothPolyMaterial material, float shinyness0to1, ByteArrayBuilder byteData, boolean multipleCustomMats) {
		int indicator = encodeIndicator(material, multipleCustomMats);
		byteData.storeFloatVector(vertex.position);
		byteData.store_10_10_10_2_Vector(vertex.normal, indicator);
		byteData.storeRgb(material.colour);
		byteData.store0to1AsByte(material.customMatFactor);
		byteData.store0to1AsByte(material.specularFactor.x);
		byteData.store0to1AsByte(shinyness0to1);
		byteData.store0to1AsByte(Maths.clamp(material.flexAnchorHeight / SmoothPolyMaterial.MAX_ANCHOR_HEIGHT, 0, 1));
		byteData.store0to1AsByte(material.flexibility);
		byteData.storeFloatVector(vertex.getTextureCoords());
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
