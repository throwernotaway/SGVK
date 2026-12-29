package mobius.sgvulkanite.p8d138c6b;

import com.mojang.blaze3d.platform.Monitor;
import java.util.Locale;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.client.Minecraft;
import org.lwjgl.sdl.SDLVideo;
import org.lwjgl.sdl.SDL_DisplayMode;
import org.lwjgl.system.Platform;

public final class CQVjfwLfYK {
   private static final double fBcrTLiuiH = Double.parseDouble(System.getProperty("sgvulkanite.detailppd", "37"));
   private static final int fbvNmjBbbH = Integer.getInteger("sgvulkanite.detailheight", 0);
   private static final int fPMNYRhJJt = 1080;
   private static long fgMAdXKUdy;
   private static int fGHKzwACkM = -1;
   private static double scale = 1.0;
   private static String fCdXHbbKIy = "not known yet";
   private static String fJisgFZxDh = "";

   private CQVjfwLfYK() {
   }

   public static double scale(Minecraft var0) {
      long var1 = System.currentTimeMillis();
      int var3 = Math.max(1, var0.getWindow().getHeight());
      if (var3 != fGHKzwACkM || var1 - fgMAdXKUdy >= 1000L) {
         fgMAdXKUdy = var1;
         fGHKzwACkM = var3;
         scale = mJtaNParIg(var0, var3);
      }

      return scale;
   }

   public static String mlTbxDfKMi() {
      return fCdXHbbKIy;
   }

   private static double mJtaNParIg(Minecraft var0, int var1) {
      if (fbvNmjBbbH > 0) {
         fCdXHbbKIy = "at most " + fbvNmjBbbH + " lines (-Dsgvulkanite.detailheight)";
         return Math.min(1.0, (double)fbvNmjBbbH / var1);
      }

      double var2 = Math.min(1.0, 1080.0 / var1);

      try {
         Monitor var4 = var0.getWindow().findBestMonitor();
         if (var4 == null) {
            return mDuHATNALY("no screen found", var2, var1);
         } else {
            SDL_DisplayMode var5 = SDLVideo.SDL_GetCurrentDisplayMode(var4.id());
            if (var5 == null) {
               return mDuHATNALY("no video mode", var2, var1);
            } else {
               double var6 = Math.max(1.0F, var5.pixel_density());
               double var8 = var5.w() * var6;
               double var10 = var5.h() * var6;
               boolean var12 = Platform.get() == Platform.MACOSX;
               double var13 = var12 ? 110.0 * var6 : 96.0 * Math.max(1.0F, SDLVideo.SDL_GetDisplayContentScale(var4.id()));
               double var15 = Math.hypot(var8, var10) / var13;
               if (!(var15 < 7.0) && !(var15 > 120.0)) {
                  double var17 = (30.0 + 1.4 * var15) / 2.54;
                  double var19 = var13 * var17 * Math.PI / 180.0;
                  double var21 = Math.min(1.0, fBcrTLiuiH / var19);
                  fCdXHbbKIy = String.format(
                     Locale.ROOT,
                     "%.1f in %dx%d, %.0f ppi, ~%.0f px a degree: detail on %d of %d lines",
                     var15,
                     (int)var8,
                     (int)var10,
                     var13,
                     var19,
                     Math.round(var1 * var21),
                     var1
                  );
                  log();
                  return var21;
               } else {
                  return mDuHATNALY(String.format(Locale.ROOT, "%s at %dx%d", var4.name(), (int)var8, (int)var10), var2, var1);
               }
            }
         }
      } catch (RuntimeException | LinkageError var23) {
         return mDuHATNALY("screen not readable (" + var23 + ")", var2, var1);
      }
   }

   private static double mDuHATNALY(String var0, double var1, int var3) {
      fCdXHbbKIy = String.format(Locale.ROOT, "%s: detail on %d of %d lines", var0, Math.round(var3 * var1), var3);
      log();
      return var1;
   }

   private static void log() {
      if (!fCdXHbbKIy.equals(fJisgFZxDh)) {
         fJisgFZxDh = fCdXHbbKIy;
         SGVulkanite.LOGGER.info("SGVK D0331 {}", fCdXHbbKIy);
      }
   }
}
