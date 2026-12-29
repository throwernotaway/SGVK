package mobius.seedgen.pc67daf3f;

import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public record CZmjAVlhRC(double attemptsPerChunk, double chance, CMbyHNvHHS.NeKLDOdVWW noise, BlockState block, TagKey<Block> replaces) {
   static volatile Map<ResourceKey<Biome>, CZmjAVlhRC> byBiome = Map.of();
   private static final double MEASURED = Double.parseDouble(System.getProperty("seedgen.grounddisks", "0.65"));

   public static CZmjAVlhRC of(Holder<Biome> var0) {
      return var0.m_203543_().map(byBiome::get).orElse(null);
   }

   public BlockState at(long var1, int var3, int var4, BlockState var5) {
      if (!var5.m_204336_(this.replaces)) {
         return null;
      }

      for (int var6 = var3 - 4 >> 4; var6 <= var3 + 4 >> 4; var6++) {
         for (int var7 = var4 - 4 >> 4; var7 <= var4 + 4 >> 4; var7++) {
            long var8 = mix(var1 ^ var6 * -7046029254386353131L ^ var7 * -4417276706812531889L ^ 25214903917L);
            double var10 = this.disksIn(var6, var7);
            int var12 = (int)var10 + ((var8 >>> 11) * 1.110223E-16F < var10 - (int)var10 ? 1 : 0);

            for (int var13 = 0; var13 < var12; var13++) {
               long var14 = mix(var8 + var13 * 7146057691288625177L);
               int var16 = (var6 << 4) + (int)(var14 & 15L);
               int var17 = (var7 << 4) + (int)(var14 >>> 4 & 15L);
               int var18 = 1 + (int)(var14 >>> 8 & 3L);
               int var19 = var3 - var16;
               int var20 = var4 - var17;
               if (var19 * var19 + var20 * var20 <= var18 * var18) {
                  return this.block;
               }
            }
         }
      }

      return null;
   }

   private double disksIn(int var1, int var2) {
      double var3 = this.noise == null ? this.attemptsPerChunk : this.noise.count(var1 << 4, var2 << 4);
      return 256.0 * (1.0 - Math.pow(0.99609375, var3)) * this.chance * MEASURED;
   }

   private static long mix(long var0) {
      long var2 = var0 + -7046029254386353131L;
      var2 = (var2 ^ var2 >>> 30) * -4658895280553007687L;
      var2 = (var2 ^ var2 >>> 27) * -7723592293110705685L;
      return var2 ^ var2 >>> 31;
   }
}
