package mobius.sgvulkanite.pe5bbb577;

import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.world.level.biome.Biome;

public final class CuMYLDNvvn implements Cikeqxiaas.NLBNtRNrgp {
   public static final boolean ON = !"false".equals(System.getProperty("sgvulkanite.livetints"));
   private static final long frYDSZVRbX = 1000L;
   private static long ffOWfispBp;
   public static volatile int changes;
   public static volatile int remakes;

   private CuMYLDNvvn() {
   }

   public static void install() {
      Cikeqxiaas.source = new CuMYLDNvvn();
   }

   public static boolean refresh(Cikeqxiaas var0, CtsZTmlPsa var1, long var2) {
      if (ON && var2 - ffOWfispBp >= 1000L) {
         ffOWfispBp = var2;
         if (var1 != null && var1.refreshConstantTints()) {
            changes++;
         }

         boolean var4 = var1 != null && var1.rebakeSwapped();
         if (var4) {
            changes++;
            SGVulkanite.LOGGER.info("SGVK D0097 {}", var1.swappedStates());
         }

         int var5 = var4 ? 2 : var0.mIWsOPeMVC();
         if (var4) {
            ffOWfispBp = var2 - 1000L;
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
      return BiomeColors.f_108789_.m_130045_(var1, var2, var4);
   }

   @Override
   public int foliage(Biome var1, double var2, double var4) {
      return BiomeColors.f_108790_.m_130045_(var1, var2, var4);
   }

   @Override
   public int dryFoliage(Biome var1, double var2, double var4) {
      return BiomeColors.f_108790_.m_130045_(var1, var2, var4);
   }

   @Override
   public int water(Biome var1, double var2, double var4) {
      return BiomeColors.f_108791_.m_130045_(var1, var2, var4);
   }
}
