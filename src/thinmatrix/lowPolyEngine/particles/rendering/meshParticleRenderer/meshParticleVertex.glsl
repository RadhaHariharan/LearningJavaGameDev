#version 150

const vec3 SKY_COL = vec3(0.74, 0.7, 1.0);

in vec4 in_position;
in vec4 in_normal;
//instance attributes
in vec4 instance_colour;
in mat4 instance_modelMatrix;

out vec4 pass_colour;

uniform mat4 projectionViewMatrix;
uniform vec3 lightDirection;
uniform vec3 lightColour;

void main(void){
	gl_Position = projectionViewMatrix * instance_modelMatrix * in_position;
	vec3 normal = normalize((instance_modelMatrix * vec4(in_normal.xyz * 2.0 - 1.0, 0.0)).xyz);
	vec3 toLight = normalize(-lightDirection);

	float sunDiffuse = clamp(dot(normal, toLight), 0.0, 1.0);
	float skyDiffuse = 0.7 + 0.3 * clamp(normal.y, 0.0, 1.0);

	vec3 lighting = vec3(0.0);
	lighting += 1.2 * skyDiffuse  * SKY_COL;
	lighting += 0.86 * sunDiffuse * lightColour;

	pass_colour = vec4(instance_colour.rgb * lighting, instance_colour.a);
}
