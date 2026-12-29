package mobius.seedgen.p3e22e553;

import mobius.seedgen.p53590c83.CsHtdNXnNq;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;

public enum CoozFopbDf {
   WASTES(0.0, 0.0, 0.0),
   SOUL_SAND_VALLEY(0.0, -0.5, 0.0),
   CRIMSON_FOREST(0.4, 0.0, 0.0),
   WARPED_FOREST(0.0, 0.5, 0.375),
   BASALT_DELTAS(-0.5, 0.0, 0.175);

   private final double temperature;
   private final double humidity;
   private final double offsetSquared;
   private static final CoozFopbDf[] ALL = values();

   CoozFopbDf(double nullxx, double nullxxx, double nullxxxx) {
      this.temperature = nullxx;
      this.humidity = nullxxx;
      this.offsetSquared = nullxxxx * nullxxxx;
   }

   static CoozFopbDf of(Holder<Biome> var0) {
      if (var0.is(Biomes.NETHER_WASTES)) {
         return WASTES;
      } else if (var0.is(Biomes.SOUL_SAND_VALLEY)) {
         return SOUL_SAND_VALLEY;
      } else if (var0.is(Biomes.CRIMSON_FOREST)) {
         return CRIMSON_FOREST;
      } else if (var0.is(Biomes.WARPED_FOREST)) {
         return WARPED_FOREST;
      } else {
         return var0.is(Biomes.BASALT_DELTAS) ? BASALT_DELTAS : null;
      }
   }

   public static CoozFopbDf at(CsHtdNXnNq var0, int var1, int var2) {
      double var3 = var0.mHWyVETJwK(var1, var2);
      double var5 = var0.mvqiRDLHpA(var1, var2);
      CoozFopbDf var7 = WASTES;
      double var8 = Double.MAX_VALUE;

      for (CoozFopbDf var13 : ALL) {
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
