#version 330
#extension GL_ARB_separate_shader_objects : require





uniform sampler2D LodSmall;
uniform sampler2D SmallDepth;
uniform usampler2D LodId;
uniform sampler2D MainDepth;

layout(location = 0) out vec4 fragColor;



float weight(int i, float f) {
    return i == 0 ? f * (-0.5 + f * (1.0 - 0.5 * f)) : i == 1 ? 1.0 + f * f * (-2.5 + 1.5 * f) : i == 2 ? f * (0.5 + f * (2.0 - 1.5 * f))
        : f * f * (-0.5 + 0.5 * f);
}

#ifdef PLAIN

void main() {
    ivec2 p = ivec2(gl_FragCoord.xy);
    ivec2 size = textureSize(LodSmall, 0) - 1;
    vec2 at = (vec2(p) + 0.5) * 0.5 - 0.5;
    ivec2 base = ivec2(floor(at));
    vec2 f = at - vec2(base);
    float own = texelFetch(MainDepth, p, 0).r;
    vec4 sum = vec4(0.0);
    float weights = 0.0;
    float depth = 0.0;
    for (int i = 0; i < 4; i++) {
        ivec2 o = ivec2(i & 1, i >> 1);
        ivec2 t = clamp(base + o, ivec2(0), size);
        if (texelFetch(LodId, t, 0).x == 0u) {
            continue;
        }



        float d = texelFetch(SmallDepth, t, 0).r;
        if (d <= own || own > 0.0 && d < own * 1.01) {
            continue;
        }
        float w = (o.x == 1 ? f.x : 1.0 - f.x) * (o.y == 1 ? f.y : 1.0 - f.y) + 1.0e-4;
        sum += texelFetch(LodSmall, t, 0) * w;
        weights += w;
        depth = max(depth, d);
    }
    if (weights == 0.0) {
        discard;
    }
    fragColor = sum / weights;
    gl_FragDepth = depth;
}
#else


bool sqJBFyISfS(ivec2 t, float own, out float d) {
    d = texelFetch(SmallDepth, t, 0).r;


    if (d <= own || own > 0.0 && d < own * 1.01) {
        return false;
    }
    return texelFetch(LodId, t, 0).x != 0u;
}

void main() {
    ivec2 p = ivec2(gl_FragCoord.xy);
    ivec2 size = textureSize(LodSmall, 0) - 1;
    vec2 at = (vec2(p) + 0.5) * 0.5 - 0.5;
    ivec2 base = ivec2(floor(at));
    vec2 f = at - vec2(base);
    float own = texelFetch(MainDepth, p, 0).r;

    vec4 sum = vec4(0.0);
    float weights = 0.0;
    float depth = 0.0;
    vec4 low = vec4(1.0e9);
    vec4 high = vec4(-1.0e9);
    vec4 sharp = vec4(0.0);
    float sharpWeights = 0.0;
    for (int i = 0; i < 4; i++) {
        int x = 1 + (i & 1);
        int y = 1 + (i >> 1);
        ivec2 t = clamp(base + ivec2(x - 1, y - 1), ivec2(0), size);
        float d;
        if (!sqJBFyISfS(t, own, d)) {
            continue;
        }
        vec4 c = texelFetch(LodSmall, t, 0);
        float ws = weight(x, f.x) * weight(y, f.y);
        sharp += c * ws;
        sharpWeights += ws;
        float w = (x == 2 ? f.x : 1.0 - f.x) * (y == 2 ? f.y : 1.0 - f.y) + 1.0e-4;
        sum += c * w;
        weights += w;
        depth = max(depth, d);
        low = min(low, c);
        high = max(high, c);
    }
    if (weights == 0.0) {
        discard;
    }

    for (int y = 0; y < 4; y++) {
        for (int x = 0; x < 4; x++) {
            if (x != 0 && x != 3 && y != 0 && y != 3) {
                continue;
            }
            ivec2 t = clamp(base + ivec2(x - 1, y - 1), ivec2(0), size);
            float d;
            if (!sqJBFyISfS(t, own, d)) {
                continue;
            }
            float ws = weight(x, f.x) * weight(y, f.y);
            sharp += texelFetch(LodSmall, t, 0) * ws;
            sharpWeights += ws;
        }
    }

    fragColor = sharpWeights > 0.5 ? clamp(sharp / sharpWeights, low, high) : sum / weights;
    gl_FragDepth = depth;
}
#endif
