package mobius.sgvulkanite.compat.deeptime;

import java.lang.reflect.Method;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p9b923859.CPxCaHxYRh;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;

public final class DeeptimeCompat {
   private DeeptimeCompat() {
   }

   public static int worldReady(ServerLevel var0) {
      boolean var1 = var0 != null
         && Loader.IT.isModLoaded("deeptime")
         && var0.getChunkSource().getGenerator() instanceof NoiseBasedChunkGenerator var2
         && var2.generatorSettings().unwrapKey().map(var0x -> var0x.identifier().getNamespace().equals("deeptime")).orElse(false)
         && !Boolean.getBoolean("sgvulkanite.deeptimeexact");
      if (!var1) {
         return -1;
      }

      int var4 = coarseToFine() ? Integer.getInteger("sgvulkanite.deeptimebasins", 10) : CPxCaHxYRh.foPtRrITXc;
      SGVulkanite.LOGGER.info("SGVK D0090 {}", 1 << var4 - 1);
      return var4;
   }

   private static boolean coarseToFine() {
      try {
         Class var0 = Class.forName("mobius.deeptime.worldgen.macro.RiverNetwork", false, DeeptimeCompat.class.getClassLoader());

         for (Method var4 : var0.getDeclaredMethods()) {
            if (var4.getName().equals("reachCheck")) {
               return true;
            }
         }
      } catch (ClassNotFoundException | LinkageError var5) {
      }

      return false;
   }
}
