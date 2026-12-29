#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:projection.glsl>
#include <sgvulkanite:lodframe.glsl>



uniform usamplerBuffer Beams;

layout(location = 0) out vec4 vertexColor;
layout(location = 1) out vec3 relativePos;
layout(location = 2) flat out ivec2 beamChunk;

void main() {
    int corner = gl_VertexIndex % 6;
    uvec4 beam = texelFetch(Beams, gl_VertexIndex / 6);
    ivec3 block = ivec3(int(beam.x), int(beam.y & 8191u) - 4096, int(beam.z));
    float height = float(beam.y >> 13);

    const int CORNERS[6] = int[](0, 1, 2, 2, 1, 3);
    int k = CORNERS[corner];
    vec3 axis = vec3(block - CameraBlock.xyz) + vec3(0.5, 0.0, 0.5) - CameraFract.xyz;
    vec2 toCamera = -axis.xz;
    float dist = max(length(toCamera), 1.0e-3);
    vec2 side = vec2(-toCamera.y, toCamera.x) / dist;
    float halfWidth = max(0.2, 0.5 * dist / max(ModelFar.y, 1.0));
    vec3 rel = axis + vec3(side.x, 0.0, side.y) * ((k & 1) == 0 ? -halfWidth : halfWidth) + vec3(0.0, (k & 2) == 0 ? 0.0 : height, 0.0);
    float theta;
    vec2 bendDir;
    rel = soxJVzkkNJ(rel, theta, bendDir);
    relativePos = rel;
    gl_Position = theta > sRtKttoKAL() ? vec4(2.0, 2.0, 2.0, 1.0) : svqMCOuQEW(rel) ? snDALIwXPk(rel) : ProjMat * ViewMat * vec4(rel, 1.0);
    uint c = beam.w;
    vertexColor = vec4(float((c >> 16) & 255u), float((c >> 8) & 255u), float(c & 255u), 255.0) / 255.0;
    beamChunk = block.xz >> 4;
}
