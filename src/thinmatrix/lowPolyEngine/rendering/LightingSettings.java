package thinmatrix.lowPolyEngine.rendering;

public class LightingSettings {

	public static final LightingSettings TEMP_GLOBAL_LIGHT = new LightingSettings();

	public float sunDiffuseStrength = 0.95f;
	public float ambientStrength = 1.3f;
	public float ambientDirectionalBias = 0.5f;
	public float skyReflectionStrength = 0.02f;
	public float rimLightStrength = 0.02f;
	public float sunSpecularStrength = 0.01f;
	public float specularShinyness = 2.0f;

	public float filmicValue = 0;
	public float rrtValue = 0;
	public float basicValue = 0;

	public float brightness = 0f;
	public float contrast = 0.98f;
	public float saturation = 1.07f;


}
