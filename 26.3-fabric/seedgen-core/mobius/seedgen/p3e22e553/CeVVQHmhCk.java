package mobius.seedgen.p3e22e553;

import java.util.ArrayList;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.synth.Noise;

public final class CeVVQHmhCk {
   public static final boolean fLHPZNhgJn = !"false".equalsIgnoreCase(System.getProperty("seedgen.frozenOceanIce", "true"));
   private static final double fmjsnCvKyp = 1.28;
   private static final double fpiCqTXTxr = 1.17;
   private static final double frxsByToNt = 1.5;
   private static final double fkNEnqhZjQ = 8.25;
   private static final double foBIrxwxQE = 15.0;
   private static final double fMLItdsgoV = 1.8;
   private static final BlockState fXOijBTHNB = Blocks.PACKED_ICE.defaultBlockState();
   private static final BlockState flOuVkYjPU = Blocks.SNOW_BLOCK.defaultBlockState();
   private final Noise fbJuEvpOTm;
   private final Noise fxErbIqZwT;
   private final Noise fGSSBYsFaJ;
   private final PositionalRandomFactory fIzOLVJYJm;
   private final int fKJsGdIkso;

   private CeVVQHmhCk(Noise var1, Noise var2, Noise var3, PositionalRandomFactory var4, int var5) {
      this.fbJuEvpOTm = var1;
      this.fxErbIqZwT = var2;
      this.fGSSBYsFaJ = var3;
      this.fIzOLVJYJm = var4;
      this.fKJsGdIkso = var5;
   }

   public static CeVVQHmhCk read(RandomState var0, NoiseGeneratorSettings var1, long var2) {
      try {
         return new CeVVQHmhCk(
            var0.getOrCreateNoise(Noises.ICEBERG_SURFACE),
            var0.getOrCreateNoise(Noises.ICEBERG_PILLAR),
            var0.getOrCreateNoise(Noises.ICEBERG_PILLAR_ROOF),
            var1.getRandomSource().newInstance(var2).forkPositional(),
            var1.seaLevel()
         );
      } catch (LinkageError | RuntimeException var5) {
         return null;
      }
   }

   public static boolean mrmboDZEBM(Holder<Biome> var0) {
      return var0.is(Biomes.FROZEN_OCEAN) || var0.is(Biomes.DEEP_FROZEN_OCEAN);
   }

   public void mAKQgChfeE(int var1, int var2, int var3, int var4, Holder<Biome> var5, MutableBlockPos var6, CeVVQHmhCk.NVtATuSYep var7) {
      var7.clear();
      double var8 = Math.min(Math.abs(this.fbJuEvpOTm.get(var1, 0.0, var2) * 8.25), this.fxErbIqZwT.get(var1 * 1.28, 0.0, var2 * 1.28) * 15.0F);
      if (!(var8 <= 1.8)) {
         double var10 = Math.abs(this.fGSSBYsFaJ.get(var1 * 1.17, 0.0, var2 * 1.17) * 1.5);
         double var12 = Math.min(var8 * var8 * 1.2, Math.ceil(var10 * 40.0) + 14.0);
         if (((Biome)var5.value()).shouldMeltFrozenOceanIcebergSlightly(var6.set(var1, this.fKJsGdIkso, var2), this.fKJsGdIkso)) {
            var12 -= 2.0;
         }

         double var14;
         if (var12 > 2.0) {
            var14 = this.fKJsGdIkso - var12 - 7.0;
            var12 += this.fKJsGdIkso;
         } else {
            var12 = 0.0;
            var14 = 0.0;
         }

         double var16 = var12;
         RandomSource var18 = this.fIzOLVJYJm.at(var1, 0, var2);
         int var19 = 2 + var18.nextInt(4);
         int var20 = this.fKJsGdIkso + 18 + var18.nextInt(10);
         int var21 = 0;
         int var22 = Math.max(var3, (int)var12 + 1);
         int var23 = Integer.MIN_VALUE;
         int var24 = Integer.MIN_VALUE;

         for (int var25 = var22; var25 >= var4; var25--) {
            boolean var26 = var25 > this.fKJsGdIkso;
            boolean var27 = var25 <= this.fKJsGdIkso && var25 > var3;
            boolean var28 = var26 && var25 < (int)var16 && var18.nextDouble() > 0.01
               || var27 && var25 > (int)var14 && var25 < this.fKJsGdIkso && var14 != 0.0 && var18.nextDouble() > 0.15;
            if (var28) {
               if (var21 <= var19 && var25 > var20) {
                  var21++;
                  var7.fVzlpvQZpt = Math.min(var7.fVzlpvQZpt, var25);
               }

               var7.top = Math.max(var7.top, var25);
               if (var23 == Integer.MIN_VALUE) {
                  var24 = var25 + 1;
                  var23 = var25;
               } else if (var25 == var23 - 1) {
                  var23 = var25;
               } else {
                  var23 = mMjbuFzoZq(var7, var23, var24, var25);
                  var24 = var25 + 1;
               }
            }
         }

         if (var23 != Integer.MIN_VALUE) {
            mMjbuFzoZq(var7, var23, var24, Integer.MIN_VALUE);
         }

         msJKoubtEU(var7);
      }
   }

   public CmcpKDhWuF.NoMJdZqMJx mkizYVZJpb(int var1, int var2, int var3, int var4, Holder<Biome> var5, MutableBlockPos var6, CeVVQHmhCk.NVtATuSYep var7) {
      this.mAKQgChfeE(var1, var2, var3, var3, var5, var6, var7);
      if (var7.mDVAESmCXs()) {
         return null;
      }

      ArrayList var8 = new ArrayList(var7.fHmTXgeqtY);

      for (byte var9 = 0; var9 + 1 < var7.fHmTXgeqtY; var9 += 2) {
         int var10 = var7.fyVDgjnWfr[var9];
         int var11 = var7.fyVDgjnWfr[var9 + 1];
         int var12 = Math.max(var10, Math.min(var11, var7.fVzlpvQZpt));
         if (var12 > var10) {
            var8.add(new CmcpKDhWuF.NKsQsAJLgZ(var10 - var4, var12 - var4, fXOijBTHNB));
         }

         if (var11 > var12) {
            var8.add(new CmcpKDhWuF.NKsQsAJLgZ(var12 - var4, var11 - var4, flOuVkYjPU));
         }
      }

      return var8.isEmpty() ? null : new CmcpKDhWuF.NoMJdZqMJx(var8.toArray(new CmcpKDhWuF.NKsQsAJLgZ[0]), var7.top + 1 - var4);
   }

   private static int mMjbuFzoZq(CeVVQHmhCk.NVtATuSYep var0, int var1, int var2, int var3) {
      if (var0.fHmTXgeqtY + 2 <= var0.fyVDgjnWfr.length) {
         var0.fyVDgjnWfr[var0.fHmTXgeqtY++] = var1;
         var0.fyVDgjnWfr[var0.fHmTXgeqtY++] = var2;
      }

      return var3;
   }

   private static void msJKoubtEU(CeVVQHmhCk.NVtATuSYep var0) {
      byte var1 = 0;

      for (int var2 = var0.fHmTXgeqtY - 2; var1 < var2; var2 -= 2) {
         int var3 = var0.fyVDgjnWfr[var1];
         int var4 = var0.fyVDgjnWfr[var1 + 1];
         var0.fyVDgjnWfr[var1] = var0.fyVDgjnWfr[var2];
         var0.fyVDgjnWfr[var1 + 1] = var0.fyVDgjnWfr[var2 + 1];
         var0.fyVDgjnWfr[var2] = var3;
         var0.fyVDgjnWfr[var2 + 1] = var4;
         var1 += 2;
      }
   }

   public static final class NVtATuSYep {
      public final int[] fyVDgjnWfr = new int[32];
      public int fHmTXgeqtY;
      public int fVzlpvQZpt = Integer.MAX_VALUE;
      public int top = Integer.MIN_VALUE;

      void clear() {
         this.fHmTXgeqtY = 0;
         this.fVzlpvQZpt = Integer.MAX_VALUE;
         this.top = Integer.MIN_VALUE;
      }

      public boolean mDVAESmCXs() {
         return this.fHmTXgeqtY == 0;
      }
   }
}
