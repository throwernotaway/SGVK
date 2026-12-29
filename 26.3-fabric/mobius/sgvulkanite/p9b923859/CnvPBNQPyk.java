package mobius.sgvulkanite.p9b923859;

import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.world.level.biome.Biome;

public final class CnvPBNQPyk implements CvxQqsAFwj.NahhSpTVYC {
   public static final boolean ON = !"false".equals(System.getProperty("sgvulkanite.livetints"));
   private static final long fcWtsiyQBN = 1000L;
   private static long fABTeLQUct;
   public static volatile int changes;
   public static volatile int remakes;

   private CnvPBNQPyk() {
   }

   public static void install() {
      CvxQqsAFwj.source = new CnvPBNQPyk();
   }

   public static boolean refresh(CvxQqsAFwj var0, CNFwdzIlkO var1, long var2) {
      if (ON && var2 - fABTeLQUct >= 1000L) {
         fABTeLQUct = var2;
         if (var1 != null && var1.refreshConstantTints()) {
            changes++;
         }

         boolean var4 = var1 != null && var1.rebakeSwapped();
         if (var4) {
            changes++;
            SGVulkanite.LOGGER.info("SGVK D0114 {}", var1.swappedStates());
         }

         int var5 = var4 ? 2 : var0.mRDRmyaSrP();
         if (var4) {
            fABTeLQUct = var2 - 1000L;
         }

         if (var5 != 0) {
            changes++;
         }

         if (var5 == 2 && var4) {
            remakes++;
            return true;
         } else if (var5 == 2) {
            remakes++;
            SGVulkanite.LOGGER.info("SGVulkanite: Biome colors split apart (live tints), every LOD remade.");
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public int grass(Biome var1, double var2, double var4) {
      return BiomeColors.GRASS_COLOR_RESOLVER.getColor(var1, var2, var4);
   }

   @Override
   public int foliage(Biome var1, double var2, double var4) {
      return BiomeColors.FOLIAGE_COLOR_RESOLVER.getColor(var1, var2, var4);
   }

   @Override
   public int dryFoliage(Biome var1, double var2, double var4) {
      return BiomeColors.DRY_FOLIAGE_COLOR_RESOLVER.getColor(var1, var2, var4);
   }

   @Override
   public int water(Biome var1, double var2, double var4) {
      return BiomeColors.WATER_COLOR_RESOLVER.getColor(var1, var2, var4);
   }
}
