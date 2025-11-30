#version 150

in vec2 in_position;

out vec2 pass_textureCoords;
out vec2 pass_blurTextureCoords;

uniform vec4 transform;
uniform float flipTexture;
uniform mat2 rotation;

void main(void){
	
	pass_textureCoords = in_position;
	pass_textureCoords.y = mix(pass_textureCoords.y, 1.0 - pass_textureCoords.y, flipTexture);

	//rotation doesn't work properly - but it works just enough for what I need. I'll fix it properly one day!
	vec2 vertexPos = vec2(in_position);
	vertexPos -= vec2(0.5);
	vertexPos *= rotation;
	vertexPos += vec2(0.5);

	vec2 screenPosition = vertexPos * transform.zw + transform.xy;

	pass_blurTextureCoords = vec2(screenPosition.x, 1.0 - screenPosition.y);
	screenPosition.x = screenPosition.x * 2.0 - 1.0;
	screenPosition.y = screenPosition.y * -2.0 + 1.0;
	gl_Position = vec4(screenPosition, 0.0, 1.0);

}
