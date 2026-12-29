package mobius.seedgen.p3e22e553;

import mobius.seedgen.p53590c83.CtfjBEWdzZ;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;

final class ClRaqLdZVo {
   private static final int fHgDREYHvh = 1024;
   private static final int fptcVzprsf = 1023;
   private static final int fnhJSqkjYE = 16;
   private final BiomeResolver source;
   private final Sampler climate;
   private final long[] keys = new long[1024];
   private final Holder<Biome>[] biomes = new Holder[1024];
   private final boolean fUIfwbbzjC;

   ClRaqLdZVo(BiomeResolver var1, Sampler var2, boolean var3) {
      this.source = var1;
      this.climate = var2;
      this.fUIfwbbzjC = var3;
   }

   boolean mcAxswCWMS() {
      return this.fUIfwbbzjC;
   }

   static boolean mOQTVoDvrz(BiomeSource var0) {
      for (Holder var2 : var0.possibleBiomes()) {
         if (var2.unwrapKey().map(var0x -> !"minecraft".equals(var0x.identifier().getNamespace())).orElse(true)) {
            return true;
         }
      }

      return false;
   }

   Holder<Biome> mwQBWUqfBi(int var1, int var2) {
      int var3 = this.fUIfwbbzjC ? CtfjBEWdzZ.mvXGjXxrMr(var1) : var1 >> 2;
      int var4 = this.fUIfwbbzjC ? CtfjBEWdzZ.mvXGjXxrMr(var2) : var2 >> 2;
      long var5 = (long)var3 << 32 ^ var4 & 4294967295L;
      int var7 = mWTgimzDoO(var5) & 1023;
      Holder var8 = this.biomes[var7];
      if (var8 != null && this.keys[var7] == var5) {
         return var8;
      }

      Holder var9 = this.source.getNoiseBiome(var3, 16, var4);
      this.keys[var7] = var5;
      this.biomes[var7] = var9;
      return var9;
   }

   private static int mWTgimzDoO(long var0) {
      long var2 = var0 * -49064778989728563L;
      var2 ^= var2 >>> 32;
      var2 *= -4265267296055464877L;
      return (int)(var2 ^ var2 >>> 32);
   }
}
