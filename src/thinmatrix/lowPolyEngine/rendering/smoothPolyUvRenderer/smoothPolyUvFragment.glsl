#version 150

const vec3 GROUND_COL = vec3(0.8, 1.0, 0.5);
const vec3 SKY_COL = vec3(0.8, 0.8, 1.0);
const float LOWEST_ALPHA = 0.4;

in vec4 pass_colour;
in vec3 pass_worldPos;
in vec3 pass_worldNormal;
in vec4 pass_material;//spec, shinyness, anchor, flex
in float pass_phongShinyness;
in vec4 pass_shadowMapCoords;
in vec2 pass_texCoords;

out vec4 out_colour;

uniform sampler2D shadowMap;
uniform sampler2D textureMap;
uniform vec3 cameraPosition;
uniform vec3 lightDirection;
uniform vec3 lightColour;
uniform float fogDensity;
uniform float alpha;
uniform float useTexture;
uniform vec4 tintColour;

const int PCF_COUNT = 4;
const float RADIUS = 0.0004;
const float SAMPLE_WEIGHT = 1.0 / (PCF_COUNT * PCF_COUNT);
const vec2 START_OFFSET = vec2(0.5 - 0.5 * PCF_COUNT);

vec2 random2(vec2 st){
    st = vec2( dot(st,vec2(127.1,311.7)),
              dot(st,vec2(269.5,183.3)) );
    return fract(sin(st)*43758.5453123);
}

float calculateShadow(sampler2D map, vec4 shadowMapCoords){
	float total = 0.0;
	for(int x=0;x<PCF_COUNT;x++){
		for(int y=0;y<PCF_COUNT;y++){
				vec2 samplePos = START_OFFSET + vec2(x, y);
				vec2 jitter = random2(gl_FragCoord.xy + vec2(13278*x, 321*y));
				vec2 coords = shadowMapCoords.xy+(samplePos+jitter)*RADIUS;
				float objectDepth = texture(map, coords).r;
				float factor = shadowMapCoords.z > objectDepth ? 0.0: 1.0;
				if(shadowMapCoords.z > 1.0){//objects outside the shadow box range, by default lit-up
					factor = 1.0;
				}
				total += factor * SAMPLE_WEIGHT;
			}
	}
	return total;
}

void main(void){

	vec3 normal = normalize(pass_worldNormal);
	vec3 toCamera = normalize(cameraPosition - pass_worldPos);
	vec3 toLight = normalize(-lightDirection);//already normalized?
	vec3 reflectedView = reflect(-toCamera, normal);

	//float snow = smoothstep(0.2, 0.6, clamp(normal.y, 0, 1)) * 0.4;
	//use to mix snow col with pass_colour

	float sunDiffuse = clamp(dot(normal, toLight), 0.0, 1.0);
	float skyDiffuse = 0.7 + 0.3 * clamp(normal.y, 0.0, 1.0);
	float fresnel = pow(1.0 - clamp(dot(toCamera, normal), 0.0, 1.0), 2);
	float sunSpecular = pow(clamp(dot(reflectedView, -lightDirection), 0.0, 1.0), 2.0) * (0.8 + 5.0 * fresnel);
	float rimLight = fresnel;
	float skyReflection = smoothstep(0.0, 0.6, reflectedView.y) * (0.4 + 0.6 * fresnel);//use shinyness

	float shadow = calculateShadow(shadowMap, pass_shadowMapCoords);

	vec3 lighting = vec3(0.0);

	lighting += 1.4 * skyDiffuse  * SKY_COL;
	lighting += 1.3 * sunDiffuse * shadow * lightColour;

	vec4 textureColour = texture(textureMap, pass_texCoords);
	textureColour.rgb = pow(textureColour.rgb, vec3(2.2));
	textureColour.rgb = mix(textureColour.rgb, tintColour.rgb, tintColour.a);
	float textureAlpha = textureColour.a * useTexture;
	vec3 finalColour = mix(pass_colour.rgb, textureColour.rgb, textureAlpha) * lighting;
	finalColour += 0.03 * skyReflection * SKY_COL * skyDiffuse;
	finalColour += 0.04 * rimLight * SKY_COL;
	finalColour += 0.09 * sunSpecular * shadow * lightColour;

	float dis = length(cameraPosition - pass_worldPos);
	float visibility = clamp(exp(-pow(dis * fogDensity, 3.5)), 0.0, 1.0);
	finalColour = pow(finalColour, vec3(0.4545));
	finalColour = mix(vec3(0.82, 0.9, 0.81), finalColour, visibility);

	out_colour = vec4(finalColour, alpha * mix(LOWEST_ALPHA, 1.0, pass_colour.a));

}
