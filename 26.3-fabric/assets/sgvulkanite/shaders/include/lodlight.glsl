#ifndef SGVULKANITE_LODLIGHT_GLSL
#define SGVULKANITE_LODLIGHT_GLSL



uniform usamplerBuffer BiomeData;
uniform usamplerBuffer BiomeGrid;
uniform usamplerBuffer TileHash;
uniform usamplerBuffer LightRuns;
uniform usamplerBuffer TileMasks;
uniform sampler2D Sampler2;

#ifndef SGVULKANITE_VANILLA_GLSL
uniform usamplerBuffer VanillaFade;

ivec2 fragChunk = ivec2(0x7FFFFFFF);

uint sjLhUMAvVJ(ivec2 chunk) {
    ivec2 m = chunk - ivec2(LodParams.xy);
    if (m.x < 0 || m.y < 0 || m.x >= 128 || m.y >= 128) return 0u;
    int i = m.y * 128 + m.x;
    return (texelFetch(VanillaFade, i >> 4)[(i >> 2) & 3] >> uint((i & 3) * 8)) & 255u;
}

bool sETSfieCjn(ivec3 cell) {
    return sjLhUMAvVJ(cell.xz >> 4) != 0u;
}

bool sptjrbduVG(ivec3 cell) {
    return (cell.xz >> 4) != fragChunk && sETSfieCjn(cell);
}
#endif



uint paletteTint(int palette, uint kind) {
    return kind <= 4u ? texelFetch(BiomeData, palette)[kind - 1u] : texelFetch(BiomeData, 256 + palette * 2 + int((kind - 6u) >> 2))[(kind - 6u) & 3u];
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

vec3 smgfgnDRRl(vec2 light) {
    return textureLod(Sampler2, clamp((light + 0.5) / 16.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)), 0.0).rgb;
}


uvec2 findMask(int level, int tx, int tz) {
    uint h = (uint(tx) * 73856093u ^ uint(tz) * 19349663u ^ uint(level) * 83492791u) & 4095u;
    for (int i = 0; i < 32; i++) {
        uvec4 e = texelFetch(TileMasks, int(h));
        if (e.z == 0u) return uvec2(0u);
        if (int(e.x) == tx && int(e.y) == tz && (e.z & 255u) == uint(level + 1)) return uvec2((e.z >> 8) & 0xFFFFu, e.w);
        h = (h + 1u) & 4095u;
    }
    return uvec2(0u);
}

#endif
