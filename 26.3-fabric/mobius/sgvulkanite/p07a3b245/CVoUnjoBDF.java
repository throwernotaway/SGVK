package mobius.sgvulkanite.p07a3b245;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.backend.vulkan.VulkanCommandEncoder;
import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.LongBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mobius.sgvulkanite.mixin.GpuDeviceAccessor;
import org.jspecify.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.shaderc.Shaderc;
import org.lwjgl.util.vma.Vma;
import org.lwjgl.util.vma.VmaAllocationCreateInfo;
import org.lwjgl.util.vma.VmaAllocationInfo;
import org.lwjgl.vulkan.VK12;
import org.lwjgl.vulkan.VkBufferCreateInfo;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkComputePipelineCreateInfo;
import org.lwjgl.vulkan.VkDescriptorSetLayoutBinding;
import org.lwjgl.vulkan.VkDescriptorSetLayoutCreateInfo;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkMemoryBarrier;
import org.lwjgl.vulkan.VkPhysicalDeviceProperties;
import org.lwjgl.vulkan.VkPipelineLayoutCreateInfo;
import org.lwjgl.vulkan.VkPushConstantRange;
import org.lwjgl.vulkan.VkQueryPoolCreateInfo;
import org.lwjgl.vulkan.VkSemaphoreCreateInfo;
import org.lwjgl.vulkan.VkSemaphoreTypeCreateInfo;
import org.lwjgl.vulkan.VkShaderModuleCreateInfo;
import org.lwjgl.vulkan.VkMemoryBarrier.Buffer;

public final class CVoUnjoBDF {
   public static final int fOqDanQznV = 32;
   public static final boolean fDODyXqEIM = Boolean.getBoolean("sgvulkanite.fullbarriers");
   private static final int fVtGOVMYKq = 6144;
   private static final int fdUuBRWyOS = 142;
   private static final int fCLMnEAARp = 1934;
   private static final int fjQEyCzqkY = 4160;
   private static final int fHFYIiJHTz = 2095;
   private static final int fJEFwZYPZw = 1280;
   private static final Map<String, byte[]> fxsrDslcRK = new ConcurrentHashMap<>();

   private CVoUnjoBDF() {
   }

   public static @Nullable VulkanDevice device() {
      if (RenderSystem.tryGetDevice() == null) {
         return null;
      } else {
         return ((GpuDeviceAccessor)RenderSystem.getDevice()).sgvulkanite$backend() instanceof VulkanDevice var1 ? var1 : null;
      }
   }

   public static String mybYHDvPOv(VulkanDevice var0) {
      MemoryStack var1 = MemoryStack.stackPush();

      String var4;
      try {
         VkPhysicalDeviceProperties var2 = VkPhysicalDeviceProperties.malloc(var1);
         VK12.vkGetPhysicalDeviceProperties(var0.vkDevice().getPhysicalDevice(), var2);
         int var3 = var2.apiVersion();
         var4 = var2.deviceNameString()
            + ", driver 0x"
            + Integer.toHexString(var2.driverVersion())
            + ", vulkan "
            + VK12.VK_API_VERSION_MAJOR(var3)
            + "."
            + VK12.VK_API_VERSION_MINOR(var3)
            + "."
            + VK12.VK_API_VERSION_PATCH(var3);
      } catch (Throwable var6) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var1 != null) {
         var1.close();
      }

      return var4;
   }

   public static boolean mqLEzQhECp(VulkanDevice var0) {
      MemoryStack var1 = MemoryStack.stackPush();

      boolean var4;
      try {
         VkPhysicalDeviceProperties var2 = VkPhysicalDeviceProperties.malloc(var1);
         VK12.vkGetPhysicalDeviceProperties(var0.vkDevice().getPhysicalDevice(), var2);
         int var3 = var2.deviceType();
         var4 = var3 == 1 || var3 == 4;
      } catch (Throwable var6) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var1 != null) {
         var1.close();
      }

      return var4;
   }

   public static void mnmpDIqlOt(VkCommandBuffer var0, MemoryStack var1) {
      mAyYrkGJHR(var0, var1, 6144, 4160, 6146, 6255);
   }

   public static void mOYintbIxn(VkCommandBuffer var0, MemoryStack var1) {
      mAyYrkGJHR(var0, var1, 6144, 4160, 6286, 6255);
   }

   public static void mkJUbqBnXo(VkCommandBuffer var0, MemoryStack var1) {
      mAyYrkGJHR(var0, var1, 8078, 5440, 6144, 6255);
   }

   private static void mAyYrkGJHR(VkCommandBuffer var0, MemoryStack var1, int var2, int var3, int var4, int var5) {
      if (fDODyXqEIM) {
         VulkanCommandEncoder.memoryBarrier(var0, var1);
      } else {
         Buffer var6 = VkMemoryBarrier.calloc(1, var1).sType$Default().srcAccessMask(var3).dstAccessMask(var5);
         VK12.vkCmdPipelineBarrier(var0, var2, var4, 0, var6, null, null);
      }
   }

   public static VulkanCommandEncoder encoder(VulkanDevice var0) {
      return var0.createCommandEncoder();
   }

   public static void mvVTEFXEWY(int var0, String var1) {
      if (var0 != 0) {
         throw new IllegalStateException(var1 + " failed: VkResult " + var0);
      }
   }

   public static CVoUnjoBDF.NytyOAgrwB mHgLHrageO(VulkanDevice var0, long var1, int var3, boolean var4) {
      MemoryStack var5 = MemoryStack.stackPush();

      CVoUnjoBDF.NytyOAgrwB var11;
      try {
         VkBufferCreateInfo var6 = VkBufferCreateInfo.calloc(var5).sType$Default().size(var1).usage(var3).sharingMode(0);
         VmaAllocationCreateInfo var7 = VmaAllocationCreateInfo.calloc(var5).usage(7);
         if (var4) {
            var7.flags(2052);
         }

         LongBuffer var8 = var5.mallocLong(1);
         PointerBuffer var9 = var5.mallocPointer(1);
         VmaAllocationInfo var10 = VmaAllocationInfo.calloc(var5);
         mvVTEFXEWY(Vma.vmaCreateBuffer(var0.vma(), var6, var7, var8, var9, var10), "vmaCreateBuffer");
         var11 = new CVoUnjoBDF.NytyOAgrwB(var8.get(0), var9.get(0), var1, var4 ? var10.pMappedData() : 0L);
      } catch (Throwable var13) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }
         }

         throw var13;
      }

      if (var5 != null) {
         var5.close();
      }

      return var11;
   }

   public static ByteBuffer mQNioeeZze(String var0, String var1) {
      return mNBSDEndTQ(var0, var1, true);
   }

   public static ByteBuffer mNBSDEndTQ(String var0, String var1, boolean var2) {
      String var3 = (var2 ? "1" : "0") + var0;
      byte[] var4 = fxsrDslcRK.get(var3);
      if (var4 == null) {
         ByteBuffer var5 = mFDfSNRNwv(var0, var1, var2);
         var4 = new byte[var5.remaining()];
         var5.get(var5.position(), var4);
         MemoryUtil.memFree(var5);
         if (fxsrDslcRK.size() < 64) {
            fxsrDslcRK.put(var3, var4);
         }
      }

      ByteBuffer var6 = MemoryUtil.memAlloc(var4.length);
      var6.put(var4).flip();
      return var6;
   }

   private static ByteBuffer mFDfSNRNwv(String var0, String var1, boolean var2) {
      long var3 = Shaderc.shaderc_compiler_initialize();
      long var5 = Shaderc.shaderc_compile_options_initialize();

      try {
         Shaderc.shaderc_compile_options_set_target_env(var5, 0, 4202496);
         Shaderc.shaderc_compile_options_set_optimization_level(var5, var2 ? 2 : 0);
         ByteBuffer var7 = MemoryUtil.memUTF8(var0, false);
         ByteBuffer var8 = MemoryUtil.memUTF8(var1);
         ByteBuffer var9 = MemoryUtil.memUTF8("main");

         long var10;
         try {
            var10 = Shaderc.shaderc_compile_into_spv(var3, var7, 2, var8, var9, var5);
         } finally {
            MemoryUtil.memFree(var7);
            MemoryUtil.memFree(var8);
            MemoryUtil.memFree(var9);
         }

         try {
            if (Shaderc.shaderc_result_get_compilation_status(var10) != 0) {
               throw new IllegalStateException("Compiling " + var1 + ": " + Shaderc.shaderc_result_get_error_message(var10));
            }

            ByteBuffer var12 = Shaderc.shaderc_result_get_bytes(var10);
            ByteBuffer var13 = MemoryUtil.memAlloc(var12.remaining());
            var13.put(var12).flip();
            return var13;
         } finally {
            Shaderc.shaderc_result_release(var10);
         }
      } finally {
         Shaderc.shaderc_compile_options_release(var5);
         Shaderc.shaderc_compiler_release(var3);
      }
   }

   public static String mpCQWSzSah(String var0) {
      try (InputStream var1 = CVoUnjoBDF.class.getResourceAsStream(var0)) {
         if (var1 == null) {
            throw new IllegalStateException("Missing " + var0);
         } else {
            return new String(var1.readAllBytes(), StandardCharsets.UTF_8);
         }
      } catch (IOException var6) {
         throw new IllegalStateException(var6);
      }
   }

   public static CVoUnjoBDF.NBoWKlYjtt mFLvkFBAlM(VkDevice var0, ByteBuffer var1, int var2, int var3) {
      return mJAvVnSuvq(var0, var1, var2, 0, var3);
   }

   public static CVoUnjoBDF.NBoWKlYjtt mJAvVnSuvq(VkDevice var0, ByteBuffer var1, int var2, int var3, int var4) {
      MemoryStack var5 = MemoryStack.stackPush();

      CVoUnjoBDF.NBoWKlYjtt var16;
      try {
         org.lwjgl.vulkan.VkDescriptorSetLayoutBinding.Buffer var6 = VkDescriptorSetLayoutBinding.calloc(var2 + var3, var5);

         for (int var7 = 0; var7 < var2 + var3; var7++) {
            ((VkDescriptorSetLayoutBinding)var6.get(var7)).binding(var7).descriptorType(var7 < var2 ? 7 : 1).descriptorCount(1).stageFlags(32);
         }

         LongBuffer var19 = var5.mallocLong(1);
         mvVTEFXEWY(
            VK12.vkCreateDescriptorSetLayout(var0, VkDescriptorSetLayoutCreateInfo.calloc(var5).sType$Default().flags(1).pBindings(var6), null, var19),
            "vkCreateDescriptorSetLayout"
         );
         long var8 = var19.get(0);
         VkPipelineLayoutCreateInfo var10 = VkPipelineLayoutCreateInfo.calloc(var5).sType$Default().pSetLayouts(var5.longs(var8));
         if (var4 > 0) {
            var10.pPushConstantRanges(VkPushConstantRange.calloc(1, var5).stageFlags(32).offset(0).size(var4));
         }

         mvVTEFXEWY(VK12.vkCreatePipelineLayout(var0, var10, null, var19), "vkCreatePipelineLayout");
         long var11 = var19.get(0);
         mvVTEFXEWY(VK12.vkCreateShaderModule(var0, VkShaderModuleCreateInfo.calloc(var5).sType$Default().pCode(var1), null, var19), "vkCreateShaderModule");
         long var13 = var19.get(0);
         org.lwjgl.vulkan.VkComputePipelineCreateInfo.Buffer var15 = VkComputePipelineCreateInfo.calloc(1, var5).sType$Default().layout(var11);
         var15.stage().sType$Default().stage(32).module(var13).pName(var5.UTF8("main"));
         mvVTEFXEWY(VK12.vkCreateComputePipelines(var0, 0L, var15, null, var19), "vkCreateComputePipelines");
         VK12.vkDestroyShaderModule(var0, var13, null);
         var16 = new CVoUnjoBDF.NBoWKlYjtt(var19.get(0), var11, var8);
      } catch (Throwable var18) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var17) {
               var18.addSuppressed(var17);
            }
         }

         throw var18;
      }

      if (var5 != null) {
         var5.close();
      }

      return var16;
   }

   public static long mfXJpFSzkG(VkDevice var0) {
      MemoryStack var1 = MemoryStack.stackPush();

      long var4;
      try {
         VkSemaphoreTypeCreateInfo var2 = VkSemaphoreTypeCreateInfo.calloc(var1).sType$Default().semaphoreType(1).initialValue(0L);
         LongBuffer var3 = var1.mallocLong(1);
         mvVTEFXEWY(VK12.vkCreateSemaphore(var0, VkSemaphoreCreateInfo.calloc(var1).sType$Default().pNext(var2.address()), null, var3), "vkCreateSemaphore");
         var4 = var3.get(0);
      } catch (Throwable var7) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var1 != null) {
         var1.close();
      }

      return var4;
   }

   public static long mnqzxlyiXW(VkDevice var0, long var1) {
      MemoryStack var3 = MemoryStack.stackPush();

      long var5;
      try {
         LongBuffer var4 = var3.mallocLong(1);
         mvVTEFXEWY(VK12.vkGetSemaphoreCounterValue(var0, var1, var4), "vkGetSemaphoreCounterValue");
         var5 = var4.get(0);
      } catch (Throwable var8) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var3 != null) {
         var3.close();
      }

      return var5;
   }

   public static long mILHRklQoU(VkDevice var0, int var1) {
      MemoryStack var2 = MemoryStack.stackPush();

      long var4;
      try {
         LongBuffer var3 = var2.mallocLong(1);
         mvVTEFXEWY(
            VK12.vkCreateQueryPool(var0, VkQueryPoolCreateInfo.calloc(var2).sType$Default().queryType(2).queryCount(var1), null, var3), "vkCreateQueryPool"
         );
         var4 = var3.get(0);
      } catch (Throwable var7) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var2 != null) {
         var2.close();
      }

      return var4;
   }

   public record NBoWKlYjtt(long pipeline, long layout, long setLayout) {
      public void destroy(VkDevice var1) {
         VK12.vkDestroyPipeline(var1, this.pipeline, null);
         VK12.vkDestroyPipelineLayout(var1, this.layout, null);
         VK12.vkDestroyDescriptorSetLayout(var1, this.setLayout, null);
      }
   }

   public record NytyOAgrwB(long handle, long allocation, long size, long mapped) {
      public ByteBuffer bytes() {
         return MemoryUtil.memByteBuffer(this.mapped, (int)this.size);
      }

      public void invalidate(VulkanDevice var1) {
         Vma.vmaInvalidateAllocation(var1.vma(), this.allocation, 0L, -1L);
      }

      public void flush(VulkanDevice var1) {
         Vma.vmaFlushAllocation(var1.vma(), this.allocation, 0L, -1L);
      }

      public void free(VulkanDevice var1) {
         Vma.vmaDestroyBuffer(var1.vma(), this.handle, this.allocation);
      }
   }
}
