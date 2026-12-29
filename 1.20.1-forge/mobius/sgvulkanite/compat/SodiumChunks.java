package mobius.sgvulkanite.compat;

import me.jellysquid.mods.sodium.client.render.SodiumWorldRenderer;

public final class SodiumChunks {
   private SodiumChunks() {
   }

   public static boolean ready(int var0, int var1, int var2) {
      SodiumWorldRenderer var3 = SodiumWorldRenderer.instanceNullable();
      return var3 != null && var3.isSectionReady(var0, var1, var2);
   }

   public static void redraw() {
      SodiumWorldRenderer var0 = SodiumWorldRenderer.instanceNullable();
      if (var0 != null) {
         var0.scheduleTerrainUpdate();
      }
   }
}
