#version 150

const float NEG_BRIGHT_DAMP = 0.4;
const vec3 SKY_COL = vec3(0.5, 0.75, 1.0);

in vec4 in_position;
in vec4 in_normal;
in vec4 in_colour;

out vec3 pass_colour;
out vec4 pass_shadowMapCoords;
out vec3 pass_worldPos;
out vec3 pass_normal;

uniform mat4 shadowMapSpace;
uniform mat4 projectionViewMatrix;


void main(void){

	pass_shadowMapCoords = shadowMapSpace * in_position;
	pass_worldPos = in_position.xyz;
	gl_Position = projectionViewMatrix * in_position;

	pass_normal = in_normal.xyz * 2.0 - 1.0;
	pass_colour = in_colour.rgb;

}
