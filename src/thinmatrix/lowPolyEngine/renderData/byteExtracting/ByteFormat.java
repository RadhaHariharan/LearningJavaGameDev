package thinmatrix.lowPolyEngine.renderData.byteExtracting;

import thinmatrix.lowPolyEngine.openglWrapper.openglObjects.Attribute;
import thinmatrix.toolbox.byteWork.ByteArrayBuilder;
import thinmatrix.toolbox.meshBuilding.IntArrayBuilder;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyModel;

/**
 * The byte format for storing smooth poly models in a VAO.
 */
public interface ByteFormat {

	Attribute[] getVboAttributes();

	int getBytesPerVertex();

	void extract(SmoothPolyModel model, ByteArrayBuilder byteData, IntArrayBuilder indices, int indexOffset);

}
