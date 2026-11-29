#version 330 core

in vec2 vTexCoord;

uniform sampler2D uTexture;

out vec4 fragColor;

void main() {
    vec4 texel = texture(uTexture, vTexCoord);
    if (texel.a < 0.35) {
        discard;
    }
    fragColor = vec4(texel.rgb, 1.0);
}
