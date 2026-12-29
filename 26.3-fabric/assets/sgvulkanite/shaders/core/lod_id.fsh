#version 330
#extension GL_ARB_separate_shader_objects : require

#include <sgvulkanite:lodframe.glsl>
#include <sgvulkanite:vanilla.glsl>

uniform sampler2D FaceAtlas;

uniform sampler2D SeamDepth;

#ifdef SGVK_MESH

MESH_LOC(0) in LodVert {
    vec2 cellUV;
    float texV;
    vec2 tileLocal;
};
MESH_LOC(3) PERPRIM in LodPrim {
    flat uint quadSlot;
    flat uint faceTile;
    flat ivec4 maskTile;
    flat uvec2 maskBits;
};
#define texUV vec2(cellUV.x, texV)
#else
layout(location = 0) flat in uint quadSlot;
layout(location = 1) flat in uint faceTile;
layout(location = 2) flat in ivec4 maskTile;
layout(location = 3) flat in uvec2 maskBits;
layout(location = 4) in vec2 cellUV;
layout(location = 5) in vec2 texUV;
layout(location = 6) in vec2 tileLocal;
#endif



layout(location = 0) out uvec2 fragId;

const int TILES_PER_ROW = 128;
const float FADE_STEPS = 50.0;
const int MAX_LEVEL = 4;

ivec2 texel(uint tile, vec2 inCell, int level) {
    int size = 16 >> level;
    ivec2 origin = ivec2(int(tile) % TILES_PER_ROW, int(tile) / TILES_PER_ROW) * size;
    return origin + clamp(ivec2(inCell * float(size)), ivec2(0), ivec2(size - 1));
}

void main() {
#ifdef EXACT_DEPTH


    gl_FragDepth = 0.5 * (FarFull[3][2] + FarFull[3][3]) * gl_FragCoord.w;
#endif


    float seam;
    if (abs(CameraShift.w) > 1.5) {
        halfSize = true;
        ivec2 at = ivec2(gl_FragCoord.xy) * 2;
        ivec2 last = textureSize(SeamDepth, 0) - 1;
        seam = max(max(texelFetch(SeamDepth, min(at, last), 0).r, texelFetch(SeamDepth, min(at + ivec2(1, 0), last), 0).r),
            max(texelFetch(SeamDepth, min(at + ivec2(0, 1), last), 0).r, texelFetch(SeamDepth, min(at + ivec2(1, 1), last), 0).r));
    } else {
        seam = texelFetch(SeamDepth, ivec2(gl_FragCoord.xy), 0).r;
    }
    if (slgSXRuLql((maskTile.xy + ivec2(floor(tileLocal + somnbRQvAF(maskTile.w)))) >> 4, seam)) {
        discard;
    }
    if (maskBits.x != 0u) {
        int face = maskTile.w;
        vec2 back = face == 4 ? vec2(0.01, 0.0) : face == 5 ? vec2(-0.01, 0.0) : face == 2 ? vec2(0.0, 0.01) : face == 3 ? vec2(0.0, -0.01) : vec2(0.0);
        vec2 local = tileLocal + back;
        uint quarter = (local.x >= float(maskTile.z) ? 1u : 0u) | (local.y >= float(maskTile.z) ? 2u : 0u);
        if (((maskBits.x >> quarter) & 1u) != 0u) {
            discard;
        }
        uint fadingOut = (maskBits.x >> (4u + quarter)) & 1u;
        uint fadingIn = (maskBits.x >> (8u + quarter)) & 1u;
        if ((fadingOut | fadingIn) != 0u) {
            float elapsed = float((uint(CameraFract.w) - ((maskBits.y >> (quarter * 8u)) & 255u)) & 255u);
            float shown = clamp(elapsed / FADE_STEPS, 0.0, 1.0);
            uvec2 p = uvec2(gl_FragCoord.xy) & 3u;
            uint v = p.x ^ p.y;
            float dither = (float((v & 1u) << 3 | (p.y & 1u) << 2 | (v & 2u) | (p.y & 2u) >> 1) + 0.5) / 16.0;
            if (fadingOut != 0u ? dither < shown : dither >= shown) {
                discard;
            }
        }
    }


    vec2 dx = dFdx(texUV) * 16.0;
    vec2 dy = dFdy(texUV) * 16.0;
    float lod = clamp(0.5 * log2(max(max(dot(dx, dx), dot(dy, dy)), 1.0e-8)), 0.0, float(MAX_LEVEL));
    if (((faceTile >> 16) & 1u) != 0u) {

        if (texelFetch(FaceAtlas, texel(faceTile & 0xFFFFu, fract(texUV), 0), 0).a < 0.5) {
            discard;
        }
    }

    if (((faceTile >> 17) & 1u) != 0u) {
        int lo = int(floor(lod));
        int hi = min(lo + 1, MAX_LEVEL);
        uint tile = faceTile & 0xFFFFu;
        float alpha = mix(texelFetch(FaceAtlas, texel(tile, fract(texUV), lo), lo).a, texelFetch(FaceAtlas, texel(tile, fract(texUV), hi), hi).a, lod - float(lo));
        if (alpha < 0.5) {
            discard;
        }
    }


    uint u = uint(clamp(cellUV.x * 256.0, 0.0, 8191.0));
    uint v = uint(clamp(cellUV.y * 256.0, 0.0, 8191.0));
    uint level = uint(clamp(lod * 12.0 + 0.5, 0.0, 63.0));
    fragId = uvec2((quadSlot & 0x7FFFFFFFu) + 1u | (quadSlot & 0x80000000u), u << 19 | v << 6 | level);
}
