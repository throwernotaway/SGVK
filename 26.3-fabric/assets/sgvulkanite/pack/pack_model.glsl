




const int PACK_MODEL_QUADS = 16384 + 1048576;

uvec2 packVariantMul32(uint a, uint b) {
    uint a0 = a & 0xFFFFu, a1 = a >> 16, b0 = b & 0xFFFFu, b1 = b >> 16;
    uint p00 = a0 * b0, p01 = a0 * b1, p10 = a1 * b0, p11 = a1 * b1;
    uint mid = (p00 >> 16) + (p01 & 0xFFFFu) + (p10 & 0xFFFFu);
    return uvec2((p00 & 0xFFFFu) | (mid << 16), p11 + (p01 >> 16) + (p10 >> 16) + (mid >> 16));
}

uvec2 packVariantMul(uvec2 a, uvec2 b) {
    uvec2 p = packVariantMul32(a.x, b.x);
    p.y += a.x * b.y + a.y * b.x;
    return p;
}

uvec2 packVariantAdd(uvec2 a, uvec2 b) {
    uint lo = a.x + b.x;
    return uvec2(lo, a.y + b.y + (lo < a.x ? 1u : 0u));
}

uvec2 packVariantLong(int v) {
    return uvec2(uint(v), v < 0 ? 0xFFFFFFFFu : 0u);
}


uint packBlockSeed(int x, int z) {
    uvec2 l = packVariantLong(int(uint(x) * 3129871u));
    l ^= packVariantMul(packVariantLong(z), uvec2(116129781u, 0u));
    l = packVariantAdd(packVariantMul(packVariantMul(l, l), uvec2(42317861u, 0u)), packVariantMul(l, uvec2(11u, 0u)));
    return (l.x >> 16) | (l.y << 16);
}

vec3 packCornerAt(int at) {
    uvec4 c = modelQuadAt(at);
    return vec3(float(c.x & 0xFFFFu), float(c.x >> 16), float(c.y & 0xFFFFu)) / 8192.0 - 1.0;
}

uint packSnormVec(vec3 v, int w) {
    ivec3 q = ivec3(round(clamp(v, -1.0, 1.0) * 127.0));
    return uint(q.x & 255) | uint(q.y & 255) << 8 | uint(q.z & 255) << 16 | uint(w & 255) << 24;
}

bool packModelVertex(int vertex, out PackVertex v) {
    v = PackVertex(vec3(0.0), 0u, vec2(0.0), 0u, 0u, 0u, vec2(0.0), 0u, 0u);
    int entryAt = (vertex >> 2) * 2;
    uvec4 entry = quadAt(entryAt);
    uint corner = uint(vertex) & 3u;
    int x = int(entry.x << 1u) >> 1;
    int z = int(entry.y);
    int y = int(entry.z & 0x3FFFu) - 4096;
    uint quad = (entry.z >> 14) & 0x1FFFu;
    bool merged = (entry.z & (1u << 28)) != 0u;
    bool baked = (entry.w & 32768u) != 0u;
    uvec4 bakedLight = baked || merged ? quadAt(entryAt + 1) : uvec4(0u);
    float tall = merged ? float(bakedLight.z) : 1.0;
    uint model = entry.w & 0x3FFFu;
    uint biome = (entry.w >> 16) & 0xFFu;
    uint light = entry.w >> 24;
    uvec4 head = modelQuadAt(int(model));
    if (quad >= head.y) return false;
    int at = PACK_MODEL_QUADS + int(head.x + quad) * 4;
    uint bits = modelQuadAt(at).y >> 16;


    if (vanillaCell(0, x >> 4, z >> 4)) return false;
    ivec2 tile = ivec2(x, z) >> 5;
    uint maskBits = findMask(0, tile.x, tile.y).x;
    int quarter = ((z >> 4) & 1) << 1 | ((x >> 4) & 1);
    if ((((maskBits | maskBits >> 4) >> uint(quarter)) & 1u) != 0u) return false;

    uvec4 m1 = modelAt(int(model) * 3 + 1);
    uvec4 m2 = modelAt(int(model) * 3 + 2);
    if ((m2.y & 16384u) != 0u) return false;
    ivec3 world = ivec3(x, y, z);
    ivec3 base = world - CAMERA_BLOCK.xyz;
    vec3 nearest = vec3(base) + 0.5 - CAMERA_FRACT.xyz;
    nearest.y = clamp(0.0, nearest.y, nearest.y + tall - 1.0);

    if (!packModelQuadsAt(length(nearest))) return false;

    vec3 offset = vec3(0.0);
    uint offsetKind = head.z & 3u;
    if (offsetKind != 0u) {
        uint seed = packBlockSeed(x, z);
        float most = float((head.z >> 2) & 1023u) / 1024.0;
        offset.x = clamp((float(seed & 15u) / 15.0 - 0.5) * 0.5, -most, most);
        offset.z = clamp((float((seed >> 8) & 15u) / 15.0 - 0.5) * 0.5, -most, most);
        if (offsetKind == 2u) {
            offset.y = (float((seed >> 4) & 15u) / 15.0 - 1.0) * float((head.z >> 12) & 1023u) / 1024.0;
        }
    }


    vec3 p0 = packCornerAt(at);
    vec3 n = cross(packCornerAt(at + 1) - p0, packCornerAt(at + 2) - p0);
    vec3 r0 = vec3(base) + p0 + offset - CAMERA_FRACT.xyz;
    bool back = false;
    if (dot(n, n) > 1.0e-10 && dot(n, r0) > 0.0) {
        if ((bits & 32768u) == 0u) return false;
        back = true;
        at += 4;
        corner = 3u - corner;
        bits = modelQuadAt(at).y >> 16;
        p0 = packCornerAt(at);
        n = cross(packCornerAt(at + 1) - p0, packCornerAt(at + 2) - p0);
    }
    vec3 local = packCornerAt(at + int(corner));
    uvec4 cornerBits = modelQuadAt(at + int(corner));
    v.uv0 = vec2(uintBitsToFloat(cornerBits.z), uintBitsToFloat(cornerBits.w));
    vec2 middle = vec2(0.0);
    for (int k = 0; k < 4; k++) {
        uvec4 ck = modelQuadAt(at + k);
        middle += vec2(uintBitsToFloat(ck.z), uintBitsToFloat(ck.w)) * 0.25;
    }
    v.midTex = middle;
    uint side = 0u;
    if (merged) {
        vec3 c0 = packCornerAt(at);
        side = c0.x == local.x && c0.z == local.z ? 0u : 1u;
        if (local.y > 0.5) local.y += tall - 1.0;
    }
    vec3 rel = vec3(base) + local + offset - CAMERA_FRACT.xyz;
    float theta;
    vec2 bendDir;
    rel = packCurved(rel, theta, bendDir);
    if (theta > (CURVE.x < 0.0 ? 3.14159265 : 3.0)) return false;
    v.position = rel;

    uint face = bits & 7u;
    if (face > 5u) face = 1u;
    bool tinted = (bits & 8u) != 0u;
    uint emission = (bits & 8192u) != 0u ? 0u : (bits >> 5) & 15u;

    vec3 tint = vec3(1.0);
    uint flags = m2.y;
    if (tinted) {
        uint tintKind = flags & 7u;
        if (tintKind == 6u) tintKind = 6u + min(m2.z, 7u);
        if (tintKind >= 1u) {
            uint c = tintKind == 5u ? m2.z : paletteTint(int(biome), tintKind);
            tint = vec3(float((c >> 16) & 255u), float((c >> 8) & 255u), float(c & 255u)) / 255.0;
        }
    }
    uvec3 rgb = uvec3(clamp(tint, 0.0, 1.0) * 255.0 + 0.5);
    v.color = rgb.r | rgb.g << 8 | rgb.b << 16 | 255u << 24;


    vec2 lit = vec2(float(light >> 4), float(light & 15u));
    if (baked || merged) {
        uint word = merged ? (back ? bakedLight.y : bakedLight.x) : back ? (corner < 2u ? bakedLight.z : bakedLight.w) : (corner < 2u ? bakedLight.x : bakedLight.y);
        uint bl = (word >> ((merged ? side : corner & 1u) * 16u)) & 0xFFFFu;
        lit = vec2(float((bl >> 6) & 63u), float(bl & 63u)) * 0.25;
    }
    uint ids = blockAt(int(model));
    float blockLevel = max(max(lit.x, float(emission)), float((ids >> 16) & 15u));
    v.uv2 = uint(clamp(blockLevel, 0.0, 15.0) * 16.0) | uint(clamp(lit.y, 0.0, 15.0) * 16.0) << 16;

    vec3 normal = dot(n, n) > 1.0e-10 ? normalize(n) : vec3(NORMALS[face]);
    v.normal = packSnormVec(normal, 0);
    vec3 edge = packCornerAt(at + 3) - p0;
    v.tangent = packSnormVec(dot(edge, edge) > 1.0e-10 ? normalize(edge) : vec3(TANGENTS[face]), 127);

    v.entity = (ids & 0xFFFFu) | 0xFFFF0000u;

    ivec3 inward = ivec3(round((vec3(0.5) - clamp(local, 0.0, 1.0)) * 64.0));
    v.midBlock = uint(inward.x & 255) | uint(inward.y & 255) << 8 | uint(inward.z & 255) << 16 | emission << 24;
    return true;
}
