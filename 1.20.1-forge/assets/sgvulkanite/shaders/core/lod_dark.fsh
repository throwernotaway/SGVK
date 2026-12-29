#version 330

in vec4 rayPoint;

out vec4 fragColor;


void main() {
    if (rayPoint.y / rayPoint.w >= 0.0) {
        discard;
    }
    fragColor = vec4(0.015, 0.015, 0.018, 1.0);
    gl_FragDepth = 0.0;
}
