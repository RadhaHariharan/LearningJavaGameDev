#version 150

const float NEG_BRIGHT_DAMP = 0.4;

in vec4 in_position;
in vec4 in_normal;
in vec4 in_colour;

out vec3 pass_colour;

uniform mat4 projectionViewMatrix;
uniform vec3 lightDirection;
uniform vec3 lightColour;
uniform vec3 lightSettings;//ambient, diffuse, shade
uniform mat4 modelMatrix;
uniform vec4 tintColour;
uniform float time;

vec3 calculateLighting(){
	vec4 normal = modelMatrix * vec4(in_normal.xyz * 2.0 - 1.0, 0.0);
	float brightness = dot(-lightDirection, normal.xyz);
	brightness = mix(brightness, brightness * lightSettings.z, step(0.0, -brightness));
	return (lightColour * lightSettings.x) + (brightness * lightColour * lightSettings.y);
}

void main(void){

	gl_Position = projectionViewMatrix * modelMatrix * in_position;
	vec3 lighting = calculateLighting();
	vec3 colour = mix(in_colour.rgb, tintColour.rgb, tintColour.a);
	pass_colour = colour.rgb * lighting;

}
