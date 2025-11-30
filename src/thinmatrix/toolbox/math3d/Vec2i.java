package thinmatrix.toolbox.math3d;

public class Vec2i {

    public int x;
    public int z;

    public Vec2i(int x, int z) {
        this.x = x;
        this.z = z;
    }
    

    public Vec2i(Vec2i other) {
    	this.x = other.x;
    	this.z = other.z;
    }

    public void set(int x, int z) {
        this.x = x;
        this.z = z;
    }
    
    public void increase(int dx, int dz) {
    	this.x += dx;
    	this.z += dz;
    }

    public void set(Vec2i other) {
    	this.x = other.x;
    	this.z = other.z;
    }
    
    /**
     * Flips the x and z coordinates.
     */
    public void flip() {
    	int temp = x;
    	this.x = z;
    	this.z = temp;
    }
    
    @Override
    public String toString() {
        return x + ", "+z;
    }
}
