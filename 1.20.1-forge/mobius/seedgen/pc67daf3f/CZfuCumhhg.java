package mobius.seedgen.pc67daf3f;

import mobius.seedgen.p548468a6.CHGMGBDNqn;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;

public enum CZfuCumhhg {
   WASTES(0.0, 0.0, 0.0),
   SOUL_SAND_VALLEY(0.0, -0.5, 0.0),
   CRIMSON_FOREST(0.4, 0.0, 0.0),
   WARPED_FOREST(0.0, 0.5, 0.375),
   BASALT_DELTAS(-0.5, 0.0, 0.175);

   private final double temperature;
   private final double humidity;
   private final double offsetSquared;
   private static final CZfuCumhhg[] ALL = values();

   CZfuCumhhg(double var3, double var5, double var7) {
      this.temperature = var3;
      this.humidity = var5;
      this.offsetSquared = var7 * var7;
   }

   static CZfuCumhhg of(Holder<Biome> var0) {
      if (var0.m_203565_(Biomes.f_48209_)) {
         return WASTES;
      } else if (var0.m_203565_(Biomes.f_48199_)) {
         return SOUL_SAND_VALLEY;
      } else if (var0.m_203565_(Biomes.f_48200_)) {
         return CRIMSON_FOREST;
      } else if (var0.m_203565_(Biomes.f_48201_)) {
         return WARPED_FOREST;
      } else {
         return var0.m_203565_(Biomes.f_48175_) ? BASALT_DELTAS : null;
      }
   }

   public static CZfuCumhhg at(CHGMGBDNqn var0, int var1, int var2) {
      double var3 = var0.mWWAxZrkmV(var1, var2);
      double var5 = var0.mzkzNMlhAM(var1, var2);
      CZfuCumhhg var7 = WASTES;
      double var8 = Double.MAX_VALUE;

      for (CZfuCumhhg var13 : ALL) {
         double var14 = var3 - var13.temperature;
         double var16 = var5 - var13.humidity;
         double var18 = var14 * var14 + var16 * var16 + var13.offsetSquared;
         if (var18 < var8) {
            var8 = var18;
            var7 = var13;
         }
      }

      return var7;
   }
}
