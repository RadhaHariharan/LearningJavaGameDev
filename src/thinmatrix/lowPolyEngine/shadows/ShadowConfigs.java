package thinmatrix.lowPolyEngine.shadows;

import org.lwjgl.opengl.GL14;

public class ShadowConfigs {
	
	protected int shadowMapSize = 2048;
	protected float shadowDistance = 200;
	protected float shadowBoxClampHeight = -1;
	protected float shadowBoxZOffset = 5;
	protected int depthBufferFormat = GL14.GL_DEPTH_COMPONENT16;
	
	public ShadowConfigs() {}

	public ShadowConfigs(int shadowMapSize, float shadowDistance, int depthBufferFormat, float shadowBoxClampHeight, float shadowBoxZOffset) {
		this.shadowMapSize = shadowMapSize;
		this.shadowBoxClampHeight = shadowBoxClampHeight;
		this.depthBufferFormat = depthBufferFormat;
		this.shadowBoxZOffset = shadowBoxZOffset;
		this.shadowDistance = shadowDistance;
	}
	
	public ShadowConfigs shadowMapSize(int size) {
		this.shadowMapSize = size;
		return this;
	}
	
	public ShadowConfigs depthFormat(int depthBufferFormat) {
		this.depthBufferFormat = depthBufferFormat;
		return this;
	}
	
	public ShadowConfigs shadowDistance(float distance) {
		this.shadowDistance = distance;
		return this;
	}
	
	public ShadowConfigs clampHeight(float height) {
		this.shadowBoxClampHeight = height;
		return this;
	}
	
	public ShadowConfigs zOffset(float offset) {
		this.shadowBoxZOffset = offset;
		return this;
	}

}
