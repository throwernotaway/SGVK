#version 330


layout(std140) uniform LodIds {
    ivec4 IdArena;
};

void main() {
    vec2 p = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    gl_Position = vec4(p * 2.0 - 1.0, float(IdArena.x + 1) / 256.0, 1.0);
}
