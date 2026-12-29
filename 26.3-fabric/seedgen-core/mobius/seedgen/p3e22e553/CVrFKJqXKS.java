package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.HashCommon;
import java.util.Arrays;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.LinearCongruentialGenerator;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeResolver;

final class CVrFKJqXKS {
   private static final int fbviqWHOhB = 256;
   private static final int fKjPegxKRD = 4096;
   private final BiomeResolver source;
   private final BiomeManager vanilla;
   private final long seed;
   private final long[] keys = new long[256];
   private final double[] fqbfPgaRUP = new double[256];
   private final double[] fsuSfBxWFx = new double[256];
   private final double[] floNquRfPy = new double[256];
   private int fhewhpjAUn;
   private boolean off;
   private final boolean fqrVDYPvaK;

   CVrFKJqXKS(BiomeResolver var1, long var2) {
      this(var1, var2, false);
   }

   CVrFKJqXKS(BiomeResolver var1, long var2, boolean var4) {
      this.fqrVDYPvaK = var4;
      this.source = var1;
      this.vanilla = new BiomeManager(var1, var2);
      this.seed = var2;
      Arrays.fill(this.keys, -1L);
   }

   Holder<Biome> getBiome(BlockPos var1) {
      return this.mxJBRKqSCI(var1.getX(), var1.getY(), var1.getZ());
   }

   Holder<Biome> mxJBRKqSCI(int var1, int var2, int var3) {
      if (this.off) {
         return this.vanilla.getBiome(new BlockPos(var1, var2, var3));
      }

      Holder var4 = this.mXVHQlINGu(var1, var2, var3);
      if (this.fhewhpjAUn < 4096) {
         this.fhewhpjAUn++;
         Holder var5 = this.vanilla.getBiome(new BlockPos(var1, var2, var3));
         if (var5 != var4) {
            this.off = true;
            SeedGenCore.LOGGER
               .warn(
                  "SGVK D0019 {} {} {} {} {}",
                  new Object[]{
                     var1,
                     var2,
                     var3,
                     var4.unwrapKey().map(var0 -> var0.identifier().toString()).orElse("?"),
                     var5.unwrapKey().map(var0 -> var0.identifier().toString()).orElse("?")
                  }
               );
            return var5;
         }
      }

      return var4;
   }

   private Holder<Biome> mXVHQlINGu(int var1, int var2, int var3) {
      int var4 = var1 - 2;
      int var5 = var2 - 2;
      int var6 = var3 - 2;
      int var7 = var4 >> 2;
      int var8 = var5 >> 2;
      int var9 = var6 >> 2;
      if (this.fqrVDYPvaK) {
         Holder var10 = this.source.getNoiseBiome(var7, var8, var9);
         boolean var11 = true;

         for (int var12 = 1; var12 < 8 && var11; var12++) {
            var11 = this.source.getNoiseBiome((var12 & 4) == 0 ? var7 : var7 + 1, (var12 & 2) == 0 ? var8 : var8 + 1, (var12 & 1) == 0 ? var9 : var9 + 1)
               == var10;
         }

         if (var11) {
            return var10;
         }
      }

      double var32 = (var4 & 3) / 4.0;
      double var33 = (var5 & 3) / 4.0;
      double var14 = (var6 & 3) / 4.0;
      int var16 = 0;
      double var17 = Double.POSITIVE_INFINITY;

      for (int var19 = 0; var19 < 8; var19++) {
         boolean var20 = (var19 & 4) == 0;
         boolean var21 = (var19 & 2) == 0;
         boolean var22 = (var19 & 1) == 0;
         int var23 = this.mKWHJvtIdj(var20 ? var7 : var7 + 1, var21 ? var8 : var8 + 1, var22 ? var9 : var9 + 1);
         double var24 = var20 ? var32 : var32 - 1.0;
         double var26 = var21 ? var33 : var33 - 1.0;
         double var28 = var22 ? var14 : var14 - 1.0;
         double var30 = Mth.square(var28 + this.floNquRfPy[var23]) + Mth.square(var26 + this.fsuSfBxWFx[var23]) + Mth.square(var24 + this.fqbfPgaRUP[var23]);
         if (var17 > var30) {
            var16 = var19;
            var17 = var30;
         }
      }

      return this.source.getNoiseBiome((var16 & 4) == 0 ? var7 : var7 + 1, (var16 & 2) == 0 ? var8 : var8 + 1, (var16 & 1) == 0 ? var9 : var9 + 1);
   }

   private int mKWHJvtIdj(int var1, int var2, int var3) {
      long var4 = (var1 & 8388607L) << 32 | (var2 & 511L) << 23 | var3 & 8388607L;
      int var6 = (int)(HashCommon.mix(var4) & 255L);
      if (this.keys[var6] != var4) {
         long var7 = LinearCongruentialGenerator.next(this.seed, var1);
         var7 = LinearCongruentialGenerator.next(var7, var2);
         var7 = LinearCongruentialGenerator.next(var7, var3);
         var7 = LinearCongruentialGenerator.next(var7, var1);
         var7 = LinearCongruentialGenerator.next(var7, var2);
         var7 = LinearCongruentialGenerator.next(var7, var3);
         this.fqbfPgaRUP[var6] = mnfWTrzWyr(var7);
         var7 = LinearCongruentialGenerator.next(var7, this.seed);
         this.fsuSfBxWFx[var6] = mnfWTrzWyr(var7);
         var7 = LinearCongruentialGenerator.next(var7, this.seed);
         this.floNquRfPy[var6] = mnfWTrzWyr(var7);
         this.keys[var6] = var4;
      }

      return var6;
   }

   private static double mnfWTrzWyr(long var0) {
      double var2 = Math.floorMod(var0 >> 24, 1024) / 1024.0;
      return (var2 - 0.5) * 0.9;
   }
}
