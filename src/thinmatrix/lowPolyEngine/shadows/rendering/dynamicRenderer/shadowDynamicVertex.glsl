#version 150

const float PI = 3.1415926535897932384626433832795;

in vec4 in_position;
in vec4 in_normal;
in vec4 in_colour;//alpha is mat factor
in vec4 in_material;//spec, shinyness, anchor, flex

out float pass_alpha;

uniform float useAlphaIndicator;
uniform mat4 modelMatrix;
uniform mat4 projectionViewMatrix;
uniform float maxAnchorHeight;

uniform float time;

vec4 windEffect(vec4 worldPos){
	float heightFromAnchor = max(0.0, in_position.y - (in_material.z * maxAnchorHeight));
	float amplitude = heightFromAnchor * in_material.w;//material flexibility
	float wave = sin(2.0 * PI * time + (worldPos.z+worldPos.x) * 0.8);
	float wave2 = sin(2.0 * PI * (time + worldPos.z+worldPos.x) * 2.0);
	worldPos.x += (wave + wave2 * 0.4) * 0.06 * amplitude;
	worldPos.z -= (wave - wave2 * 0.4) * 0.03 * amplitude;
	return worldPos;
}

void main(void){

	vec4 worldPos = modelMatrix * in_position;
	pass_alpha = useAlphaIndicator > 0.5 ? in_normal.w : 1.0;
	worldPos = windEffect(worldPos);
	gl_Position = projectionViewMatrix * worldPos;

}
