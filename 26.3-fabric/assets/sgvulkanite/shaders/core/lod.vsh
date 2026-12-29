#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:projection.glsl>
#include <minecraft:sample_lightmap.glsl>
#include <sgvulkanite:lodframe.glsl>


uniform usamplerBuffer Quads;
uniform usamplerBuffer ModelData;
uniform usamplerBuffer BiomeData;



uint paletteTint(int palette, uint kind) {
    return kind <= 4u ? texelFetch(BiomeData, palette)[kind - 1u] : texelFetch(BiomeData, 256 + palette * 2 + int((kind - 6u) >> 2))[(kind - 6u) & 3u];
}
uniform usamplerBuffer TileHash;
#ifdef WATER_REFS

layout(std140) uniform WaterRefs {
    uvec4 Refs[4096];
};
#endif
uniform usamplerBuffer TileMasks;
uniform sampler2D Sampler2;

layout(location = 0) flat out uvec2 faceData;

layout(location = 1) flat out ivec4 blendTile;

layout(location = 2) flat out ivec4 maskTile;

layout(location = 3) flat out uvec2 maskBits;
layout(location = 4) out vec2 cellUV;
layout(location = 5) out vec4 vertexColor;
layout(location = 6) out vec3 relativePos;
layout(location = 7) flat out ivec3 quadBlock;
layout(location = 8) out vec3 quadLocal;

layout(location = 9) out vec2 tileLocal;

layout(location = 10) flat out uint lightData;

layout(location = 11) flat out uint variantBits;

const vec3 NORMALS[6] = vec3[](vec3(0, -1, 0), vec3(0, 1, 0), vec3(0, 0, -1), vec3(0, 0, 1), vec3(-1, 0, 0), vec3(1, 0, 0));




vec4 sAGnPrivYn(ivec3 base, vec3 rest) {
    ivec3 big = (base >> 14) << 14;
    vec4 coarse = vec4(vec3(big), 0.0);
    return FarHigh * coarse + (FarFull - FarHigh) * coarse + FarFull * vec4(vec3(base - big) + rest, 1.0);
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


uvec2 findMask(int level, int tx, int tz) {
    uint h = (uint(tx) * 73856093u ^ uint(tz) * 19349663u ^ uint(level) * 83492791u) & 4095u;
    for (int i = 0; i < 32; i++) {
        uvec4 e = texelFetch(TileMasks, int(h));
        if (e.z == 0u) return uvec2(0u);
        if (int(e.x) == tx && int(e.y) == tz && (e.z & 255u) == uint(level + 1)) return uvec2((e.z >> 8) & 0xFFFu, e.w);
        h = (h + 1u) & 4095u;
    }
    return uvec2(0u);
}

void main() {
#ifdef TRANSLUCENT

    if ((int(ModelFar.z) & 128) != 0) {
        gl_Position = vec4(2.0, 2.0, 2.0, 1.0);
        return;
    }
#endif
    int vertex = gl_VertexIndex;
#ifdef WATER_REFS

    uint chunk = uint(gl_VertexIndex) >> 6;
    uint ref = Refs[chunk >> 2][chunk & 3u];
    uint inChunk = (uint(gl_VertexIndex) >> 2) & 15u;
    if (inChunk >= (ref & 127u)) {
        gl_Position = vec4(2.0, 2.0, 2.0, 1.0);
        return;
    }
    vertex = int(((ref >> 7) + inChunk) << 2 | (uint(gl_VertexIndex) & 3u));
#endif
    uvec4 Quad = texelFetch(Quads, vertex >> 2);
    uint w2 = Quad.z;
    uint w3 = Quad.w;
    bool ghost = scxFollSAC(Quad.x) || LodTexture.y > 0.5;
    int y = int(w2 & 0x3FFFu) - 4096;
    uint face = (w2 >> 14) & 7u;
    float width = float((w2 >> 17) & 31u) + 1.0;
    float height = float((w2 >> 22) & 31u) + 1.0;
    float stride = float(1u << ((w2 >> 27) & 31u));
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

    float u0 = float(meta & 15u) / 16.0;
    float u1 = float(((meta >> 4) & 15u) + 1u) / 16.0;
    float v0 = float((meta >> 8) & 15u) / 16.0;
    float v1 = float(((meta >> 12) & 15u) + 1u) / 16.0;
    uint insetBits = (meta >> 16) & 31u;

    float inset = insetBits >= 24u ? float(32u - insetBits) / 9.0 : float(insetBits) / 16.0;

    uint corner = uint(vertex) & 3u;
    float cu = (corner == 2u || corner == 3u) ? 1.0 : 0.0;
    float cv = (corner == 1u || corner == 2u) ? 1.0 : 0.0;
    float uPos = mix(u0, width - 1.0 + u1, cu);
    float vPos = mix(v0, height - 1.0 + v1, cv);
    float a = uPos * stride;
    float b = vPos * (face < 2u ? stride : 1.0);

    uint flags = m2.y;
    bool crossed = (flags & 32u) != 0u && face >= 2u;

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
        if (face == 1u) {
            local.y = mix(mix(fh.x, fh.y, cu), mix(fh.z, fh.w, cu), cv) - 1.0;
        } else if (cv > 0.5) {
            local.y -= 1.0 - (face == 2u ? mix(fh.x, fh.y, cu) : face == 3u ? mix(fh.z, fh.w, cu) : face == 4u ? mix(fh.x, fh.z, cu) : mix(fh.y, fh.w, cu));
        }
    }

    ivec3 base = ivec3(shCRdEdcDh(Quad.x), y, int(Quad.y)) - CameraBlock.xyz;
    vec3 rel = vec3(base) + local - CameraFract.xyz;
    float theta;
    vec2 bendDir;
    rel = soxJVzkkNJ(rel, theta, bendDir);
    relativePos = rel;
    quadBlock = ivec3(shCRdEdcDh(Quad.x), y, int(Quad.y));
    quadLocal = local;

    float vTex = vPos;
    if (face >= 2u && v0 == 0.0 && v1 == 1.0) {
        float blockHeight = min(stride, height);
        vTex = (vPos - height) / blockHeight + 1.0;
    }
    cellUV = vec2(uPos, vTex);



    vec3 facingRel = vec3(base) - CameraFract.xyz + vec3(face == 4u ? inset * stride : face == 5u ? stride - inset * stride : 0.0,
            face == 0u ? inset : face == 1u ? -inset : 0.0, face == 2u ? inset * stride : face == 3u ? stride - inset * stride : 0.0);

    float quadTheta = 0.0;
    if (Curve.x != 0.0) {
        float planeTheta;
        vec2 planeDir;
        vec3 plane = soxJVzkkNJ(facingRel, planeTheta, planeDir);
        facingRel = sPWMYHXBfH(plane, planeTheta, planeDir);
        vec2 quadLo = vec2(base.xz) - CameraFract.xz;
        quadTheta = sMnxHjzoPv(quadLo, quadLo + (face < 2u ? vec2(width, height) * stride : face < 4u ? vec2(width * stride, stride) : vec2(stride, width * stride)));
    }
    bool inside = !crossed && dot(NORMALS[face], facingRel + sxkNAkClNi()) > 0.0;
    bool backSide = inside && sGszrvCtax() && max(abs(float(base.x) + sxkNAkClNi().x), abs(float(base.z) + sxkNAkClNi().z)) < 512.0;
    if (backSide) {
        inside = false;
        light = 0u;
        flags &= ~(15u << 8);
    }
    if (inside || sttkwxAkuJ(w3) || quadTheta > sRtKttoKAL() || spMILcvNEr(m2.y, stride, face, width, height, base) || sxirXbelaN(m2.w, stride, base)) {
        gl_Position = vec4(2.0, 2.0, 2.0, 1.0);
    } else if (Curve.x != 0.0) {
        gl_Position = svqMCOuQEW(rel) ? snDALIwXPk(rel) : ProjMat * ViewMat * vec4(rel, 1.0);
    } else if (max(max(abs(base.x), abs(base.y)), abs(base.z)) >= 16384) {
        gl_Position = sAGnPrivYn(base, local - CameraFract.xyz);
    } else {
        gl_Position = ProjMat * ViewMat * vec4(rel, 1.0);
    }

    uint tintKind = flags & 7u;

    if (tintKind == 6u) tintKind = 6u + min(m2.z, 7u);
    float shade = sVdqyEMqHo(face, (flags & 8u) != 0u);
    vec4 lightColor = sample_lightmap(Sampler2, ivec2(int(light >> 4u) * 16, int(light & 15u) * 16));

    vertexColor = vec4(lightColor.rgb * shade, (m2.w & 255u) != 0u ? float(m2.w & 255u) / 255.0 : 1.0);
    variantBits = (m2.y & 128u) != 0u ? 0u : m2.w >> 8;
    if (ghost && LodTexture.z > 0.5 && LodTexture.z < 1.5) vertexColor.rgb = vec3(1.0, 0.1, 0.1);
    if ((w3 & 0x4000u) != 0u && LodTexture.z > 1.5) vertexColor.rgb = vec3(1.0, 0.0, 1.0);

    uint tint = 0xFFFFFFFFu;
    if (tintKind >= 1u && tintKind != 5u) {
        tint = paletteTint(int(biome), tintKind);
    } else if (tintKind == 5u) {
        tint = m2.z;
    }
    blendTile = ivec4(0);

    lightData = ((w2 >> 27) & 31u) == 0u && !crossed && !backSide && LodParams.z > 1.5 ? 1u << 31 | ((flags >> 8) & 15u) << 12 | face << 8 | light : 0u;
    bool blendOn = mod(LodParams.z, 2.0) > 0.5;
#ifdef TRANSLUCENT

    bool gridTint = true;
#else
    bool gridTint = blendOn;
#endif
    if (tintKind >= 1u && tintKind != 5u && gridTint && !flatTint) {
        int level = int((w2 >> 27) & 31u);
        int tx = shCRdEdcDh(Quad.x) >> (5 + level);
        int tz = int(Quad.y) >> (5 + level);
        int slot = syZlcQucWI(level, tx, tz);
        if (slot >= 0) {
            blendTile = ivec4((tx << (5 + level)) - CameraBlock.x, (tz << (5 + level)) - CameraBlock.z, slot + 1, level | int(tintKind) << 8 | int(face) << 16 | (blendOn ? 1 << 24 : 0));
        }
    }
    {
        int level = int((w2 >> 27) & 31u);
        int tx = shCRdEdcDh(Quad.x) >> (5 + level);
        int tz = int(Quad.y) >> (5 + level);
        maskBits = findMask(level, tx, tz);
        if (ghost) {
            uint fadingIn = (maskBits.x >> 8) & 15u;
            maskBits.x = (maskBits.x & 15u) | (~fadingIn & 15u) | (fadingIn << 4);
        }
        maskTile = ivec4((tx << (5 + level)) - CameraBlock.x, (tz << (5 + level)) - CameraBlock.z, 16 << level, int(face));
        tileLocal = vec2(ivec2(shCRdEdcDh(Quad.x) - (tx << (5 + level)), int(Quad.y) - (tz << (5 + level)))) + local.xz;
    }
    uint cutout = (meta >> 21) & 1u;


    faceData = uvec2(tile | (cutout << 16) | ((flags & 8u) != 0u ? 1u << 17 : 0u) | ((meta >> 24) & 1u) << 18 | ((flags & 96u) != 0u ? 1u << 20 : 0u)
        | ((flags & 4096u) != 0u ? 1u << 21 : 0u)
        | (((w2 >> 27) & 31u) == 0u ? 1u << 19 : 0u), tint);
#ifdef TRANSLUCENT
    if ((int(ModelFar.z) & 64) != 0) {
        gl_Position = vec4(2.0, 2.0, 2.0, 1.0);
    }
#endif
}
