package thinmatrix.toolbox.modelFormats.texturedObj;

public class Triangle {
	
	public final Vertex p0, p1, p2;
	
	public Triangle(Vertex p0, Vertex p1, Vertex p2) {
		this.p0 = p0;
		this.p1 = p1;
		this.p2 = p2;
	}
	
	public void print() {
		System.out.println("Triangle: ");
		p0.print();
		p1.print();
		p2.print();
		System.out.println();
	}

}
