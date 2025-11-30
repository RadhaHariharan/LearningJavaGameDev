#version 150

out vec4 out_colour;

in vec2 pass_textureCoords1;
in vec2 pass_textureCoords2;
in float pass_blend;
in float pass_alpha;

uniform sampler2D particleTexture;
uniform vec3 lighting;

void main(void){

	vec4 colour1 = texture(particleTexture, pass_textureCoords1);
	vec4 colour2 = texture(particleTexture, pass_textureCoords2);

	out_colour = mix(colour1, colour2, pass_blend);
	out_colour.rgb *= lighting;

	out_colour = vec4(pow(out_colour.rgb, vec3(0.4545)), out_colour.a * pass_alpha);

}
