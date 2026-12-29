#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:projection.glsl>
#include <sgvulkanite:lodframe.glsl>


layout(location = 0) out vec4 rayPoint;

void main() {
    vec2 p = vec2((gl_VertexIndex << 1) & 2, gl_VertexIndex & 2) * 2.0 - 1.0;
    gl_Position = vec4(p, 0.0, 1.0);
    rayPoint = inverse(ProjMat * ViewMat) * vec4(p, 0.5, 1.0);
}
