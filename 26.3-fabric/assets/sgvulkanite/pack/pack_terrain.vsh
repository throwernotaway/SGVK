

uniform usamplerBuffer Quads;
uniform usamplerBuffer ModelData;
uniform usamplerBuffer BiomeData;

uniform usamplerBuffer BlockIds;
uniform usamplerBuffer TileMasks;
uniform usamplerBuffer VanillaChunks;
uniform sampler2D TintMask;
uniform ivec4 CameraBlock;
uniform vec4 CameraFract;
uniform ivec4 MaskOrigin;
uniform vec4 Curve;
uniform usamplerBuffer ModelQuads;
uniform vec4 ModelFar;
#define MODEL_FAR ModelFar
uniform bool VoxyLayout;
#define VOXY_LAYOUT VoxyLayout

#define CAMERA_BLOCK CameraBlock
#define CAMERA_FRACT CameraFract
#define MASK_ORIGIN MaskOrigin
#define CURVE Curve

uvec4 quadAt(int i) { return texelFetch(Quads, i); }
uvec4 modelAt(int i) { return texelFetch(ModelData, i); }
uvec4 biomeAt(int i) { return texelFetch(BiomeData, i); }
uvec4 modelQuadAt(int i) { return texelFetch(ModelQuads, i); }
uint blockAt(int i) { return texelFetch(BlockIds, i).r; }
uvec4 maskAt(int i) { return texelFetch(TileMasks, i); }
uint vanillaAt(int i) { return texelFetch(VanillaChunks, i).r; }

float tintAt(ivec2 tile) { return texelFetch(TintMask, tile, 4).r; }

out vec3 outPosition;
flat out uint outColor;
out vec2 outUV0;
flat out uint outUV2;
flat out uint outNormal;
flat out uint outEntity;
out vec2 outMidTex;
flat out uint outTangent;
flat out uint outMidBlock;
