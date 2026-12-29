#version 330
#extension GL_ARB_separate_shader_objects : require


#if defined(NO_DISCARD) && !defined(TRANSLUCENT)
#define CUT
#else
#define CUT discard
#endif

#include <minecraft:fog.glsl>
#include <sgvulkanite:lodframe.glsl>

#ifdef TRANSLUCENT
#define WATER_TEST(bit) ((int(ModelFar.z) & bit) != 0)
#else
#define WATER_TEST(bit) false
#endif
#include <sgvulkanite:vanilla.glsl>

uniform sampler2D FaceAtlas;
uniform sampler2D TintMask;

uniform sampler2D SeamDepth;

uniform usamplerBuffer BiomeData;



uint paletteTint(int palette, uint kind) {
    return kind <= 4u ? texelFetch(BiomeData, palette)[kind - 1u] : texelFetch(BiomeData, 256 + palette * 2 + int((kind - 6u) >> 2))[(kind - 6u) & 3u];
}
uniform usamplerBuffer BiomeGrid;
uniform usamplerBuffer TileHash;
uniform usamplerBuffer LightRuns;
uniform sampler2D Sampler2;

#ifdef SGVK_MESH
MESH_LOC(0) in LodWaterVert {
    vec2 cellUV;
    vec3 relativePos;
    vec3 quadLocal;
    vec2 tileLocal;
};
MESH_LOC(4) PERPRIM in LodWaterPrim {
    flat uvec2 faceData;
    flat ivec4 blendTile;
    flat ivec4 maskTile;
    flat uvec2 maskBits;
    flat vec4 vertexColor;
    flat ivec3 quadBlock;
    flat uint lightData;
    flat uint variantBits;
};
#else
layout(location = 0) flat in uvec2 faceData;
layout(location = 1) flat in ivec4 blendTile;
layout(location = 2) flat in ivec4 maskTile;
layout(location = 3) flat in uvec2 maskBits;
layout(location = 4) in vec2 cellUV;
layout(location = 5) in vec4 vertexColor;
layout(location = 6) in vec3 relativePos;

layout(location = 7) flat in ivec3 quadBlock;
layout(location = 8) in vec3 quadLocal;
layout(location = 9) in vec2 tileLocal;
layout(location = 10) flat in uint lightData;
layout(location = 11) flat in uint variantBits;
#endif

layout(location = 0) out vec4 fragColor;

const int TILES_PER_ROW = 128;

const float FADE_STEPS = 50.0;
const int MAX_LEVEL = 4;

ivec2 texel(uint tile, vec2 inCell, int level) {
    int size = 16 >> level;
    ivec2 origin = ivec2(int(tile) % TILES_PER_ROW, int(tile) / TILES_PER_ROW) * size;
    return origin + clamp(ivec2(inCell * float(size)), ivec2(0), ivec2(size - 1));
}


vec4 sfQQKIywVJ(uint tile, vec2 uv, vec2 dx, vec2 dy, uint turn, out float tintAmount) {
    float lx = dot(dx, dx);
    float ly = dot(dy, dy);
    float major = sqrt(max(lx, ly));
    float minor = sqrt(min(lx, ly));
    float taps = clamp(min(ceil(major / max(minor, 1.0e-4)), floor(major)), 1.0, WATER_TEST(4) ? 1.0 : max(LodTexture.x, 1.0));
    float lod = clamp(log2(max(major / taps, 1.0e-4)), 0.0, float(MAX_LEVEL));
    int lo = int(floor(lod));
    int hi = min(lo + 1, MAX_LEVEL);
    float blend = lod - float(lo);
    vec2 along = (lx > ly ? dx : dy) / 16.0;
    int n = int(taps);
    vec4 color = vec4(0.0);
    tintAmount = 0.0;
    for (int i = 0; i < n; i++) {
        vec2 inCell = sjnqfkstXz(fract(uv + along * ((float(i) + 0.5) / taps - 0.5)), turn);
        ivec2 pLo = texel(tile, inCell, lo);
        ivec2 pHi = texel(tile, inCell, hi);
        color += mix(texelFetch(FaceAtlas, pLo, lo), texelFetch(FaceAtlas, pHi, hi), blend);
        tintAmount += mix(texelFetch(TintMask, pLo, lo).r, texelFetch(TintMask, pHi, hi).r, blend);
    }
    tintAmount /= taps;
    return color / taps;
}

int syZlcQucWI(int level, int tx, int tz) {
    uint h = (uint(tx) * 73856093u ^ uint(tz) * 19349663u ^ uint(level) * 83492791u) & uint(CameraBlock.w);
    for (int i = 0; i < 32; i++) {
        uvec4 e = texelFetch(TileHash, int(h));
        if (e.z == 0u) return -1;
        if (int(e.x) == tx && int(e.y) == tz && (e.z & 255u) == uint(level + 1)) return int(e.z >> 8);
        h = (h + 1u) & uint(CameraBlock.w);
    }
    return -1;
}


uint sYmfWSdMjs(int slot, ivec2 column) {
    int index = column.y * 32 + column.x;
    uint word = texelFetch(BiomeGrid, slot * 64 + (index >> 4))[(index >> 2) & 3];
    return (word >> (uint(index & 3) * 8u)) & 255u;
}

vec3 sdDiDEEEYL(ivec2 column, int slot, int level, ivec2 tile, uint kind) {
    ivec2 local = clamp(column, ivec2(0), ivec2(31));
    if (column != local) {
        int other = syZlcQucWI(level, tile.x + (column.x >> 5), tile.y + (column.y >> 5));
        if (other >= 0) {
            slot = other;
            local = column & 31;
        }
    }
    uint c = paletteTint(int(sYmfWSdMjs(slot, local)), kind);
    return vec3(float((c >> 16) & 255u), float((c >> 8) & 255u), float(c & 255u)) / 255.0;
}

const vec2 SIDE_NORMALS[6] = vec2[](vec2(0, 0), vec2(0, 0), vec2(0, -1), vec2(0, 1), vec2(-1, 0), vec2(1, 0));



uint sRagjqRnnc(ivec2 column, int slot, int level, ivec2 tile, int sx, int sz, inout int slotX, inout int slotZ, inout int slotXZ) {
    bool outX = column.x < 0 || column.x > 31;
    bool outZ = column.y < 0 || column.y > 31;
    if (outX || outZ) {
        int other;
        if (outX && outZ) {
            if (slotXZ == -2) slotXZ = syZlcQucWI(level, tile.x + sx, tile.y + sz);
            other = slotXZ;
        } else if (outX) {
            if (slotX == -2) slotX = syZlcQucWI(level, tile.x + sx, tile.y);
            other = slotX;
        } else {
            if (slotZ == -2) slotZ = syZlcQucWI(level, tile.x, tile.y + sz);
            other = slotZ;
        }
        return other >= 0 ? sYmfWSdMjs(other, column & 31) : sYmfWSdMjs(slot, clamp(column, ivec2(0), ivec2(31)));
    }
    return sYmfWSdMjs(slot, column);
}

vec3 sxnnloOiNs(uint palette, uint kind) {
    uint cc = paletteTint(int(palette), kind);
    return vec3(float((cc >> 16) & 255u), float((cc >> 8) & 255u), float(cc & 255u)) / 255.0;
}

vec3 sbFThCYqUk(int slot, int level, uint kind, ivec2 tile, vec2 c) {
    float radius = floor(fract(LodParams.z) * 16.0 + 0.5);
    float halfWidth = clamp(radius / float(1 << level) + 0.5, 1.0, 3.0);
    int sx = c.x < 16.0 ? -1 : 1;
    int sz = c.y < 16.0 ? -1 : 1;
    int slotX = -2;
    int slotZ = -2;
    int slotXZ = -2;
    float reach = halfWidth - 0.5;
    uint middle = sRagjqRnnc(ivec2(floor(c + 0.5)), slot, level, tile, sx, sz, slotX, slotZ, slotXZ);
    if (sRagjqRnnc(ivec2(floor(c + vec2(-reach, -reach) + 0.5)), slot, level, tile, sx, sz, slotX, slotZ, slotXZ) == middle
        && sRagjqRnnc(ivec2(floor(c + vec2(reach, -reach) + 0.5)), slot, level, tile, sx, sz, slotX, slotZ, slotXZ) == middle
        && sRagjqRnnc(ivec2(floor(c + vec2(-reach, reach) + 0.5)), slot, level, tile, sx, sz, slotX, slotZ, slotXZ) == middle
        && sRagjqRnnc(ivec2(floor(c + vec2(reach, reach) + 0.5)), slot, level, tile, sx, sz, slotX, slotZ, slotXZ) == middle) {
        return sxnnloOiNs(middle, kind);
    }
    ivec2 from = ivec2(ceil(c - halfWidth + 1.0e-4));
    ivec2 to = ivec2(floor(c + halfWidth - 1.0e-4));
    vec3 sum = vec3(0.0);
    float total = 0.0;
    for (int z = from.y; z <= to.y; z++) {
        float wz = clamp(halfWidth - abs(float(z) - c.y), 0.0, 1.0);
        for (int x = from.x; x <= to.x; x++) {
            float w = wz * clamp(halfWidth - abs(float(x) - c.x), 0.0, 1.0);
            sum += w * sxnnloOiNs(sRagjqRnnc(ivec2(x, z), slot, level, tile, sx, sz, slotX, slotZ, slotXZ), kind);
            total += w;
        }
    }
    return sum / max(total, 1.0e-6);
}

vec3 swhZuPDTdq() {
    int level = blendTile.w & 255;
    uint kind = uint(blendTile.w >> 8) & 255u;
    int face = (blendTile.w >> 16) & 7;
    float stride = float(1 << level);
    ivec2 tile = (CameraBlock.xz + blendTile.xy) >> (5 + level);
    vec2 p = tileLocal - SIDE_NORMALS[face] * 0.5 * stride;
    vec2 c = p / stride - 0.5;
    ivec2 i0 = ivec2(floor(c));
    vec2 f = c - floor(c);
    int slot = blendTile.z - 1;
    return sbFThCYqUk(slot, level, kind, tile, c);
}

vec3 sHypPGSvAT() {
    int level = blendTile.w & 255;
    uint kind = uint(blendTile.w >> 8) & 255u;
    int face = (blendTile.w >> 16) & 7;
    float stride = float(1 << level);
    vec2 p = tileLocal - SIDE_NORMALS[face] * 0.5 * stride;
    ivec2 column = clamp(ivec2(floor(p / stride)), ivec2(0), ivec2(31));
    return sxnnloOiNs(sYmfWSdMjs(blendTile.z - 1, column), kind);
}


uint sDGBfMhsHE(int index) {
    return texelFetch(LightRuns, index >> 2)[index & 3];
}


uint sJurZRmUqa(int tx, int tz) {
    uint h = (uint(tx) * 73856093u ^ uint(tz) * 19349663u) & uint(CameraBlock.w);
    for (int i = 0; i < 32; i++) {
        uvec4 e = texelFetch(TileHash, int(h));
        if (e.z == 0u) return 0u;
        if (int(e.x) == tx && int(e.y) == tz && (e.z & 255u) == 1u) return e.w;
        h = (h + 1u) & uint(CameraBlock.w);
    }
    return 0u;
}



uint skjmJWgrfk(inout ivec3 cell, ivec2 ownTile, uint ownRuns) {
    ivec2 tile = cell.xz >> 5;
    if (tile == ownTile) return ownRuns;
    uint runs = sJurZRmUqa(tile.x, tile.y);
    if (runs != 0u) return runs;
    cell.xz = clamp(cell.xz, ownTile * 32, ownTile * 32 + 31);
    return ownRuns;
}

uint szEJgOhZTe(ivec3 at, ivec2 ownTile, uint ownRuns) {
    if (sptjrbduVG(at)) return 256u;
    ivec3 cell = at;
    uint runs = skjmJWgrfk(cell, ownTile, ownRuns);
    if (runs == 0u) return 256u;
    int base = int(runs - 1u);
    uint head = sDGBfMhsHE(base + ((cell.z & 31) << 5 | (cell.x & 31)));
    if (head == 0u) return 256u;
    int first = base + 2049 + int(head & 0xFFFFFu);
    int count = min(int((head >> 20) & 2047u), 64);
    for (int i = 0; i < count; i++) {
        uint run = sDGBfMhsHE(first + i);
        int y0 = int(run & 4095u) - 2048;
        if (cell.y < y0) break;
        if (cell.y < y0 + int((run >> 12) & 4095u)) return run >> 24;
    }
    return 256u;
}


ivec2 sgedknILWp(ivec3 world, vec3 pos) {
    return (world.xz + ivec2(floor(pos.xz))) >> 5;
}

vec2 stZpVAKPmj(uint light, vec2 own) {
    return light > 255u ? own : vec2(float(light >> 4), float(light & 15u));
}




bool sBxkMkGTjV(vec3 pos, vec3 n, bool fluid) {
    float along = dot(pos, n);
    return !fluid && abs(along - floor(along + 0.5)) > 0.002;
}

bool sSVrrrxZAY(ivec3 world, vec3 pos, uint face, uint own, ivec2 ownTile, uint ownRuns, bool fluid, out vec2 blended) {
    if (ownRuns == 0u) return false;
    vec3 n = face == 0u ? vec3(0.0, -1.0, 0.0) : face == 1u ? vec3(0.0, 1.0, 0.0) : face == 2u ? vec3(0.0, 0.0, -1.0) : face == 3u ? vec3(0.0, 0.0, 1.0) : face == 4u ? vec3(-1.0, 0.0, 0.0) : vec3(1.0, 0.0, 0.0);
    vec3 u = face < 4u ? vec3(1.0, 0.0, 0.0) : vec3(0.0, 0.0, 1.0);
    vec3 v = face < 2u ? vec3(0.0, 0.0, 1.0) : vec3(0.0, 1.0, 0.0);
    vec3 q = (sBxkMkGTjV(pos, n, fluid) ? pos - n * 0.001 : pos + n * 0.5) - (u + v) * 0.5;
    vec3 fl = floor(q);
    ivec3 c = world + ivec3(fl);
    vec2 f = vec2(dot(q - fl, u), dot(q - fl, v));
    ivec3 iu = ivec3(u);
    ivec3 iv = ivec3(v);
    vec2 o = vec2(float(own >> 4), float(own & 15u));
    uint c00 = szEJgOhZTe(c, ownTile, ownRuns), c10 = szEJgOhZTe(c + iu, ownTile, ownRuns);
    uint c01 = szEJgOhZTe(c + iv, ownTile, ownRuns), c11 = szEJgOhZTe(c + iu + iv, ownTile, ownRuns);
    if (c00 > 255u && c10 > 255u && c01 > 255u && c11 > 255u) return false;
    blended = mix(mix(stZpVAKPmj(c00, o), stZpVAKPmj(c10, o), f.x), mix(stZpVAKPmj(c01, o), stZpVAKPmj(c11, o), f.x), f.y);
    return true;
}


float suqVgxlkFL(ivec3 at, ivec2 ownTile, uint ownRuns) {
    if (sptjrbduVG(at)) return 1.0;
    ivec3 cell = at;
    uint runs = skjmJWgrfk(cell, ownTile, ownRuns);
    if (runs == 0u) return 1.0;
    int base = int(runs - 1u);
    uint head = sDGBfMhsHE(base + 1024 + ((cell.z & 31) << 5 | (cell.x & 31)));
    if (head == 0u) return 1.0;

    if ((head & (1u << 30)) != 0u) {
        int y0 = int(head & 4095u) - 2048;
        return cell.y >= y0 && cell.y < y0 + int((head >> 12) & 4095u) ? 0.2 : 1.0;
    }
    int first = base + 2049 + int(head & 0xFFFFFu);
    int count = min(int((head >> 20) & 2047u), 64);
    for (int i = 0; i < count; i++) {
        uint run = sDGBfMhsHE(first + i);
        int y0 = int(run & 4095u) - 2048;
        if (cell.y < y0) break;
        if (cell.y < y0 + int((run >> 12) & 4095u)) return 0.2;
    }
    return 1.0;
}


float sXuJBpJNOz(ivec3 world, vec3 pos, uint face, ivec2 ownTile, uint ownRuns, bool fluid) {
    if (ownRuns == 0u) return -1.0;
    vec3 n = face == 0u ? vec3(0.0, -1.0, 0.0) : face == 1u ? vec3(0.0, 1.0, 0.0) : face == 2u ? vec3(0.0, 0.0, -1.0) : face == 3u ? vec3(0.0, 0.0, 1.0) : face == 4u ? vec3(-1.0, 0.0, 0.0) : vec3(1.0, 0.0, 0.0);
    vec3 u = face < 4u ? vec3(1.0, 0.0, 0.0) : vec3(0.0, 0.0, 1.0);
    vec3 v = face < 2u ? vec3(0.0, 0.0, 1.0) : vec3(0.0, 1.0, 0.0);
    vec3 front = floor(sBxkMkGTjV(pos, n, fluid) ? pos - n * 0.001 : pos + n * 0.5);
    ivec3 c = world + ivec3(front);
    ivec3 iu = ivec3(u);
    ivec3 iv = ivec3(v);
    vec2 f = clamp(vec2(dot(pos - front, u), dot(pos - front, v)), 0.0, 1.0);
    float sl = suqVgxlkFL(c - iu, ownTile, ownRuns), sr = suqVgxlkFL(c + iu, ownTile, ownRuns);
    float sd = suqVgxlkFL(c - iv, ownTile, ownRuns), su = suqVgxlkFL(c + iv, ownTile, ownRuns);
    float dl = sl < 1.0 && sd < 1.0 ? sl : suqVgxlkFL(c - iu - iv, ownTile, ownRuns);
    float dr = sr < 1.0 && sd < 1.0 ? sr : suqVgxlkFL(c + iu - iv, ownTile, ownRuns);
    float ul = sl < 1.0 && su < 1.0 ? sl : suqVgxlkFL(c - iu + iv, ownTile, ownRuns);
    float ur = sr < 1.0 && su < 1.0 ? sr : suqVgxlkFL(c + iu + iv, ownTile, ownRuns);
    float a00 = (1.0 + sl + sd + dl) * 0.25, a10 = (1.0 + sr + sd + dr) * 0.25;
    float a01 = (1.0 + sl + su + ul) * 0.25, a11 = (1.0 + sr + su + ur) * 0.25;
    return mix(mix(a00, a10, f.x), mix(a01, a11, f.x), f.y);
}


vec3 swsdYGHYhl(uint tile, vec2 cell, float lod, int face, vec3 toPixel, out float tint) {
    vec4 average = texelFetch(FaceAtlas, texel(tile, vec2(0.5), MAX_LEVEL), MAX_LEVEL);
    tint = texelFetch(TintMask, texel(tile, vec2(0.5), MAX_LEVEL), MAX_LEVEL).r;
    int lo = int(floor(lod));
    int hi = min(lo + 1, MAX_LEVEL);
    vec4 mip = mix(texelFetch(FaceAtlas, texel(tile, fract(cell), lo), lo), texelFetch(FaceAtlas, texel(tile, fract(cell), hi), hi), lod - float(lo));
    vec3 far = mix(average.rgb * 0.55, mip.rgb, mip.a);
    if (lod >= 1.75) {
        return far;
    }
    vec4 front = texelFetch(FaceAtlas, texel(tile, fract(cell), 0), 0);
    vec3 near = front.rgb;
    if (front.a < 0.5) {
        vec3 d = normalize(toPixel);
        vec3 normal = face == 0 ? vec3(0, -1, 0) : face == 1 ? vec3(0, 1, 0) : face == 2 ? vec3(0, 0, -1) : face == 3 ? vec3(0, 0, 1) : face == 4 ? vec3(-1, 0, 0) : vec3(1, 0, 0);
        vec2 along = (face < 2 ? d.xz : face < 4 ? d.xy : d.zy) / max(-dot(d, normal), 0.25);
        vec4 first = texelFetch(FaceAtlas, texel(tile, fract(cell + along * 0.5), 0), 0);
        if (first.a >= 0.5) {
            near = first.rgb * 0.85;
        } else {
            vec4 second = texelFetch(FaceAtlas, texel(tile, fract(cell + along), 0), 0);
            near = second.a >= 0.5 ? second.rgb * 0.7 : average.rgb * 0.55;
        }
    }
    return mix(near, far, smoothstep(0.75, 1.75, lod));
}

vec3 smgfgnDRRl(vec2 light) {
    return textureLod(Sampler2, clamp((light + 0.5) / 16.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)), 0.0).rgb;
}

void main() {
#ifdef EXACT_DEPTH


    gl_FragDepth = 0.5 * (FarFull[3][2] + FarFull[3][3]) * gl_FragCoord.w;
#endif
#ifdef TRANSLUCENT
    if (WATER_TEST(32)) {
        fragColor = vec4(0.2, 0.3, 0.8, 0.6);
        return;
    }
#endif
    fragChunk = (maskTile.xy + CameraBlock.xz + ivec2(floor(tileLocal + somnbRQvAF(maskTile.w)))) >> 4;
    if (slgSXRuLql(fragChunk, texelFetch(SeamDepth, ivec2(gl_FragCoord.xy), 0).r)) {
        CUT;
    }
#ifdef TRANSLUCENT

    if (((faceData.x >> 20) & 1u) == 0u) {
        vec3 facingRel = relativePos;

        if (Curve.x != 0.0) {
            float facingTheta;
            vec2 facingDir;
            soxJVzkkNJ(vec3(quadBlock - CameraBlock.xyz) + quadLocal - CameraFract.xyz, facingTheta, facingDir);
            facingRel = sPWMYHXBfH(relativePos, facingTheta, facingDir) + sxkNAkClNi();
        }
        if (dot(sgQJsAGmSn(uint(maskTile.w)), facingRel) > 0.0) {
            CUT;
        }
    }
#endif
    if (maskBits.x != 0u) {
        int face = maskTile.w;
        vec2 back = face == 4 ? vec2(0.01, 0.0) : face == 5 ? vec2(-0.01, 0.0) : face == 2 ? vec2(0.0, 0.01) : face == 3 ? vec2(0.0, -0.01) : vec2(0.0);
        vec2 local = tileLocal + back;
        uint quarter = (local.x >= float(maskTile.z) ? 1u : 0u) | (local.y >= float(maskTile.z) ? 2u : 0u);
        if (((maskBits.x >> quarter) & 1u) != 0u) {
            CUT;
        }
        uint fadingOut = (maskBits.x >> (4u + quarter)) & 1u;
        uint fadingIn = (maskBits.x >> (8u + quarter)) & 1u;
        if ((fadingOut | fadingIn) != 0u) {
            float elapsed = float((uint(CameraFract.w) - ((maskBits.y >> (quarter * 8u)) & 255u)) & 255u);
            float shown = clamp(elapsed / FADE_STEPS, 0.0, 1.0);

            uvec2 p = uvec2(gl_FragCoord.xy) & 3u;
            uint v = p.x ^ p.y;
            float dither = (float((v & 1u) << 3 | (p.y & 1u) << 2 | (v & 2u) | (p.y & 2u) >> 1) + 0.5) / 16.0;
#ifdef TRANSLUCENT
            if (fadingOut != 0u) {
#else
            if (fadingOut != 0u ? dither < shown : dither >= shown) {
#endif
                CUT;
            }
        }
    }

    vec3 fogPos = relativePos + CameraShift.xyz;
    float horizontal = length(fogPos.xz);

    uint tile = faceData.x & 0xFFFFu;
    bool cutout = ((faceData.x >> 16) & 1u) != 0u;
    uint turn = 0u;
    if (variantBits != 0u && (faceData.x & (1u << 19)) != 0u) {
        uint face = uint(maskTile.w);
        turn = sPgxKPMfZH(variantBits, quadBlock + ivec3(floor(quadLocal - sgQJsAGmSn(face) * 0.5)), face);
    }
    vec2 inCell = sjnqfkstXz(fract(cellUV), turn);

    vec2 dx = dFdx(cellUV) * 16.0;
    vec2 dy = dFdy(cellUV) * 16.0;
    float lod = clamp(0.5 * log2(max(max(dot(dx, dx), dot(dy, dy)), 1.0e-8)), 0.0, float(MAX_LEVEL));
    float tintAmount;
    vec4 color = sfQQKIywVJ(tile, cellUV, dx, dy, turn, tintAmount);

#ifdef TRANSLUCENT
    if (color.a < 0.004) {
        CUT;
    }
#else
    if (cutout) {

        if (texelFetch(FaceAtlas, texel(tile, inCell, 0), 0).a < 0.5) {
            CUT;
        }
    }
    bool cutLeaves = ((faceData.x >> 18) & 3u) == 3u;
    if (cutLeaves && color.a < 0.5) {
        CUT;
    }

    color.a = LodParams.w > 0.5 && (faceData.x & (1u << 17)) == 0u ? 0.0 : 1.0;
#endif

#ifndef TRANSLUCENT
    if (((faceData.x >> 18) & 1u) != 0u && !cutLeaves) {
        color.rgb = swsdYGHYhl(tile, cellUV, lod, maskTile.w, relativePos, tintAmount);
    }
#endif
    uint tint = faceData.y;
#ifdef TRANSLUCENT
    bool detail = (WATER_TEST(8) || ModelFar.y >= 2.0 * length(relativePos + sxkNAkClNi())) && !WATER_TEST(16);
#else
    bool detail = true;
#endif
    vec3 tintColor = vec3(float((tint >> 16) & 255u), float((tint >> 8) & 255u), float(tint & 255u)) / 255.0;
    if (blendTile.z != 0 && tintAmount > 0.0) {
        if ((blendTile.w & (1 << 24)) != 0 && detail && !WATER_TEST(1)) {
            tintColor = swhZuPDTdq();
        } else {
            tintColor = sHypPGSvAT();
        }
    }
    color.rgb *= mix(vec3(1.0), tintColor, tintAmount);
    vec3 lit = vertexColor.rgb;
    if (lightData != 0u && detail && !WATER_TEST(2)) {
        uint face = (lightData >> 8) & 7u;
        vec2 blended;
        bool shaded = ((faceData.x >> 17) & 1u) != 0u;
        ivec2 ownTile = sgedknILWp(quadBlock, quadLocal);
        uint ownRuns = sJurZRmUqa(ownTile.x, ownTile.y);
        bool fluid = ((faceData.x >> 21) & 1u) != 0u;
        if (sSVrrrxZAY(quadBlock, quadLocal, face, lightData & 255u, ownTile, ownRuns, fluid, blended)) {
            blended.x = max(blended.x, float((lightData >> 12) & 15u) - 1.0);
            float shade = sVdqyEMqHo(face, shaded);
            lit = smgfgnDRRl(blended) * shade;
        }
#ifndef TRANSLUCENT


        if (shaded && LodParams.w > 0.5 && LodParams.w < 4.5) {
            float ao = sXuJBpJNOz(quadBlock, quadLocal, face, ownTile, ownRuns, fluid);
            if (ao >= 0.0) {
                lit *= ao;
                color.a = 0.75;
            }
        }
#endif
    }
    float twin = vertexColor.a;
    if (twin < 1.0 && sETSfieCjn(quadBlock + ivec3(floor(quadLocal + sgQJsAGmSn(uint(maskTile.w)) * 0.5)))) {
        twin = 1.0;
    }
    color.rgb *= lit * twin;
    if (mod(LodTexture.w, 2.0) > 0.5) color.rgb = mix(color.rgb, vec3(0.1, 1.0, 0.1), 0.6);
#ifdef TRANSLUCENT
    if (mod(floor(LodTexture.w / 4.0), 2.0) > 0.5) {
        uint fin = (maskBits.x >> 8) & 15u;
        uint fout = (maskBits.x >> 4) & 15u;
        color = vec4(fin != 0u ? vec3(0.1, 1.0, 0.1) : fout != 0u ? vec3(1.0, 0.1, 0.1) : vec3(1.0, 0.9, 0.1), 0.95);
        lit = vec3(1.0);
        twin = 1.0;
    }
#endif

    fragColor = apply_fog(color, length(fogPos), max(horizontal, abs(fogPos.y)),
        FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);
}
