


uniform sampler2D LodDepth;
uniform mat4 ToVanilla;
uniform vec2 Size;
uniform int Reversed;

void main() {
    float r = texelFetch(LodDepth, ivec2(gl_FragCoord.xy), 0).r;
    if (r <= 0.0 || r >= 1.0) {
        discard;
    }
    float d = Reversed != 0 ? 1.0 - r : r;
    vec4 clip = ToVanilla * vec4(gl_FragCoord.xy / Size * 2.0 - 1.0, d * 2.0 - 1.0, 1.0);
    float z = clip.z / clip.w;
    gl_FragDepth = Reversed != 0 ? clamp(z, 1.0e-7, 1.0) : clamp(z * 0.5 + 0.5, 0.0, 1.0 - 1.0e-7);
}
