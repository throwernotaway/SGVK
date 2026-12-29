package mobius.sgvulkanite.compat;

import com.google.common.collect.UnmodifiableIterator;
import net.caffeinemc.mods.sodium.client.config.ConfigManager;
import net.caffeinemc.mods.sodium.client.config.structure.ModOptions;
import net.caffeinemc.mods.sodium.client.config.structure.OptionPage;
import net.caffeinemc.mods.sodium.client.config.structure.Page;
import net.caffeinemc.mods.sodium.client.gui.VideoSettingsScreen;
import net.minecraft.client.gui.screens.Screen;

public final class SodiumScreens {
   private SodiumScreens() {
   }

   public static Screen videoSettings(Screen var0) {
      for (ModOptions var2 : ConfigManager.CONFIG.getModOptions()) {
         if ("SeedGen Vulkanite".equals(var2.name())) {
            UnmodifiableIterator var3 = var2.pages().iterator();

            while (var3.hasNext()) {
               Page var4 = (Page)var3.next();
               if (var4 instanceof OptionPage var5) {
                  return VideoSettingsScreen.createScreen(var0, var5);
               }
            }
         }
      }

      return VideoSettingsScreen.createScreen(var0);
   }
}
