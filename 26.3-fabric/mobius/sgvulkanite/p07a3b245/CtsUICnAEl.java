package mobius.sgvulkanite.p07a3b245;

import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout.UniformDescription;
import com.mojang.renderpearl.backend.vulkan.VulkanCommandEncoder;
import com.mojang.renderpearl.backend.vulkan.VulkanConst;
import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuBuffer;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuSampler;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuTextureView;
import com.mojang.renderpearl.backend.vulkan.VulkanRenderPipeline;
import com.mojang.renderpearl.backend.vulkan.VulkanUtils;
import com.mojang.renderpearl.backend.vulkan.init.FeatureSet;
import com.mojang.renderpearl.backend.vulkan.init.VulkanFeature;
import com.mojang.renderpearl.backend.vulkan.init.VulkanPNextStruct;
import com.mojang.renderpearl.util.TextureViewAndSampler;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.nio.ByteBuffer;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.pb2026c75.CKvGvzbgYD;
import mobius.sgvulkanite.pb2026c75.CZnSWhZpSJ;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.shaderc.Shaderc;
import org.lwjgl.vulkan.EXTMeshShader;
import org.lwjgl.vulkan.KHRPushDescriptor;
import org.lwjgl.vulkan.VK12;
import org.lwjgl.vulkan.VKCapabilitiesDevice;
import org.lwjgl.vulkan.VkBufferViewCreateInfo;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkDescriptorBufferInfo;
import org.lwjgl.vulkan.VkDescriptorImageInfo;
import org.lwjgl.vulkan.VkDescriptorSetLayoutBinding;
import org.lwjgl.vulkan.VkDescriptorSetLayoutCreateInfo;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkGraphicsPipelineCreateInfo;
import org.lwjgl.vulkan.VkPhysicalDeviceMeshShaderFeaturesEXT;
import org.lwjgl.vulkan.VkPhysicalDeviceProperties2;
import org.lwjgl.vulkan.VkPhysicalDevicePushDescriptorPropertiesKHR;
import org.lwjgl.vulkan.VkPhysicalDeviceSubgroupProperties;
import org.lwjgl.vulkan.VkPhysicalDeviceSubgroupSizeControlFeaturesEXT;
import org.lwjgl.vulkan.VkPhysicalDeviceSubgroupSizeControlPropertiesEXT;
import org.lwjgl.vulkan.VkPipelineLayoutCreateInfo;
import org.lwjgl.vulkan.VkPipelineShaderStageCreateInfo;
import org.lwjgl.vulkan.VkPipelineShaderStageRequiredSubgroupSizeCreateInfoEXT;
import org.lwjgl.vulkan.VkPushConstantRange;
import org.lwjgl.vulkan.VkShaderModuleCreateInfo;
import org.lwjgl.vulkan.VkWriteDescriptorSet;
import org.lwjgl.vulkan.VkDescriptorSetLayoutBinding.Buffer;

public final class CtsUICnAEl {
   public static final int fbQCJLggeq = 0;
   public static final int fRnyyOumjl = 1;
   public static final int fMCTzGiHtH = 2;
   public static final int fHOqFiAXZF = 3;
   private static final int fKBXxCwYxe = 8;
   private static final int fptgklrHRs = 208;
   private static final int fStvAovLOv = 192;
   private static final int fvIIOYESlg = 32;
   public static final boolean fHOoCBZADy = !"false".equals(System.getProperty("sgvulkanite.vkmesh"));
   public static final String fdeFobMFas = "SGVulkanite mesh shaders";
   public static final String fecauYVyUL = "SGVulkanite subgroup size";
   private static @Nullable Boolean supported;
   private static boolean failed;
   private static int fPdXSbRoEV;
   private static final CtsUICnAEl.NAHmvGtHZL[] fUEKwAKFLi = new CtsUICnAEl.NAHmvGtHZL[8];
   private static final boolean[] fqiAQalgSV = new boolean[8];
   private static final Long2ObjectOpenHashMap<long[]> fkdxoBKulB = new Long2ObjectOpenHashMap();
   private static CtsUICnAEl.@Nullable NzEkTDbniH pending;
   public static long drawn;
   public static long frFZfKqiwc;
   public static long fODkQGMvtZ;
   public static long fzIFlYOpYB;
   public static long fUGqrMleJA;
   private static boolean fiEuiYCVMj;

   private CtsUICnAEl() {
   }

   public static List<FeatureSet> mTgUXGUagg() {
      ArrayList var0 = new ArrayList(2);
      if (!fHOoCBZADy) {
         return var0;
      }

      VulkanPNextStruct var1 = new VulkanPNextStruct(VkPhysicalDeviceMeshShaderFeaturesEXT.class);
      var0.add(
         new FeatureSet(
            "SGVulkanite mesh shaders", Set.of("VK_EXT_mesh_shader"), Set.of(new VulkanFeature(var1, "taskShader"), new VulkanFeature(var1, "meshShader"))
         )
      );
      VulkanPNextStruct var2 = new VulkanPNextStruct(VkPhysicalDeviceSubgroupSizeControlFeaturesEXT.class);
      var0.add(
         new FeatureSet(
            "SGVulkanite subgroup size",
            Set.of("VK_EXT_subgroup_size_control"),
            Set.of(new VulkanFeature(var2, "subgroupSizeControl")),
            var0x -> VulkanUtils.enumerateExtensions(var0x).contains("VK_EXT_mesh_shader")
         )
      );
      return var0;
   }

   public static boolean mcOODiretO() {
      if (supported == null) {
         VulkanDevice var0 = CVoUnjoBDF.device();
         if (var0 == null) {
            return false;
         }

         supported = mCQSFhDVdt(var0);
      }

      return supported;
   }

   public static boolean on() {
      return CZnSWhZpSJ.enabled && !failed && mcOODiretO();
   }

   public static boolean mNUPsouGMV() {
      return CVoUnjoBDF.device() != null ? mcOODiretO() : CZnSWhZpSJ.supported();
   }

   public static boolean mJkNHcsOUa() {
      return CVoUnjoBDF.device() != null ? on() : CZnSWhZpSJ.on();
   }

   public static String mftYHqrXmw() {
      return CVoUnjoBDF.device() != null ? debug() : CZnSWhZpSJ.debug();
   }

   public static boolean on(int var0) {
      return on() && !fqiAQalgSV[var0 * 2] && !fqiAQalgSV[var0 * 2 + 1];
   }

   private static synchronized boolean mCQSFhDVdt(VulkanDevice var0) {
      VKCapabilitiesDevice var1 = var0.vkDevice().getCapabilities();
      if (!var1.VK_EXT_mesh_shader) {
         return false;
      }

      MemoryStack var2 = MemoryStack.stackPush();

      boolean var16;
      label116: {
         label117: {
            label118: {
               label119: {
                  boolean var9;
                  try {
                     VkPhysicalDeviceSubgroupProperties var3 = VkPhysicalDeviceSubgroupProperties.calloc(var2).sType$Default();
                     VkPhysicalDeviceSubgroupSizeControlPropertiesEXT var4 = VkPhysicalDeviceSubgroupSizeControlPropertiesEXT.calloc(var2).sType$Default();
                     VkPhysicalDevicePushDescriptorPropertiesKHR var5 = VkPhysicalDevicePushDescriptorPropertiesKHR.calloc(var2).sType$Default();
                     var3.pNext(var5.address());
                     boolean var6 = var1.VK_EXT_subgroup_size_control;
                     if (var6) {
                        var5.pNext(var4.address());
                     }

                     VkPhysicalDeviceProperties2 var7 = VkPhysicalDeviceProperties2.calloc(var2).sType$Default().pNext(var3.address());
                     VK12.vkGetPhysicalDeviceProperties2(var0.vkDevice().getPhysicalDevice(), var7);
                     byte var8 = 9;
                     if ((var3.supportedStages() & 64) != 0 && (var3.supportedOperations() & var8) == var8) {
                        String var13;
                        if (var6 && var4.minSubgroupSize() < 32) {
                           if ((var4.requiredSubgroupSizeStages() & 64) == 0 || var4.maxSubgroupSize() < 32) {
                              SGVulkanite.LOGGER.info("SGVK D0341 {}", var4.minSubgroupSize());
                              var16 = false;
                              break label116;
                           }

                           fPdXSbRoEV = 32;
                           var13 = "32 lanes requested";
                        } else {
                           if (!var6 && var3.subgroupSize() < 32) {
                              SGVulkanite.LOGGER.info("SGVK D0342 {}", var3.subgroupSize());
                              var16 = false;
                              break label117;
                           }

                           var13 = (var6 ? var4.minSubgroupSize() : var3.subgroupSize()) + " lanes or more";
                        }

                        if (var5.maxPushDescriptors() < 24) {
                           SGVulkanite.LOGGER.info("SGVK D0343 {}", var5.maxPushDescriptors());
                           var16 = false;
                           break label118;
                        }

                        SGVulkanite.LOGGER.info("SGVK D0344 {} {}", var13, CZnSWhZpSJ.enabled ? "on" : "off (/sgvulkanite mesh)");
                        var16 = true;
                        break label119;
                     }

                     SGVulkanite.LOGGER.info("Vulkan mesh shaders available but unused: no subgroup ballots in task shaders");
                     var9 = false;
                  } catch (Throwable var12) {
                     if (var2 != null) {
                        try {
                           var2.close();
                        } catch (Throwable var11) {
                           var12.addSuppressed(var11);
                        }
                     }

                     throw var12;
                  }

                  if (var2 != null) {
                     var2.close();
                  }

                  return var9;
               }

               if (var2 != null) {
                  var2.close();
               }

               return var16;
            }

            if (var2 != null) {
               var2.close();
            }

            return var16;
         }

         if (var2 != null) {
            var2.close();
         }

         return var16;
      }

      if (var2 != null) {
         var2.close();
      }

      return var16;
   }

   public static void fail(String var0, @Nullable Throwable var1) {
      failed = true;
      SGVulkanite.LOGGER.warn("SGVK D0345 {}", var0, var1);
   }

   public static String debug() {
      return supported != null && supported
         ? "mesh shaders (vulkan) "
            + (failed ? "failed (see log)" : (CZnSWhZpSJ.enabled ? "on" : "off"))
            + ", draws "
            + drawn
            + " (standing still "
            + frFZfKqiwc
            + ", late "
            + fODkQGMvtZ
            + ", water "
            + fzIFlYOpYB
            + (fqiAQalgSV[4] ? " failed" : "")
            + ", models "
            + fUGqrMleJA
            + (fqiAQalgSV[6] ? " failed" : "")
            + ")"
         : "";
   }

   public static int program(int var0, boolean var1) {
      return var0 * 2 + (var1 ? 1 : 0);
   }

   private static int[] mkVkbcEsyR(String var0) {
      if (var0.endsWith("pipeline/lod_id")) {
         return new int[]{program(0, false), program(1, false)};
      } else if (var0.endsWith("pipeline/lod_id_exact")) {
         return new int[]{program(0, true), program(1, true)};
      } else if (var0.endsWith("pipeline/lod_translucent")) {
         return new int[]{program(2, false)};
      } else if (var0.endsWith("pipeline/lod_translucent_exact")) {
         return new int[]{program(2, true)};
      } else if (var0.endsWith("pipeline/lod_model")) {
         return new int[]{program(3, false)};
      } else {
         return var0.endsWith("pipeline/lod_model_exact") ? new int[]{program(3, true)} : new int[0];
      }
   }

   private static String[][] sources(int var0) {
      int var1 = var0 / 2;
      String var2 = (var0 & 1) != 0 ? "#define EXACT_DEPTH\n" : "";
      String var3 = "/assets/sgvulkanite/mesh/";
      String var4 = "/assets/sgvulkanite/shaders/core/";

      return switch (var1) {
         case 0 -> new String[][]{
            {"TASK", var3 + "lod_id.task", ""}, {"MESH", var3 + "lod_id.mesh", "#define MESH_TASK\n"}, {"FRAGMENT", var4 + "lod_id.fsh", var2}
         };
         case 1 -> new String[][]{{"MESH", var3 + "lod_id.mesh", ""}, {"FRAGMENT", var4 + "lod_id.fsh", var2}};
         case 2 -> new String[][]{
            {"TASK", var3 + "lod_water.task", ""},
            {"MESH", var3 + "lod_water.mesh", "#define TRANSLUCENT\n"},
            {"FRAGMENT", var4 + "lod.fsh", "#define TRANSLUCENT\n" + var2}
         };
         default -> new String[][]{{"TASK", var3 + "lod_model.task", ""}, {"MESH", var3 + "lod_model.mesh", ""}, {"FRAGMENT", var4 + "lod_model.fsh", var2}};
      };
   }

   private static synchronized CtsUICnAEl.@Nullable NAHmvGtHZL program(VkDevice var0, int var1) {
      if (fUEKwAKFLi[var1] == null && !fqiAQalgSV[var1]) {
         long var2 = System.nanoTime();
         ArrayList var4 = new ArrayList();

         try {
            String[][] var5 = sources(var1);
            ArrayList var6 = new ArrayList();
            ArrayList var7 = new ArrayList();
            TreeMap var8 = new TreeMap();

            try {
               for (String[] var12 : var5) {
                  CKvGvzbgYD.Stage var13 = CKvGvzbgYD.Stage.valueOf(var12[0]);
                  ByteBuffer var14 = mpYzYkVHhe(var13, var12[1], var12[2]);
                  var6.add(var14);
                  List var15 = CqeRKmGkjQ.mDlImXDjWh(var14);
                  var7.add(var15);

                  for (CqeRKmGkjQ.NKsvChaSwj var17 : var15) {
                     Integer var18 = var8.put(var17.name(), var17.type());
                     if (var17.name().isEmpty() || var18 != null && var18 != var17.type()) {
                        throw new IllegalStateException("descriptor '" + var17.name() + "' has no name or two types");
                     }
                  }
               }

               HashMap var28 = new HashMap();

               for (String var31 : var8.keySet()) {
                  var28.put(var31, var28.size());
               }

               int[] var30 = new int[var5.length];
               MemoryStack var32 = MemoryStack.stackPush();

               try {
                  LongBuffer var33 = var32.mallocLong(1);

                  for (int var34 = 0; var34 < var5.length; var34++) {
                     CqeRKmGkjQ.mNsfWqldEA((ByteBuffer)var6.get(var34), (List<CqeRKmGkjQ.NKsvChaSwj>)var7.get(var34), var28);
                     CVoUnjoBDF.mvVTEFXEWY(
                        VK12.vkCreateShaderModule(var0, VkShaderModuleCreateInfo.calloc(var32).sType$Default().pCode((ByteBuffer)var6.get(var34)), null, var33),
                        "vkCreateShaderModule"
                     );
                     var4.add(var33.get(0));

                     var30[var34] = switch (CKvGvzbgYD.Stage.valueOf(var5[var34][0])) {
                        case TASK -> 64;
                        case MESH -> 128;
                        case FRAGMENT -> 16;
                     };
                  }

                  Buffer var35 = VkDescriptorSetLayoutBinding.calloc(var8.size(), var32);
                  int var36 = 0;

                  for (Entry var39 : var8.entrySet()) {
                     ((VkDescriptorSetLayoutBinding)var35.get(var36++))
                        .binding((Integer)var28.get(var39.getKey()))
                        .descriptorType((Integer)var39.getValue())
                        .descriptorCount(1)
                        .stageFlags(208);
                  }

                  CVoUnjoBDF.mvVTEFXEWY(
                     VK12.vkCreateDescriptorSetLayout(
                        var0, VkDescriptorSetLayoutCreateInfo.calloc(var32).sType$Default().flags(1).pBindings(var35), null, var33
                     ),
                     "vkCreateDescriptorSetLayout"
                  );
                  long var38 = var33.get(0);
                  CVoUnjoBDF.mvVTEFXEWY(
                     VK12.vkCreatePipelineLayout(
                        var0,
                        VkPipelineLayoutCreateInfo.calloc(var32)
                           .sType$Default()
                           .pSetLayouts(var32.longs(var38))
                           .pPushConstantRanges(VkPushConstantRange.calloc(1, var32).stageFlags(192).offset(0).size(32)),
                        null,
                        var33
                     ),
                     "vkCreatePipelineLayout"
                  );
                  long[] var40 = var4.stream().mapToLong(Long::longValue).toArray();
                  fUEKwAKFLi[var1] = new CtsUICnAEl.NAHmvGtHZL(var40, var30, var28, var8, var38, var33.get(0));
               } catch (Throwable var25) {
                  if (var32 != null) {
                     try {
                        var32.close();
                     } catch (Throwable var24) {
                        var25.addSuppressed(var24);
                     }
                  }

                  throw var25;
               }

               if (var32 != null) {
                  var32.close();
               }
            } finally {
               var6.forEach(MemoryUtil::memFree);
            }

            SGVulkanite.LOGGER.info("SGVK D0346 {} {} {}", new Object[]{var1, (System.nanoTime() - var2) / 1000000L, var8.size()});
            return fUEKwAKFLi[var1];
         } catch (RuntimeException var27) {
            var4.forEach(var1x -> VK12.vkDestroyShaderModule(var0, var1x, null));
            fqiAQalgSV[var1] = true;
            SGVulkanite.LOGGER.warn("SGVK D0347 {}", var1, var27);
            return null;
         }
      } else {
         return fUEKwAKFLi[var1];
      }
   }

   private static ByteBuffer mpYzYkVHhe(CKvGvzbgYD.Stage var0, String var1, String var2) {
      String var3 = CKvGvzbgYD.mobVxJjUYv(CKvGvzbgYD.Api.EXT_VULKAN, var0, var1, var2, CVoUnjoBDF::mpCQWSzSah);
      long var4 = Shaderc.shaderc_compiler_initialize();
      long var6 = Shaderc.shaderc_compile_options_initialize();
      ByteBuffer var8 = MemoryUtil.memUTF8(var3, false);
      ByteBuffer var9 = MemoryUtil.memUTF8(var1);
      ByteBuffer var10 = MemoryUtil.memUTF8("main");

      try {
         Shaderc.shaderc_compile_options_set_target_env(var6, 0, 4202496);
         Shaderc.shaderc_compile_options_set_target_spirv(var6, 66560);
         Shaderc.shaderc_compile_options_set_auto_bind_uniforms(var6, true);
         Shaderc.shaderc_compile_options_set_auto_map_locations(var6, true);
         Shaderc.shaderc_compile_options_set_generate_debug_info(var6);
         Shaderc.shaderc_compile_options_set_optimization_level(var6, 2);

         byte var11 = switch (var0) {
            case TASK -> 26;
            case MESH -> 27;
            case FRAGMENT -> 1;
         };
         long var12 = Shaderc.shaderc_compile_into_spv(var4, var8, var11, var9, var10, var6);

         try {
            if (Shaderc.shaderc_result_get_compilation_status(var12) != 0) {
               throw new IllegalStateException("Compiling " + var1 + ": " + Shaderc.shaderc_result_get_error_message(var12));
            }

            ByteBuffer var14 = Shaderc.shaderc_result_get_bytes(var12);
            ByteBuffer var15 = MemoryUtil.memAlloc(var14.remaining());
            var15.put(var14).flip();
            return var15;
         } finally {
            Shaderc.shaderc_result_release(var12);
         }
      } finally {
         MemoryUtil.memFree(var8);
         MemoryUtil.memFree(var9);
         MemoryUtil.memFree(var10);
         Shaderc.shaderc_compile_options_release(var6);
         Shaderc.shaderc_compiler_release(var4);
      }
   }

   public static void mKnShdqDLH(VulkanDevice var0, String var1, org.lwjgl.vulkan.VkGraphicsPipelineCreateInfo.Buffer var2, long var3) {
      int[] var5 = mkVkbcEsyR(var1);
      if (var5.length != 0 && var3 != 0L && mcOODiretO()) {
         for (int var9 : var5) {
            CtsUICnAEl.NAHmvGtHZL var10 = program(var0.vkDevice(), var9);
            if (var10 != null) {
               try {
                  MemoryStack var11 = MemoryStack.stackPush();

                  try {
                     org.lwjgl.vulkan.VkPipelineShaderStageCreateInfo.Buffer var12 = VkPipelineShaderStageCreateInfo.calloc(var10.modules.length, var11);

                     for (int var13 = 0; var13 < var10.modules.length; var13++) {
                        VkPipelineShaderStageCreateInfo var14 = ((VkPipelineShaderStageCreateInfo)var12.get(var13))
                           .sType$Default()
                           .stage(var10.stages[var13])
                           .module(var10.modules[var13])
                           .pName(var11.UTF8("main"));
                        if (var10.stages[var13] == 64 && fPdXSbRoEV != 0) {
                           var14.pNext(
                              VkPipelineShaderStageRequiredSubgroupSizeCreateInfoEXT.calloc(var11).sType$Default().requiredSubgroupSize(fPdXSbRoEV).address()
                           );
                        }
                     }

                     org.lwjgl.vulkan.VkGraphicsPipelineCreateInfo.Buffer var22 = VkGraphicsPipelineCreateInfo.calloc(1, var11);
                     MemoryUtil.memCopy(var2.address(), var22.address(), VkGraphicsPipelineCreateInfo.SIZEOF);
                     var22.pStages(var12)
                        .pVertexInputState(null)
                        .pInputAssemblyState(null)
                        .pTessellationState(null)
                        .layout(var10.layout)
                        .basePipelineHandle(0L)
                        .basePipelineIndex(-1);
                     LongBuffer var23 = var11.mallocLong(1);
                     int var15 = VK12.vkCreateGraphicsPipelines(var0.vkDevice(), 0L, var22, null, var23);
                     if (var15 != 0) {
                        throw new IllegalStateException("vkCreateGraphicsPipelines: VkResult " + var15);
                     }

                     synchronized (fkdxoBKulB) {
                        ((long[])fkdxoBKulB.computeIfAbsent(var3, var0x -> new long[8]))[var9] = var23.get(0);
                     }
                  } catch (Throwable var20) {
                     if (var11 != null) {
                        try {
                           var11.close();
                        } catch (Throwable var18) {
                           var20.addSuppressed(var18);
                        }
                     }

                     throw var20;
                  }

                  if (var11 != null) {
                     var11.close();
                  }
               } catch (RuntimeException var21) {
                  fqiAQalgSV[var9] = true;
                  SGVulkanite.LOGGER.warn("SGVK D0348 {} {}", new Object[]{var1, var9, var21});
               }
            }
         }
      }
   }

   public static void momPYZltEz(VkDevice var0, long var1) {
      long[] var3;
      synchronized (fkdxoBKulB) {
         var3 = (long[])fkdxoBKulB.remove(var1);
      }

      if (var3 != null) {
         for (long var7 : var3) {
            if (var7 != 0L) {
               VK12.vkDestroyPipeline(var0, var7, null);
            }
         }
      }
   }

   public static void setPending(CtsUICnAEl.@Nullable NzEkTDbniH var0) {
      pending = var0;
   }

   public static boolean mPsxvgPLgC() {
      if (pending == null) {
         return false;
      }

      pending = null;
      fail("the draw hook did not run", null);
      return true;
   }

   public static boolean mgxpkmVEAc(VkCommandBuffer var0, VulkanRenderPipeline var1, List<Object> var2, boolean var3, VulkanCommandEncoder var4) {
      CtsUICnAEl.NzEkTDbniH var5 = pending;
      if (var5 == null) {
         return false;
      }

      pending = null;
      long var6 = var3 ? var1.withDepthPipeline() : var1.withoutDepthPipeline();
      CtsUICnAEl.NpLPQWCSgj var8 = new CtsUICnAEl.NpLPQWCSgj(var0, var1, var2, var6, var4);

      try {
         var5.run(var8);
      } catch (RuntimeException var13) {
         fail("a mesh draw failed", var13);
      } finally {
         if (var8.fcFMxLwkJt) {
            VK12.vkCmdBindPipeline(var0, 0, var6);
         }
      }

      drawn++;
      return true;
   }

   private record NAHmvGtHZL(long[] modules, int[] stages, Map<String, Integer> bindings, Map<String, Integer> types, long setLayout, long layout) {
   }

   public static final class NpLPQWCSgj {
      private final VkCommandBuffer fsXzBEwkiv;
      private final VulkanRenderPipeline fMjbWsDTZN;
      private final List<Object> uniforms;
      private final long fsDraZhwwp;
      private final VulkanCommandEncoder encoder;
      private final Map<String, long[]> frjnYdNKPX = new HashMap<>();
      private CtsUICnAEl.@Nullable NAHmvGtHZL program;
      boolean fcFMxLwkJt;

      NpLPQWCSgj(VkCommandBuffer var1, VulkanRenderPipeline var2, List<Object> var3, long var4, VulkanCommandEncoder var6) {
         this.fsXzBEwkiv = var1;
         this.fMjbWsDTZN = var2;
         this.uniforms = var3;
         this.fsDraZhwwp = var4;
         this.encoder = var6;
      }

      public boolean mxLuHAySVj(int var1) {
         long[] var2;
         synchronized (CtsUICnAEl.fkdxoBKulB) {
            var2 = (long[])CtsUICnAEl.fkdxoBKulB.get(this.fsDraZhwwp);
         }

         if (var2 != null && var2[var1] != 0L && CtsUICnAEl.fUEKwAKFLi[var1] != null) {
            VK12.vkCmdBindPipeline(this.fsXzBEwkiv, 0, var2[var1]);
            this.program = CtsUICnAEl.fUEKwAKFLi[var1];
            this.fcFMxLwkJt = true;
            return true;
         }

         if (!CtsUICnAEl.fqiAQalgSV[var1]) {
            CtsUICnAEl.fqiAQalgSV[var1] = true;
            SGVulkanite.LOGGER.warn("SGVK D0339 {}", var1);
         }

         return false;
      }

      public CtsUICnAEl.NpLPQWCSgj mAqrswsaiI(String var1, long var2, long var4, long var6) {
         this.frjnYdNKPX.put(var1, new long[]{var2, var4, var6});
         return this;
      }

      public CtsUICnAEl.NpLPQWCSgj mDqrfldgzP(String var1, GpuBuffer var2) {
         return this.mAqrswsaiI(var1, ((VulkanGpuBuffer)var2).vkBuffer(), 0L, -1L);
      }

      public void mPaegGyPca(int... var1) {
         MemoryStack var2 = MemoryStack.stackPush();

         try {
            ByteBuffer var3 = var2.calloc(32);
            var3.asIntBuffer().put(var1, 0, Math.min(var1.length, 8));
            VK12.vkCmdPushConstants(this.fsXzBEwkiv, this.program.layout, 192, 0, var3);
         } catch (Throwable var6) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }
            }

            throw var6;
         }

         if (var2 != null) {
            var2.close();
         }
      }

      public boolean morXCyYfJQ() {
         CtsUICnAEl.NAHmvGtHZL var1 = this.program;
         if (var1 == null) {
            return false;
         }

         List var2 = this.fMjbWsDTZN.uniforms();
         MemoryStack var3 = MemoryStack.stackPush();

         boolean var14;
         label97: {
            try {
               org.lwjgl.vulkan.VkWriteDescriptorSet.Buffer var4 = VkWriteDescriptorSet.calloc(var1.types.size(), var3);
               int var5 = 0;

               for (Entry var7 : var1.types.entrySet()) {
                  String var8 = (String)var7.getKey();
                  int var9 = (Integer)var7.getValue();
                  VkWriteDescriptorSet var10 = ((VkWriteDescriptorSet)var4.get(var5++))
                     .sType$Default()
                     .dstBinding(var1.bindings.get(var8))
                     .descriptorCount(1)
                     .descriptorType(var9);
                  long[] var11 = this.frjnYdNKPX.get(var8);
                  if (var11 == null || var9 != 7 && var9 != 6) {
                     int var12 = -1;

                     for (int var13 = 0; var13 < var2.size(); var13++) {
                        if (((UniformDescription)var2.get(var13)).name().equals(var8)) {
                           var12 = var13;
                           break;
                        }
                     }

                     Object var17 = var12 >= 0 && var12 < this.uniforms.size() ? this.uniforms.get(var12) : null;
                     if (!this.write(var3, var10, var9, var17, var12 >= 0 ? (UniformDescription)var2.get(var12) : null)) {
                        if (!CtsUICnAEl.fiEuiYCVMj) {
                           CtsUICnAEl.fiEuiYCVMj = true;
                           SGVulkanite.LOGGER.warn("SGVK D0340 {} {}", var8, var9);
                        }

                        var14 = false;
                        break label97;
                     }
                  } else {
                     var10.pBufferInfo(VkDescriptorBufferInfo.calloc(1, var3).buffer(var11[0]).offset(var11[1]).range(var11[2]));
                  }
               }

               KHRPushDescriptor.vkCmdPushDescriptorSetKHR(this.fsXzBEwkiv, 0, var1.layout, 0, var4);
            } catch (Throwable var16) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var15) {
                     var16.addSuppressed(var15);
                  }
               }

               throw var16;
            }

            if (var3 != null) {
               var3.close();
            }

            return true;
         }

         if (var3 != null) {
            var3.close();
         }

         return var14;
      }

      private boolean write(MemoryStack var1, VkWriteDescriptorSet var2, int var3, @Nullable Object var4, @Nullable UniformDescription var5) {
         if (var3 == 1 && var4 instanceof TextureViewAndSampler var16) {
            var2.pImageInfo(
               VkDescriptorImageInfo.calloc(1, var1)
                  .sampler(((VulkanGpuSampler)var16.sampler()).vkSampler())
                  .imageView(((VulkanGpuTextureView)var16.view()).vkImageView())
                  .imageLayout(1)
            );
            return true;
         } else if (var4 instanceof GpuBufferSlice var6) {
            long var7 = ((VulkanGpuBuffer)var6.buffer()).vkBuffer();
            if (var3 != 6 && var3 != 7) {
               if (var3 == 4 && var5 != null && var5.type() == UniformType.TEXEL_BUFFER && var5.gpuFormat() != null) {
                  int var9 = VulkanConst.toVk(var5.gpuFormat());
                  long var10 = CKvDuGgIRj.mjuLEeagXf(var7, var9, var6.offset(), var6.length());
                  if (var10 == 0L) {
                     VkDevice var12 = this.fMjbWsDTZN.device().vkDevice();
                     LongBuffer var13 = var1.mallocLong(1);
                     CVoUnjoBDF.mvVTEFXEWY(
                        VK12.vkCreateBufferView(
                           var12,
                           VkBufferViewCreateInfo.calloc(var1).sType$Default().buffer(var7).format(var9).offset(var6.offset()).range(var6.length()),
                           null,
                           var13
                        ),
                        "vkCreateBufferView"
                     );
                     var10 = var13.get(0);
                     if (!CKvDuGgIRj.miewstDlpA(var7, var9, var6.offset(), var6.length(), var10, var12, this.encoder)) {
                        long var14 = var10;
                        this.encoder.queueForDestroy(() -> VK12.vkDestroyBufferView(var12, var14, null));
                     }
                  }

                  var2.pTexelBufferView(var1.longs(var10));
                  return true;
               } else {
                  return false;
               }
            } else {
               var2.pBufferInfo(VkDescriptorBufferInfo.calloc(1, var1).buffer(var7).offset(var6.offset()).range(var6.length()));
               return true;
            }
         } else {
            return false;
         }
      }

      public void mzIWmuqVtg(int var1) {
         if (var1 > 0) {
            EXTMeshShader.vkCmdDrawMeshTasksEXT(this.fsXzBEwkiv, Math.min(var1, 65535), (var1 + 65534) / 65535, 1);
         }
      }

      public void mBAfzcfBcy(long var1, long var3, int var5) {
         EXTMeshShader.vkCmdDrawMeshTasksIndirectEXT(this.fsXzBEwkiv, var1, var3, var5, 12);
      }
   }

   @FunctionalInterface
   public interface NzEkTDbniH {
      void run(CtsUICnAEl.NpLPQWCSgj var1);
   }
}
