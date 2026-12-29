#version 330





uniform sampler2D LodSmall;
uniform sampler2D SmallDepth;
uniform sampler2D SeamDepth;

out vec4 fragColor;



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
    float seam = texelFetch(SeamDepth, p, 0).r;
    vec3 sum = vec3(0.0);
    float weights = 0.0;
    float depth = 0.0;
    float best = -1.0;
    int kind = 2;
    for (int i = 0; i < 4; i++) {
        ivec2 o = ivec2(i & 1, i >> 1);
        ivec2 t = clamp(base + o, ivec2(0), size);
        vec4 c = texelFetch(LodSmall, t, 0);
        int code = int(c.a * 7.0 + 0.5);
        if (code == 0) {
            continue;
        }
        code -= 1;

        float d = texelFetch(SmallDepth, t, 0).r;
        if (code >= 3 && d > seam) {
            continue;
        }
        float w = (o.x == 1 ? f.x : 1.0 - f.x) * (o.y == 1 ? f.y : 1.0 - f.y) + 1.0e-4;
        sum += c.rgb * w;
        weights += w;
        depth += d * w;
        if (w > best) {
            best = w;
            kind = code % 3;
        }
    }
    if (weights == 0.0) {
        discard;
    }

    fragColor = vec4(sum / weights, kind == 0 ? 0.0 : kind == 1 ? 0.75 : 1.0);


    gl_FragDepth = depth / weights;
}
#else


void main() {
    ivec2 p = ivec2(gl_FragCoord.xy);
    ivec2 size = textureSize(LodSmall, 0) - 1;
    vec2 at = (vec2(p) + 0.5) * 0.5 - 0.5;
    ivec2 base = ivec2(floor(at));
    vec2 f = at - vec2(base);
    float seam = texelFetch(SeamDepth, p, 0).r;
    vec3 sharp = vec3(0.0);
    float sharpWeights = 0.0;
    vec3 sum = vec3(0.0);
    float weights = 0.0;
    float depth = 0.0;
    float best = -1.0;
    int kind = 2;
    vec3 low = vec3(1.0e9);
    vec3 high = vec3(-1.0e9);


    for (int i = 0; i < 4; i++) {
        int x = 1 + (i & 1);
        int y = 1 + (i >> 1);
        ivec2 t = clamp(base + ivec2(x - 1, y - 1), ivec2(0), size);
        vec4 c = texelFetch(LodSmall, t, 0);
        int code = int(c.a * 7.0 + 0.5);
        if (code == 0) {
            continue;
        }
        code -= 1;

        float d = texelFetch(SmallDepth, t, 0).r;
        if (code >= 3 && d > seam) {
            continue;
        }
        float ws = weight(x, f.x) * weight(y, f.y);
        sharp += c.rgb * ws;
        sharpWeights += ws;
        float w = (x == 2 ? f.x : 1.0 - f.x) * (y == 2 ? f.y : 1.0 - f.y) + 1.0e-4;
        sum += c.rgb * w;
        weights += w;
        depth += d * w;
        low = min(low, c.rgb);
        high = max(high, c.rgb);
        if (w > best) {
            best = w;
            kind = code % 3;
        }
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
            vec4 c = texelFetch(LodSmall, t, 0);
            int code = int(c.a * 7.0 + 0.5);
            if (code == 0) {
                continue;
            }
            if (code >= 4 && texelFetch(SmallDepth, t, 0).r > seam) {
                continue;
            }
            float ws = weight(x, f.x) * weight(y, f.y);
            sharp += c.rgb * ws;
            sharpWeights += ws;
        }
    }

    vec3 color = sharpWeights > 0.5 ? clamp(sharp / sharpWeights, low, high) : sum / weights;

    fragColor = vec4(color, kind == 0 ? 0.0 : kind == 1 ? 0.75 : 1.0);


    gl_FragDepth = depth / weights;
}
#endif
