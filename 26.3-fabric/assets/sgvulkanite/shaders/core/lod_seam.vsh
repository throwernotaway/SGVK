#version 330
#extension GL_ARB_separate_shader_objects : require

#ifndef VANILLA
#include <minecraft:projection.glsl>
#include <sgvulkanite:lodframe.glsl>


uniform usamplerBuffer Boxes;


const int CUBE[36] = int[](0, 1, 3, 0, 3, 2, 4, 6, 7, 4, 7, 5, 0, 4, 5, 0, 5, 1, 2, 3, 7, 2, 7, 6, 0, 2, 6, 0, 6, 4, 1, 5, 7, 1, 7, 3);
#endif

void main() {
#ifdef VANILLA
    vec2 p = vec2((gl_VertexIndex << 1) & 2, gl_VertexIndex & 2);
    gl_Position = vec4(p * 2.0 - 1.0, 0.0, 1.0);
#else
    uvec4 box = texelFetch(Boxes, gl_VertexIndex / 36);
    int c = CUBE[gl_VertexIndex % 36];
    ivec3 lo = ivec3(int(box.x), int(box.y), int(box.z)) * 16;
    ivec3 size = ivec3(16, (int(box.w) - int(box.y)) * 16, 16);
    ivec3 corner = lo + ivec3(c & 1, (c >> 1) & 1, (c >> 2) & 1) * size - CameraBlock.xyz;

    vec3 rel = (vec3(corner) - CameraFract.xyz) * 0.998;
    gl_Position = ProjMat * ViewMat * vec4(rel, 1.0);
#endif
}
