#version 330






uniform usampler2D LodId;

out vec4 fragColor;

const uint PLANT = 0x80000000u;
const uint ARENA_SHIFT = 21u;

void main() {
    uvec4 id = texelFetch(LodId, ivec2(gl_FragCoord.xy), 0);
    if (id.x == 0u) {
        discard;
    }
    uint quadAt = (id.x & ~PLANT) - 1u;
    float z = float((quadAt >> ARENA_SHIFT) + 1u) / 256.0;
    gl_FragDepth = gl_FragCoord.z + (gl_FragCoord.z == 0.0 ? z : 0.5 * z);
    fragColor = vec4(0.0);
}
