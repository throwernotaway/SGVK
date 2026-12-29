package mobius.sgvulkanite.p5e399bb6;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.Util;
import net.minecraft.Util.OS;
import org.lwjgl.glfw.GLFW;

public final class CtSpxoIZDu {
   private static final String fPVHAQgynf = System.getProperty("sgvulkanite.machalf");
   private static Boolean fCuBJvJfwt;

   private CtSpxoIZDu() {
   }

   public static boolean sodiumExtra() {
      if (fCuBJvJfwt == null) {
         fCuBJvJfwt = false;
         if (Loader.IT.isModLoaded("sodium-extra")) {
            Path var0 = Loader.IT.configDir().resolve("sodium-extra-options.json");

            try (BufferedReader var1 = Files.newBufferedReader(var0)) {
               JsonObject var2 = JsonParser.parseReader(var1).getAsJsonObject().getAsJsonObject("extra_settings");
               fCuBJvJfwt = var2 != null && var2.has("reduce_resolution_on_mac") && var2.get("reduce_resolution_on_mac").getAsBoolean();
            } catch (IOException | RuntimeException var6) {
            }
         }
      }

      return fCuBJvJfwt;
   }

   public static boolean enabled() {
      return Util.m_137581_() == OS.OSX && !sodiumExtra() && (fPVHAQgynf != null ? Boolean.parseBoolean(fPVHAQgynf) : SGVulkanite.config().macHalfResolution);
   }

   public static void hint() {
      if (enabled()) {
         GLFW.glfwWindowHint(143361, 0);
      }
   }

   public static void log(int var0, int var1, int var2, int var3) {
      SGVulkanite.LOGGER.info("SGVK D0327 {} {} {} {} {}", new Object[]{var0, var1, var2, var3, enabled() ? "half on Retina" : "full resolution"});
   }
}
