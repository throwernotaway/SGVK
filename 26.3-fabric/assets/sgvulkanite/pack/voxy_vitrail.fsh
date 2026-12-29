


in vec2 sgvk_cell;
flat in uint sgvk_tile;
flat in uint sgvk_face;
flat in uint sgvk_flags;
flat in vec3 sgvk_tint;
flat in vec2 sgvk_light;
flat in uint sgvk_id;

uniform sampler2D gtexture;
uniform sampler2D sgvk_TintMask;
uniform sampler2D sgvk_VanillaDepth;

#define blockModelAtlas gtexture

const int SGVK_TILES_PER_ROW = 128;
const int SGVK_MAX_LEVEL = 4;

struct VoxyFragmentParameters {
    vec4 sampledColour;
    vec2 tile;
    vec2 uv;
    uint face;
    uint modelId;
    vec2 lightMap;
    vec4 tinting;
    uint customId;
};

void voxy_emitFragment(VoxyFragmentParameters parameters);

ivec2 sgvk_texel(uint tile, vec2 inCell, int level) {
    int size = 16 >> level;
    ivec2 origin = ivec2(int(tile) % SGVK_TILES_PER_ROW, int(tile) / SGVK_TILES_PER_ROW) * size;
    return origin + clamp(ivec2(inCell * float(size)), ivec2(0), ivec2(size - 1));
}

void main() {
    if (texelFetch(sgvk_VanillaDepth, ivec2(gl_FragCoord.xy), 0).r != 0.0) {
        discard;
    }
    vec2 inCell = fract(sgvk_cell);
    vec2 dx = dFdx(sgvk_cell) * 16.0;
    vec2 dy = dFdy(sgvk_cell) * 16.0;
    float lod = clamp(0.5 * log2(max(max(dot(dx, dx), dot(dy, dy)), 1.0e-8)), 0.0, float(SGVK_MAX_LEVEL));
    int lo = int(floor(lod));
    int hi = min(lo + 1, SGVK_MAX_LEVEL);
    float blend = lod - float(lo);
    ivec2 pLo = sgvk_texel(sgvk_tile, inCell, lo);
    ivec2 pHi = sgvk_texel(sgvk_tile, inCell, hi);
    vec4 colour = mix(texelFetch(gtexture, pLo, lo), texelFetch(gtexture, pHi, hi), blend);
    float tintAmount = mix(texelFetch(sgvk_TintMask, pLo, lo).r, texelFetch(sgvk_TintMask, pHi, hi).r, blend);

    uint level = sgvk_flags & 31u;
    bool cutout = (sgvk_flags & 32u) != 0u;
    bool leaves = (sgvk_flags & 64u) != 0u;
    if (SGVK_TRANSLUCENT) {
        if (colour.a < 0.004) {
            discard;
        }
    } else {


        if (level == 0u) {
            if (cutout && !leaves && texelFetch(gtexture, sgvk_texel(sgvk_tile, inCell, 0), 0).a < 0.5) {
                discard;
            }
            if (leaves && colour.a < 0.5) {
                discard;
            }
        }


        vec4 average = texelFetch(gtexture, sgvk_texel(sgvk_tile, vec2(0.5), SGVK_MAX_LEVEL), SGVK_MAX_LEVEL);
        colour.rgb = mix(average.rgb * (leaves ? 0.55 : 1.0), colour.rgb, clamp(colour.a, 0.0, 1.0));
        colour.a = 1.0;
    }

    uint face = gl_FrontFacing ? sgvk_face : sgvk_face ^ 1u;
    vec2 atlasUv = (vec2(sgvk_texel(sgvk_tile, inCell, 0)) + 0.5) / vec2(textureSize(gtexture, 0));
    vec4 tinting = vec4(mix(vec3(1.0), sgvk_tint, tintAmount), 1.0);
    vec2 light = sgvk_light;
    uint id = sgvk_id;
    voxy_emitFragment(VoxyFragmentParameters(colour, floor(sgvk_cell), atlasUv, face, 0u, light, tinting, id));
}
