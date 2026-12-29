#ifndef SGVULKANITE_VANILLA_GLSL
#define SGVULKANITE_VANILLA_GLSL




uniform usamplerBuffer VanillaFade;

uint sjLhUMAvVJ(ivec2 chunk) {
    ivec2 m = chunk - ivec2(LodParams.xy);
    if (m.x < 0 || m.y < 0 || m.x >= 128 || m.y >= 128) return 0u;
    int i = m.y * 128 + m.x;
    return (texelFetch(VanillaFade, i >> 4)[(i >> 2) & 3] >> uint((i & 3) * 8)) & 255u;
}



bool sETSfieCjn(ivec3 cell) {
    return sjLhUMAvVJ(cell.xz >> 4) != 0u;
}


float sRcHUDhUqQ(vec2 fragCoord) {
    uvec2 p = uvec2(fragCoord) & 3u;
    uint v = p.x ^ p.y;
    return (float((v & 1u) << 3 | (p.y & 1u) << 2 | (v & 2u) | (p.y & 2u) >> 1) + 0.5) / 16.0;
}




bool halfSize = false;


ivec2 fragChunk = ivec2(0x7FFFFFFF);


bool sptjrbduVG(ivec3 cell) {
    return (cell.xz >> 4) != fragChunk && sETSfieCjn(cell);
}

vec3 sgQJsAGmSn(uint face) {
    return face == 0u ? vec3(0.0, -1.0, 0.0) : face == 1u ? vec3(0.0, 1.0, 0.0) : face == 2u ? vec3(0.0, 0.0, -1.0) : face == 3u ? vec3(0.0, 0.0, 1.0)
        : face == 4u ? vec3(-1.0, 0.0, 0.0) : vec3(1.0, 0.0, 0.0);
}


vec2 somnbRQvAF(int face) {
    return face == 4 ? vec2(0.01, 0.0) : face == 5 ? vec2(-0.01, 0.0) : face == 2 ? vec2(0.0, 0.01) : face == 3 ? vec2(0.0, -0.01) : vec2(0.0);
}





bool slgSXRuLql(ivec2 chunk, float seam) {
    uint state = sjLhUMAvVJ(chunk);

    if (state == 0u) {
        return false;
    }
    bool behind = gl_FragCoord.z > seam;
    if (state == 127u || state == 255u) {
        return behind;
    }
    float fade = float(min(state, 127u) - 1u) / 126.0;


    if (halfSize) {
        vec2 full = floor(gl_FragCoord.xy) * 2.0;
        float most = max(max(sRcHUDhUqQ(full), sRcHUDhUqQ(full + vec2(1.0, 0.0))), max(sRcHUDhUqQ(full + vec2(0.0, 1.0)), sRcHUDhUqQ(full + vec2(1.0, 1.0))));
        return most < fade;
    }

    if (seam == 0.0) {
        return true;
    }
    return sRcHUDhUqQ(gl_FragCoord.xy) < fade;
}
#endif
