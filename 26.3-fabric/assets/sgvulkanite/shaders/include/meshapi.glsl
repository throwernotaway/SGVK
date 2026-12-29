#ifndef SGVULKANITE_MESHAPI_GLSL
#define SGVULKANITE_MESHAPI_GLSL


#ifdef MESH_NV



#ifndef MESH_FRAGMENT
#extension GL_NV_mesh_shader : require
#endif
#define PERPRIM
#define PRIM_PER_VERTEX
#define MESH_POS(i) gl_MeshVerticesNV[i].gl_Position
#define MESH_TRI(p, a, b, c) { uint p3_ = (p) * 3u; gl_PrimitiveIndicesNV[p3_] = (a); gl_PrimitiveIndicesNV[p3_ + 1u] = (b); gl_PrimitiveIndicesNV[p3_ + 2u] = (c); }

#define MESH_COUNT(v, p) { if (gl_LocalInvocationIndex == 0u) gl_PrimitiveCountNV = (p); }

#define TASK_EMIT(n) { if (gl_LocalInvocationIndex == 0u) gl_TaskCountNV = (n); }
#define MESH_VERTEX_BLOCK out gl_MeshPerVertexNV { vec4 gl_Position; } gl_MeshVerticesNV[];
#else
#extension GL_EXT_mesh_shader : require
#define PERPRIM perprimitiveEXT
#define MESH_POS(i) gl_MeshVerticesEXT[i].gl_Position
#define MESH_TRI(p, a, b, c) gl_PrimitiveTriangleIndicesEXT[p] = uvec3((a), (b), (c))

#define MESH_COUNT(v, p) SetMeshOutputsEXT((v), (p))
#define TASK_EMIT(n) EmitMeshTasksEXT((n), 1u, 1u)
#define MESH_VERTEX_BLOCK out gl_MeshPerVertexEXT { vec4 gl_Position; } gl_MeshVerticesEXT[];
#endif



#ifdef MESH_VULKAN
#define MESH_LOC(n) layout(location = n)
#else
#define MESH_LOC(n)
#endif
#endif
