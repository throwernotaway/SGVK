#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:projection.glsl>
#include <sgvulkanite:lodframe.glsl>


uniform sampler2D MainDepth;

uniform sampler2D SeamDepth;

uniform sampler2D LodColor;

layout(location = 0) flat in mat4 InvProj;

layout(location = 0) out vec4 fragColor;

const int STEPS = 12;
const float RADIUS = 1.5;
const float MAX_SCREEN = 0.1;

vec3 sGdzemrdnr(vec2 uv, float depth) {
    vec4 v = InvProj * vec4(uv * 2.0 - 1.0, depth, 1.0);
    return v.xyz / v.w;
}

vec3 swwDNUORRf(ivec2 p, vec2 size) {
    return sGdzemrdnr((vec2(p) + 0.5) / size, texelFetch(MainDepth, p, 0).r);
}

vec2 sYuJaOUbyI(vec3 view) {
    vec4 c = ProjMat * vec4(view, 1.0);
    return c.xy / c.w * 0.5 + 0.5;
}

vec2 sOmybNGpWB(vec2 a, float lo, float hi) {
    float l = length(a);
    return l < 1e-6 ? a : a / l * clamp(l, lo, hi);
}

void main() {
    ivec2 pixel = ivec2(gl_FragCoord.xy);
    vec2 size = vec2(textureSize(MainDepth, 0));
    float depth = texelFetch(MainDepth, pixel, 0).r;
    if (depth == 0.0 || texelFetch(SeamDepth, pixel, 0).r == 0.0) {
        discard;
    }
    vec4 color = texelFetch(LodColor, pixel, 0);

    if (color.a < 0.9) {
        fragColor = vec4(color.rgb, 1.0);
        return;
    }
    vec3 pos = swwDNUORRf(pixel, size);


    float dl = texelFetch(MainDepth, pixel - ivec2(1, 0), 0).r, dl2 = texelFetch(MainDepth, pixel - ivec2(2, 0), 0).r;
    float dr = texelFetch(MainDepth, pixel + ivec2(1, 0), 0).r, dr2 = texelFetch(MainDepth, pixel + ivec2(2, 0), 0).r;
    float dd = texelFetch(MainDepth, pixel - ivec2(0, 1), 0).r, dd2 = texelFetch(MainDepth, pixel - ivec2(0, 2), 0).r;
    float du = texelFetch(MainDepth, pixel + ivec2(0, 1), 0).r, du2 = texelFetch(MainDepth, pixel + ivec2(0, 2), 0).r;
    vec3 l = swwDNUORRf(pixel - ivec2(1, 0), size), r = swwDNUORRf(pixel + ivec2(1, 0), size);
    vec3 d = swwDNUORRf(pixel - ivec2(0, 1), size), u = swwDNUORRf(pixel + ivec2(0, 1), size);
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
        fragColor = vec4(color.rgb, 1.0);
        return;
    }
    vec3 axis = most == a.x ? vec3(sign(world.x), 0.0, 0.0) : most == a.y ? vec3(0.0, sign(world.y), 0.0) : vec3(0.0, 0.0, sign(world.z));
    normal = mat3(ViewMat) * axis;
    vec3 tangent = abs(normal.y) > 0.99 ? vec3(1.0, 0.0, 0.0) : normalize(cross(vec3(0.0, 1.0, 0.0), normal));
    vec3 bitangent = normalize(cross(tangent, normal));
    vec2 uv = (vec2(pixel) + 0.5) / size;
    mat2 spread = RADIUS * mat2(sOmybNGpWB(sYuJaOUbyI(pos + tangent) - uv, 0.0, MAX_SCREEN), sOmybNGpWB(sYuJaOUbyI(pos + bitangent) - uv, 0.0, MAX_SCREEN));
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
        vec3 offset = sGdzemrdnr((vec2(sp) + 0.5) / size, sd) - pos;
        float len2 = dot(offset, offset);
        float rlen = inversesqrt(max(len2, 1e-6));
        float cosTheta = clamp(dot(offset, normal) * rlen, 0.0, 1.0);

        if (cosTheta == 0.0 || texelFetch(LodColor, sp, 0).a < 0.5) {
            continue;
        }
        float falloff = 1.0 / (1.0 + (1.0 / rlen) / RADIUS);
        ao += cosTheta * falloff;
    }
    float shade = pow(clamp(1.0 - ao / float(STEPS), 0.0, 1.0), 2.5);
    fragColor = vec4(color.rgb * shade, 1.0);
}
