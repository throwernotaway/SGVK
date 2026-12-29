#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:projection.glsl>
#include <sgvulkanite:lodframe.glsl>
#include <sgvulkanite:lodlight.glsl>
#include <minecraft:light.glsl>
#include <sgvulkanite:modelquad.glsl>


uniform usamplerBuffer Quads;

layout(location = 0) out vec2 texCoord0;
layout(location = 1) out vec4 vertexColor;
layout(location = 2) out vec3 relativePos;
layout(location = 3) out vec2 tileLocal;

layout(location = 4) flat out uvec2 modelBits;

layout(location = 7) flat out vec2 wrapV;
layout(location = 5) flat out ivec4 maskTile;
layout(location = 6) flat out uvec2 maskBits;

void hide() {
    gl_Position = vec4(2.0, 2.0, 2.0, 1.0);
    texCoord0 = vec2(0.0);
    vertexColor = vec4(0.0);
    relativePos = vec3(0.0);
    tileLocal = vec2(0.0);
    modelBits = uvec2(0u);
    wrapV = vec2(0.0);
    maskTile = ivec4(0);
    maskBits = uvec2(0u);
}

void main() {
    int entryAt = (gl_VertexIndex >> 2) * 2;
    uvec4 entry = texelFetch(Quads, entryAt);
    uvec4 bakedLight = (entry.w & 32768u) != 0u ? texelFetch(Quads, entryAt + 1) : uvec4(0u);
    ModelQuad q;
    if (!sZXuGHHBlK(entry, bakedLight, true, q)) {
        hide();
        return;
    }
    swYOnWSjWC(entry, bakedLight, q, uint(gl_VertexIndex) & 3u, gl_Position, texCoord0, vertexColor, relativePos, tileLocal, modelBits, wrapV,
        maskTile, maskBits);
}
