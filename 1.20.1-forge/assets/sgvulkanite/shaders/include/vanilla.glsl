#version 330




uniform usamplerBuffer VanillaFade;

uint sFJhnDLbkZ(ivec2 chunk) {
    ivec2 m = chunk - ivec2(LodParams.xy);
    if (m.x < 0 || m.y < 0 || m.x >= 128 || m.y >= 128) return 0u;
    int i = m.y * 128 + m.x;
    return (texelFetch(VanillaFade, i >> 4)[(i >> 2) & 3] >> uint((i & 3) * 8)) & 255u;
}



bool srieZojwMA(ivec3 cell) {
    return sFJhnDLbkZ(cell.xz >> 4) != 0u;
}


float sVzdJYRXGP(vec2 fragCoord) {
    uvec2 p = uvec2(fragCoord) & 3u;
    uint v = p.x ^ p.y;
    return (float((v & 1u) << 3 | (p.y & 1u) << 2 | (v & 2u) | (p.y & 2u) >> 1) + 0.5) / 16.0;
}




bool halfSize = false;

vec2 halfOrigin = vec2(0.0);


ivec2 fragChunk = ivec2(0x7FFFFFFF);


bool snspLmLhfc(ivec3 cell) {
    return (cell.xz >> 4) != fragChunk && srieZojwMA(cell);
}

vec3 sCumGYuwGk(uint face) {
    return face == 0u ? vec3(0.0, -1.0, 0.0) : face == 1u ? vec3(0.0, 1.0, 0.0) : face == 2u ? vec3(0.0, 0.0, -1.0) : face == 3u ? vec3(0.0, 0.0, 1.0)
        : face == 4u ? vec3(-1.0, 0.0, 0.0) : vec3(1.0, 0.0, 0.0);
}


vec2 siTKIlAIFQ(int face) {
    return face == 4 ? vec2(0.01, 0.0) : face == 5 ? vec2(-0.01, 0.0) : face == 2 ? vec2(0.0, 0.01) : face == 3 ? vec2(0.0, -0.01) : vec2(0.0);
}





bool smQvQIprBv(ivec2 chunk, float seam) {
    uint state = sFJhnDLbkZ(chunk);

    if (state == 0u) {
        return false;
    }
    bool behind = gl_FragCoord.z > seam;
    if (state == 127u || state == 255u) {
        return behind;
    }
    float fade = float(min(state, 127u) - 1u) / 126.0;


    if (halfSize) {
        vec2 full = halfOrigin;
        float most = max(max(sVzdJYRXGP(full), sVzdJYRXGP(full + vec2(1.0, 0.0))), max(sVzdJYRXGP(full + vec2(0.0, 1.0)), sVzdJYRXGP(full + vec2(1.0, 1.0))));
        return most < fade;
    }

    if (seam == 0.0) {
        return true;
    }
    return sVzdJYRXGP(gl_FragCoord.xy) < fade;
}
