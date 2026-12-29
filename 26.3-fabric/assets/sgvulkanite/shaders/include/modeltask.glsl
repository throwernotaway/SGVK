#ifndef SGVULKANITE_MODELTASK_GLSL
#define SGVULKANITE_MODELTASK_GLSL


#ifdef MESH_NV
#ifdef MESH_TASK_OUT
taskNV out ModelTask {
#else
taskNV in ModelTask {
#endif
    uint start;
    uint mask;
    uint count;
} payload;
#define TASK_BARRIER() barrier()
#else
struct ModelTask {
    uint start;
    uint mask;
    uint count;
};
taskPayloadSharedEXT ModelTask payload;
#define TASK_BARRIER() { memoryBarrierShared(); barrier(); }
#endif
#endif
