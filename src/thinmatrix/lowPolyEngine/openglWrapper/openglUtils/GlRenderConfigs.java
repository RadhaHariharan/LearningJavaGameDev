package thinmatrix.lowPolyEngine.openglWrapper.openglUtils;

public class GlRenderConfigs {
	
	public boolean backfaceCulling = false;
	public boolean frontFaceCulling = false;
	public boolean alphaBlending = false;
	public boolean antialiasing = false;
	public boolean depthTesting = false;
	public boolean depthWriting = true;
	
	public void apply() {
		if(backfaceCulling||frontFaceCulling) {
			OpenglUtils.cullFaces(frontFaceCulling);
		}else {
			OpenglUtils.disableFaceCulling();
		}
		OpenglUtils.antialias(antialiasing);
		OpenglUtils.enableAlphaBlending(alphaBlending);
		OpenglUtils.enableDepthTest(depthTesting);
		OpenglUtils.enableDepthWriting(depthWriting);
	}

}
