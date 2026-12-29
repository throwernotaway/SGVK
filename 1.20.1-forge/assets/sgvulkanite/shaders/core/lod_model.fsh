#version 330

#moj_import <minecraft:fog.glsl>
#moj_import <sgvulkanite:lodframe.glsl>
#moj_import <sgvulkanite:vanilla.glsl>

uniform sampler2D Sampler0;
uniform sampler2D SeamDepth;

uniform usamplerBuffer ModelQuads;

vec4 sNWdBpSEic(vec2 uv) {
    ivec2 p = clamp(ivec2(floor(uv * 2048.0)), ivec2(0), ivec2(2047));
    int i = p.y * 2048 + p.x;
    uint c = texelFetch(ModelQuads, 16384 + (i >> 2))[i & 3];
    return vec4(float((c >> 16) & 255u), float((c >> 8) & 255u), float(c & 255u), float(c >> 24)) / 255.0;
}

in vec2 texCoord0;
in vec4 vertexColor;
in vec3 relativePos;
in vec2 tileLocal;
flat in uvec2 modelBits;
flat in vec2 wrapV;
flat in ivec4 maskTile;
flat in uvec2 maskBits;

out vec4 fragColor;


const float FADE_STEPS = 50.0;

void main() {



    vec2 uv = texCoord0;
    if (wrapV.y != 0.0) {
        uv.y = wrapV.x + wrapV.y * fract((uv.y - wrapV.x) / wrapV.y);
    }
    vec4 color = (modelBits.y & 2u) != 0u ? sNWdBpSEic(uv) * vertexColor : textureGrad(Sampler0, uv, dFdx(texCoord0), dFdy(texCoord0)) * vertexColor;

    fragChunk = (maskTile.xy + CameraBlock.xz + ivec2(floor(tileLocal))) >> 4;
    if (smQvQIprBv(fragChunk, texelFetch(SeamDepth, ivec2(gl_FragCoord.xy), 0).r)) {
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
            float dither = sVzdJYRXGP(gl_FragCoord.xy);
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
    fragColor = socOHznoeV(color, length(fogPos), max(length(fogPos.xz), abs(fogPos.y)),
        FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);

    fragColor.a = modelBits.y == 1u ? 0.75 : LodParams.w > 0.5 ? 0.0 : 1.0;
}
