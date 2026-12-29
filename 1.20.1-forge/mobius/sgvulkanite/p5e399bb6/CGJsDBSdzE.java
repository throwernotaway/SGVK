package mobius.sgvulkanite.p5e399bb6;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Locale;
import mobius.seedgen.core.J17;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.compat.vulkanmod.VulkanMod;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GLCapabilities;

public final class CGJsDBSdzE {
   private static final int fhDvOOLFJd = 36935;
   private static final int fwHCxIsTWc = 34811;
   private static int fQipbPAMNN = -1;
   private static int fpjJRTeqOk = -1;

   private CGJsDBSdzE() {
   }

   public static synchronized boolean mzBjbvJROZ() {
      if (fpjJRTeqOk >= 0) {
         return fpjJRTeqOk == 1;
      }

      boolean var0 = false;
      String var1 = "";

      try {
         if (!RenderSystem.isOnRenderThread() || CPvxafAVlw.tryGetDevice() == null) {
            return false;
         }

         if (VulkanMod.ON) {
            var1 = VulkanMod.gpuName();
            var0 = VulkanMod.integrated() && !var1.toLowerCase(Locale.ROOT).contains("apple");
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

      fpjJRTeqOk = var0 ? 1 : 0;
      SGVulkanite.LOGGER.info("SGVK D0324 {} {}", var1, var0 ? "shares power with the CPU, fewer workers" : "");
      return var0;
   }

   public static synchronized int mWJJEpDkJx() {
      if (fQipbPAMNN < 0) {
         fQipbPAMNN = 0;

         try {
            if (VulkanMod.ON) {
               fQipbPAMNN = CPvxafAVlw.tryGetDevice() == null ? -1 : VulkanMod.dedicatedMb();
            } else if (RenderSystem.isOnRenderThread()) {
               GLCapabilities var0 = GL.getCapabilities();
               if (var0.GL_NVX_gpu_memory_info) {
                  fQipbPAMNN = GL11C.glGetInteger(36935) >> 10;
               } else if (var0.GL_ATI_meminfo) {
                  int[] var1 = new int[4];
                  GL11C.glGetIntegerv(34811, var1);
                  fQipbPAMNN = var1[0] >> 10;
               }
            } else {
               fQipbPAMNN = -1;
            }
         } catch (RuntimeException var2) {
            SGVulkanite.LOGGER.debug("Could not read the gpu memory", var2);
         }

         if (fQipbPAMNN > 0) {
            SGVulkanite.LOGGER.info("SGVK D0325 {} {} {}", new Object[]{fQipbPAMNN, mwVynUONpx(fQipbPAMNN), mJNubwzgeQ(fQipbPAMNN)});
         }
      }

      return Math.max(0, fQipbPAMNN);
   }

   public static int mwVynUONpx(int var0) {
      return var0 <= 0 ? 2048 : J17.clamp((var0 >= 12288 ? var0 / 3 : var0 / 4) / 256 * 256, 1024, 6144);
   }

   public static int mJNubwzgeQ(int var0) {
      return var0 > 0 && var0 < 6144 ? 16 : 72;
   }
}
