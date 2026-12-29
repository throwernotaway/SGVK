#version 330
#extension GL_ARB_separate_shader_objects : require

#ifdef VANILLA
uniform sampler2D VanillaDepth;
#endif

void main() {
#ifdef VANILLA

    if (texelFetch(VanillaDepth, ivec2(gl_FragCoord.xy), 0).r == 0.0) {
        discard;
    }
    gl_FragDepth = 0.0;
#endif
}
