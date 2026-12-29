package mobius.sgvulkanite.compat;

import com.mojang.blaze3d.systems.RenderSystem;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Util;
import net.minecraft.util.Util.OS;

public final class GlaNotice {
   private static boolean checked;

   private GlaNotice() {
   }

   public static void check() {
      Minecraft var0 = Minecraft.getInstance();
      if (!checked && var0.player != null) {
         checked = true;
         SGVulkaniteConfig var1 = SGVulkanite.config();
         if (!var1.glaNoticed && Util.getPlatform() == OS.OSX && !RenderSystem.getDevice().getDeviceInfo().isZZeroToOne()) {
            var1.glaNoticed = true;
            var1.save();
            MutableComponent var2 = Component.literal(
               "SGVulkanite: OpenGL on this Mac is limited to version 4.1. Installing GLA (modrinth.com/mod/gla) is recommended for a much higher frame rate."
            );
            var0.player.sendSystemMessage(var2);
         }
      }
   }
}
