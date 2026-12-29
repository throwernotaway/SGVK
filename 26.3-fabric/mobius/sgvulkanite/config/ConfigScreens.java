package mobius.sgvulkanite.config;

import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.SodiumScreens;
import mobius.sgvulkanite.mixin.CompatMixins;
import net.minecraft.client.gui.screens.Screen;

public final class ConfigScreens {
   private ConfigScreens() {
   }

   public static Screen create(Screen var0) {
      if (!CompatMixins.on("sodium", "sodium")) {
         return null;
      }

      try {
         return SodiumScreens.videoSettings(var0);
      } catch (LinkageError | RuntimeException var2) {
         SGVulkanite.LOGGER.warn("SGVK D0111 {}", var2.toString());
         return null;
      }
   }
}
