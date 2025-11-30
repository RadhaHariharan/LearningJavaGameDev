#version 150

const vec3 GROUND_COL = vec3(0.8, 1.0, 0.5);
const vec3 SKY_COL = vec3(0.5, 0.7, 1.0);
const float LOWEST_ALPHA = 0.4;

in vec4 pass_colour;
in vec3 pass_worldPos;
in vec3 pass_worldNormal;
in vec4 pass_material;//spec, shinyness, anchor, flex
in float pass_phongShinyness;
in vec4 pass_shadowMapCoords;

out vec4 out_colour;

uniform sampler2D shadowMap;
uniform vec3 cameraPosition;
uniform vec3 lightDirection;
uniform vec3 lightColour;
uniform float fogDensity;
uniform float alpha;

uniform float ambientStrength = 1.4;
uniform float ambientDirectionalBias = 0.3;

uniform float sunDiffuseStrength = 1.3;
uniform float skyReflectionStrength = 0.03;
uniform float rimLightStrength = 0.02;
uniform float sunSpecularStrength = 0.045;
uniform float specularShinyness = 2.0;

uniform float brightness = 0.0;
uniform float contrast = 1.0;
uniform float saturation = 1.0;

uniform float filmicValue = 0.0;
uniform float rrtValue = 0.0;
uniform float basicValue = 0.0;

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

vec3 RRTAndODTFit(vec3 v) {
	vec3 a = v * (v + 0.0245786) - 0.000090537;
	vec3 b = v * (0.983729 * v + 0.4329510) + 0.238081;
	return a / b;
}

vec3 toneMapFilmic(vec3 x) {
	x = max(vec3(0.0), x - 0.004);
	return (x * (6.2 * x + 0.5)) / (x * (6.2 * x + 1.7) + 0.06);
}

vec3 toneMapBasic(vec3 x) {
	return x / (x + vec3(1.0));
}

vec3 toneMapExposure(vec3 x){
	return vec3(1.0) - exp(-x * basicValue);
}

vec3 adjustColour(vec3 colour, float brightness, float contrast, float saturation) {
	// 1. Adjust brightness
	colour += brightness;

	// 2. Adjust contrast (pivot around 0.5)
	colour = (colour - 0.5) * contrast + 0.5;

	// 3. Adjust saturation
	float luminance = dot(colour, vec3(0.2126, 0.7152, 0.0722)); // standard luminance weights
	vec3 gray = vec3(luminance);
	colour = mix(gray, colour, saturation);

	return colour;
}

void main(void){

	vec3 normal = normalize(pass_worldNormal);
	vec3 toCamera = normalize(cameraPosition - pass_worldPos);
	vec3 toLight = normalize(-lightDirection);//already normalized?
	vec3 reflectedView = reflect(-toCamera, normal);

	//float snow = smoothstep(0.2, 0.6, clamp(normal.y, 0, 1)) * 0.4;
	//use to mix snow col with pass_colour

	float sunDiffuse = clamp(dot(normal, toLight), 0.0, 1.0);


	float skyDiffuse = (1 - ambientDirectionalBias) + ambientDirectionalBias * clamp(normal.y, 0.0, 1.0);
	float fresnel = pow(1.0 - clamp(dot(toCamera, normal), 0.0, 1.0), 2);
	float sunSpecular = pow(clamp(dot(reflectedView, -lightDirection), 0.0, 1.0), specularShinyness) * (0.8 + 5.0 * fresnel);
	float rimLight = fresnel;
	float skyReflection = smoothstep(0.0, 0.6, reflectedView.y) * (0.4 + 0.6 * fresnel);//use shinyness

	float shadow = calculateShadow(shadowMap, pass_shadowMapCoords);

	vec3 groundColor = vec3(0.95, 0.85, 0.75) * ambientDirectionalBias;
	float t = 0.5 * (normal.y + 1.0); // from -1 to 1 → 0 to 1
	vec3 hemisphereLight = mix(groundColor, SKY_COL, t);


	vec3 lighting = vec3(0.0);

	lighting += ambientStrength * hemisphereLight;
	lighting += sunDiffuseStrength * sunDiffuse * shadow * lightColour;

	vec3 finalColour = pass_colour.rgb * lighting;
	finalColour += skyReflectionStrength * skyReflection * SKY_COL * skyDiffuse;//don't use sky diffuse any more, or?
	finalColour += rimLightStrength * rimLight * SKY_COL;
	finalColour += sunSpecularStrength * sunSpecular * shadow * lightColour;

	float dis = length(cameraPosition - pass_worldPos);
	float visibility = clamp(exp(-pow(dis * fogDensity, 3.5)), 0.0, 1.0);



	//finalColour = toneMapFilmic(finalColour);
	//finalColour = toneMapExposure(finalColour);
	//finalColour = toneMapBasic(finalColour);
	finalColour = adjustColour(finalColour, brightness, contrast, saturation);
	finalColour = pow(finalColour, vec3(0.4545));
	finalColour = mix(vec3(0.82, 0.9, 0.81), finalColour, visibility);

	out_colour = vec4(finalColour, alpha * mix(LOWEST_ALPHA, 1.0, pass_colour.a));

}
