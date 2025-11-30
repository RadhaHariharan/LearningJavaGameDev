#version 150

in vec2 in_position;

in vec4 instance_texOffsets;//4 shorts
in vec4 instance_otherInfo;//blend, 0, 0, alpha
in mat4 instance_modelViewMatrix;

out vec2 pass_textureCoords1;
out vec2 pass_textureCoords2;
out float pass_blend;
out float pass_alpha;

uniform mat4 projectionMatrix;
uniform float numberOfRows;

void main(void){

	gl_Position = projectionMatrix * instance_modelViewMatrix * vec4(in_position, 0.0, 1.0);

	vec2 textureCoords = in_position + vec2(0.5, 0.5);
	textureCoords.y = 1.0 - textureCoords.y;
	textureCoords /= numberOfRows;

	pass_textureCoords1 = textureCoords + instance_texOffsets.xy;
	pass_textureCoords2 = textureCoords + instance_texOffsets.zw;
	pass_blend = instance_otherInfo.r;
	pass_alpha = instance_otherInfo.a;


}
