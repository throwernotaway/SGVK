#version 330
#extension GL_ARB_separate_shader_objects : require

layout(location = 0) in vec4 rayPoint;

layout(location = 0) out vec4 fragColor;


void main() {
    if (rayPoint.y / rayPoint.w >= 0.0) {
        discard;
    }
    fragColor = vec4(0.015, 0.015, 0.018, 1.0);
    gl_FragDepth = 0.0;
}
