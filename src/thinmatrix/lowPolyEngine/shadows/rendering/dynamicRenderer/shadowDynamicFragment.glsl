#version 150

in float pass_alpha;

out vec4 out_col;

void main(void){

	//gl_FragDepth = gl_FragCoord.z
	if(pass_alpha < 0.5){
		discard;//so glass doesn't cast shadow.
	}
	out_col = vec4(vec3(1.0, 0.0, 0.0), 1.0);
}
