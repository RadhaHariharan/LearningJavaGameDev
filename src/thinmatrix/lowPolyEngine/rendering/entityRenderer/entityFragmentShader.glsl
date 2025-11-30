#version 150

in vec3 pass_colour;

out vec4 out_colour;

void main(void){

	out_colour = vec4(pow(pass_colour, vec3(0.4545)), 1.0);

}
