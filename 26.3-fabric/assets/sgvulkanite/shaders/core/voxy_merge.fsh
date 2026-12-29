#version 330
#extension GL_ARB_separate_shader_objects : require


uniform sampler2D LodDepth;

layout(std140) uniform VoxyDepth {
    mat4 ToVanilla;
    vec4 Flags;
};

void main() {
    ivec2 p = ivec2(gl_FragCoord.xy);
    float r = texelFetch(LodDepth, p, 0).r;
    if (r <= 0.0 || r >= 1.0) {
        discard;
    }
    vec2 size = vec2(textureSize(LodDepth, 0));
    vec2 ndc = (gl_FragCoord.xy / size) * 2.0 - 1.0;
    vec4 clip = ToVanilla * vec4(ndc, (1.0 - r) * 2.0 - 1.0, 1.0);
    gl_FragDepth = clamp(clip.z / clip.w, 1.0e-7, 1.0);
}
