#version 330

#moj_import <minecraft:projection.glsl>
#moj_import <sgvulkanite:lodframe.glsl>


flat out mat4 InvProj;

void main() {
    vec2 p = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    gl_Position = vec4(p * 2.0 - 1.0, 0.0, 1.0);

    mat4 toDepth = CameraShift.w < 0.0 ? mat4(1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.5, 1.0) : mat4(1.0);
    InvProj = inverse(toDepth * ProjMat);
}
