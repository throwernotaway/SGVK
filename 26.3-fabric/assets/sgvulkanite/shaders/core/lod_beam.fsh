#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:fog.glsl>
#include <minecraft:globals.glsl>
#include <sgvulkanite:lodframe.glsl>
#include <sgvulkanite:vanilla.glsl>

uniform sampler2D SeamDepth;

layout(location = 0) in vec4 vertexColor;
layout(location = 1) in vec3 relativePos;
layout(location = 2) flat in ivec2 beamChunk;

layout(location = 0) out vec4 fragColor;

void main() {

    if (slgSXRuLql(beamChunk, texelFetch(SeamDepth, ivec2(gl_FragCoord.xy), 0).r)) {
        discard;
    }
    vec3 fogPos = relativePos + CameraShift.xyz;
    fragColor = apply_fog(vertexColor, length(fogPos), max(length(fogPos.xz), abs(fogPos.y)),
        FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);
    fragColor.a = LodParams.w > 0.5 ? 0.0 : 1.0;
#ifdef EXACT_DEPTH
    gl_FragDepth = 0.5 * (FarFull[3][2] + FarFull[3][3]) * gl_FragCoord.w;
#endif
}
