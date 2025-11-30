#version 150

const float BRIGHTNESS_EFFECT = 0.5;
const float PI = 3.1415926535897932384626433832795;

in vec4 in_position;//x,y,z, 3 floats
in vec4 in_normal;//nx,ny,nz,alpha/partId - 10_10_10_2 format
in vec4 in_colour;//r,g,b,matFactor - 4 bytes
in vec4 in_material;//spec, shinyness, anchor, flex - 4 bytes
in vec2 in_texCoords;//u,v - 2 shorts

out vec4 pass_colour;
out vec3 pass_worldPos;
out vec3 pass_worldNormal;
out vec4 pass_material;
out float pass_phongShinyness;
out vec4 pass_shadowMapCoords;
out vec2 pass_texCoords;

uniform mat4 shadowMapSpace;
uniform float maxAnchorHeight;
uniform mat4 projectionViewMatrix;
uniform mat4 modelMatrix;
uniform vec4 tintColour;
uniform float useAlphaIndicator;//treat the in_normal.w indicator as alpha, not material part ID
uniform vec3 materialColours[4];
uniform float materialFactor;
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

vec3 getCustomMaterial(){
	float indicator = mix(in_normal.w, 0.0, useAlphaIndicator);//in_normal.w can have values of 0, 0.333, 0.666, or 1.0
	indicator = 3 * indicator + 0.1;//0.1 is arbitrary padding to ensure it's above the relevant integer
	int index = int(indicator);
	return materialColours[index];
}

void main(void){

	vec4 worldPos = modelMatrix * in_position;
	pass_shadowMapCoords = shadowMapSpace * worldPos;
	worldPos = windEffect(worldPos);
	pass_texCoords = in_texCoords;
	pass_worldPos = worldPos.xyz;
	gl_Position = projectionViewMatrix * worldPos;
	pass_worldNormal = (modelMatrix * vec4(in_normal.xyz * 2.0 - 1.0, 0.0)).xyz;

	float brightness = (in_colour.r + in_colour.g + in_colour.b)/3.0;
	brightness = (1.0 - BRIGHTNESS_EFFECT) + BRIGHTNESS_EFFECT * brightness;

	vec3 customColour = getCustomMaterial();
	vec3 colour = mix(in_colour.rgb, customColour*brightness, materialFactor * in_colour.a);

	pass_phongShinyness = 100.0 * (in_material.y * in_material.y);
	pass_material = in_material;
	float alpha = useAlphaIndicator > 0.5 ? in_normal.w : 1.0;
	pass_colour = vec4(mix(colour, tintColour.rgb, tintColour.a), alpha);

}
