package thinmatrix.toolbox.modelFormats.smoothPoly.utils;

import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector4f;
import thinmatrix.toolbox.math3d.Aabb;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyModel;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyModelSection;
import thinmatrix.toolbox.modelFormats.smoothPoly.model.SmoothPolyVertex;

/**
 * Given a smooth poly model and a matrix transform, this extracts a bounding box (AABB) for the transformed model.
 */
public class SmoothPolyAabbExtractor {

	private final SmoothPolyModel model;

	public SmoothPolyAabbExtractor(SmoothPolyModel model) {
		this.model = model;
	}

	/**
	 * Includes the model in the given AABB after applying the given transformation matrix.
	 * @param aabb The AABB to include the model in.
	 * @param transform The transformation matrix to apply to the model.
	 */
	public void includeInAabb(Aabb aabb, Matrix4f transform){
		Vector4f vec4 = new Vector4f();
		for(SmoothPolyModelSection section : model.getModelSections()){
			for(SmoothPolyVertex vertex : section.vertices){
				vec4.set(vertex.position.x, vertex.position.y, vertex.position.z, 1f);
				Matrix4f.transform(transform, vec4, vec4);
				aabb.includeVertex(vec4.x, vec4.y, vec4.z);
			}
		}
	}

	/**Calculates the AABB that would surround this model if transformed by the given matrix.
	 * @param transform The transformation matrix to apply to the model.
	 * @return The AABB that would surround the model after the transformation.
	 */
	public Aabb calculateAabb(Matrix4f transform){
		Aabb aabb = new Aabb();
		includeInAabb(aabb, transform);
		return aabb;
	}

}
