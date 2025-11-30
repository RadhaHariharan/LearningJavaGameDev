package thinmatrix.lowPolyEngine.particles.loading;

import org.lwjgl.util.vector.Vector3f;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.*;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

import java.util.List;

public class ParticleParamLoader {
	
	public static ParticleEffectParams loadParams(List<CbaObject> allData) throws Exception{
		ParticleEffectParams params = new ParticleEffectParams();
		for(CbaObject data : allData) {
			params.addParam(loadParameter(data));
		}
		return params;
	}
	
	public static ParticleEffectParam loadParameter(CbaObject data) throws Exception{
		String type = data.getString("type");
		if(type.equals("float")) {
			return loadFloatParam(data);
		}else if(type.equals("colour")){
			return loadColourParam(data);
		}else if(type.equals("vec3")){
			return loadVec3Param(data);
		}else {
			throw new ProgramError("No parameter type "+type +" for particles.");
		}
	}
	
	private static ParticleEffectParam loadFloatParam(CbaObject data) throws Exception{
		String id = data.getString("varName");
		float value = data.getFloat("value");
		return new FloatParam(id, value);
	}
	
	private static ParticleEffectParam loadColourParam(CbaObject data) throws Exception{
		String id = data.getString("varName");
		Colour colour = data.getColour("value");
		return new ColourParam(id, colour);
	}
	
	private static ParticleEffectParam loadVec3Param(CbaObject data)throws Exception{
		String id = data.getString("varName");
		Vector3f value = data.getVector3f("value");
		return new Vec3Param(id, value);
	}

}
