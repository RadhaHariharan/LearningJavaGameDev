package thinmatrix.toolbox.colours;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.objectPools.Vec3Pool;

import java.awt.*;
import java.nio.FloatBuffer;

public class Colour{
	
	public static final Colour WHITE = new Colour(1f, 1f, 1f);
	public static final Colour RED = new Colour(1f, 0, 0);
	
	private static final float GAMMA = 2.2f;

	private Vector3f col = new Vector3f();
	private float a = 1;
	
	public Colour() {
	}
	
	public Colour(Colour colour) {
		this.col.set(colour.col);
		this.a = colour.a;
	}

	public Colour(Colour colour, float alpha) {
		this.col.set(colour.col);
		this.a = alpha;
	}

	public Colour(float r, float g, float b) {
		col.set(r, g, b);
	}

	public Colour(Vector3f colour) {
		col.set(colour);
	}
	
	public Colour(Vector3f colour, float alpha) {
		col.set(colour);
		this.a = alpha;
	}

	public Colour(float r, float g, float b, float a) {
		col.set(r, g, b);
		this.a = a;
	}

	public Colour(int r, int g, int b) {
		col.set(r / 255f, g / 255f, b / 255f);
	}
	
	public Colour(byte r, byte g, byte b, byte a) {
		col.set(r / 255f, g / 255f, b / 255f);
		this.a = a/255f;
	}
	
	public byte[] asByteArray() {
		return new byte[] {(byte) (col.x * 255), (byte) (col.y * 255), (byte) (col.z * 255),  (byte) (a * 255)};
	}
	
	public byte getAlphaByte() {
		return (byte) (a * 255);
	}
	
	public byte[] asByteArrayNoAlpha() {
		return new byte[] {(byte) (col.x * 255), (byte) (col.y * 255), (byte) (col.z * 255)};
	}

	public Vector3f getVector() {
		return col;
	}
	
	public Colour toLinearSpace() {
		col.x = (float) Math.pow(col.x, GAMMA);
		col.y = (float) Math.pow(col.y, GAMMA);
		col.z = (float) Math.pow(col.z, GAMMA);
		return this;
	}

	/**
	 * @return A float buffer containing the colour in RGBA order. The float buffer is newly created. The caller of this method now owns it and should release it after use.
	 */
	public FloatBuffer getAsDirectFloatBuffer() {
		FloatBuffer buffer = DataUtils.createDirectFloatBuffer(4);
		buffer.put(new float[] {col.x, col.y, col.z, a});
		buffer.flip();
		return buffer;
	}

	public float getR() {
		return col.x;
	}

	public float getG() {
		return col.y;
	}

	public float getB() {
		return col.z;
	}

	public float getA() {
		return a;
	}

	public Colour duplicate() {
		return new Colour(this);
	}

	public void multiplyBy(Colour colour) {
		this.col.x *= colour.col.x;
		this.col.y *= colour.col.y;
		this.col.z *= colour.col.z;
	}

	public void setColourInts(int r, int g, int b) {
		col.set(r / 255f, g / 255f, b / 255f);
	}

	public void set(float r, float g, float b) {
		col.set(r, g, b);
	}

	public void set(Vector3f colour) {
		col.set(colour);
	}

	public void set(Colour colour) {
		this.col.set(colour.col);
		this.a = colour.a;
	}

	public void set(float r, float g, float b, float a) {
		col.set(r, g, b);
		this.a = a;
	}

	public void setR(float r) {
		col.x = r;
	}

	public void setG(float g) {
		col.y = g;
	}

	public void setB(float b) {
		col.z = b;
	}
	
	public void setAlpha(float a) {
		this.a = a;
	}

	public boolean isEqualTo(Colour colour) {
		return (col.x == colour.col.x && col.y == colour.col.y && col.z == colour.col.z && a == colour.a);
	}

	public Colour scale(float value) {
		col.scale(value);
		return this;
	}
	
	public void increaseColour(float r, float g, float b) {
		col.x += r;
		col.y += g;
		col.z += b;
	}

	/**
	 * @return The luminance value of the colour. This is a value between 0 and 1 representing the brightness of the colour.
	 */
	public float getLuminance(){
		return (0.2126f * col.x) + (0.7152f * col.y) + (0.0722f * col.z);
	}

	public String toString() {
		return ("(" + col.x + ", " + col.y + ", " + col.z + ")");
	}
	
	public float length() {
		return (float) Math.sqrt(lengthSquared());
	}

	public float lengthSquared() {
		return col.lengthSquared();
	}
	
	public HsvColour convertToHsv() {
		float[] hsv = new float[3];
		Color.RGBtoHSB((int) (col.x * 255), (int) (col.y * 255), (int) (col.z * 255), hsv);
		return new HsvColour(hsv[0], hsv[1], hsv[2]);
	}

	public static Colour sub(Colour colLeft, Colour colRight, Colour dest) {
		if (dest == null) {
			Vector3f newCol = Vector3f.sub(colLeft.col, colRight.col, Vec3Pool.get());
			Colour col = new Colour(newCol);
			Vec3Pool.release(newCol);
			return col;
		} else {
			Vector3f.sub(colLeft.col, colRight.col, dest.col);
			return dest;
		}
	}

	public static float calculateDifference(Colour colA, Colour colB) {
		return Colour.sub(colB, colA, null).length();
	}

	public static Colour hsvToRgb(float hue, float saturation, float value) {
		int h = (int) (hue * 6);
		float f = hue * 6 - h;
		float p = value * (1 - saturation);
		float q = value * (1 - f * saturation);
		float t = value * (1 - (1 - f) * saturation);
		switch (h) {
		case 0:
			return new Colour(value, t, p);
		case 1:
			return new Colour(q, value, p);
		case 2:
			return new Colour(p, value, t);
		case 3:
			return new Colour(p, q, value);
		case 4:
			return new Colour(t, p, value);
		case 5:
			return new Colour(value, p, q);
		default:
			return new Colour();
		}
	}

	public static Colour mix(Colour colour1, Colour colour2, float blend, Colour dest) {
		float colour1Weight = 1 - blend;
		float r = (colour1Weight * colour1.col.x) + (blend * colour2.col.x);
		float g = (colour1Weight * colour1.col.y) + (blend * colour2.col.y);
		float b = (colour1Weight * colour1.col.z) + (blend * colour2.col.z);
		if (dest == null) {
			return new Colour(r, g, b);
		} else {
			dest.set(r, g, b);
			return dest;
		}
	}

	public static Colour add(Colour colour1, Colour colour2, Colour dest) {
		if (dest == null) {
			return new Colour(Vector3f.add(colour1.col, colour2.col, null));
		} else {
			Vector3f.add(colour1.col, colour2.col, dest.col);
			return dest;
		}
	}

	public static Colour fromBytes(byte[] rgba) {
		return new Colour(rgba[0], rgba[1], rgba[2], rgba[3]);
	}
	
	public static Colour hex(String hex) {
		Color color = Color.decode(hex);
		return new Colour(color.getRed(), color.getGreen(), color.getBlue());
	}
	

}
