#version 330 core

layout (location = 0) in vec2 aCorner;
layout (location = 1) in vec2 aTexCoord;

uniform mat4 uView;
uniform mat4 uProjection;
uniform vec3 uCenter;
uniform vec2 uSize;
uniform vec3 uCameraPos;

out vec2 vTexCoord;

void main() {
    vec3 toCamera = uCameraPos - uCenter;
    toCamera.y = 0.0;
    float len = length(toCamera);
    if (len < 0.0001) {
        toCamera = vec3(0.0, 0.0, 1.0);
    } else {
        toCamera /= len;
    }
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), toCamera));
    vec3 world = uCenter + right * aCorner.x * uSize.x + vec3(0.0, aCorner.y * uSize.y, 0.0);
    gl_Position = uProjection * uView * vec4(world, 1.0);
    vTexCoord = aTexCoord;
}
