#ifndef SGVULKANITE_WATERTASK_GLSL
#define SGVULKANITE_WATERTASK_GLSL


#ifdef MESH_NV
#ifdef MESH_TASK_OUT
taskNV out WaterTask {
#else
taskNV in WaterTask {
#endif
    uint start0;
    uint start1;
    uint mask;
    uint count;
} payload;
#define TASK_BARRIER() barrier()
#else
struct WaterTask {
    uint start0;
    uint start1;
    uint mask;
    uint count;
};
taskPayloadSharedEXT WaterTask payload;
#define TASK_BARRIER() { memoryBarrierShared(); barrier(); }
#endif
#endif
