#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:projection.glsl>
#include <sgvulkanite:lodframe.glsl>


layout(location = 0) flat out mat4 InvProj;

#ifdef ARENA_DEPTH


layout(std140) uniform LodIds {
    ivec4 IdArena;
};
#endif

void main() {
    vec2 p = vec2((gl_VertexIndex << 1) & 2, gl_VertexIndex & 2);
    gl_Position = vec4(p * 2.0 - 1.0, 0.0, 1.0);
#ifdef ARENA_DEPTH
    float arenaDepth = float(IdArena.x + 1) / 256.0;

    gl_Position.z = CameraShift.w < 0.0 ? arenaDepth * 2.0 - 1.0 : arenaDepth;
#endif

    mat4 toDepth = CameraShift.w < 0.0 ? mat4(1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.5, 1.0) : mat4(1.0);
    InvProj = inverse(toDepth * ProjMat);
}
