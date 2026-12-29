#version 330

#moj_import <minecraft:projection.glsl>
#moj_import <sgvulkanite:lodframe.glsl>


uniform sampler2D MainDepth;

uniform sampler2D SeamDepth;

uniform sampler2D LodColor;

flat in mat4 InvProj;

out vec4 fragColor;

const int STEPS = 12;
const float RADIUS = 1.5;
const float MAX_SCREEN = 0.1;

vec3 sTFtfJApOR(vec2 uv, float depth) {
    vec4 v = InvProj * vec4(uv * 2.0 - 1.0, depth, 1.0);
    return v.xyz / v.w;
}

vec3 sMioJIZGlY(ivec2 p, vec2 size) {
    return sTFtfJApOR((vec2(p) + 0.5) / size, texelFetch(MainDepth, p, 0).r);
}

vec2 sBIRzaHfna(vec3 view) {
    vec4 c = ProjMat * vec4(view, 1.0);
    return c.xy / c.w * 0.5 + 0.5;
}

vec2 sObTacBWuY(vec2 a, float lo, float hi) {
    float l = length(a);
    return l < 1e-6 ? a : a / l * clamp(l, lo, hi);
}

void main() {
    ivec2 pixel = ivec2(gl_FragCoord.xy);
    vec2 size = vec2(textureSize(MainDepth, 0));
    float depth = texelFetch(MainDepth, pixel, 0).r;
    vec4 color = texelFetch(LodColor, pixel, 0);
#ifdef HALF
    int code = int(color.a * 7.0 + 0.5);
    if (depth == 0.0 || code == 0) {
        discard;
    }

    float outAlpha = float(3 + ((code - 1) >= 3 ? 3 : 0)) / 7.0;
    if ((code - 1) % 3 != 2) {
        fragColor = vec4(color.rgb, outAlpha);
        return;
    }
#else
    float outAlpha = 1.0;
    if (depth == 0.0 || texelFetch(SeamDepth, pixel, 0).r == 0.0) {
        discard;
    }

    if (color.a < 0.9) {
        fragColor = vec4(color.rgb, 1.0);
        return;
    }
#endif
    vec3 pos = sMioJIZGlY(pixel, size);


    float dl = texelFetch(MainDepth, pixel - ivec2(1, 0), 0).r, dl2 = texelFetch(MainDepth, pixel - ivec2(2, 0), 0).r;
    float dr = texelFetch(MainDepth, pixel + ivec2(1, 0), 0).r, dr2 = texelFetch(MainDepth, pixel + ivec2(2, 0), 0).r;
    float dd = texelFetch(MainDepth, pixel - ivec2(0, 1), 0).r, dd2 = texelFetch(MainDepth, pixel - ivec2(0, 2), 0).r;
    float du = texelFetch(MainDepth, pixel + ivec2(0, 1), 0).r, du2 = texelFetch(MainDepth, pixel + ivec2(0, 2), 0).r;
    vec3 l = sMioJIZGlY(pixel - ivec2(1, 0), size), r = sMioJIZGlY(pixel + ivec2(1, 0), size);
    vec3 d = sMioJIZGlY(pixel - ivec2(0, 1), size), u = sMioJIZGlY(pixel + ivec2(0, 1), size);
    vec3 dx = abs(2.0 * dr - dr2 - depth) < abs(2.0 * dl - dl2 - depth) ? r - pos : pos - l;
    vec3 dy = abs(2.0 * du - du2 - depth) < abs(2.0 * dd - dd2 - depth) ? u - pos : pos - d;
    vec3 normal = normalize(cross(dx, dy));
    if (dot(normal, pos) > 0.0) {
        normal = -normal;
    }


    mat3 toWorld = transpose(mat3(ViewMat));
    vec3 world = toWorld * normal;
    vec3 a = abs(world);
    float most = max(a.x, max(a.y, a.z));
    if (most < 0.8) {
        fragColor = vec4(color.rgb, outAlpha);
        return;
    }
    vec3 axis = most == a.x ? vec3(sign(world.x), 0.0, 0.0) : most == a.y ? vec3(0.0, sign(world.y), 0.0) : vec3(0.0, 0.0, sign(world.z));
    normal = mat3(ViewMat) * axis;
    vec3 tangent = abs(normal.y) > 0.99 ? vec3(1.0, 0.0, 0.0) : normalize(cross(vec3(0.0, 1.0, 0.0), normal));
    vec3 bitangent = normalize(cross(tangent, normal));
    vec2 uv = (vec2(pixel) + 0.5) / size;
    mat2 spread = RADIUS * mat2(sObTacBWuY(sBIRzaHfna(pos + tangent) - uv, 0.0, MAX_SCREEN), sObTacBWuY(sBIRzaHfna(pos + bitangent) - uv, 0.0, MAX_SCREEN));
    float ao = 0.0;
    for (int i = 0; i < STEPS; i++) {

        float a = (float(i) + 0.5) / float(STEPS) * 6.2831853;
        float rr = sqrt(fract(0.5 + float(i) * 0.618034));
        vec2 at = clamp(uv + spread * (rr * vec2(cos(a), sin(a))), vec2(0.0), vec2(1.0));
        ivec2 sp = ivec2(at * size);
        float sd = texelFetch(MainDepth, sp, 0).r;
        if (sd == 0.0 || sp == pixel) {
            continue;
        }
        vec3 offset = sTFtfJApOR((vec2(sp) + 0.5) / size, sd) - pos;
        float len2 = dot(offset, offset);
        float rlen = inversesqrt(max(len2, 1e-6));
        float cosTheta = clamp(dot(offset, normal) * rlen, 0.0, 1.0);

#ifdef HALF

        int sc = int(texelFetch(LodColor, sp, 0).a * 7.0 + 0.5);
        if (cosTheta == 0.0 || sc == 1 || sc == 4) {
            continue;
        }
#else
        if (cosTheta == 0.0 || texelFetch(LodColor, sp, 0).a < 0.5) {
            continue;
        }
#endif
        float falloff = 1.0 / (1.0 + (1.0 / rlen) / RADIUS);
        ao += cosTheta * falloff;
    }
    float shade = pow(clamp(1.0 - ao / float(STEPS), 0.0, 1.0), 2.5);
    fragColor = vec4(color.rgb * shade, outAlpha);
}
