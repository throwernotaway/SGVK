



in vec2 mc_midTexCoord;


uniform mat4 sgvk_ViewProj;

out vec2 sgvk_cell;
flat out uint sgvk_tile;
flat out uint sgvk_face;
flat out uint sgvk_flags;
flat out vec3 sgvk_tint;
flat out vec2 sgvk_light;
flat out uint sgvk_id;

vec2 taaShift();

void main() {
    gl_Position = sgvk_ViewProj * vec4(gl_Vertex.xyz, 1.0);
    gl_Position.xy += taaShift() * gl_Position.w;
    sgvk_cell = mc_midTexCoord.xy;
    sgvk_tile = uint(gl_MultiTexCoord0.x + 0.5);
    uint id = uint(gl_MultiTexCoord0.y + 0.5);
    sgvk_id = id == 0xFFFFu ? 0u : id;

    vec3 n = gl_Normal.xyz;
    sgvk_face = n.y < -0.5 ? 0u : n.y > 0.5 ? 1u : n.z < -0.5 ? 2u : n.z > 0.5 ? 3u : n.x < -0.5 ? 4u : 5u;
    sgvk_flags = uint(gl_Color.a * 255.0 + 0.5);
    sgvk_tint = gl_Color.rgb;

    sgvk_light = (floor(gl_MultiTexCoord1.xy / 16.0 + 0.01) + 0.5) / 16.0;
}
