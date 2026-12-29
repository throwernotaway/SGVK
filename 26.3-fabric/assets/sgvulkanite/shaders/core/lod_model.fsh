#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:fog.glsl>
#include <minecraft:globals.glsl>
#include <sgvulkanite:lodframe.glsl>
#include <sgvulkanite:vanilla.glsl>

uniform sampler2D Sampler0;
uniform sampler2D SeamDepth;

uniform usamplerBuffer ModelQuads;

vec4 sZPfyXZTPM(vec2 uv) {
    ivec2 p = clamp(ivec2(floor(uv * 2048.0)), ivec2(0), ivec2(2047));
    int i = p.y * 2048 + p.x;
    uint c = texelFetch(ModelQuads, 16384 + (i >> 2))[i & 3];
    return vec4(float((c >> 16) & 255u), float((c >> 8) & 255u), float(c & 255u), float(c >> 24)) / 255.0;
}

#ifdef SGVK_MESH
MESH_LOC(0) in LodModelVert {
    vec2 texCoord0;
    vec4 vertexColor;
    vec3 relativePos;
    vec2 tileLocal;
};
MESH_LOC(4) PERPRIM in LodModelPrim {
    flat uvec2 modelBits;
    flat vec2 wrapV;
    flat ivec4 maskTile;
    flat uvec2 maskBits;
};
#else
layout(location = 0) in vec2 texCoord0;
layout(location = 1) in vec4 vertexColor;
layout(location = 2) in vec3 relativePos;
layout(location = 3) in vec2 tileLocal;
layout(location = 4) flat in uvec2 modelBits;
layout(location = 7) flat in vec2 wrapV;
layout(location = 5) flat in ivec4 maskTile;
layout(location = 6) flat in uvec2 maskBits;
#endif

layout(location = 0) out vec4 fragColor;


const float FADE_STEPS = 50.0;

vec4 sLIUdYfiDo(sampler2D source, vec2 uv, vec2 pixelSize, vec2 du, vec2 dv, vec2 texelScreenSize) {
    vec2 uvTexelCoords = uv / pixelSize;
    vec2 texelCenter = round(uvTexelCoords) - 0.5f;
    vec2 texelOffset = uvTexelCoords - texelCenter;

    texelOffset = (texelOffset - 0.5f) * pixelSize / max(texelScreenSize, vec2(1.0e-9)) + 0.5f;
    texelOffset = clamp(texelOffset, 0.0f, 1.0f);
    uv = (texelCenter + texelOffset) * pixelSize;
    return textureGrad(source, uv, du, dv);
}

vec4 sLIUdYfiDo(sampler2D source, vec2 uv, vec2 pixelSize) {
    vec2 du = dFdx(uv);
    vec2 dv = dFdy(uv);
    vec2 texelScreenSize = sqrt(du * du + dv * dv);
    return sLIUdYfiDo(source, uv, pixelSize, du, dv, texelScreenSize);
}

vec4 sxQgMXmqFp(sampler2D source, vec2 uv, vec2 pixelSize, vec2 du, vec2 dv) {
    vec2 texelScreenSize = sqrt(du * du + dv * dv);
    float maxTexelSize = max(texelScreenSize.x, texelScreenSize.y);
    float minPixelSize = min(pixelSize.x, pixelSize.y);
    float transitionStart = minPixelSize * 1.0;
    float transitionEnd = minPixelSize * 2.0;
    float blendFactor = smoothstep(transitionStart, transitionEnd, maxTexelSize);
    float duLength = length(du);
    float dvLength = length(dv);
    float minDerivative = min(duLength, dvLength);
    float maxDerivative = max(duLength, dvLength);
    float effectiveDerivative = sqrt(minDerivative * maxDerivative);
    float mipLevelExact = max(0.0, log2(effectiveDerivative / minPixelSize));
    float mipLevelLow = floor(mipLevelExact);
    float mipLevelHigh = mipLevelLow + 1.0;
    float mipBlend = fract(mipLevelExact);
    const vec2 offsets[4] = vec2[](vec2(0.125, 0.375), vec2(-0.125, -0.375), vec2(0.375, -0.125), vec2(-0.375, 0.125));
    vec4 rgssColorLow = vec4(0.0);
    vec4 rgssColorHigh = vec4(0.0);
    for (int i = 0; i < 4; ++i) {
        vec2 sampleUV = uv + offsets[i] * pixelSize;
        rgssColorLow += textureLod(source, sampleUV, mipLevelLow);
        rgssColorHigh += textureLod(source, sampleUV, mipLevelHigh);
    }
    rgssColorLow *= 0.25;
    rgssColorHigh *= 0.25;
    vec4 rgssColor = mix(rgssColorLow, rgssColorHigh, mipBlend);
    vec4 nearestColor = sLIUdYfiDo(source, uv, pixelSize, du, dv, texelScreenSize);
    return mix(nearestColor, rgssColor, blendFactor);
}

void main() {

    vec2 pixelSize = 1.0 / vec2(textureSize(Sampler0, 0));
    vec2 du = dFdx(texCoord0);
    vec2 dv = dFdy(texCoord0);
    vec2 uv = texCoord0;
    if (wrapV.y != 0.0) {
        uv.y = wrapV.x + wrapV.y * fract((uv.y - wrapV.x) / wrapV.y);
    }
    vec4 color = (modelBits.y & 2u) != 0u ? sZPfyXZTPM(uv) * vertexColor
        : (UseRgss == 1 ? sxQgMXmqFp(Sampler0, uv, pixelSize, du, dv) : textureGrad(Sampler0, (floor(uv / pixelSize) + 0.5) * pixelSize, du, dv)) * vertexColor;
    fragChunk = (maskTile.xy + CameraBlock.xz + ivec2(floor(tileLocal))) >> 4;
    if (slgSXRuLql(fragChunk, texelFetch(SeamDepth, ivec2(gl_FragCoord.xy), 0).r)) {
        discard;
    }
    if (maskBits.x != 0u) {
        uint quarter = (tileLocal.x >= float(maskTile.z) ? 1u : 0u) | (tileLocal.y >= float(maskTile.z) ? 2u : 0u);
        if (((maskBits.x >> quarter) & 1u) != 0u) {
            discard;
        }
        uint fadingOut = (maskBits.x >> (4u + quarter)) & 1u;
        uint fadingIn = (maskBits.x >> (8u + quarter)) & 1u;
        if ((fadingOut | fadingIn) != 0u) {
            float elapsed = float((uint(CameraFract.w) - ((maskBits.y >> (quarter * 8u)) & 255u)) & 255u);
            float shown = clamp(elapsed / FADE_STEPS, 0.0, 1.0);
            float dither = sRcHUDhUqQ(gl_FragCoord.xy);
            if (fadingOut != 0u ? dither < shown : dither >= shown) {
                discard;
            }
        }
    }
    if (modelBits.x == 1u && color.a < 0.5 || modelBits.x == 2u && color.a < 0.1) {
        discard;
    }
#ifdef EXACT_DEPTH
    gl_FragDepth = 0.5 * (FarFull[3][2] + FarFull[3][3]) * gl_FragCoord.w;
#endif
    vec3 fogPos = relativePos + CameraShift.xyz;
    fragColor = apply_fog(color, length(fogPos), max(length(fogPos.xz), abs(fogPos.y)),
        FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);

    fragColor.a = modelBits.y == 1u ? 0.75 : LodParams.w > 0.5 ? 0.0 : 1.0;
}
