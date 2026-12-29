#version 330

#moj_import <minecraft:projection.glsl>
#moj_import <sgvulkanite:lodframe.glsl>


out vec4 rayPoint;

void main() {
    vec2 p = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2) * 2.0 - 1.0;
    gl_Position = vec4(p, 0.0, 1.0);
    rayPoint = inverse(ProjMat * ViewMat) * vec4(p, 0.5, 1.0);
}
