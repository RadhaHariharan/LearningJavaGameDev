package thinmatrix.lowPolyEngine.openglWrapper.shaders;

import org.lwjgl.opengl.GL20;

public class UniformSampler extends Uniform {

	private int currentValue = 0;
	private boolean used = false;

	public UniformSampler(String name) {
		super(name);
	}

	public int getBankId() {
		return currentValue;
	}

	public void loadTexUnit(int texUnit) {
		if (used && currentValue == texUnit) {
			return;
		}
		GL20.glUniform1i(super.getLocation(), texUnit);
		this.used = true;
		this.currentValue = texUnit;
	}

}
