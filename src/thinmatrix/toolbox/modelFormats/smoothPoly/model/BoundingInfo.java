package thinmatrix.toolbox.modelFormats.smoothPoly.model;

/**
 * Holds information about the simplified ways in which this mesh can be
 * represented, such as bounding boxes, circles, spheres, etc.
 *
 */
public class BoundingInfo {

	public final float xzRadius;
	public final float height;

	//mins, maxs
	//bounding sphere
	//multiple bounding boxes
	
	public BoundingInfo(float xzRadius, float height) {
		this.xzRadius = xzRadius;
		this.height = height;
	}
	
	
	
}
