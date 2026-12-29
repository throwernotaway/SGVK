#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:fog.glsl>
#include <minecraft:projection.glsl>
#include <sgvulkanite:lodframe.glsl>
#include <sgvulkanite:vanilla.glsl>

uniform usamplerBuffer Quads;
uniform usamplerBuffer ModelData;
uniform usamplerBuffer BiomeData;



uint paletteTint(int palette, uint kind) {
    return kind <= 4u ? texelFetch(BiomeData, palette)[kind - 1u] : texelFetch(BiomeData, 256 + palette * 2 + int((kind - 6u) >> 2))[(kind - 6u) & 3u];
}
uniform usamplerBuffer BiomeGrid;
uniform usamplerBuffer TileHash;
uniform usamplerBuffer LightRuns;
uniform sampler2D FaceAtlas;
uniform sampler2D TintMask;
uniform sampler2D Sampler2;
uniform usampler2D LodId;
uniform sampler2D MainDepth;

layout(location = 0) flat in mat4 InvProj;



layout(std140) uniform LodIds {
    ivec4 IdArena;
};


const uint ARENA_SHIFT = 21u;

layout(location = 0) out vec4 fragColor;

const uint PLANT = 0x80000000u;

const int TILES_PER_ROW = 128;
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
    float taps = clamp(min(ceil(major / max(minor, 1.0e-4)), floor(major)), 1.0, max(LodTexture.x, 1.0));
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


void footprint(vec3 pos, vec3 tu, vec3 tv, out vec2 dx, out vec2 dy) {
    vec2 size = vec2(textureSize(LodId, 0));
    vec4 c = FarFull * vec4(pos, 1.0);
    vec4 cu = FarFull * vec4(tu, 0.0);
    vec4 cv = FarFull * vec4(tv, 0.0);
    vec2 su = 0.5 * size * (cu.xy * c.w - c.xy * cu.w) / (c.w * c.w);
    vec2 sv = 0.5 * size * (cv.xy * c.w - c.xy * cv.w) / (c.w * c.w);
    float det = su.x * sv.y - sv.x * su.y;
    if (abs(det) < 1.0e-12) {
        dx = vec2(1.0e4, 0.0);
        dy = vec2(0.0, 1.0e4);
        return;
    }
    mat2 inv = inverse(mat2(su, sv));
    dx = inv[0] * 16.0;
    dy = inv[1] * 16.0;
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

vec3 swhZuPDTdq(int slot, int level, uint kind, int face, ivec2 tile, vec2 tileLocal) {
    float stride = float(1 << level);

    vec2 normal = face == 2 ? vec2(0, -1) : face == 3 ? vec2(0, 1) : face == 4 ? vec2(-1, 0) : face == 5 ? vec2(1, 0) : vec2(0);
    vec2 p = tileLocal - normal * 0.5 * stride;
    vec2 c = p / stride - 0.5;
    ivec2 i0 = ivec2(floor(c));
    vec2 f = c - floor(c);
    return sbFThCYqUk(slot, level, kind, tile, c);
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



uint sIPKjXtVLi(uvec3 words, int k) {
    uint w = k < 4 ? words.x : k < 8 ? words.y : words.z;
    return (w >> uint((k & 3) * 8)) & 255u;
}


int bakedLight(ivec3 world, vec3 pos, uint face, ivec2 ownTile, uint ownRuns, bool fluid, out vec2 blended, out float ao, vec2 own) {
    blended = own;
    ao = 1.0;
    vec3 n = face == 0u ? vec3(0.0, -1.0, 0.0) : face == 1u ? vec3(0.0, 1.0, 0.0) : face == 2u ? vec3(0.0, 0.0, -1.0) : face == 3u ? vec3(0.0, 0.0, 1.0) : face == 4u ? vec3(-1.0, 0.0, 0.0) : vec3(1.0, 0.0, 0.0);
    vec3 u = face < 4u ? vec3(1.0, 0.0, 0.0) : vec3(0.0, 0.0, 1.0);
    vec3 v = face < 2u ? vec3(0.0, 0.0, 1.0) : vec3(0.0, 1.0, 0.0);
    vec3 fp = sBxkMkGTjV(pos, n, fluid) ? pos - n * 0.001 : pos + n * 0.5;
    vec3 front = floor(fp);
    ivec3 c = world + ivec3(front);
    ivec2 lc = c.xz - ownTile * 32;
    if (lc.x < 1 || lc.y < 1 || lc.x > 30 || lc.y > 30 || c.y < -2048 || c.y > 2047) return 0;
    ivec3 iu = ivec3(u);
    ivec3 iv = ivec3(v);

    ivec2 lo = (c - iu - iv).xz >> 4;
    ivec2 hi = (c + iu + iv).xz >> 4;
    if ((lo != fragChunk || hi != fragChunk) && (sptjrbduVG(ivec3(lo.x * 16, 0, lo.y * 16)) || sptjrbduVG(ivec3(hi.x * 16, 0, lo.y * 16))
            || sptjrbduVG(ivec3(lo.x * 16, 0, hi.y * 16)) || sptjrbduVG(ivec3(hi.x * 16, 0, hi.y * 16)))) return 0;
    int base = int(ownRuns - 1u);
    uint table = sDGBfMhsHE(base + 2048);
    if (table == 0u) return 0;
    int heads = base + int(table);
    uint head = sDGBfMhsHE(heads + (lc.y << 5 | lc.x));
    if (head == 0u) return 0;
    int entries = heads + 1024;
    uint key = uint(c.y + 2048) | (face >> 1u) << 12;
    int a = int(head & 0xFFFFFu);
    int b = a + int(head >> 20) - 1;
    int e = -1;
    for (int i = 0; i < 13 && a <= b; i++) {
        int mid = (a + b) >> 1;
        uint k = sDGBfMhsHE(entries + mid * 4) & 0x3FFFu;
        if (k == key) {
            e = entries + mid * 4;
            break;
        }
        if (k < key) a = mid + 1;
        else b = mid - 1;
    }
    if (e < 0) return 0;
    uint w0 = sDGBfMhsHE(e);

    uint s = (w0 >> 14) & 255u;
    float sl = (s & 1u) != 0u ? 0.2 : 1.0, sr = (s & 2u) != 0u ? 0.2 : 1.0;
    float sd = (s & 4u) != 0u ? 0.2 : 1.0, su = (s & 8u) != 0u ? 0.2 : 1.0;
    float dl = sl < 1.0 && sd < 1.0 ? sl : (s & 16u) != 0u ? 0.2 : 1.0;
    float dr = sr < 1.0 && sd < 1.0 ? sr : (s & 32u) != 0u ? 0.2 : 1.0;
    float ul = sl < 1.0 && su < 1.0 ? sl : (s & 64u) != 0u ? 0.2 : 1.0;
    float ur = sr < 1.0 && su < 1.0 ? sr : (s & 128u) != 0u ? 0.2 : 1.0;
    vec2 af = clamp(vec2(dot(pos - front, u), dot(pos - front, v)), 0.0, 1.0);
    float a00 = (1.0 + sl + sd + dl) * 0.25, a10 = (1.0 + sr + sd + dr) * 0.25;
    float a01 = (1.0 + sl + su + ul) * 0.25, a11 = (1.0 + sr + su + ur) * 0.25;
    ao = mix(mix(a00, a10, af.x), mix(a01, a11, af.x), af.y);

    uint known = w0 >> 22;
    if (known == 0u) return 1;
    vec3 q = fp - (u + v) * 0.5;
    vec3 fl = floor(q);
    vec3 d = fl - front + u + v;
    int k = int(dot(d, u)) + int(dot(d, v)) * 3;
    uvec3 bytes = uvec3(sDGBfMhsHE(e + 1), sDGBfMhsHE(e + 2), sDGBfMhsHE(e + 3));
    uint c00 = (known >> uint(k)) & 1u, c10 = (known >> uint(k + 1)) & 1u, c01 = (known >> uint(k + 3)) & 1u, c11 = (known >> uint(k + 4)) & 1u;
    if ((c00 | c10 | c01 | c11) == 0u) return 1;
    c00 = c00 != 0u ? sIPKjXtVLi(bytes, k) : 256u;
    c10 = c10 != 0u ? sIPKjXtVLi(bytes, k + 1) : 256u;
    c01 = c01 != 0u ? sIPKjXtVLi(bytes, k + 3) : 256u;
    c11 = c11 != 0u ? sIPKjXtVLi(bytes, k + 4) : 256u;
    vec2 f = vec2(dot(q - fl, u), dot(q - fl, v));
    blended = mix(mix(stZpVAKPmj(c00, own), stZpVAKPmj(c10, own), f.x), mix(stZpVAKPmj(c01, own), stZpVAKPmj(c11, own), f.x), f.y);
    return 2;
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

const int STEPS = 12;
const float RADIUS = 1.5;
const float MAX_SCREEN = 0.1;

vec3 sGdzemrdnr(vec2 uv, float depth) {
    vec4 v = InvProj * vec4(uv * 2.0 - 1.0, depth, 1.0);
    return v.xyz / v.w;
}

vec3 swwDNUORRf(ivec2 p, vec2 size) {
    return sGdzemrdnr((vec2(p) + 0.5) / size, texelFetch(MainDepth, p, 0).r);
}

vec2 sYuJaOUbyI(vec3 view) {
    vec4 c = ProjMat * vec4(view, 1.0);
    return c.xy / c.w * 0.5 + 0.5;
}

vec2 sOmybNGpWB(vec2 a, float lo, float hi) {
    float l = length(a);
    return l < 1e-6 ? a : a / l * clamp(l, lo, hi);
}


float occlusion(ivec2 pixel, uint face) {
    vec2 size = vec2(textureSize(MainDepth, 0));
    vec3 pos = swwDNUORRf(pixel, size);
    vec3 axis = face == 0u ? vec3(0, -1, 0) : face == 1u ? vec3(0, 1, 0) : face == 2u ? vec3(0, 0, -1) : face == 3u ? vec3(0, 0, 1) : face == 4u ? vec3(-1, 0, 0) : vec3(1, 0, 0);
    vec3 normal = mat3(ViewMat) * axis;
    vec3 tangent = abs(normal.y) > 0.99 ? vec3(1.0, 0.0, 0.0) : normalize(cross(vec3(0.0, 1.0, 0.0), normal));
    vec3 bitangent = normalize(cross(tangent, normal));
    vec2 uv = (vec2(pixel) + 0.5) / size;
    mat2 spread = RADIUS * mat2(sOmybNGpWB(sYuJaOUbyI(pos + tangent) - uv, 0.0, MAX_SCREEN), sOmybNGpWB(sYuJaOUbyI(pos + bitangent) - uv, 0.0, MAX_SCREEN));
    float ao = 0.0;
    for (int i = 0; i < STEPS; i++) {
        float a = (float(i) + 0.5) / float(STEPS) * 6.2831853;
        float rr = sqrt(fract(0.5 + float(i) * 0.618034));
        vec2 at = clamp(uv + spread * (rr * vec2(cos(a), sin(a))), vec2(0.0), vec2(1.0));
        ivec2 sp = ivec2(at * size);
        float sd = texelFetch(MainDepth, sp, 0).r;
        if (sd == 0.0 || sp == pixel) {
            continue;
        }
        vec3 offset = sGdzemrdnr((vec2(sp) + 0.5) / size, sd) - pos;
        float len2 = dot(offset, offset);
        float rlen = inversesqrt(max(len2, 1e-6));
        float cosTheta = clamp(dot(offset, normal) * rlen, 0.0, 1.0);

        if (cosTheta == 0.0 || (texelFetch(LodId, sp, 0).x & PLANT) != 0u) {
            continue;
        }
        float falloff = 1.0 / (1.0 + (1.0 / rlen) / RADIUS);
        ao += cosTheta * falloff;
    }
    return pow(clamp(1.0 - ao / float(STEPS), 0.0, 1.0), 2.5);
}

void main() {
    uvec4 id = texelFetch(LodId, ivec2(gl_FragCoord.xy), 0);
#ifndef ARENA_DEPTH

    if (id.x == 0u) {
        discard;
    }
#endif

    vec2 cellUV = (vec2(float(id.y >> 19), float((id.y >> 6) & 8191u)) + 0.5) / 256.0;
    float lod = float(id.y & 63u) / 12.0;

    uint quadAt = (id.x & ~PLANT) - 1u;
    if (IdArena.y != 0) {
#ifndef ARENA_DEPTH
        if (int(quadAt >> ARENA_SHIFT) != IdArena.x) {
            discard;
        }
#endif
        quadAt &= (1u << ARENA_SHIFT) - 1u;
    }
    uvec4 Quad = texelFetch(Quads, int(quadAt));
    uint w2 = Quad.z;
    uint w3 = Quad.w;
    int y = int(w2 & 0x3FFFu) - 4096;
    uint face = (w2 >> 14) & 7u;
    int level = int((w2 >> 27) & 31u);
    float stride = float(1 << level);
    uint model = w3 & 0x3FFFu;
    bool flatTint = (w3 & 0x8000u) != 0u;
    uint biome = (w3 >> 16) & 0xFFu;
    uint light = w3 >> 24;

    int row = int(model) * 3;
    uvec4 m0 = texelFetch(ModelData, row);
    uvec4 m1 = texelFetch(ModelData, row + 1);
    uvec4 m2 = texelFetch(ModelData, row + 2);
    uint meta = face < 4u ? m0[face] : m1[face - 4u];
    uint tiles = face < 2u ? m1.z : (face < 4u ? m1.w : m2.x);
    uint tile = (face & 1u) == 0u ? (tiles & 0xFFFFu) : (tiles >> 16);
    uint insetBits = (meta >> 16) & 31u;

    float inset = insetBits >= 24u ? float(32u - insetBits) / 9.0 : float(insetBits) / 16.0;


    float a = cellUV.x * stride;
    float b = cellUV.y * (face < 2u ? stride : 1.0);
    bool crossed = (m2.y & 32u) != 0u && face >= 2u;
    vec3 local;
    if (crossed) local = face < 4u ? vec3(a, b, a) : vec3(stride - a, b, a);
    else if (face == 0u) local = vec3(a, inset, b);
    else if (face == 1u) local = vec3(a, -inset, b);
    else if (face == 2u) local = vec3(a, b, inset * stride);
    else if (face == 3u) local = vec3(a, b, stride - inset * stride);
    else if (face == 4u) local = vec3(inset * stride, b, a);
    else local = vec3(stride - inset * stride, b, a);


    if ((m2.y & 128u) != 0u && face != 0u) {
        uint fc = m2.w >> 8;
        vec4 fh = vec4(float(fc & 63u), float((fc >> 6) & 63u), float((fc >> 12) & 63u), float((fc >> 18) & 63u)) / 32.0;
        vec2 fu = clamp(cellUV, 0.0, 1.0);
        if (face == 1u) {
            local.y = mix(mix(fh.x, fh.y, fu.x), mix(fh.z, fh.w, fu.x), fu.y) - 1.0;
        } else {
            float quadHeight = float((w2 >> 22) & 31u) + 1.0;
            float drop = 1.0 - (face == 2u ? mix(fh.x, fh.y, fu.x) : face == 3u ? mix(fh.z, fh.w, fu.x) : face == 4u ? mix(fh.x, fh.z, fu.x) : mix(fh.y, fh.w, fu.x));
            local.y -= drop * clamp(cellUV.y / quadHeight, 0.0, 1.0);
        }
    }
    ivec3 base = ivec3(shCRdEdcDh(Quad.x), y, int(Quad.y)) - CameraBlock.xyz;
    vec3 relativePos = vec3(base) + local - CameraFract.xyz;
    float theta;
    vec2 bendDir;
    relativePos = soxJVzkkNJ(relativePos, theta, bendDir);

    uint flags = m2.y;

    vec3 normal = face < 2u ? vec3(0.0, face == 0u ? -1.0 : 1.0, 0.0) : face < 4u ? vec3(0.0, 0.0, face == 2u ? -1.0 : 1.0) : vec3(face == 4u ? -1.0 : 1.0, 0.0, 0.0);

    vec3 facingRel = vec3(base) - CameraFract.xyz + vec3(face == 4u ? inset * stride : face == 5u ? stride - inset * stride : 0.0,
            face == 0u ? inset : face == 1u ? -inset : 0.0, face == 2u ? inset * stride : face == 3u ? stride - inset * stride : 0.0);
    if (Curve.x != 0.0) {
        float planeTheta;
        vec2 planeDir;
        vec3 plane = soxJVzkkNJ(facingRel, planeTheta, planeDir);
        facingRel = sPWMYHXBfH(plane, planeTheta, planeDir);
    }
    bool backSide = !crossed && dot(normal, facingRel + sxkNAkClNi()) > 0.0;
    if (backSide) {
        light = 0u;
        flags &= ~(15u << 8);
    }
    uint tintKind = flags & 7u;

    if (tintKind == 6u) tintKind = 6u + min(m2.z, 7u);
    float shade = sVdqyEMqHo(face, (flags & 8u) != 0u);

    vec2 lightUV = vec2(ivec2(int(light >> 4u) * 16, int(light & 15u) * 16));
    vec3 vertexColor = textureLod(Sampler2, clamp((lightUV / 256.0) + 0.5 / 16.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)), 0.0).rgb * shade;

    ivec3 world = ivec3(shCRdEdcDh(Quad.x), y, int(Quad.y));
    fragChunk = (world.xz + ivec2(floor(local.xz + somnbRQvAF(int(face))))) >> 4;
    ivec2 ownTile = sgedknILWp(world, local);
    uint ownRuns = level == 0 && LodParams.z > 1.5 && !crossed && !backSide ? sJurZRmUqa(ownTile.x, ownTile.y) : 0u;

    float aoMode = LodParams.w > 4.5 ? LodParams.w - 4.0 : LodParams.w;
    float ao = -1.0;
    if (ownRuns != 0u) {
        bool fluid = (flags & 4096u) != 0u;
        bool wantAo = LodParams.w > 0.5 && LodParams.w < 4.5 && (flags & 8u) != 0u;
        vec2 blended;
        int baked = bakedLight(world, local, face, ownTile, ownRuns, fluid, blended, ao, vec2(float(light >> 4), float(light & 15u)));
        bool lit = baked == 2;
        if (baked == 0) {
            lit = sSVrrrxZAY(world, local, face, light, ownTile, ownRuns, fluid, blended);
            ao = wantAo ? sXuJBpJNOz(world, local, face, ownTile, ownRuns, fluid) : -1.0;
        } else if (!wantAo) {
            ao = -1.0;
        }
        if (lit) {

            blended.x = max(blended.x, float((flags >> 8) & 15u) - 1.0);
            vertexColor = smgfgnDRRl(blended) * shade;
        }
    }
    if (ao >= 0.0) {
        vertexColor *= ao;
    }

    float vTex = cellUV.y;

    float vBlocks = 1.0;
    float v0 = float((meta >> 8) & 15u) / 16.0;
    float v1 = float(((meta >> 12) & 15u) + 1u) / 16.0;
    if (face >= 2u && v0 == 0.0 && v1 == 1.0) {
        float height = float((w2 >> 22) & 31u) + 1.0;
        vTex = (cellUV.y - height) / min(stride, height) + 1.0;
        vBlocks = min(stride, height);
    }
    uint turn = 0u;
    if (level == 0 && (m2.y & 128u) == 0u && (m2.w >> 8) != 0u) {
        turn = sPgxKPMfZH(m2.w >> 8, world + ivec3(floor(local - sgQJsAGmSn(face) * 0.5)), face);
    }
    float tintAmount;
    vec4 color;
    if (LodTexture.x > 1.5) {
        vec3 tu = face < 2u ? vec3(stride, 0.0, 0.0) : crossed ? (face < 4u ? vec3(stride, 0.0, stride) : vec3(-stride, 0.0, stride))
            : face < 4u ? vec3(stride, 0.0, 0.0) : vec3(0.0, 0.0, stride);
        vec3 tv = face < 2u ? vec3(0.0, 0.0, stride) : vec3(0.0, vBlocks, 0.0);
        vec2 dx;
        vec2 dy;
        footprint(relativePos, tu, tv, dx, dy);
        color = sfQQKIywVJ(tile, vec2(cellUV.x, vTex), dx, dy, turn, tintAmount);
    } else {
        vec2 inCell = sjnqfkstXz(fract(vec2(cellUV.x, vTex)), turn);
        int lo = int(floor(lod));
        int hi = min(lo + 1, MAX_LEVEL);
        float blend = lod - float(lo);
        ivec2 pLo = texel(tile, inCell, lo);
        ivec2 pHi = texel(tile, inCell, hi);
        color = mix(texelFetch(FaceAtlas, pLo, lo), texelFetch(FaceAtlas, pHi, hi), blend);
        tintAmount = mix(texelFetch(TintMask, pLo, lo).r, texelFetch(TintMask, pHi, hi).r, blend);
    }

    if (((meta >> 24) & 1u) != 0u && level != 0) {
        color.rgb = swsdYGHYhl(tile, vec2(cellUV.x, vTex), lod, int(face), relativePos, tintAmount);
    }


    color.a = aoMode > 1.5 && (id.x & PLANT) != 0u ? 0.0 : aoMode > 1.5 && ao >= 0.0 ? 0.75 : 1.0;

    vec3 tintColor = vec3(1.0);
    if (tintAmount > 0.0 && tintKind >= 1u) {
        uint tint = tintKind == 5u ? m2.z : paletteTint(int(biome), tintKind);
        tintColor = vec3(float((tint >> 16) & 255u), float((tint >> 8) & 255u), float(tint & 255u)) / 255.0;
        if (tintKind != 5u && mod(LodParams.z, 2.0) > 0.5 && !flatTint) {
            int tx = shCRdEdcDh(Quad.x) >> (5 + level);
            int tz = int(Quad.y) >> (5 + level);
            int slot = syZlcQucWI(level, tx, tz);
            if (slot >= 0) {
                vec2 tileLocal = vec2(ivec2(shCRdEdcDh(Quad.x) - (tx << (5 + level)), int(Quad.y) - (tz << (5 + level)))) + local.xz;
                tintColor = swhZuPDTdq(slot, level, tintKind, int(face), ivec2(tx, tz), tileLocal);
            }
        }
    }
    color.rgb *= mix(vec3(1.0), tintColor, tintAmount);


    float twin = (m2.w & 255u) != 0u ? float(m2.w & 255u) / 255.0 : 1.0;
    if (twin < 1.0 && sETSfieCjn(world + ivec3(floor(local + sgQJsAGmSn(face) * 0.5)))) {
        twin = 1.0;
    }
    color.rgb *= vertexColor * twin;


    vec3 fogPos = relativePos + CameraShift.xyz;
    float horizontal = length(fogPos.xz);
    if (scxFollSAC(Quad.x) && LodTexture.z > 0.5 && LodTexture.z < 1.5) color.rgb = vec3(1.0, 0.1, 0.1);
    if ((w3 & 0x4000u) != 0u && LodTexture.z > 1.5) color.rgb = vec3(1.0, 0.0, 1.0);
    if (mod(LodTexture.w, 2.0) > 0.5) color.rgb = mix(color.rgb, vec3(0.1, 1.0, 0.1), 0.6);
    fragColor = apply_fog(color, length(fogPos), max(horizontal, abs(fogPos.y)),
        FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);

    if (aoMode > 0.5 && aoMode < 1.5 && (id.x & PLANT) == 0u && ao < 0.0) {
        fragColor.rgb *= occlusion(ivec2(gl_FragCoord.xy), face);
    }
}
