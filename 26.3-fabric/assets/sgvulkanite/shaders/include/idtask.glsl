#ifndef SGVULKANITE_IDTASK_GLSL
#define SGVULKANITE_IDTASK_GLSL


#ifdef MESH_NV
#ifdef MESH_TASK_OUT
taskNV out IdTask {
#else
taskNV in IdTask {
#endif
    uint base;
    uint count;
    uvec2 bits;
    ivec2 tile;
} payload;
#define TASK_BARRIER() barrier()
#else
struct IdTask {
    uint base;
    uint count;
    uvec2 bits;
    ivec2 tile;
};
taskPayloadSharedEXT IdTask payload;
#define TASK_BARRIER() { memoryBarrierShared(); barrier(); }
#endif
#endif
