#version 150

in vec4 pass_colour;

out vec4 out_colour;

void main(void){

	out_colour = vec4(pow(pass_colour.rgb, vec3(0.4545)), pass_colour.a);

}
