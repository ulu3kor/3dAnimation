#version 300 es

layout (location = 0) in vec3 aPosition;
layout (location = 1) in vec3 aColor;

uniform mat4 uMVPMatrix;
uniform float uTime;   // 👈 NEW (time)

out vec3 vColor;

void main() {

    // Shape deformation (pulsing effect)
    float deform = sin(uTime + aPosition.y * 4.0) * 0.2;

    vec3 newPosition = aPosition + normalize(aPosition) * deform;

    gl_Position = uMVPMatrix * vec4(newPosition, 1.0);
    vColor = aColor;
}
