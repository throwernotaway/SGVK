#ifndef SGVULKANITE_MODELQUAD_GLSL
#define SGVULKANITE_MODELQUAD_GLSL


uniform usamplerBuffer ModelData;
uniform usamplerBuffer ModelQuads;


const int HEADER = 16384;

const int QUADS = HEADER + 1048576;

const vec3 NORMALS[6] = vec3[](vec3(0, -1, 0), vec3(0, 1, 0), vec3(0, 0, -1), vec3(0, 0, 1), vec3(-1, 0, 0), vec3(1, 0, 0));


uint sueWIvOINW(int x, int z) {
    uvec2 l = sIJlvuUdXc(int(uint(x) * 3129871u));
    l ^= sBiEVPVnMW(sIJlvuUdXc(z), uvec2(116129781u, 0u));
    l = suaCZoqooK(sBiEVPVnMW(sBiEVPVnMW(l, l), uvec2(42317861u, 0u)), sBiEVPVnMW(l, uvec2(11u, 0u)));
    return (l.x >> 16) | (l.y << 16);
}




const ivec3 DIRS[6] = ivec3[](ivec3(0, -1, 0), ivec3(0, 1, 0), ivec3(0, 0, -1), ivec3(0, 0, 1), ivec3(-1, 0, 0), ivec3(1, 0, 0));

const int AO_SIDES[24] = int[](4, 5, 2, 3, 5, 4, 2, 3, 1, 0, 5, 4, 4, 5, 0, 1, 1, 0, 2, 3, 0, 1, 2, 3);
ivec2 aoTile;
uint aoRuns;
vec2 aoOwn;


vec4 sLRUOvCCYe(ivec3 at) {
    vec4 unknown = vec4(1.0, 0.0, aoOwn);
    if (sptjrbduVG(at)) return unknown;
    ivec3 cell = at;
    uint runs = skjmJWgrfk(cell, aoTile, aoRuns);
    if (runs == 0u) return unknown;
    int base = int(runs - 1u);
    int column = (cell.z & 31) << 5 | (cell.x & 31);
    uint head = sDGBfMhsHE(base + 1024 + column);
    if (head != 0u) {
        if ((head & (1u << 30)) != 0u) {
            int y0 = int(head & 4095u) - 2048;
            if (cell.y >= y0 && cell.y < y0 + int((head >> 12) & 4095u)) return vec4(0.2, 1.0, 0.0, 0.0);
        } else {
            int first = base + 2049 + int(head & 0xFFFFFu);
            int count = min(int((head >> 20) & 2047u), 64);
            for (int i = 0; i < count; i++) {
                uint run = sDGBfMhsHE(first + i);
                int y0 = int(run & 4095u) - 2048;
                if (cell.y < y0) break;
                if (cell.y < y0 + int((run >> 12) & 4095u)) return vec4(0.2, 1.0, 0.0, 0.0);
            }
        }
    }
    head = sDGBfMhsHE(base + column);
    if (head == 0u) return unknown;
    int first = base + 2049 + int(head & 0xFFFFFu);
    int count = min(int((head >> 20) & 2047u), 64);
    for (int i = 0; i < count; i++) {
        uint run = sDGBfMhsHE(first + i);
        int y0 = int(run & 4095u) - 2048;
        if (cell.y < y0) break;
        if (cell.y < y0 + int((run >> 12) & 4095u)) {
            uint l = run >> 24;
            return vec4(1.0, 0.0, vec2(float(l & 15u), float(l >> 4)) * 16.0);
        }
    }
    return unknown;
}


bool sKPEZSBgnF(ivec3 base, int at, vec3 offset) {
    uvec4 a = texelFetch(ModelQuads, at);
    uvec4 b = texelFetch(ModelQuads, at + 1);
    uvec4 c = texelFetch(ModelQuads, at + 2);
    vec3 p0 = vec3(float(a.x & 0xFFFFu), float(a.x >> 16), float(a.y & 0xFFFFu)) / 8192.0 - 1.0;
    vec3 p1 = vec3(float(b.x & 0xFFFFu), float(b.x >> 16), float(b.y & 0xFFFFu)) / 8192.0 - 1.0;
    vec3 p2 = vec3(float(c.x & 0xFFFFu), float(c.x >> 16), float(c.y & 0xFFFFu)) / 8192.0 - 1.0;
    vec3 n = cross(p1 - p0, p2 - p0);
    vec3 r0 = vec3(base) + p0 + offset - CameraFract.xyz + sxkNAkClNi();
    return dot(n, n) > 1.0e-10 && dot(n, r0) > 0.0;
}


bool modelFar(ivec3 base) {
    return Curve.x == 0.0 && max(max(abs(base.x), abs(base.y)), abs(base.z)) >= 16384;
}



bool swPxAdIQrZ(ivec3 base, int at, vec3 offset, bool pixels) {
    uvec4 a = texelFetch(ModelQuads, at);
    uvec4 b = texelFetch(ModelQuads, at + 1);
    uvec4 c = texelFetch(ModelQuads, at + 2);
    vec3 p0 = vec3(float(a.x & 0xFFFFu), float(a.x >> 16), float(a.y & 0xFFFFu)) / 8192.0 - 1.0;
    vec3 p1 = vec3(float(b.x & 0xFFFFu), float(b.x >> 16), float(b.y & 0xFFFFu)) / 8192.0 - 1.0;
    vec3 p2 = vec3(float(c.x & 0xFFFFu), float(c.x >> 16), float(c.y & 0xFFFFu)) / 8192.0 - 1.0;
    vec3 n = cross(p1 - p0, p2 - p0);
    vec3 r0 = vec3(base) + p0 + offset - CameraFract.xyz + sxkNAkClNi();

    if (Curve.x != 0.0) return false;
    if (dot(n, n) > 1.0e-10 && dot(n, r0) > 1.0e-6 * length(n) * length(r0)) return true;

    vec4 v = ViewMat * vec4(vec3(base) + 0.5 + offset - CameraFract.xyz, 1.0);
    mat4 t = transpose(ProjMat);
    if (Curve.w > 0.5) {
        v = vec4(vec3(base) + 0.5 + offset - CameraFract.xyz + sxkNAkClNi(), 1.0);
        t = transpose(CullViewProj);
    }
    for (int i = 0; i < 2; i++) {
        for (int k = -1; k <= 1; k += 2) {
            vec4 plane = t[3] + float(k) * t[i];
            if (dot(plane, v) < -3.0 * length(plane.xyz)) return true;
        }
    }

    if (!pixels) return false;
    uvec4 d = texelFetch(ModelQuads, at + 3);
    vec3 p3 = vec3(float(d.x & 0xFFFFu), float(d.x >> 16), float(d.y & 0xFFFFu)) / 8192.0 - 1.0;
    mat4 viewProj = Curve.w > 0.5 ? CullViewProj : ProjMat * ViewMat;
    vec3 origin = vec3(base) + offset - CameraFract.xyz + sxkNAkClNi();
    vec4 q0, q1, q2, q3;
    if (Curve.w < 0.5 && modelFar(base)) {
        vec3 rest = offset - CameraFract.xyz;
        q0 = saNzsEFRbu(base, rest + p0);
        q1 = saNzsEFRbu(base, rest + p1);
        q2 = saNzsEFRbu(base, rest + p2);
        q3 = saNzsEFRbu(base, rest + p3);
    } else {
        q0 = viewProj * vec4(origin + p0, 1.0);
        q1 = viewProj * vec4(origin + p1, 1.0);
        q2 = viewProj * vec4(origin + p2, 1.0);
        q3 = viewProj * vec4(origin + p3, 1.0);
    }
    if (pixels && min(min(q0.w, q1.w), min(q2.w, q3.w)) > 0.05) {
        vec2 s0 = (q0.xy / q0.w * 0.5 + 0.5) * ModelCull.zw;
        vec2 s1 = (q1.xy / q1.w * 0.5 + 0.5) * ModelCull.zw;
        vec2 s2 = (q2.xy / q2.w * 0.5 + 0.5) * ModelCull.zw;
        vec2 s3 = (q3.xy / q3.w * 0.5 + 0.5) * ModelCull.zw;
        vec2 lo = min(min(s0, s1), min(s2, s3)) - 0.01;
        vec2 hi = max(max(s0, s1), max(s2, s3)) + 0.01;
        bvec2 none = lessThan(floor(hi - 0.5), ceil(lo - 0.5));
        if (none.x || none.y) return true;
    }
    return false;
}

float sgHjZghONu(float a, float b) {
    return a == 0.0 ? b : b == 0.0 ? a : min(a, b);
}


float sWzTpZahnO(float a, float b, float c, float d) {
    if (a == 0.0 || b == 0.0 || c == 0.0 || d == 0.0) {
        float m = sgHjZghONu(sgHjZghONu(a, b), sgHjZghONu(c, d));
        a = max(a, m);
        b = max(b, m);
        c = max(c, m);
        d = max(d, m);
    }
    return floor((a + b + c + d) * 0.25);
}


void svRzLeqiBR(ivec3 pos, int face, bool offset, out vec4 ao, out vec4 sky, out vec4 block) {
    ivec3 adj = offset ? pos + DIRS[face] : pos;
    vec4 ca = sLRUOvCCYe(adj);
    vec2 calm = offset && ca.y > 0.5 ? sLRUOvCCYe(pos).zw : ca.zw;
    ivec3 f0 = DIRS[AO_SIDES[face * 4]];
    ivec3 f1 = DIRS[AO_SIDES[face * 4 + 1]];
    ivec3 f2 = DIRS[AO_SIDES[face * 4 + 2]];
    ivec3 f3 = DIRS[AO_SIDES[face * 4 + 3]];
    vec4 e0 = sLRUOvCCYe(adj + f0);
    vec4 e1 = sLRUOvCCYe(adj + f1);
    vec4 e2 = sLRUOvCCYe(adj + f2);
    vec4 e3 = sLRUOvCCYe(adj + f3);
    vec4 c0 = e2.y > 0.5 && e0.y > 0.5 ? e0 : sLRUOvCCYe(adj + f0 + f2);
    vec4 c1 = e3.y > 0.5 && e0.y > 0.5 ? e0 : sLRUOvCCYe(adj + f0 + f3);
    vec4 c2 = e2.y > 0.5 && e1.y > 0.5 ? e1 : sLRUOvCCYe(adj + f1 + f2);
    vec4 c3 = e3.y > 0.5 && e1.y > 0.5 ? e1 : sLRUOvCCYe(adj + f1 + f3);
    ao = vec4(e3.x + e0.x + c1.x + ca.x, e2.x + e0.x + c0.x + ca.x, e2.x + e1.x + c2.x + ca.x, e3.x + e1.x + c3.x + ca.x) * 0.25;
    sky = vec4(sWzTpZahnO(e3.z, e0.z, c1.z, calm.x), sWzTpZahnO(e2.z, e0.z, c0.z, calm.x), sWzTpZahnO(e2.z, e1.z, c2.z, calm.x),
        sWzTpZahnO(e3.z, e1.z, c3.z, calm.x));
    block = vec4(sWzTpZahnO(e3.w, e0.w, c1.w, calm.y), sWzTpZahnO(e2.w, e0.w, c0.w, calm.y), sWzTpZahnO(e2.w, e1.w, c2.w, calm.y),
        sWzTpZahnO(e3.w, e1.w, c3.w, calm.y));
}


vec4 sLjYHmmnyy(int face, vec3 p) {
    p = clamp(p, 0.0, 1.0);
    vec2 uv = face == 0 ? vec2(p.z, 1.0 - p.x) : face == 1 ? vec2(p.z, p.x) : face == 2 ? vec2(1.0 - p.x, p.y)
        : face == 3 ? vec2(p.y, 1.0 - p.x) : face == 4 ? vec2(p.z, p.y) : vec2(p.z, 1.0 - p.y);
    return vec4(uv.y * uv.x, uv.y * (1.0 - uv.x), (1.0 - uv.y) * (1.0 - uv.x), (1.0 - uv.y) * uv.x);
}


float srCjjsRprA(int face, vec3 p) {
    p = clamp(p, 0.0, 1.0);
    return face == 0 ? p.y : face == 1 ? 1.0 - p.y : face == 2 ? p.z : face == 3 ? 1.0 - p.z : face == 4 ? p.x : 1.0 - p.x;
}


vec3 sxPghgqtpw(ivec3 world, int face, vec3 p, vec3 lo, vec3 hi) {
    bool partial;
    bool parallel;
    bool onFace;
    if (face < 2) {
        partial = lo.x >= 1.0e-4 || lo.z >= 1.0e-4 || hi.x <= 0.9999 || hi.z <= 0.9999;
        parallel = lo.y == hi.y;
        onFace = face == 0 ? lo.y < 1.0e-4 : hi.y > 0.9999;
    } else if (face < 4) {
        partial = lo.x >= 1.0e-4 || lo.y >= 1.0e-4 || hi.x <= 0.9999 || hi.y <= 0.9999;
        parallel = lo.z == hi.z;
        onFace = face == 2 ? lo.z < 1.0e-4 : hi.z > 0.9999;
    } else {
        partial = lo.y >= 1.0e-4 || lo.z >= 1.0e-4 || hi.y <= 0.9999 || hi.z <= 0.9999;
        parallel = lo.x == hi.x;
        onFace = face == 4 ? lo.x < 1.0e-4 : hi.x > 0.9999;
    }

    float depth = parallel && (onFace || suqVgxlkFL(world, aoTile, aoRuns) < 1.0) ? 0.0 : srCjjsRprA(face, p);
    vec4 w = sLjYHmmnyy(face, p);
    vec4 ao;
    vec4 sky;
    vec4 block;
    vec3 front = vec3(0.0);
    vec3 own = vec3(0.0);
    if (depth < 1.0 - 1.0e-5) {
        svRzLeqiBR(world, face, true, ao, sky, block);
        front = vec3(dot(ao, w), dot(sky, w), dot(block, w));
    }
    if (depth > 1.0e-5) {
        svRzLeqiBR(world, face, false, ao, sky, block);
        own = vec3(dot(ao, w), dot(sky, w), dot(block, w));
    }
    vec3 mixed = abs(depth) < 1.0e-5 ? front : abs(depth - 1.0) < 1.0e-5 ? own : own * depth + front * (1.0 - depth);
    return vec3(mixed.x, floor(mixed.y), floor(mixed.z));
}

struct ModelQuad {
    ivec3 world;
    ivec3 base;
    uvec4 head;
    uvec4 m2;
    vec3 offset;

    int at;
    uint bits;
    bool back;
    bool merged;
    bool baked;
    float tall;
};


bool sZXuGHHBlK(uvec4 entry, uvec4 bakedLight, bool cull, out ModelQuad q) {
    int x = shCRdEdcDh(entry.x);
    int z = int(entry.y);
    int y = int(entry.z & 0x3FFFu) - 4096;
    uint quad = (entry.z >> 14) & 0x1FFFu;

    q.merged = (entry.z & (1u << 28)) != 0u;
    q.baked = (entry.w & 32768u) != 0u && (q.merged || ModelCull.x > 3.5);
    q.tall = q.merged ? float(bakedLight.z) : 1.0;
    uint model = entry.w & 0x3FFFu;
    q.head = texelFetch(ModelQuads, int(model));
    q.m2 = uvec4(0u);
    q.offset = vec3(0.0);
    q.world = ivec3(x, y, z);
    q.base = q.world - CameraBlock.xyz;
    q.back = false;
    q.at = 0;
    q.bits = 0u;

    if (quad >= q.head.y) {
        return false;
    }
    q.at = QUADS + int(q.head.x + quad) * 4;
    q.bits = texelFetch(ModelQuads, q.at).y >> 16;


    uint offsetKind = q.head.z & 3u;
    if (offsetKind != 0u) {
        uint seed = sueWIvOINW(x, z);
        float most = float((q.head.z >> 2) & 1023u) / 1024.0;
        q.offset.x = clamp((float(seed & 15u) / 15.0 - 0.5) * 0.5, -most, most);
        q.offset.z = clamp((float((seed >> 8) & 15u) / 15.0 - 0.5) * 0.5, -most, most);
        if (offsetKind == 2u) {
            q.offset.y = (float((seed >> 4) & 15u) / 15.0 - 1.0) * float((q.head.z >> 12) & 1023u) / 1024.0;
        }
    }



    if (sKPEZSBgnF(q.base, q.at, q.offset)) {
        if ((q.bits & 32768u) == 0u) {
            return false;
        }
        q.back = true;
        q.at += 4;
        q.bits = texelFetch(ModelQuads, q.at).y >> 16;
    }
    q.m2 = texelFetch(ModelData, int(model) * 3 + 2);
    if (!cull) {
        return true;
    }

    vec3 nearest = vec3(q.base) + 0.5 - CameraFract.xyz + sxkNAkClNi();

    nearest.y = clamp(0.0, nearest.y, nearest.y + q.tall - 1.0);
    if ((q.m2.y & 8192u) != 0u && !sOOZPVRwBD(length(nearest))) {
        return false;
    }

    if (!q.merged && mod(ModelCull.x, 2.0) > 0.5 && swPxAdIQrZ(q.base, q.at, q.offset, mod(ModelCull.x, 4.0) > 1.5)) {
        return false;
    }
    return true;
}


void swYOnWSjWC(uvec4 entry, uvec4 bakedLight, ModelQuad q, uint k, out vec4 position, out vec2 texCoord0, out vec4 vertexColor,
        out vec3 relativePos, out vec2 tileLocal, out uvec2 modelBits, out vec2 wrapV, out ivec4 maskTile, out uvec2 maskBits) {
    uint corner = q.back ? 3u - k : k;
    bool flatBaked = (entry.z & (1u << 27)) != 0u;
    uint model = entry.w & 0x3FFFu;
    uint biome = (entry.w >> 16) & 0xFFu;
    uint light = entry.w >> 24;
    ivec3 world = q.world;
    ivec3 base = q.base;
    vec3 offset = q.offset;
    int at = q.at;
    uint bits = q.bits;
    bool merged = q.merged;
    bool back = q.back;
    float tall = q.tall;
    uvec4 head = q.head;
    uvec4 m2 = q.m2;

    uvec4 c = texelFetch(ModelQuads, at + int(corner));
    vec3 local = vec3(float(c.x & 0xFFFFu), float(c.x >> 16), float(c.y & 0xFFFFu)) / 8192.0 - 1.0;
    texCoord0 = vec2(uintBitsToFloat(c.z), uintBitsToFloat(c.w));
    wrapV = vec2(0.0);
    uint side = 0u;
    if (merged) {
        uvec4 c0 = texelFetch(ModelQuads, at);
        side = (c0.x & 0xFFFFu) == (c.x & 0xFFFFu) && (c0.y & 0xFFFFu) == (c.y & 0xFFFFu) ? 0u : 1u;

        float vLow = 0.0;
        float vHigh = 0.0;
        for (int i = 0; i < 4; i++) {
            uvec4 ck = texelFetch(ModelQuads, at + i);
            if ((ck.x >> 16) == 8192u) vLow = uintBitsToFloat(ck.w); else vHigh = uintBitsToFloat(ck.w);
        }
        wrapV = vec2(vLow, vHigh - vLow);
        if (local.y > 0.5) {
            local.y += tall - 1.0;
            texCoord0.y = vLow + (vHigh - vLow) * tall;
        }
    }
    vec3 rest = local + offset - CameraFract.xyz;
    vec3 rel = vec3(base) + rest;
    float theta;
    vec2 bendDir;
    rel = soxJVzkkNJ(rel, theta, bendDir);

    float layer = (bits & 8192u) != 0u ? 1.0 - float((bits >> 5) & 15u) / 1024.0 : 1.0;
    rel *= layer;
    relativePos = rel;
    if (theta > sRtKttoKAL()) {
        position = vec4(2.0, 2.0, 2.0, 1.0);
    } else if (modelFar(base)) {

        position = mix(FarFull[3], saNzsEFRbu(base, rest), layer);
    } else if (svqMCOuQEW(rel)) {
        position = snDALIwXPk(rel);
    } else {
        position = ProjMat * ViewMat * vec4(rel, 1.0);
    }

    uint flags = m2.y;
    uint face = bits & 7u;
    bool tinted = (bits & 8u) != 0u;
    bool shaded = (bits & 16u) != 0u;
    uint emission = (bits & 8192u) != 0u ? 0u : (bits >> 5) & 15u;
    bool partAo = (bits & 512u) != 0u;

    bool entity = (bits & 8192u) != 0u;
    uint blockEmission = (flags >> 8) & 15u;



    fragChunk = (world.xz) >> 4;
    ivec2 ownTile = sgedknILWp(world, local);
    uint ownRuns = sJurZRmUqa(ownTile.x, ownTile.y);
    vec2 own = vec2(float(light >> 4), float(light & 15u));
    vec2 lit = own;
    float ao = 1.0;
    bool aoDone = false;

    bool vanillaAoOn = LodParams.w > 0.5 && LodParams.w < 4.5;


    float smoothPixels = ModelCull.y;
    vec3 blockMiddle = vec3(base) + 0.5 + offset - CameraFract.xyz + sxkNAkClNi();
    bool bigEnough = smoothPixels <= 0.0 || ProjMat[1][1] * 0.5 * ModelCull.w >= smoothPixels * length(blockMiddle);
    if (entity) {
        if (ownRuns != 0u) {
            lit = stZpVAKPmj(szEJgOhZTe(world, ownTile, ownRuns), own);
        }
        lit.x = max(lit.x, float(blockEmission));
    } else if (q.baked && (vanillaAoOn || flatBaked || merged)) {


        uint word = merged ? (back ? bakedLight.y : bakedLight.x) : back ? (corner < 2u ? bakedLight.z : bakedLight.w) : (corner < 2u ? bakedLight.x : bakedLight.y);
        uint v = (word >> ((merged ? side : corner & 1u) * 16u)) & 0xFFFFu;
        lit = vec2(float((v >> 6) & 63u), float(v & 63u)) * 0.25;
        ao = flatBaked || !vanillaAoOn ? 1.0 : 1.0 - float(v >> 12) / 20.0;
        aoDone = !flatBaked && vanillaAoOn;
    } else if (vanillaAoOn && partAo && blockEmission == 0u && ownRuns != 0u && bigEnough) {

        aoTile = ownTile;
        aoRuns = ownRuns;
        aoOwn = vec2(float(light & 15u), float(light >> 4)) * 16.0;
        vec3 lo = vec3(1.0e9);
        vec3 hi = vec3(-1.0e9);
        for (int k = 0; k < 4; k++) {
            uvec4 ck = texelFetch(ModelQuads, at + k);
            vec3 pk = vec3(float(ck.x & 0xFFFFu), float(ck.x >> 16), float(ck.y & 0xFFFFu)) / 8192.0 - 1.0;
            lo = min(lo, pk);
            hi = max(hi, pk);
        }
        vec3 s = sxPghgqtpw(world, int(face), local, lo, hi);
        lit = vec2(s.z, s.y) / 16.0;
        ao = s.x;
        aoDone = true;
    } else if (ownRuns != 0u) {
        vec3 n = NORMALS[face];
        bool inside = sBxkMkGTjV(local, n, false);
        ivec3 cell = world + ivec3(floor(inside ? local - n * 0.001 : local + n * 0.5));
        lit = stZpVAKPmj(szEJgOhZTe(cell, ownTile, ownRuns), own);
        if (inside) {
            lit.x = max(lit.x, float(blockEmission));
        }
    }
    lit.x = max(lit.x, float(emission));
    vec3 color = smgfgnDRRl(lit) * sVdqyEMqHo(face, shaded) * ao;

    if (tinted) {
        uint tintKind = flags & 7u;
        if (tintKind == 6u) tintKind = 6u + min(m2.z, 7u);
        vec3 tint = vec3(1.0);
        if (tintKind == 5u) {
            tint = vec3(float((m2.z >> 16) & 255u), float((m2.z >> 8) & 255u), float(m2.z & 255u)) / 255.0;
        } else if (tintKind >= 1u) {

            ivec2 tile = world.xz >> 5;
            int slot = mod(LodParams.z, 2.0) > 0.5 ? syZlcQucWI(0, tile.x, tile.y) : -1;
            tint = slot >= 0 ? sbFThCYqUk(slot, 0, tintKind, tile, vec2(world.xz - tile * 32)) : sxnnloOiNs(biome, tintKind);
        }
        color *= tint;
    }
    vertexColor = vec4(color, 1.0);
    if (entity) {
        uint rg = texelFetch(ModelQuads, at + 1).y >> 16;
        uint ba = texelFetch(ModelQuads, at + 2).y >> 16;
        uint oct = texelFetch(ModelQuads, at + 3).y >> 16;
        vec4 tint = vec4(float(rg >> 8), float(rg & 255u), float(ba >> 8), float(ba & 255u)) / 255.0;
        vec2 e = vec2(float(oct >> 8), float(oct & 255u)) / 255.0 * 2.0 - 1.0;
        vec3 n = vec3(e, 1.0 - abs(e.x) - abs(e.y));
        if (n.z < 0.0) {
            n.xy = (1.0 - abs(n.yx)) * vec2(n.x >= 0.0 ? 1.0 : -1.0, n.y >= 0.0 ? 1.0 : -1.0);
        }
        vertexColor = minecraft_mix_light(Light0_Direction, Light1_Direction, normalize(n), tint) * vec4(smgfgnDRRl(lit), 1.0);
    }


    ivec2 tile = world.xz >> 5;
    maskBits = findMask(0, tile.x, tile.y);


    maskBits.x = (maskBits.x & ~((maskBits.x >> 4) & 0xF00u)) & 0xFFFu;
    maskTile = ivec4((tile << 5) - CameraBlock.xz, 16, 1);
    tileLocal = vec2(world.xz - (tile << 5)) + local.xz + offset.xz;
    modelBits = entity ? uvec2((bits & 16384u) != 0u ? 2u : 0u, 2u) : uvec2((head.z >> 22) & 3u, aoDone ? 1u : 0u);
}
#endif
