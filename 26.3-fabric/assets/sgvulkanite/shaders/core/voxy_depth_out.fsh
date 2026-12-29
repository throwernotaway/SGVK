#version 330
#extension GL_ARB_separate_shader_objects : require



uniform sampler2D LodDepth;
uniform sampler2D VanillaDepth;

layout(std140) uniform VoxyDepth {
    mat4 ToVanilla;
    vec4 Flags;
};

layout(location = 0) out vec4 fragColor;

void main() {
    ivec2 p = ivec2(gl_FragCoord.xy);
    float lod = texelFetch(LodDepth, p, 0).r;
    float vanilla = texelFetch(VanillaDepth, p, 0).r;
    float d = vanilla != 0.0 ? (Flags.x != 0.0 ? 0.0 : 1.0) : 1.0 - lod;
    fragColor = vec4(d, 0.0, 0.0, 1.0);
}
