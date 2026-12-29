#version 330



layout(std140) uniform CloudDepth {

    mat4 LodToVanilla;

    vec4 Size;
};

uniform sampler2D MainDepth;
uniform sampler2D LodDepth;

void main() {
    ivec2 p = ivec2(gl_FragCoord.xy);
    float depth = texelFetch(MainDepth, p, 0).r;
    float lod = texelFetch(LodDepth, p, 0).r;

    if (lod > 0.0) {
        vec2 ndc = gl_FragCoord.xy / Size.xy * 2.0 - 1.0;
        vec4 clip = LodToVanilla * vec4(ndc, lod, 1.0);
        depth = Size.z > 0.5 ? 0.0 : min(depth, clamp(clip.z / clip.w * 0.5 + 0.5, 0.0, 1.0));
    }
    gl_FragDepth = depth;
}
