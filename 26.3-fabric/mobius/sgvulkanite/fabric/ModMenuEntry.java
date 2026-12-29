package mobius.sgvulkanite.fabric;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import mobius.sgvulkanite.config.ConfigScreens;

public final class ModMenuEntry implements ModMenuApi {
   public ConfigScreenFactory<?> getModConfigScreenFactory() {
      return ConfigScreens::create;
   }
}
