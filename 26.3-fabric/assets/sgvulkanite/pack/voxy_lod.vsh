
layout(location = 0) in vec3 sgvk_Position;
layout(location = 1) in uint sgvk_Color;
layout(location = 2) in vec2 sgvk_TileUV;
layout(location = 3) in uint sgvk_Light;
layout(location = 4) in uint sgvk_Normal;
layout(location = 5) in uint sgvk_Entity;
layout(location = 6) in vec2 sgvk_CellUV;



#ifdef SGVK_IRIS12
uniform mat4 vxViewProj;
#define sgvk_ViewProj vxViewProj
#else
uniform mat4 sgvk_ViewProj;
#endif

out vec2 sgvk_cell;
flat out uint sgvk_tile;
flat out uint sgvk_face;
flat out uint sgvk_flags;
flat out vec3 sgvk_tint;
flat out vec2 sgvk_light;
flat out uint sgvk_id;

const int SGVK_TILES_PER_ROW = 128;

vec2 taaShift();

void main() {
    gl_Position = sgvk_ViewProj * vec4(sgvk_Position, 1.0);
    gl_Position.xy += taaShift() * gl_Position.w;
    sgvk_cell = sgvk_CellUV;
    ivec2 at = ivec2(sgvk_TileUV * float(SGVK_TILES_PER_ROW));
    sgvk_tile = uint(at.x + at.y * SGVK_TILES_PER_ROW);

    int nx = int(sgvk_Normal << 24) >> 24;
    int ny = int(sgvk_Normal << 16) >> 24;
    int nz = int(sgvk_Normal << 8) >> 24;
    sgvk_face = ny < 0 ? 0u : ny > 0 ? 1u : nz < 0 ? 2u : nz > 0 ? 3u : nx < 0 ? 4u : 5u;
    sgvk_flags = sgvk_Color >> 24;
    sgvk_tint = vec3(float(sgvk_Color & 255u), float((sgvk_Color >> 8) & 255u), float((sgvk_Color >> 16) & 255u)) / 255.0;

    float block = float((sgvk_Light & 0xFFFFu) >> 4);
    float sky = float((sgvk_Light >> 16) >> 4);
    sgvk_light = (vec2(block, sky) + 0.5) / 16.0;
    uint id = sgvk_Entity & 0xFFFFu;
    sgvk_id = id == 0xFFFFu ? 0u : id;
}
