package thinmatrix.lowPolyEngine.particles.loading;

import thinmatrix.lowPolyEngine.particles.particleEffects.params.ColourVar;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.FloatVar;
import thinmatrix.lowPolyEngine.particles.particleEffects.params.Vec3Var;
import thinmatrix.toolbox.readWrite.cbaFiles.CbaObject;

public class VarLoading {
	
	public static void loadVar(FloatVar variable, CbaObject data) throws Exception {
		String varName = variable.defaultName;
		variable.value = data.getFloat(varName, variable.value);
		variable.name = data.getString(varName + "VarName", variable.defaultName);
	}

	public static void loadVar(FloatVar variable, CbaObject data, float defaultValue) throws Exception {
		String varName = variable.defaultName;
		variable.value = data.getFloat(varName, defaultValue);
		variable.name = data.getString(varName + "VarName", variable.defaultName);
	}
	
	public static void loadVar(ColourVar variable, CbaObject data) {
		String varName = variable.defaultName;
		variable.value = data.getColour(varName, variable.value);
		variable.name = data.getString(varName + "VarName", variable.defaultName);
	}
	
	public static void loadVar(Vec3Var variable, CbaObject data) {
		String varName = variable.defaultName;
		variable.value.set(data.getVector3f(varName, variable.value));
		variable.name = data.getString(varName + "VarName", variable.defaultName);
	}

}
