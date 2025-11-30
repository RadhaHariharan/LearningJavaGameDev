#version 150

in vec2 in_position;

out vec2 pass_textureCoords;

void main(void){

	pass_textureCoords = in_position * 0.5 + 0.5;
	gl_Position = vec4(in_position, 0.0, 1.0);

}
