#version 330
#extension GL_ARB_separate_shader_objects : require



uniform sampler2D VanillaDepth;

void main() {
    ivec2 full = textureSize(VanillaDepth, 0) - 1;
    ivec2 p = ivec2(gl_FragCoord.xy) * 2;
    float d = texelFetch(VanillaDepth, min(p, full), 0).r;
    d = min(d, texelFetch(VanillaDepth, min(p + ivec2(1, 0), full), 0).r);
    d = min(d, texelFetch(VanillaDepth, min(p + ivec2(0, 1), full), 0).r);
    d = min(d, texelFetch(VanillaDepth, min(p + ivec2(1, 1), full), 0).r);
    gl_FragDepth = d;
}
