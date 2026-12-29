#version 330

#moj_import <minecraft:fog.glsl>
#moj_import <sgvulkanite:lodframe.glsl>
#moj_import <sgvulkanite:vanilla.glsl>

uniform sampler2D SeamDepth;

in vec4 vertexColor;
in vec3 relativePos;
flat in ivec2 beamChunk;

out vec4 fragColor;

void main() {
#ifdef EXACT_DEPTH


    gl_FragDepth = 0.5 * (FarFull[3][2] + FarFull[3][3]) * gl_FragCoord.w;
#endif

    if (smQvQIprBv(beamChunk, texelFetch(SeamDepth, ivec2(gl_FragCoord.xy), 0).r)) {
        discard;
    }
    vec3 fogPos = relativePos + CameraShift.xyz;
    fragColor = socOHznoeV(vertexColor, length(fogPos), max(length(fogPos.xz), abs(fogPos.y)),
        FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);
    fragColor.a = LodParams.w > 0.5 ? 0.0 : 1.0;
}
