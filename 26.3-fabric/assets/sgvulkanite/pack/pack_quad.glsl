



#ifndef VOXY_LAYOUT
#define VOXY_LAYOUT false
#endif

#ifndef CURVE
#define CURVE vec4(0.0)
#endif


#ifndef MODEL_FAR
#define MODEL_FAR vec4(0.0)
#endif

bool packModelQuadsAt(float dist) {
    return MODEL_FAR.x <= 0.0 || MODEL_FAR.y >= MODEL_FAR.x * dist;
}



uint paletteTint(int palette, uint kind) {
    return kind <= 4u ? biomeAt(palette)[kind - 1u] : biomeAt(256 + palette * 2 + int((kind - 6u) >> 2))[(kind - 6u) & 3u];
}
const int TILES_PER_ROW = 128;
const ivec3 NORMALS[6] = ivec3[](ivec3(0, -1, 0), ivec3(0, 1, 0), ivec3(0, 0, -1), ivec3(0, 0, 1), ivec3(-1, 0, 0), ivec3(1, 0, 0));
const ivec3 TANGENTS[6] = ivec3[](ivec3(1, 0, 0), ivec3(1, 0, 0), ivec3(1, 0, 0), ivec3(1, 0, 0), ivec3(0, 0, 1), ivec3(0, 0, 1));


uvec2 findMask(int level, int tx, int tz) {
    uint h = (uint(tx) * 73856093u ^ uint(tz) * 19349663u ^ uint(level) * 83492791u) & 4095u;
    for (int i = 0; i < 32; i++) {
        uvec4 e = maskAt(int(h));
        if (e.z == 0u) return uvec2(0u);
        if (int(e.x) == tx && int(e.y) == tz && (e.z & 255u) == uint(level + 1)) return uvec2((e.z >> 8) & 0xFFFu, e.w);
        h = (h + 1u) & 4095u;
    }
    return uvec2(0u);
}




const int PYRAMID_LEVELS = 8;

bool vanillaCell(int level, int cx, int cz) {
    if (MASK_ORIGIN.w == 0 || level >= PYRAMID_LEVELS) return false;
    int offset = 0;
    for (int l = 0; l < level; l++) {
        int width = (MASK_ORIGIN.z >> l) + 2;
        offset += width * width;
    }
    int n = (MASK_ORIGIN.z >> level) + 2;
    int x = cx - (MASK_ORIGIN.x >> level);
    int z = cz - (MASK_ORIGIN.y >> level);
    if (x < 0 || z < 0 || x >= n || z >= n) return false;
    return vanillaAt(offset + z * n + x) != 0u;
}



float arcSin(float t) {
    if (t >= 0.5) return sin(t);
    float t2 = t * t;
    return t * (1.0 - t2 / 6.0 * (1.0 - t2 / 20.0 * (1.0 - t2 / 42.0 * (1.0 - t2 / 72.0))));
}

float arcOneMinusCos(float t) {
    if (t >= 0.5) return 1.0 - cos(t);
    float t2 = t * t;
    return 0.5 * t2 * (1.0 - t2 / 12.0 * (1.0 - t2 / 30.0 * (1.0 - t2 / 56.0 * (1.0 - t2 / 90.0))));
}



float arcSinc(float t) {
    if (t >= 0.5) return sin(t) / t;
    float t2 = t * t;
    return 1.0 - t2 / 6.0 * (1.0 - t2 / 20.0 * (1.0 - t2 / 42.0 * (1.0 - t2 / 72.0)));
}

float arcOneMinusCosOverT(float t) {
    if (t >= 0.5) return (1.0 - cos(t)) / t;
    float t2 = t * t;
    return 0.5 * t * (1.0 - t2 / 12.0 * (1.0 - t2 / 30.0 * (1.0 - t2 / 56.0 * (1.0 - t2 / 90.0))));
}




vec3 packCurved(vec3 rel, out float theta, out vec2 dir) {
    theta = 0.0;
    dir = vec2(0.0);
    if (CURVE.x == 0.0) return rel;
    vec2 o = sign(rel.xz) * max(abs(rel.xz) - CURVE.y, 0.0);
    float s = length(o);
    if (s <= 0.0) return rel;
    float radius = 0.5 / abs(CURVE.x);
    dir = o / s;
    theta = s / radius;


    float t = CURVE.x < 0.0 ? min(theta, 3.14159265) : theta;
    float sb = t * radius;
    float omc = arcOneMinusCos(t);
    vec3 bent;

    float e = rel.y - CURVE.z;
    float fold = CURVE.x < 0.0 ? smoothstep(0.0, 0.6, 3.14159265 - t) : 1.0;
    bent.xz = (rel.xz - o) * fold + dir * (sb * arcSinc(t) + sign(CURVE.x) * e * arcSin(t));
    bent.y = e * (1.0 - omc) - sign(CURVE.x) * sb * arcOneMinusCosOverT(t) + CURVE.z;
    return bent;
}

vec3 packUnbend(vec3 v, float theta, vec2 dir) {
    if (theta <= 0.0) return v;
    float a = dot(v.xz, dir);
    float c = 1.0 - arcOneMinusCos(theta);
    float s = sign(CURVE.x) * arcSin(theta);
    float along = a * c - v.y * s;
    return vec3(v.x + dir.x * (along - a), v.y * c + a * s, v.z + dir.y * (along - a));
}

uint snorm(ivec3 v, int w) {
    return uint(v.x * 127 & 255) | uint(v.y * 127 & 255) << 8 | uint(v.z * 127 & 255) << 16 | uint(w & 255) << 24;
}

struct PackVertex {
    vec3 position;
    uint color;
    vec2 uv0;
    uint uv2;
    uint normal;
    uint entity;
    vec2 midTex;
    uint tangent;
    uint midBlock;
};


bool packVertex(int vertex, out PackVertex v) {
    v = PackVertex(vec3(0.0), 0u, vec2(0.0), 0u, 0u, 0u, vec2(0.0), 0u, 0u);
    uvec4 Quad = quadAt(vertex >> 2);
    uint w2 = Quad.z;
    int y = int(w2 & 0x3FFFu) - 4096;
    uint face = (w2 >> 14) & 7u;
    float width = float((w2 >> 17) & 31u) + 1.0;
    float height = float((w2 >> 22) & 31u) + 1.0;
    int level = int((w2 >> 27) & 31u);
    int stride = 1 << level;
    uint model = Quad.w & 0x3FFFu;
    uint biome = (Quad.w >> 16) & 0xFFu;
    uint light = Quad.w >> 24;
    int qx = int(Quad.x << 1u) >> 1;
    int qz = int(Quad.y);

    int row = int(model) * 3;
    uvec4 m0 = modelAt(row);
    uvec4 m1 = modelAt(row + 1);
    uvec4 m2 = modelAt(row + 2);
    uint meta = face < 4u ? m0[face] : m1[face - 4u];
    uint tiles = face < 2u ? m1.z : (face < 4u ? m1.w : m2.x);
    uint tile = (face & 1u) == 0u ? (tiles & 0xFFFFu) : (tiles >> 16);

    float u0 = float(meta & 15u) / 16.0;
    float u1 = float(((meta >> 4) & 15u) + 1u) / 16.0;
    float v0 = float((meta >> 8) & 15u) / 16.0;
    float v1 = float(((meta >> 12) & 15u) + 1u) / 16.0;
    uint insetBits = (meta >> 16) & 31u;

    float inset = insetBits >= 24u ? float(32u - insetBits) / 9.0 : float(insetBits) / 16.0;

    uint corner = uint(vertex) & 3u;


    if ((face == 0u || face == 3u || face == 4u) && (corner & 1u) != 0u) corner ^= 2u;
    float cu = (corner == 2u || corner == 3u) ? 1.0 : 0.0;
    float cv = (corner == 1u || corner == 2u) ? 1.0 : 0.0;
    float a = mix(u0, width - 1.0 + u1, cu) * float(stride);
    float b = mix(v0, height - 1.0 + v1, cv) * (face < 2u ? float(stride) : 1.0);
    float s = float(stride);
    vec3 local;
    if (face == 0u) local = vec3(a, inset, b);
    else if (face == 1u) local = vec3(a, -inset, b);
    else if (face == 2u) local = vec3(a, b, inset * s);
    else if (face == 3u) local = vec3(a, b, s - inset * s);
    else if (face == 4u) local = vec3(inset * s, b, a);
    else local = vec3(s - inset * s, b, a);



    if ((m2.y & 128u) != 0u && face != 0u) {
        uint fc = m2.w >> 8;

        vec4 fh = vec4(float(fc & 63u), float((fc >> 6) & 63u), float((fc >> 12) & 63u), float((fc >> 18) & 63u)) / 32.0;
        if (face == 1u) {
            local.y = mix(mix(fh.x, fh.y, cu), mix(fh.z, fh.w, cu), cv) - 1.0;
        } else if (cv > 0.5) {
            local.y -= 1.0 - (face == 2u ? mix(fh.x, fh.y, cu) : face == 3u ? mix(fh.z, fh.w, cu) : face == 4u ? mix(fh.x, fh.z, cu) : mix(fh.y, fh.w, cu));
        }
    }


    int x0 = qx, z0 = qz, x1, z1;
    int along = int(width) * stride;
    if (face < 2u) { x1 = qx + along; z1 = qz + int(height) * stride; }
    else if (face < 4u) { x1 = qx + along; z1 = qz + stride; }
    else { x1 = qx + stride; z1 = qz + along; }



    int tileShift = 5 + level;
    int tx = qx >> tileShift;
    int tz = qz >> tileShift;
    int quarter = 16 << level;
    uint bits = findMask(level, tx, tz).x;
    uint hidden = (bits | bits >> 4) & 15u;
    int ox = tx << tileShift;
    int oz = tz << tileShift;
    int kx0 = x1, kz0 = z1, kx1 = x0, kz1 = z0;
    bool cut = false;
    int sub = max(level - 3, 0);
    int cells = 1 << (level - sub);
    int cellBlocks = 16 << sub;
    for (int q = 0; q < 4; q++) {
        int qx0 = ox + (q & 1) * quarter;
        int qz0 = oz + (q >> 1) * quarter;
        if (qx0 >= x1 || qx0 + quarter <= x0 || qz0 >= z1 || qz0 + quarter <= z0) continue;
        int qcx = qx0 >> 4;
        int qcz = qz0 >> 4;
        if (((hidden >> uint(q)) & 1u) != 0u || vanillaCell(level, qcx >> level, qcz >> level)) {
            cut = true;
            continue;
        }
        for (int dz = 0; dz < cells; dz++) {
            for (int dx = 0; dx < cells; dx++) {
                int bx0 = qx0 + dx * cellBlocks;
                int bz0 = qz0 + dz * cellBlocks;
                if (bx0 >= x1 || bx0 + cellBlocks <= x0 || bz0 >= z1 || bz0 + cellBlocks <= z0) continue;
                if (vanillaCell(sub, (qcx >> sub) + dx, (qcz >> sub) + dz)) {
                    cut = true;
                    continue;
                }
                kx0 = min(kx0, max(bx0, x0));
                kz0 = min(kz0, max(bz0, z0));
                kx1 = max(kx1, min(bx0 + cellBlocks, x1));
                kz1 = max(kz1, min(bz0 + cellBlocks, z1));
            }
        }
    }
    if (cut) {
        if (kx0 >= kx1 || kz0 >= kz1) {
            return false;
        }
        local.x = clamp(local.x, float(kx0 - qx), float(kx1 - qx));
        local.z = clamp(local.z, float(kz0 - qz), float(kz1 - qz));
    }

    ivec3 normal = NORMALS[face];
    ivec3 base = ivec3(qx, y, qz) - CAMERA_BLOCK.xyz;
    if ((m2.y & 8192u) != 0u && (m2.y & 16384u) == 0u && level == 0 && MODEL_FAR.w > 0.0) {
        vec3 ext = face < 2u ? vec3(width, 1.0, height) : face < 4u ? vec3(width, height, 1.0) : vec3(1.0, height, width);
        vec3 lo = vec3(base) - CAMERA_FRACT.xyz;
        if (packModelQuadsAt(length(max(abs(lo), abs(lo + ext))))) {
            return false;
        }
    }

    if (level == 0 && (m2.w & 255u) != 0u && MODEL_FAR.z >= 256.0) {
        vec3 mid = vec3(base) - CAMERA_FRACT.xyz + 0.5;
        if (MODEL_FAR.y < float(int(MODEL_FAR.z) >> 8) * 0.25 * length(mid)) {
            return false;
        }
    }
    vec3 rel = vec3(base) + local - CAMERA_FRACT.xyz;

    float theta;
    vec2 bendDir;
    rel = packCurved(rel, theta, bendDir);

    vec3 facingRel = vec3(base) - CAMERA_FRACT.xyz;

    float quadTheta = 0.0;
    if (CURVE.x != 0.0) {
        float planeTheta;
        vec2 planeDir;
        facingRel = packUnbend(packCurved(facingRel, planeTheta, planeDir), planeTheta, planeDir);
        quadTheta = planeTheta;
    }
    if (dot(vec3(normal), facingRel) > 0.0 || quadTheta > (CURVE.x < 0.0 ? 3.14159265 : 3.0)) {
        return false;
    }
    v.position = rel;

    uint flags = m2.y;
    uint tintKind = flags & 7u;

    if (tintKind == 6u) tintKind = 6u + min(m2.z, 7u);
    ivec2 at = ivec2(int(tile) % TILES_PER_ROW, int(tile) / TILES_PER_ROW);
    float tintAmount = tintAt(at);
    vec3 tint = vec3(1.0);
    if (tintAmount > 0.0 && tintKind >= 1u) {
        uint c = tintKind == 5u ? m2.z : paletteTint(int(biome), tintKind);
        tint = mix(vec3(1.0), vec3(float((c >> 16) & 255u), float((c >> 8) & 255u), float(c & 255u)) / 255.0, tintAmount);
    }
    uvec3 rgb = uvec3(clamp(tint, 0.0, 1.0) * 255.0 + 0.5);
    v.color = rgb.r | rgb.g << 8 | rgb.b << 16 | 255u << 24;
    v.uv0 = (vec2(at) + 0.5) / float(TILES_PER_ROW);
    v.midTex = v.uv0;
    if (VOXY_LAYOUT) {
        vec3 full = vec3(1.0);
        if (tintKind >= 1u) {
            uint c = tintKind == 5u ? m2.z : paletteTint(int(biome), tintKind);
            full = vec3(float((c >> 16) & 255u), float((c >> 8) & 255u), float(c & 255u)) / 255.0;
        }
        uvec3 f = uvec3(clamp(full, 0.0, 1.0) * 255.0 + 0.5);

        uint flags = uint(level) | ((meta >> 21) & 1u) << 5 | ((meta >> 24) & 1u) << 6;
        v.color = f.r | f.g << 8 | f.b << 16 | flags << 24;

        float uPos = (face < 4u ? local.x : local.z) / s;
        float vPos = face < 2u ? local.z / s : mix(v0, height - 1.0 + v1, cv);
        float vTex = vPos;
        if (face >= 2u && v0 == 0.0 && v1 == 1.0) {
            vTex = (vPos - height) / min(s, height) + 1.0;
        }
        v.midTex = vec2(uPos, vTex);
    }

    uint ids = blockAt(int(model));
    uint emission = (ids >> 16) & 15u;
    uint blockLight = max(light >> 4, emission);
    v.uv2 = (blockLight * 16u) | ((light & 15u) * 16u) << 16;
    v.normal = snorm(normal, 0);
    v.tangent = snorm(TANGENTS[face], 127);

    v.entity = (ids & 0xFFFFu) | (((ids >> 20) & 1u) != 0u ? 0x00010000u : 0xFFFF0000u);

    ivec3 inward;
    inward.x = normal.x != 0 ? -normal.x * 32 : (local.x < float(x1 - x0) * 0.5 ? 32 : -32);
    inward.z = normal.z != 0 ? -normal.z * 32 : (local.z < float(z1 - z0) * 0.5 ? 32 : -32);
    inward.y = normal.y != 0 ? -normal.y * 32 : (cv < 0.5 ? 32 : -32);
    v.midBlock = uint(inward.x & 255) | uint(inward.y & 255) << 8 | uint(inward.z & 255) << 16 | emission << 24;
    return true;
}
