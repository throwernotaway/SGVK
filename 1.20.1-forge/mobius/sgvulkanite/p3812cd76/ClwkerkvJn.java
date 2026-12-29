package mobius.sgvulkanite.p3812cd76;

import java.util.List;
import java.util.Map.Entry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ClwkerkvJn {
   private static final Logger ftUkoLVIiz = LoggerFactory.getLogger("SGVulkanite");

   private ClwkerkvJn() {
   }

   public static @Nullable String not(ServerLevel var0) {
      if (var0.m_7726_().m_8481_().getClass() != NoiseBasedChunkGenerator.class) {
         return "not the vanilla generator";
      }

      ResourceManager var1 = var0.m_7654_().m_177941_();

      for (String var3 : List.of("worldgen/noise_settings", "worldgen/density_function", "worldgen/noise")) {
         for (Entry var5 : var1.m_214159_(var3, var0x -> var0x.m_135815_().endsWith(".json")).entrySet()) {
            if (!"vanilla".equals(((Resource)var5.getValue()).m_215506_())) {
               return var5.getKey() + " from " + ((Resource)var5.getValue()).m_215506_();
            }
         }
      }

      return null;
   }

   public static boolean is(ServerLevel var0) {
      String var1 = not(var0);
      if (var1 != null) {
         ftUkoLVIiz.info("SGVK D0172 {} {}", var0.m_46472_().m_135782_(), var1);
      }

      return var1 == null;
   }
}
