#version 150

in vec4 in_position;

uniform mat4 projectionViewMatrix;
uniform mat4 modelMatrix;

void main(void){

    gl_Position = projectionViewMatrix * modelMatrix * in_position;

}