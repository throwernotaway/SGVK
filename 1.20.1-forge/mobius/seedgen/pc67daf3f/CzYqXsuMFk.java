package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.HashCommon;
import java.util.Arrays;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.LinearCongruentialGenerator;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeManager.NoiseBiomeSource;

final class CzYqXsuMFk {
   private static final int fhWutBnKdL = 256;
   private static final int fpMDKqpwwh = 4096;
   private final NoiseBiomeSource source;
   private final BiomeManager vanilla;
   private final long seed;
   private final long[] keys = new long[256];
   private final double[] fCvJtkESIA = new double[256];
   private final double[] foqUlfYZcs = new double[256];
   private final double[] fXEwiqDdGQ = new double[256];
   private int fWqbIqNkkR;
   private boolean off;
   private final boolean fTOytLfdSW;

   CzYqXsuMFk(NoiseBiomeSource var1, long var2) {
      this(var1, var2, false);
   }

   CzYqXsuMFk(NoiseBiomeSource var1, long var2, boolean var4) {
      this.fTOytLfdSW = var4;
      this.source = var1;
      this.vanilla = new BiomeManager(var1, var2);
      this.seed = var2;
      Arrays.fill(this.keys, -1L);
   }

   Holder<Biome> getBiome(BlockPos var1) {
      return this.mSSOnmlUql(var1.m_123341_(), var1.m_123342_(), var1.m_123343_());
   }

   Holder<Biome> mSSOnmlUql(int var1, int var2, int var3) {
      if (this.off) {
         return this.vanilla.m_204214_(new BlockPos(var1, var2, var3));
      }

      Holder var4 = this.mWusowWQFs(var1, var2, var3);
      if (this.fWqbIqNkkR < 4096) {
         this.fWqbIqNkkR++;
         Holder var5 = this.vanilla.m_204214_(new BlockPos(var1, var2, var3));
         if (var5 != var4) {
            this.off = true;
            SeedGenCore.LOGGER
               .warn(
                  "SGVK D0018 {} {} {} {} {}",
                  new Object[]{
                     var1,
                     var2,
                     var3,
                     var4.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("?"),
                     var5.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("?")
                  }
               );
            return var5;
         }
      }

      return var4;
   }

   private Holder<Biome> mWusowWQFs(int var1, int var2, int var3) {
      int var4 = var1 - 2;
      int var5 = var2 - 2;
      int var6 = var3 - 2;
      int var7 = var4 >> 2;
      int var8 = var5 >> 2;
      int var9 = var6 >> 2;
      if (this.fTOytLfdSW) {
         Holder var10 = this.source.m_203495_(var7, var8, var9);
         boolean var11 = true;

         for (int var12 = 1; var12 < 8 && var11; var12++) {
            var11 = this.source.m_203495_((var12 & 4) == 0 ? var7 : var7 + 1, (var12 & 2) == 0 ? var8 : var8 + 1, (var12 & 1) == 0 ? var9 : var9 + 1) == var10;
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
         int var23 = this.mWCFkwadhb(var20 ? var7 : var7 + 1, var21 ? var8 : var8 + 1, var22 ? var9 : var9 + 1);
         double var24 = var20 ? var32 : var32 - 1.0;
         double var26 = var21 ? var33 : var33 - 1.0;
         double var28 = var22 ? var14 : var14 - 1.0;
         double var30 = Mth.m_144952_(var28 + this.fXEwiqDdGQ[var23])
            + Mth.m_144952_(var26 + this.foqUlfYZcs[var23])
            + Mth.m_144952_(var24 + this.fCvJtkESIA[var23]);
         if (var17 > var30) {
            var16 = var19;
            var17 = var30;
         }
      }

      return this.source.m_203495_((var16 & 4) == 0 ? var7 : var7 + 1, (var16 & 2) == 0 ? var8 : var8 + 1, (var16 & 1) == 0 ? var9 : var9 + 1);
   }

   private int mWCFkwadhb(int var1, int var2, int var3) {
      long var4 = (var1 & 8388607L) << 32 | (var2 & 511L) << 23 | var3 & 8388607L;
      int var6 = (int)(HashCommon.mix(var4) & 255L);
      if (this.keys[var6] != var4) {
         long var7 = LinearCongruentialGenerator.m_13972_(this.seed, var1);
         var7 = LinearCongruentialGenerator.m_13972_(var7, var2);
         var7 = LinearCongruentialGenerator.m_13972_(var7, var3);
         var7 = LinearCongruentialGenerator.m_13972_(var7, var1);
         var7 = LinearCongruentialGenerator.m_13972_(var7, var2);
         var7 = LinearCongruentialGenerator.m_13972_(var7, var3);
         this.fCvJtkESIA[var6] = mycDoEtMen(var7);
         var7 = LinearCongruentialGenerator.m_13972_(var7, this.seed);
         this.foqUlfYZcs[var6] = mycDoEtMen(var7);
         var7 = LinearCongruentialGenerator.m_13972_(var7, this.seed);
         this.fXEwiqDdGQ[var6] = mycDoEtMen(var7);
         this.keys[var6] = var4;
      }

      return var6;
   }

   private static double mycDoEtMen(long var0) {
      double var2 = Math.floorMod(var0 >> 24, 1024) / 1024.0;
      return (var2 - 0.5) * 0.9;
   }
}
