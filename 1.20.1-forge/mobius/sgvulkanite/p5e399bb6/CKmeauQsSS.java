package mobius.sgvulkanite.p5e399bb6;

import com.mojang.blaze3d.platform.Monitor;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Locale;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.Platform;

public final class CKmeauQsSS {
   private static final double fNUIltHiJp = Double.parseDouble(System.getProperty("sgvulkanite.detailppd", "37"));
   private static final int fvCNrTDrAU = Integer.getInteger("sgvulkanite.detailheight", 0);
   private static final int fkRBFDldOY = 1080;
   private static long fXIfKOlATG;
   private static int fDYAUVGHRB = -1;
   private static double scale = 1.0;
   private static String ffUwkhqLpP = "not known yet";
   private static String fNOCCaTVDx = "";

   private CKmeauQsSS() {
   }

   public static double scale(Minecraft var0) {
      long var1 = System.currentTimeMillis();
      int var3 = Math.max(1, var0.m_91268_().m_85442_());
      if (var3 != fDYAUVGHRB || var1 - fXIfKOlATG >= 1000L) {
         fXIfKOlATG = var1;
         fDYAUVGHRB = var3;
         scale = mKCMnBCdHr(var0, var3);
      }

      return scale;
   }

   public static String mpwYfDcdXo() {
      return ffUwkhqLpP;
   }

   private static double mKCMnBCdHr(Minecraft var0, int var1) {
      if (fvCNrTDrAU > 0) {
         ffUwkhqLpP = "at most " + fvCNrTDrAU + " lines (-Dsgvulkanite.detailheight)";
         return Math.min(1.0, (double)fvCNrTDrAU / var1);
      }

      double var2 = Math.min(1.0, 1080.0 / var1);

      try {
         Monitor var4 = var0.m_91268_().m_85450_();
         if (var4 == null) {
            return mLENxOBToX("no screen found", var2, var1);
         }

         long var5 = var4.m_84954_();
         GLFWVidMode var7 = GLFW.glfwGetVideoMode(var5);
         if (var7 == null) {
            return mLENxOBToX("no video mode", var2, var1);
         }

         double var8 = var7.width();
         double var10 = var7.height();
         MemoryStack var14 = MemoryStack.stackPush();

         int var12;
         int var13;
         try {
            IntBuffer var15 = var14.mallocInt(1);
            IntBuffer var16 = var14.mallocInt(1);
            GLFW.glfwGetMonitorPhysicalSize(var5, var15, var16);
            var12 = var15.get(0);
            var13 = var16.get(0);
            if (Platform.get() == Platform.MACOSX) {
               FloatBuffer var17 = var14.mallocFloat(1);
               FloatBuffer var18 = var14.mallocFloat(1);
               GLFW.glfwGetMonitorContentScale(var5, var17, var18);
               var8 *= Math.max(1.0F, var17.get(0));
               var10 *= Math.max(1.0F, var18.get(0));
            }
         } catch (Throwable var25) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var24) {
                  var25.addSuppressed(var24);
               }
            }

            throw var25;
         }

         if (var14 != null) {
            var14.close();
         }

         double var27 = Math.hypot(var12, var13) / 25.4;
         double var28 = Math.hypot(var8, var10) / Math.max(var27, 0.001);
         if (var12 > 0 && var13 > 0 && !(var27 < 7.0) && !(var27 > 120.0) && !(var28 < 40.0) && !(var28 > 800.0)) {
            double var29 = (30.0 + 1.4 * var27) / 2.54;
            double var20 = var28 * var29 * Math.PI / 180.0;
            double var22 = Math.min(1.0, fNUIltHiJp / var20);
            ffUwkhqLpP = String.format(
               Locale.ROOT,
               "%.1f in %dx%d, %.0f ppi, ~%.0f px a degree: detail on %d of %d lines",
               var27,
               (int)var8,
               (int)var10,
               var28,
               var20,
               Math.round(var1 * var22),
               var1
            );
            log();
            return var22;
         } else {
            return mLENxOBToX(String.format(Locale.ROOT, "%s reports %dx%d mm", var4, var12, var13), var2, var1);
         }
      } catch (RuntimeException | LinkageError var26) {
         return mLENxOBToX("screen not readable (" + var26 + ")", var2, var1);
      }
   }

   private static double mLENxOBToX(String var0, double var1, int var3) {
      ffUwkhqLpP = String.format(Locale.ROOT, "%s: detail on %d of %d lines", var0, Math.round(var3 * var1), var3);
      log();
      return var1;
   }

   private static void log() {
      if (!ffUwkhqLpP.equals(fNOCCaTVDx)) {
         fNOCCaTVDx = ffUwkhqLpP;
         SGVulkanite.LOGGER.info("SGVK D0328 {}", ffUwkhqLpP);
      }
   }
}
