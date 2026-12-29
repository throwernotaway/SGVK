package mobius.sgvulkanite.config;

import com.mojang.blaze3d.platform.Window;
import java.util.Locale;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.net.Replay;
import mobius.sgvulkanite.p3812cd76.CfGfVpCgaH;
import mobius.sgvulkanite.p5e399bb6.CGJsDBSdzE;
import mobius.sgvulkanite.p5e399bb6.CKmeauQsSS;
import net.minecraft.Util;
import net.minecraft.Util.OS;
import net.minecraft.client.Minecraft;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.MinecraftServer;

public final class ConfigValues {
   public static volatile boolean cavesHint;
   public static final int[] DISTANCES = new int[]{64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536, 131072, 0};
   public static final float[] QUALITY = new float[]{12.0F, 8.0F, 6.0F, 4.0F, 3.0F, 2.0F, 1.5F, 1.0F};
   public static final String[] QUALITY_NAMES = new String[]{"Lowest", "Low", "Medium", "Balanced", "High", "Very high", "Ultra", "1:1 pixels"};
   public static final float[] BLOCK_MODELS = new float[]{-1.0F, 12.0F, 6.0F, 3.0F, 0.0F};
   public static final String[] BLOCK_MODEL_NAMES = new String[]{"Off", "Low", "Medium", "High", "Full"};
   public static final int[] CURVATURE = new int[]{
      -20000, -6371, -2000, -1000, -500, -200, -100, -50, -20, -10, -5, -2, -1, 0, 1, 2, 5, 10, 20, 50, 100, 200, 500, 1000, 2000, 6371, 20000
   };
   public static final int CURVATURE_OFF = 13;

   public static boolean realGenUsable() {
      Minecraft var0 = Minecraft.m_91087_();
      return var0.f_91073_ == null || Replay.local(var0) != null;
   }

   static MinecraftServer featureOrderServer() {
      Minecraft var0 = Minecraft.m_91087_();
      IntegratedServer var1 = var0.m_91092_();
      return var1 != null && !Multiplayer.hidden(var1) ? var1 : null;
   }

   static boolean featureOrder() {
      MinecraftServer var0 = featureOrderServer();
      if (var0 != null) {
         return CfGfVpCgaH.enabled(var0);
      } else {
         return Minecraft.m_91087_().f_91073_ != null ? CfGfVpCgaH.mFcYuVjkdg() : SGVulkanite.config().fixedFeatureOrder;
      }
   }

   static void setFeatureOrder(boolean var0) {
      SGVulkaniteConfig var1 = SGVulkanite.config();
      if (var0 && !featureOrder() && !var1.caves) {
         cavesHint = true;
      }

      var1.fixedFeatureOrder = var0;
      MinecraftServer var2 = featureOrderServer();
      if (var2 != null && var0 != CfGfVpCgaH.enabled(var2)) {
         var2.execute(() -> CfGfVpCgaH.mWkFzDlGgK(var2, var0));
         SGVulkanite.rebuild();
      }
   }

   private ConfigValues() {
   }

   public static String qualityLabel(int var0) {
      float var1 = QUALITY[var0];
      return QUALITY_NAMES[var0]
         + (var0 == QUALITY.length - 1 ? "" : (var1 == Math.round(var1) ? " (" + (int)var1 + " px)" : String.format(Locale.ROOT, " (%.1f px)", var1)));
   }

   public static String shortDistanceLabel(int var0) {
      if (var0 == 0) {
         return "Border";
      } else {
         return var0 >= 1024 ? var0 / 1024 + "k ch" : var0 + " ch";
      }
   }

   public static String distanceLabel(int var0) {
      return var0 == 0 ? "World border" : String.format(Locale.ROOT, "%,d chunks", var0);
   }

   public static int indexOf(int[] var0, int var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (var0[var2] == var1) {
            return var2;
         }
      }

      return var0.length - 1;
   }

   public static String curvatureLabel(int var0) {
      if (var0 < 0) {
         return "Bowl " + curvatureLabel(-var0);
      } else {
         return var0 == 0 ? "Off" : (var0 == 6371 ? "Earth" : String.format(Locale.ROOT, "%,d km", var0));
      }
   }

   public static int nearest(int[] var0, int var1) {
      int var2 = 0;

      for (int var3 = 1; var3 < var0.length; var3++) {
         if (Math.abs(var0[var3] - var1) < Math.abs(var0[var2] - var1)) {
            var2 = var3;
         }
      }

      return var2;
   }

   public static int nearest(float[] var0, float var1) {
      int var2 = 0;

      for (int var3 = 1; var3 < var0.length; var3++) {
         if (Math.abs(var0[var3] - var1) < Math.abs(var0[var2] - var1)) {
            var2 = var3;
         }
      }

      return var2;
   }

   public static Component gpuGenerationName(SGVulkaniteConfig.GpuGeneration var0) {
      return var0 == SGVulkaniteConfig.GpuGeneration.AUTO
         ? Component.m_237110_(
            "sgvulkanite.gpu_generation.auto",
            new Object[]{Component.m_237115_(SGVulkaniteConfig.autoGpuGeneration() ? "sgvulkanite.gpu_generation.on" : "sgvulkanite.gpu_generation.off")}
         )
         : Component.m_237115_("sgvulkanite.gpu_generation." + var0.name().toLowerCase(Locale.ROOT));
   }

   public static boolean autoHalfSize() {
      Window var0 = Minecraft.m_91087_().m_91268_();
      return Util.m_137581_() == OS.OSX && var0.m_85441_() <= var0.m_85443_() ? false : CGJsDBSdzE.mzBjbvJROZ() || CKmeauQsSS.scale(Minecraft.m_91087_()) < 0.6;
   }

   public static Component lodResolutionLabel(SGVulkaniteConfig.LodResolution var0) {
      MutableComponent var1 = Component.m_237115_("sgvulkanite.lod_resolution." + var0.name().toLowerCase(Locale.ROOT));
      return var0 != SGVulkaniteConfig.LodResolution.AUTO
         ? var1
         : Component.m_237110_(
            "sgvulkanite.lod_resolution.auto_is",
            new Object[]{var1, Component.m_237115_(autoHalfSize() ? "sgvulkanite.lod_resolution.half" : "sgvulkanite.lod_resolution.full")}
         );
   }
}
