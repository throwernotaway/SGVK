#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:projection.glsl>
#include <sgvulkanite:lodframe.glsl>

layout(location = 0) flat out mat4 InvProj;

void main() {
    vec2 p = vec2((gl_VertexIndex << 1) & 2, gl_VertexIndex & 2);
    gl_Position = vec4(p * 2.0 - 1.0, 0.0, 1.0);

    mat4 toDepth = CameraShift.w < 0.0 ? mat4(1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.5, 1.0) : mat4(1.0);
    InvProj = inverse(toDepth * ProjMat);
}
