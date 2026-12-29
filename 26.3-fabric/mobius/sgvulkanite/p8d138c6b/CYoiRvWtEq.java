package mobius.sgvulkanite.p8d138c6b;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Locale;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.mixin.GpuDeviceAccessor;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import mobius.sgvulkanite.pb2026c75.CrSrKpLGkb;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VkPhysicalDeviceMemoryProperties;

public final class CYoiRvWtEq {
   private static final int fCfvtglfWL = 36935;
   private static final int flXTHpTbDw = 34811;
   private static int fCZgkwlQau = -1;
   private static int fYGvJvGuiT = -1;

   private CYoiRvWtEq() {
   }

   public static synchronized boolean meqsTApboU() {
      if (fYGvJvGuiT >= 0) {
         return fYGvJvGuiT == 1;
      }

      boolean var0 = false;
      String var1 = "";

      try {
         if (!RenderSystem.isOnRenderThread() || RenderSystem.tryGetDevice() == null) {
            return false;
         }

         if (CVoUnjoBDF.device() != null) {
            var1 = CVoUnjoBDF.mybYHDvPOv(CVoUnjoBDF.device());
            var0 = CVoUnjoBDF.mqLEzQhECp(CVoUnjoBDF.device());
         } else {
            String var2 = String.valueOf(GL11C.glGetString(7936));
            var1 = var2 + " " + GL11C.glGetString(7937);
            String var3 = var1.toLowerCase(Locale.ROOT);
            var0 = var3.contains("intel") && !var3.contains("arc")
               || var3.contains("llvmpipe")
               || var3.matches(
                  ".*(radeon graphics|radeon\\(tm\\) graphics|vega [0-9]|renoir|cezanne|lucienne|barcelo|rembrandt|phoenix|raphael|picasso|raven|van ?gogh|mendocino|hawk point|strix).*"
               );
         }

         if (var1.toLowerCase(Locale.ROOT).contains("apple")) {
            var0 = false;
         }
      } catch (RuntimeException | LinkageError var4) {
         SGVulkanite.LOGGER.debug("Could not read the gpu", var4);
      }

      fYGvJvGuiT = var0 ? 1 : 0;
      SGVulkanite.LOGGER.info("SGVK D0326 {} {}", var1, var0 ? "shares power with the CPU, fewer workers" : "");
      return var0;
   }

   public static synchronized int mNbyAjAglx() {
      if (fCZgkwlQau < 0) {
         fCZgkwlQau = 0;

         try {
            if (!RenderSystem.isOnRenderThread() || RenderSystem.tryGetDevice() == null) {
               fCZgkwlQau = -1;
            } else if (CVoUnjoBDF.device() != null) {
               MemoryStack var8 = MemoryStack.stackPush();

               try {
                  VkPhysicalDeviceMemoryProperties var9 = VkPhysicalDeviceMemoryProperties.malloc(var8);
                  VK10.vkGetPhysicalDeviceMemoryProperties(CVoUnjoBDF.device().vkDevice().getPhysicalDevice(), var9);
                  long var2 = 0L;

                  for (int var4 = 0; var4 < var9.memoryHeapCount(); var4++) {
                     if ((var9.memoryHeaps(var4).flags() & 1) != 0) {
                        var2 = Math.max(var2, var9.memoryHeaps(var4).size());
                     }
                  }

                  fCZgkwlQau = (int)(var2 >> 20);
               } catch (Throwable var6) {
                  if (var8 != null) {
                     try {
                        var8.close();
                     } catch (Throwable var5) {
                        var6.addSuppressed(var5);
                     }
                  }

                  throw var6;
               }

               if (var8 != null) {
                  var8.close();
               }
            } else if (CrSrKpLGkb.isGl(((GpuDeviceAccessor)RenderSystem.getDevice()).sgvulkanite$backend())) {
               GLCapabilities var0 = GL.getCapabilities();
               if (var0.GL_NVX_gpu_memory_info) {
                  fCZgkwlQau = GL11C.glGetInteger(36935) >> 10;
               } else if (var0.GL_ATI_meminfo) {
                  int[] var1 = new int[4];
                  GL11C.glGetIntegerv(34811, var1);
                  fCZgkwlQau = var1[0] >> 10;
               }
            }
         } catch (RuntimeException | LinkageError var7) {
            SGVulkanite.LOGGER.debug("Could not read the gpu memory", var7);
         }

         if (fCZgkwlQau > 0) {
            SGVulkanite.LOGGER.info("SGVK D0327 {} {} {}", new Object[]{fCZgkwlQau, momtZViHTn(fCZgkwlQau), mHCTmpxFjT(fCZgkwlQau)});
         }
      }

      return Math.max(0, fCZgkwlQau);
   }

   public static int momtZViHTn(int var0) {
      return var0 <= 0 ? 2048 : Math.clamp((var0 >= 12288 ? var0 / 3 : var0 / 4) / 256 * 256, 1024, 6144);
   }

   public static int mHCTmpxFjT(int var0) {
      return var0 > 0 && var0 < 6144 ? 16 : 72;
   }
}
