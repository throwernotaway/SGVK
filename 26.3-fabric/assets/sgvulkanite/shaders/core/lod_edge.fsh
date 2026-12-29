#version 330
#extension GL_ARB_separate_shader_objects : require

uniform sampler2D MainDepth;

uniform sampler2D SeamDepth;
uniform sampler2D LodColor;

layout(location = 0) out vec4 fragColor;

const float EDGE_MIN = 0.0312;
const float EDGE_RELATIVE = 0.125;
const float SUBPIXEL = 0.75;
const int SEARCH = 8;

float luma(vec3 c) {
    return dot(c, vec3(0.299, 0.587, 0.114));
}

float spnyomtQbd(vec2 uv) {
    return luma(textureLod(LodColor, uv, 0.0).rgb);
}

float snMmHFUqxa(ivec2 p) {
    return luma(texelFetch(LodColor, p, 0).rgb);
}

void main() {
    ivec2 pixel = ivec2(gl_FragCoord.xy);
    if (texelFetch(MainDepth, pixel, 0).r == 0.0 || texelFetch(SeamDepth, pixel, 0).r == 0.0) {
        discard;
    }
    vec2 size = vec2(textureSize(LodColor, 0));
    vec2 inv = 1.0 / size;
    vec2 uv = (vec2(pixel) + 0.5) * inv;
    float m = snMmHFUqxa(pixel);
    float n = snMmHFUqxa(pixel + ivec2(0, 1));
    float s = snMmHFUqxa(pixel - ivec2(0, 1));
    float e = snMmHFUqxa(pixel + ivec2(1, 0));
    float w = snMmHFUqxa(pixel - ivec2(1, 0));
    float lo = min(m, min(min(n, s), min(e, w)));
    float hi = max(m, max(max(n, s), max(e, w)));
    float range = hi - lo;
    if (range < max(EDGE_MIN, hi * EDGE_RELATIVE)) {
        discard;
    }
    float ne = snMmHFUqxa(pixel + ivec2(1, 1));
    float nw = snMmHFUqxa(pixel + ivec2(-1, 1));
    float se = snMmHFUqxa(pixel + ivec2(1, -1));
    float sw = snMmHFUqxa(pixel + ivec2(-1, -1));
    float horizontal = abs(nw + sw - 2.0 * w) + 2.0 * abs(n + s - 2.0 * m) + abs(ne + se - 2.0 * e);
    float vertical = abs(sw + se - 2.0 * s) + 2.0 * abs(w + e - 2.0 * m) + abs(nw + ne - 2.0 * n);
    bool alongX = horizontal >= vertical;
    float l1 = alongX ? s : w;
    float l2 = alongX ? n : e;
    float g1 = l1 - m;
    float g2 = l2 - m;
    float step = alongX ? inv.y : inv.x;
    float average;
    if (abs(g1) >= abs(g2)) {
        step = -step;
        average = 0.5 * (l1 + m);
    } else {
        average = 0.5 * (l2 + m);
    }
    float threshold = 0.25 * max(abs(g1), abs(g2));
    vec2 onEdge = uv + (alongX ? vec2(0.0, step * 0.5) : vec2(step * 0.5, 0.0));
    vec2 along = alongX ? vec2(inv.x, 0.0) : vec2(0.0, inv.y);
    vec2 a = onEdge - along;
    vec2 b = onEdge + along;
    float da = spnyomtQbd(a) - average;
    float db = spnyomtQbd(b) - average;
    bool doneA = abs(da) >= threshold;
    bool doneB = abs(db) >= threshold;
    for (int i = 1; i < SEARCH && !(doneA && doneB); i++) {
        float stride = i < 3 ? 1.0 : (i < 6 ? 2.0 : 4.0);
        if (!doneA) {
            a -= along * stride;
            da = spnyomtQbd(a) - average;
            doneA = abs(da) >= threshold;
        }
        if (!doneB) {
            b += along * stride;
            db = spnyomtQbd(b) - average;
            doneB = abs(db) >= threshold;
        }
    }
    float toA = alongX ? uv.x - a.x : uv.y - a.y;
    float toB = alongX ? b.x - uv.x : b.y - uv.y;
    bool nearerA = toA < toB;
    float offset = 0.5 - min(toA, toB) / (toA + toB);
    bool darker = m < average;
    if (((nearerA ? da : db) < 0.0) == darker) {
        offset = 0.0;
    }
    float around = (2.0 * (n + s + e + w) + ne + nw + se + sw) / 12.0;
    float sub = clamp(abs(around - m) / range, 0.0, 1.0);
    sub = (-2.0 * sub + 3.0) * sub * sub;
    offset = max(offset, sub * sub * SUBPIXEL);
    vec2 at = uv + (alongX ? vec2(0.0, offset * step) : vec2(offset * step, 0.0));
    fragColor = vec4(textureLod(LodColor, at, 0.0).rgb, 1.0);
}
