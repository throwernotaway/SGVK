package mobius.sgvulkanite.compat.vulkanmod;

import com.mojang.blaze3d.pipeline.RenderTarget;
import java.nio.IntBuffer;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.blaze.CKcoPstMrd;
import mobius.sgvulkanite.blaze.CuGDolpDOx;
import mobius.sgvulkanite.blaze.CxHGaixtWg;
import mobius.sgvulkanite.mixin.CompatMixins;
import org.jspecify.annotations.Nullable;

public final class VulkanMod {
   public static final boolean ON = CompatMixins.on("vulkanmod", "vulkanmod");
   public static final boolean BROKEN = Loader.IT.isModLoaded("vulkanmod") && !ON;
   private static final VulkanMod.@Nullable Backend VM = ON ? create() : null;
   public static volatile boolean lazyRebind = !"false".equals(System.getProperty("sgvulkanite.vmlazy"));
   public static volatile boolean indirectDraws = !"false".equals(System.getProperty("sgvulkanite.vmindirect"));
   public static volatile boolean mergePasses = !"false".equals(System.getProperty("sgvulkanite.vmmerge"));

   private VulkanMod() {
   }

   private static VulkanMod.Backend create() {
      try {
         return (VulkanMod.Backend)Class.forName("mobius.sgvulkanite.compat.vulkanmod.VmSide").getDeclaredConstructor().newInstance();
      } catch (ReflectiveOperationException var1) {
         throw new IllegalStateException("SGVulkanite could not start its VulkanMod side", var1);
      }
   }

   public static CuGDolpDOx device() {
      return VM.device();
   }

   public static CxHGaixtWg target(RenderTarget var0, boolean var1) {
      return VM.target(var0, var1);
   }

   public static CxHGaixtWg texture(int var0, int var1, int var2) {
      return VM.texture(var0, var1, var2);
   }

   public static int[] textureSize(int var0) {
      return VM.textureSize(var0);
   }

   public static void forget(int var0) {
      if (ON) {
         VM.forget(var0);
      }
   }

   public static void settle() {
      if (ON) {
         VM.settle();
      }
   }

   public static boolean timestamps(int var0) {
      return VM.timestamps(var0);
   }

   public static void resetTimestamps(int var0, int var1) {
      VM.resetTimestamps(var0, var1);
   }

   public static void timestamp(int var0) {
      VM.timestamp(var0);
   }

   public static boolean readTimestamps(int var0, int var1, long[] var2) {
      return VM.readTimestamps(var0, var1, var2);
   }

   public static void reloadShaders() {
      if (ON) {
         VM.reloadShaders();
      }
   }

   public static void later(Runnable var0) {
      VM.later(var0);
   }

   public static void endFrame() {
      if (ON) {
         VM.endFrame();
      }
   }

   public static boolean drawMulti(CKcoPstMrd var0, IntBuffer var1, IntBuffer var2) {
      if (var0 instanceof VulkanMod.MultiDraw var3) {
         var3.drawMulti(var1, var2);
         return true;
      } else {
         return false;
      }
   }

   public static void frame() {
      if (ON) {
         VM.frame();
      }
   }

   public static String gpuName() {
      return VM.gpuName();
   }

   public static boolean integrated() {
      return VM.integrated();
   }

   public static int dedicatedMb() {
      return VM.dedicatedMb();
   }

   interface Backend {
      CuGDolpDOx device();

      CxHGaixtWg target(RenderTarget var1, boolean var2);

      CxHGaixtWg texture(int var1, int var2, int var3);

      int[] textureSize(int var1);

      void forget(int var1);

      void settle();

      void reloadShaders();

      void later(Runnable var1);

      void endFrame();

      void frame();

      boolean timestamps(int var1);

      void resetTimestamps(int var1, int var2);

      void timestamp(int var1);

      boolean readTimestamps(int var1, int var2, long[] var3);

      String gpuName();

      boolean integrated();

      int dedicatedMb();
   }

   public interface MultiDraw {
      void drawMulti(IntBuffer var1, IntBuffer var2);
   }
}
