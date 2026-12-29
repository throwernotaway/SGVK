package mobius.seedgen.p3e22e553;

import com.mojang.serialization.MapCodec;
import java.util.SplittableRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;

final class CEqftLYeqU extends BiomeSource {
   static final ThreadLocal<Sampler> FAST = new ThreadLocal<>();
   private static final int fOrqQBGNWn = 64;
   private final BiomeSource real;
   private final AtomicInteger checked = new AtomicInteger();
   private volatile boolean wrong;

   CEqftLYeqU(BiomeSource var1) {
      this.real = var1;
   }

   protected MapCodec<? extends BiomeSource> codec() {
      throw new UnsupportedOperationException("not saved");
   }

   protected Stream<Holder<Biome>> collectPossibleBiomes() {
      return this.real.possibleBiomes().stream();
   }

   public BiomeResolver createResolver(Sampler var1) {
      BiomeResolver var2 = this.real.createResolver(var1);
      Sampler var3 = this.wrong ? null : FAST.get();
      if (var3 == null) {
         return var2;
      }

      BiomeResolver var4 = this.real.createResolver(var3);
      return (var3x, var4x, var5) -> {
         if (this.wrong) {
            return var2.getNoiseBiome(var3x, var4x, var5);
         }

         Holder var6 = var4.getNoiseBiome(var3x, var4x, var5);
         if (this.checked.get() < 64 && this.checked.incrementAndGet() <= 64) {
            Holder var7 = var2.getNoiseBiome(var3x, var4x, var5);
            if (!var7.equals(var6)) {
               this.wrong = true;
               SeedGenCore.LOGGER.warn("SGVK D0032 {} {} {}", new Object[]{var3x, var4x, var5});
               return var7;
            }
         }

         return var6;
      };
   }

   static boolean same(Sampler var0, Sampler var1, long var2, int var4, int var5) {
      SplittableRandom var6 = new SplittableRandom(var2);

      for (int var7 = 0; var7 < 256; var7++) {
         int var8 = var6.nextInt(-8000, 8000);
         int var9 = var6.nextInt(var4 >> 2, (var5 >> 2) + 1);
         int var10 = var6.nextInt(-8000, 8000);
         if (!var0.sample(var8, var9, var10).equals(var1.sample(var8, var9, var10))) {
            return false;
         }
      }

      return true;
   }
}
