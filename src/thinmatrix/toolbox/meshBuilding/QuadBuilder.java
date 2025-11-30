package thinmatrix.toolbox.meshBuilding;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.math3d.Maths;

import java.util.ArrayList;
import java.util.List;

public class QuadBuilder {
	
	public final MeshBuilder mesh;
	
	private List<Vector3f> positions = new ArrayList<>();
	
	public QuadBuilder(MeshBuilder mesh) {
		this.mesh = mesh;
	}
	
	public void addVertex(Vector3f position) {
		positions.add(position);
	}
	
	public void addVertex(float x, float y, float z) {
		positions.add(new Vector3f(x,y,z));
	}
	
	public void generateQuad(int p0, int p1, int p2, int p3, Colour colour) {
		generateTriangle(p0, p1, p3, colour);
		generateTriangle(p3, p1, p2, colour);
	}
	
	public void generateQuad(int p0, int p1, int p2, int p3, Vector3f normal, Colour colour) {
		generateTriangle(p0, p1, p3, normal, colour);
		generateTriangle(p3, p1, p2, normal, colour);
	}
	
	public void generateTriangle(int p0, int p1, int p2, Colour colour) {
		Vector3f pos0 = positions.get(p0);
		Vector3f pos1 = positions.get(p1);
		Vector3f pos2 = positions.get(p2);
		Vector3f normal = Maths.calcNormalOfTriangle(pos0, pos1, pos2);
		mesh.addVertex(pos0, normal, colour);
		mesh.addVertex(pos1, normal, colour);
		mesh.addVertex(pos2, normal, colour);
	}
	
	public void generateTriangle(int p0, int p1, int p2, Vector3f normal, Colour colour) {
		mesh.addVertex(positions.get(p0), normal, colour);
		mesh.addVertex(positions.get(p1), normal, colour);
		mesh.addVertex(positions.get(p2), normal, colour);
	}

}
