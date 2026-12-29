#version 330

layout(std140) uniform LodFrame {
    mat4 ViewMat;

    ivec4 CameraBlock;
    vec4 CameraFract;
    vec4 LodParams;

    mat4 FarFull;
    mat4 FarHigh;

    vec4 CameraShift;

    vec4 LodTexture;

    vec4 Curve;


    vec4 ModelCull;



    vec4 ModelFar;

    mat4 CullViewProj;
};




vec4 sEdToDRvMx(ivec3 base, vec3 rest) {
    ivec3 big = (base >> 14) << 14;
    vec4 coarse = vec4(vec3(big), 0.0);
    return FarHigh * coarse + (FarFull - FarHigh) * coarse + FarFull * vec4(vec3(base - big) + rest, 1.0);
}

bool sDTNkPiTbG(vec3 rel) {
    return max(max(abs(rel.x), abs(rel.y)), abs(rel.z)) >= 16384.0;
}


vec4 smJXOpUXQt(vec3 rel) {
    vec3 whole = floor(rel);
    return sEdToDRvMx(ivec3(whole), rel - whole);
}


vec3 svPqlUSWrO() {
    return Curve.w > 0.5 ? CameraShift.xyz : vec3(0.0);
}

bool swxGBOdaOS(float dist) {
    return ModelFar.x <= 0.0 || ModelFar.y >= ModelFar.x * dist;
}


bool sxBUntpWBM(uint flags, float stride, uint face, float width, float height, ivec3 base) {
    if ((flags & 8192u) == 0u || stride != 1.0 || ModelFar.w <= 0.0) return false;
    vec3 ext = face < 2u ? vec3(width, 1.0, height) : face < 4u ? vec3(width, height, 1.0) : vec3(1.0, height, width);
    vec3 lo = vec3(base) - CameraFract.xyz + svPqlUSWrO();
    return swxGBOdaOS(length(max(abs(lo), abs(lo + ext))));
}



bool sRxFAnieGs(uint m2w, float stride, ivec3 base) {
    float px = float(int(ModelFar.z) >> 8) * 0.25;
    if (px <= 0.0 || stride != 1.0 || (m2w & 255u) == 0u) return false;
    vec3 lo = vec3(base) - CameraFract.xyz + svPqlUSWrO() + 0.5;
    return ModelFar.y < px * length(lo);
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


vec3 sXMjgpFMzB(vec3 rel, out float theta, out vec2 dir) {
    theta = 0.0;
    dir = vec2(0.0);
    if (Curve.x == 0.0) return rel;
    vec2 o = sign(rel.xz) * max(abs(rel.xz) - Curve.y, 0.0);
    float s = length(o);
    if (s <= 0.0) return rel;
    float radius = 0.5 / abs(Curve.x);
    dir = o / s;
    theta = s / radius;


    float t = Curve.x < 0.0 ? min(theta, 3.14159265) : theta;
    float sb = t * radius;
    float omc = arcOneMinusCos(t);
    vec3 bent;
    float e = rel.y - Curve.z;

    float fold = Curve.x < 0.0 ? smoothstep(0.0, 0.6, 3.14159265 - t) : 1.0;
    bent.xz = (rel.xz - o) * fold + dir * (sb * arcSinc(t) + sign(Curve.x) * e * arcSin(t));
    bent.y = e * (1.0 - omc) - sign(Curve.x) * sb * arcOneMinusCosOverT(t) + Curve.z;
    return bent;
}



float sYZKODVKdK() {
    return Curve.x < 0.0 ? 3.14159265 : 3.0;
}


float sGswXSiDeu(vec2 lo, vec2 hi) {
    if (Curve.x == 0.0) return 0.0;
    vec2 e = svPqlUSWrO().xz;
    vec2 near = clamp(vec2(0.0), lo + e, hi + e);
    vec2 o = max(abs(near) - Curve.y, 0.0);
    return length(o) * 2.0 * abs(Curve.x);
}

vec3 sflxYMMSUd(vec3 v, float theta, vec2 dir) {
    if (theta <= 0.0) return v;
    float a = dot(v.xz, dir);
    float c = 1.0 - arcOneMinusCos(theta);
    float s = sign(Curve.x) * arcSin(theta);
    float along = a * c - v.y * s;
    return vec3(v.x + dir.x * (along - a), v.y * c + a * s, v.z + dir.y * (along - a));
}


vec3 srSbHinHzZ(vec3 rel, out float theta, out vec2 dir) {
    vec3 e = svPqlUSWrO();
    return sXMjgpFMzB(rel + e, theta, dir) - e;
}

vec3 sBruBLRoMm(vec3 v, float theta, vec2 dir) {
    vec3 e = svPqlUSWrO();
    return sflxYMMSUd(v + e, theta, dir) - e;
}



float sBxFADNngC(uint face, bool shaded) {
    bool nether = mod(floor(LodTexture.w / 8.0), 2.0) > 0.5;
    float up = nether ? 0.9 : 1.0;
    if (!shaded) return up;
    return face == 0u ? (nether ? 0.9 : 0.5) : face == 1u ? up : face < 4u ? 0.8 : 0.6;
}





bool sDMOepCVzE() {
    return mod(floor(LodTexture.w / 32.0), 2.0) > 0.5;
}


int snMLYbIixh(uint w0) {
    return int(w0 << 1u) >> 1;
}

bool sVIgCwAdwQ(uint w0) {
    return ((w0 ^ (w0 << 1u)) >> 31u) != 0u;
}

bool szjnuCPiUd(uint w3) {
    return (w3 & 0x4000u) != 0u && mod(floor(LodTexture.w / 16.0), 2.0) > 0.5;
}




uvec2 siKfTUycuh(uvec2 a, uvec2 b) {
    uint lo = a.x + b.x;
    return uvec2(lo, a.y + b.y + (lo < a.x ? 1u : 0u));
}

uvec2 scgyokMORs(uint a, uint b) {
    uint a0 = a & 0xFFFFu, a1 = a >> 16, b0 = b & 0xFFFFu, b1 = b >> 16;
    uint p00 = a0 * b0, p01 = a0 * b1, p10 = a1 * b0, p11 = a1 * b1;
    uint mid = (p00 >> 16) + (p01 & 0xFFFFu) + (p10 & 0xFFFFu);
    return uvec2((p00 & 0xFFFFu) | (mid << 16), p11 + (p01 >> 16) + (p10 >> 16) + (mid >> 16));
}

uvec2 sstqVdXbbq(uvec2 a, uvec2 b) {
    uvec2 p = scgyokMORs(a.x, b.x);
    p.y += a.x * b.y + a.y * b.x;
    return p;
}

uvec2 spXljORQXL(int v) {
    return uvec2(uint(v), v < 0 ? 0xFFFFFFFFu : 0u);
}


uint sJYVtMhAXT(ivec3 block, uint log2) {
    uvec2 l = spXljORQXL(int(uint(block.x) * 3129871u));
    l ^= sstqVdXbbq(spXljORQXL(block.z), uvec2(116129781u, 0u));
    l ^= spXljORQXL(block.y);
    l = siKfTUycuh(sstqVdXbbq(sstqVdXbbq(l, l), uvec2(42317861u, 0u)), sstqVdXbbq(l, uvec2(11u, 0u)));

    uvec2 s = uvec2(((l.x >> 16) | (l.y << 16)) ^ 0xDEECE66Du, ((l.y >> 16) ^ 5u) & 0xFFFFu);
    s = siKfTUycuh(sstqVdXbbq(s, uvec2(0xDEECE66Du, 5u)), uvec2(11u, 0u));

    s = siKfTUycuh(sstqVdXbbq(s, uvec2(0xDEECE66Du, 5u)), uvec2(11u, 0u));
    int low = int((s.x >> 16) | (s.y << 16));
    return uint(abs(low)) & ((1u << log2) - 1u);
}


vec2 sCtqbhIdiE(vec2 p, uint turn) {
    if ((turn & 4u) != 0u) {
        p.x = 1.0 - p.x;
    }
    for (uint i = 0u; i < (turn & 3u); i++) {
        p = vec2(1.0 - p.y, p.x);
    }
    return p;
}


uint srCwBTwHAp(uint bits, ivec3 block, uint face) {
    uint entry = (bits >> (2u + 5u * sJYVtMhAXT(block, bits & 3u))) & 31u;
    return face == 1u ? entry & 7u : face == 0u ? ((entry & 16u) != 0u ? entry & 7u : 0u) : ((entry & 8u) != 0u ? 4u : 0u);
}
