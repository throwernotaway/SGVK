package mobius.sgvulkanite.p9defe60e;

import java.util.List;
import java.util.Map.Entry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CIGlGPfdHG {
   private static final Logger fyNFHpbDIq = LoggerFactory.getLogger("SGVulkanite");

   private CIGlGPfdHG() {
   }

   public static @Nullable String not(ServerLevel var0) {
      if (var0.getChunkSource().getGenerator().getClass() != NoiseBasedChunkGenerator.class) {
         return "not the vanilla generator";
      }

      ResourceManager var1 = var0.getServer().getResourceManager();

      for (String var3 : List.of("worldgen/noise_settings", "worldgen/density_function", "worldgen/noise")) {
         for (Entry var5 : var1.listResources(var3, var0x -> var0x.getPath().endsWith(".json")).entrySet()) {
            if (!"vanilla".equals(((Resource)var5.getValue()).sourcePackId())) {
               return var5.getKey() + " from " + ((Resource)var5.getValue()).sourcePackId();
            }
         }
      }

      return null;
   }

   public static boolean is(ServerLevel var0) {
      String var1 = not(var0);
      if (var1 != null) {
         fyNFHpbDIq.info("SGVK D0178 {} {}", var0.dimension().identifier(), var1);
      }

      return var1 == null;
   }
}
