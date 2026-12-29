package mobius.sgvulkanite.p8d138c6b;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.util.Util;
import net.minecraft.util.Util.OS;

public final class CsuPnYbFJr {
   private static final long faXMxoAhtF = 8192L;
   private static final String fVRcqFqUyt = System.getProperty("sgvulkanite.machalf");
   private static Boolean fmSvwPEEAu;

   private CsuPnYbFJr() {
   }

   public static boolean sodiumExtra() {
      if (fmSvwPEEAu == null) {
         fmSvwPEEAu = false;
         if (Loader.IT.isModLoaded("sodium-extra")) {
            Path var0 = Loader.IT.configDir().resolve("sodium-extra-options.json");

            try (BufferedReader var1 = Files.newBufferedReader(var0)) {
               JsonObject var2 = JsonParser.parseReader(var1).getAsJsonObject().getAsJsonObject("extra_settings");
               fmSvwPEEAu = var2 != null && var2.has("reduce_resolution_on_mac") && var2.get("reduce_resolution_on_mac").getAsBoolean();
            } catch (IOException | RuntimeException var6) {
            }
         }
      }

      return fmSvwPEEAu;
   }

   public static boolean enabled() {
      return Util.getPlatform() == OS.OSX && !sodiumExtra() && (fVRcqFqUyt != null ? Boolean.parseBoolean(fVRcqFqUyt) : SGVulkanite.config().macHalfResolution);
   }

   public static long windowFlags(long var0) {
      if (!enabled()) {
         return var0;
      }

      SGVulkanite.LOGGER.info("SGVulkanite mac resolution: the window is drawn at its own size (half on Retina)");
      return var0 & -8193L;
   }
}
