

uniform sampler2D VanillaDepth;
uniform vec2 Scale;
uniform float Empty;

void main() {
    if (texelFetch(VanillaDepth, ivec2(gl_FragCoord.xy * Scale), 0).r == Empty) {
        discard;
    }
}
