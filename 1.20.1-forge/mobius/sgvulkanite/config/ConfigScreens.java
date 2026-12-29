package mobius.sgvulkanite.config;

import me.jellysquid.mods.sodium.client.gui.SodiumOptionsGUI;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.mixin.CompatMixins;
import mobius.sgvulkanite.mixin.sodium.SodiumOptionsGuiAccess;
import net.minecraft.client.gui.screens.Screen;

public final class ConfigScreens {
   private ConfigScreens() {
   }

   public static Screen create(Screen var0) {
      if (!CompatMixins.on("sodium", "sodium")) {
         return null;
      }

      try {
         return ConfigScreens.Sodium.create(var0);
      } catch (LinkageError | RuntimeException var2) {
         SGVulkanite.LOGGER.warn("SGVK D0095 {}", var2.toString());
         return null;
      }
   }

   private static final class Sodium {
      static Screen create(Screen var0) {
         Screen var1 = open(var0);
         if (var1 instanceof SodiumOptionsGUI var2) {
            SodiumOptionsGuiAccess var3 = (SodiumOptionsGuiAccess)var2;

            for (OptionPage var5 : var3.sgvulkanite$pages()) {
               if (var5.getName().getString().equals("SGVK View")) {
                  var3.sgvulkanite$setCurrentPage(var5);
                  break;
               }
            }
         }

         return var1;
      }

      private static Screen open(Screen var0) {
         try {
            try {
               return (Screen)SodiumOptionsGUI.class.getMethod("createScreen", Screen.class).invoke(null, var0);
            } catch (NoSuchMethodException var2) {
               return (Screen)SodiumOptionsGUI.class.getConstructor(Screen.class).newInstance(var0);
            }
         } catch (ReflectiveOperationException var3) {
            throw new IllegalStateException("Could not open the Sodium video settings", var3);
         }
      }
   }
}
