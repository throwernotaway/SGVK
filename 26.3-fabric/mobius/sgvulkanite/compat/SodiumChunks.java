package mobius.sgvulkanite.compat;

import net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer;

public final class SodiumChunks {
   private SodiumChunks() {
   }

   public static boolean ready(int var0, int var1, int var2) {
      SodiumWorldRenderer var3 = SodiumWorldRenderer.instanceNullable();
      return var3 != null && var3.isSectionReady(var0, var1, var2);
   }
}
