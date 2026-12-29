package mobius.sgvulkanite.compat;

import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import mobius.sgvulkanite.p75891403.ChIiMGZwtV;
import net.minecraft.Util;
import net.minecraft.Util.OS;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class GlaNotice {
   private static boolean checked;

   private GlaNotice() {
   }

   public static void check() {
      Minecraft var0 = Minecraft.m_91087_();
      if (!checked && var0.f_91074_ != null) {
         checked = true;
         SGVulkaniteConfig var1 = SGVulkanite.config();
         if (!var1.glaNoticed && Util.m_137581_() == OS.OSX && !ChIiMGZwtV.mxzWDLsvdY()) {
            var1.glaNoticed = true;
            var1.save();
            MutableComponent var2 = Component.m_237113_(
               "SGVulkanite: OpenGL on this Mac is limited to version 4.1. Installing GLA (modrinth.com/mod/gla) is recommended for a much higher frame rate."
            );
            var0.f_91074_.m_5661_(var2, false);
         }
      }
   }
}
