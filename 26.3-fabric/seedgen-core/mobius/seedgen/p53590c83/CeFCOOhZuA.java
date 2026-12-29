package mobius.seedgen.p53590c83;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import java.util.Locale;
import java.util.concurrent.atomic.LongAdder;
import mobius.seedgen.paf941fad.COudKVGYUK;
import mobius.seedgen.paf941fad.CnsxyjvciQ;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.RandomState;

public final class CeFCOOhZuA {
   public static final boolean fQGUaCuZJs = !"false".equals(System.getProperty("seedgen.aquifers"));
   private static final boolean fZmMhQrkWJ = !"false".equals(System.getProperty("seedgen.aquiferbarriers"));
   private static final boolean fSFmEnhhgT = !"false".equals(System.getProperty("seedgen.aquiferwalk"));
   private static final int fqoIrdZhjL = Integer.MIN_VALUE;
   private static final int fwTJcvoEwv = -54;
   private static final int NONE = DimensionType.WAY_BELOW_MIN_Y;
   private static final int[][] fxDfEdgtUz = new int[][]{
      {0, 0}, {-2, -1}, {-1, -1}, {0, -1}, {1, -1}, {-3, 0}, {-2, 0}, {-1, 0}, {1, 0}, {-2, 1}, {-1, 1}, {0, 1}, {1, 1}
   };
   private static final int fxuuWkxsra = 65536;
   private final CwOqXcxNFZ fQTcJHnFWa;
   private final PositionalRandomFactory random;
   private final CsFjBlYQJR fhKeSlEiju;
   private final CsFjBlYQJR fwNuyWBjBb;
   private final CsFjBlYQJR fvqpBoBHOv;
   private final CsFjBlYQJR fuqvEfNFxS;
   private final CsFjBlYQJR fgsHjRALpk;
   private final int faNAkAHvGk;
   private final Long2LongOpenHashMap fqbWnUJcAO = new Long2LongOpenHashMap();
   private final Long2IntOpenHashMap levels = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap fepDVirIPy = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap fVOKUGqYrf = new Long2IntOpenHashMap();
   private final long[] fRaSlEtUok = new long[4];
   private final int[] fuXqyLiLEQ = new int[4];
   public static final int fBFMhvWxYm = Integer.MAX_VALUE;
   private static final LongAdder fsQoYcKAOc = new LongAdder();
   private static final LongAdder fZpgOKgfOD = new LongAdder();
   private static final int fwkpPLZZkQ = 0;
   private static final int fmypFeyvls = 1;
   private static final int fUsGDvSijZ = 2;
   private static final int fqSaodhspt = 3;
   private final long[] fkETgZyVIw = new long[12];
   private final long[] fNjueePukU = new long[12];
   private int fsglnObgAc = Integer.MIN_VALUE;
   private int fNrcoCdRyu;
   private int fmsXSWAPYi;
   private final long[] ffTcRyUHcz = new long[4];
   private CsHtdNXnNq.NOyIaostFi fCIWLMQOOi;
   private static final boolean fYYoTbqObt = !"false".equals(System.getProperty("seedgen.sharedaquifers"));

   private CeFCOOhZuA(CwOqXcxNFZ var1, RandomState var2, NoiseGeneratorSettings var3) {
      CnsxyjvciQ var4 = COudKVGYUK.router(var2, var3);
      this.fQTcJHnFWa = var1;
      this.random = var2.getOrCreateRandomFactory(Identifier.withDefaultNamespace("aquifer"));
      this.fhKeSlEiju = var4.fluidLevelFloodednessNoise();
      this.fwNuyWBjBb = var4.fluidLevelSpreadNoise();
      this.fvqpBoBHOv = var4.lavaNoise();
      this.fuqvEfNFxS = var4.barrierNoise();
      this.fgsHjRALpk = var4.exclusion();
      this.faNAkAHvGk = var3.seaLevel();
      this.fqbWnUJcAO.defaultReturnValue(Long.MAX_VALUE);
      this.levels.defaultReturnValue(Integer.MAX_VALUE);
      this.fepDVirIPy.defaultReturnValue(Integer.MAX_VALUE);
      this.fVOKUGqYrf.defaultReturnValue(Integer.MAX_VALUE);
   }

   static CeFCOOhZuA mYnUYjXlHX(CwOqXcxNFZ var0, RandomState var1, NoiseGeneratorSettings var2) {
      return fQGUaCuZJs && var2.aquifers().isPresent() && var2.defaultFluid().is(Blocks.WATER) ? new CeFCOOhZuA(var0, var1, var2) : null;
   }

   public int mLWDUbMmlt(int var1, int var2, int var3) {
      if (var2 < Math.min(-54, this.faNAkAHvGk)) {
         return Integer.MIN_VALUE;
      }

      this.miPysQwNXQ(var1, var2, var3);
      int var4 = this.status(0);
      return !mfckvcOJRR(var4) && var2 < mtMARIxUks(var4) ? mtMARIxUks(var4) : Integer.MIN_VALUE;
   }

   public boolean mGNJqopPWN(int var1, int var2, int var3) {
      return this.mTSKhkeNUI(var1, var2, var3, Integer.MAX_VALUE) == 3;
   }

   public int mbOZZkNQVd(int var1, int var2, int var3) {
      int var4 = this.mTSKhkeNUI(var1, var2, var3, Integer.MAX_VALUE);
      if (var4 == 3) {
         return Integer.MAX_VALUE;
      }

      if (var2 < Math.min(-54, this.faNAkAHvGk)) {
         return -107;
      }

      int var5 = this.status(0);
      return var2 < mtMARIxUks(var5) ? var5 : Integer.MIN_VALUE;
   }

   public int muQvaXFbHE(int var1, int var2, int var3) {
      this.miPysQwNXQ(var1, var2, var3);
      int var4 = this.status(0);
      return var2 < mtMARIxUks(var4) ? var4 : Integer.MIN_VALUE;
   }

   public long minRNgwYYr(int var1, int var2, int var3, int var4) {
      long var5 = System.nanoTime();

      try {
         return this.mjljvKoxjs(var1, var2, var3, var4);
      } finally {
         fsQoYcKAOc.increment();
         fZpgOKgfOD.add(System.nanoTime() - var5);
      }
   }

   static void reset() {
      fsQoYcKAOc.reset();
      fZpgOKgfOD.reset();
   }

   public static String mDEdnevgmz() {
      long var0 = fsQoYcKAOc.sum();
      return String.format(
         Locale.ROOT, "%d cave columns, %.1f ms, %.1f us each", var0, fZpgOKgfOD.sum() / 1000000.0, fZpgOKgfOD.sum() / 1000.0 / Math.max(1L, var0)
      );
   }

   private long mjljvKoxjs(int var1, int var2, int var3, int var4) {
      if (!fSFmEnhhgT) {
         int var11 = this.mLWDUbMmlt(var1, var2 + 1, var3);
         return (long)var2 << 32 | (var11 == Integer.MIN_VALUE ? var2 + 1 : var11) & 4294967295L;
      }

      int var5 = this.faNAkAHvGk + 4;
      int var6 = var4 <= 2 && this.mAsbxDXDex(var1, var3) + 31 <= var5 ? this.mGHYvSyXcY(var1, var3) : Integer.MAX_VALUE;
      int var7 = var2;
      int var8 = Integer.MIN_VALUE;

      for (int var9 = var5; var9 > var2; var9--) {
         int var10 = this.mTSKhkeNUI(var1, var9, var3, var6);
         if (var10 == 3) {
            var7 = var9;
            break;
         }

         if (var10 == 1 && var8 == Integer.MIN_VALUE) {
            var8 = var9 + 1;
         }
      }

      if (var8 == Integer.MIN_VALUE || var8 <= var7 + 1) {
         var8 = var7 + 1;
      }

      return (long)var7 << 32 | var8 & 4294967295L;
   }

   private int mTSKhkeNUI(int var1, int var2, int var3, int var4) {
      int var5 = Math.min(-54, this.faNAkAHvGk);
      if (var2 > var4) {
         return var2 < this.faNAkAHvGk ? (var2 < var5 ? 2 : 1) : 0;
      }

      if (var2 < var5) {
         return 2;
      }

      this.miPysQwNXQ(var1, var2, var3);
      int var6 = this.status(0);
      int var7 = mELbkDmHXt(var6, var2);
      double var8 = mCHfnVGMdK(this.fuXqyLiLEQ[0], this.fuXqyLiLEQ[1]);
      if (fZmMhQrkWJ && !(var8 <= 0.0)) {
         if (var7 == 1 && var2 - 1 < var5) {
            return var7;
         }

         double[] var10 = new double[]{Double.NaN};
         double[] var11 = new double[]{Double.NaN};
         int var12 = this.status(1);
         if (this.mwgbCoOGLu(var1, var2, var3, var8 * this.mNWjynCjQq(var1, var2, var3, var10, var6, var12), var11)) {
            return 3;
         }

         int var13 = this.status(2);
         double var14 = mCHfnVGMdK(this.fuXqyLiLEQ[0], this.fuXqyLiLEQ[2]);
         if (var14 > 0.0 && this.mwgbCoOGLu(var1, var2, var3, var8 * var14 * this.mNWjynCjQq(var1, var2, var3, var10, var6, var13), var11)) {
            return 3;
         }

         double var16 = mCHfnVGMdK(this.fuXqyLiLEQ[1], this.fuXqyLiLEQ[2]);
         return var16 > 0.0 && this.mwgbCoOGLu(var1, var2, var3, var8 * var16 * this.mNWjynCjQq(var1, var2, var3, var10, var12, var13), var11) ? 3 : var7;
      } else {
         return var7;
      }
   }

   private boolean mwgbCoOGLu(int var1, int var2, int var3, double var4, double[] var6) {
      if (!(var4 > 0.0)) {
         return false;
      }

      if (Double.isNaN(var6[0])) {
         var6[0] = this.fQTcJHnFWa.mnqAEnlDTd(var1, var2, var3);
      }

      return var6[0] + var4 > 0.0;
   }

   private static double mCHfnVGMdK(int var0, int var1) {
      return 1.0 - (var1 - var0) / 25.0;
   }

   private double mNWjynCjQq(int var1, int var2, int var3, double[] var4, int var5, int var6) {
      int var7 = mELbkDmHXt(var5, var2);
      int var8 = mELbkDmHXt(var6, var2);
      if ((var7 != 2 || var8 != 1) && (var7 != 1 || var8 != 2)) {
         int var9 = mtMARIxUks(var5);
         int var10 = mtMARIxUks(var6);
         int var11 = Math.abs(var9 - var10);
         if (var11 == 0) {
            return 0.0;
         }

         double var12 = 0.5 * (var9 + var10);
         double var14 = var2 + 0.5 - var12;
         double var16 = var11 / 2.0 - Math.abs(var14);
         double var18;
         if (var14 > 0.0) {
            var18 = var16 > 0.0 ? var16 / 1.5 : var16 / 2.5;
         } else {
            double var20 = 3.0 + var16;
            var18 = var20 > 0.0 ? var20 / 3.0 : var20 / 10.0;
         }

         double var22 = 0.0;
         if (!(var18 < -2.0) && !(var18 > 2.0)) {
            if (Double.isNaN(var4[0])) {
               var4[0] = this.fuqvEfNFxS.compute(new CsFjBlYQJR.NPPPOhyLJH(var1, var2, var3));
            }

            var22 = var4[0];
         }

         return 2.0 * (var22 + var18);
      } else {
         return 2.0;
      }
   }

   private long location(int var1, int var2, int var3, long var4) {
      long var6 = this.fqbWnUJcAO.get(var4);
      if (var6 == Long.MAX_VALUE) {
         RandomSource var8 = this.random.at(var1, var2, var3);
         var6 = BlockPos.asLong((var1 << 4) + var8.nextInt(10), var2 * 12 + var8.nextInt(9), (var3 << 4) + var8.nextInt(10));
         if (this.fqbWnUJcAO.size() > 65536) {
            this.fqbWnUJcAO.clear();
         }

         this.fqbWnUJcAO.put(var4, var6);
      }

      return var6;
   }

   private void miPysQwNXQ(int var1, int var2, int var3) {
      int var4 = var1 - 5 >> 4;
      int var5 = Math.floorDiv(var2 + 1, 12);
      int var6 = var3 - 5 >> 4;
      long[] var7 = this.fkETgZyVIw;
      long[] var8 = this.fNjueePukU;
      if (var4 != this.fsglnObgAc || var5 != this.fNrcoCdRyu || var6 != this.fmsXSWAPYi) {
         int var9 = 0;

         for (int var10 = 0; var10 <= 1; var10++) {
            for (int var11 = -1; var11 <= 1; var11++) {
               for (int var12 = 0; var12 <= 1; var12++) {
                  int var13 = var4 + var10;
                  int var14 = var5 + var11;
                  int var15 = var6 + var12;
                  long var16 = BlockPos.asLong(var13, var14, var15);
                  var7[var9] = var16;
                  var8[var9++] = this.location(var13, var14, var15, var16);
               }
            }
         }

         this.fsglnObgAc = var4;
         this.fNrcoCdRyu = var5;
         this.fmsXSWAPYi = var6;
      }

      int[] var21 = this.fuXqyLiLEQ;
      long[] var22 = this.fRaSlEtUok;
      long[] var23 = this.ffTcRyUHcz;
      var21[0] = var21[1] = var21[2] = var21[3] = Integer.MAX_VALUE;

      for (int var24 = 0; var24 < 12; var24++) {
         long var25 = var7[var24];
         long var26 = var8[var24];
         int var17 = BlockPos.getX(var26) - var1;
         int var18 = BlockPos.getY(var26) - var2;
         int var19 = BlockPos.getZ(var26) - var3;
         int var20 = var17 * var17 + var18 * var18 + var19 * var19;
         if (var21[0] >= var20) {
            var21[3] = var21[2];
            var22[3] = var22[2];
            var23[3] = var23[2];
            var21[2] = var21[1];
            var22[2] = var22[1];
            var23[2] = var23[1];
            var21[1] = var21[0];
            var22[1] = var22[0];
            var23[1] = var23[0];
            var21[0] = var20;
            var22[0] = var25;
            var23[0] = var26;
         } else if (var21[1] >= var20) {
            var21[3] = var21[2];
            var22[3] = var22[2];
            var23[3] = var23[2];
            var21[2] = var21[1];
            var22[2] = var22[1];
            var23[2] = var23[1];
            var21[1] = var20;
            var22[1] = var25;
            var23[1] = var26;
         } else if (var21[2] >= var20) {
            var21[3] = var21[2];
            var22[3] = var22[2];
            var23[3] = var23[2];
            var21[2] = var20;
            var22[2] = var25;
            var23[2] = var26;
         } else if (var21[3] >= var20) {
            var21[3] = var20;
            var22[3] = var25;
            var23[3] = var26;
         }
      }
   }

   private static int mtMARIxUks(int var0) {
      return var0 >> 1;
   }

   private static boolean mfckvcOJRR(int var0) {
      return (var0 & 1) != 0;
   }

   private static int mELbkDmHXt(int var0, int var1) {
      return var1 < mtMARIxUks(var0) ? (mfckvcOJRR(var0) ? 2 : 1) : 0;
   }

   private int status(int var1) {
      long var2 = this.fRaSlEtUok[var1];
      int var4 = this.levels.get(var2);
      if (var4 == Integer.MAX_VALUE) {
         long var5 = this.ffTcRyUHcz[var1];
         var4 = this.mTHEcbPWwd(BlockPos.getX(var5), BlockPos.getY(var5), BlockPos.getZ(var5));
         if (this.levels.size() > 65536) {
            this.levels.clear();
         }

         this.levels.put(var2, var4);
      }

      return var4;
   }

   private int meeLDsTJVU(int var1) {
      return var1 < Math.min(-54, this.faNAkAHvGk) ? -107 : this.faNAkAHvGk << 1;
   }

   private int mTHEcbPWwd(int var1, int var2, int var3) {
      int var4 = this.meeLDsTJVU(var2);
      int var5 = Integer.MAX_VALUE;
      int var6 = var2 + 12;
      int var7 = var2 - 12;
      boolean var8 = false;

      for (int[] var12 : fxDfEdgtUz) {
         int var13 = var1 + (var12[0] << 4);
         int var14 = var3 + (var12[1] << 4);
         int var15 = this.mAsbxDXDex(var13, var14);
         int var16 = var15 + 8;
         boolean var17 = var12[0] == 0 && var12[1] == 0;
         if (var17 && var7 > var16) {
            return var4;
         }

         boolean var18 = var6 > var16;
         if (var18 || var17) {
            int var19 = this.meeLDsTJVU(var16);
            if (mELbkDmHXt(var19, var16) != 0) {
               if (var17) {
                  var8 = true;
               }

               if (var18) {
                  return var19;
               }
            }
         }

         var5 = Math.min(var5, var15);
      }

      CsFjBlYQJR.NPPPOhyLJH var24 = new CsFjBlYQJR.NPPPOhyLJH(var1, var2, var3);
      int var25 = var5 + 8 - var2;
      double var27 = var8 ? Mth.clampedMap(var25, 0.0, 64.0, 1.0, 0.0) : 0.0;
      double var29 = Mth.clamp(this.fhKeSlEiju.compute(var24), -1.0, 1.0);
      double var30 = var29 - Mth.map(var27, 1.0, 0.0, -0.3, 0.8);
      double var31 = var29 - Mth.map(var27, 1.0, 0.0, -0.8, 0.4);
      int var23;
      if (var30 > 0.0) {
         var23 = mtMARIxUks(var4);
      } else if (var31 > 0.0) {
         int var20 = Math.floorDiv(var2, 40);
         double var21 = (float)this.fwNuyWBjBb.compute(new CsFjBlYQJR.NPPPOhyLJH(Math.floorDiv(var1, 16), var20, Math.floorDiv(var3, 16))) * 10.0F;
         var23 = Math.min(var5, var20 * 40 + 20 + Mth.quantize(var21, 3));
      } else {
         var23 = NONE;
      }

      if (var23 != NONE && this.fgsHjRALpk.compute(var24) > 0.0) {
         var23 = NONE;
      }

      boolean var26 = mfckvcOJRR(var4);
      if (var23 <= -10 && var23 != NONE && !var26) {
         var27 = this.fvqpBoBHOv.compute(new CsFjBlYQJR.NPPPOhyLJH(Math.floorDiv(var1, 64), Math.floorDiv(var2, 40), Math.floorDiv(var3, 64)));
         var26 = Math.abs(var27) > 0.3;
      }

      return var23 << 1 | (var26 ? 1 : 0);
   }

   private int mGHYvSyXcY(int var1, int var2) {
      long var3 = (long)(var1 >> 4) << 32 | var2 >> 4 & 4294967295L;
      int var5 = this.fVOKUGqYrf.get(var3);
      if (var5 != Integer.MAX_VALUE) {
         return var5;
      }

      int var6 = var1 & -16;
      int var7 = var2 & -16;
      int var8 = var6 - 5 >> 4;
      int var9 = (var6 + 15 - 5 >> 4) + 1;
      int var10 = var7 - 5 >> 4;
      int var11 = (var7 + 15 - 5 >> 4) + 1;
      int var12 = Integer.MIN_VALUE;

      for (int var13 = var10 << 4; var13 <= (var11 << 4) + 9; var13 += 4) {
         for (int var14 = var8 << 4; var14 <= (var9 << 4) + 9; var14 += 4) {
            var12 = Math.max(var12, this.mAsbxDXDex(var14, var13));
         }
      }

      int var15 = (Math.floorDiv(var12 + 8 + 12, 12) + 1) * 12 + 11 - 1;
      if (this.fVOKUGqYrf.size() > 65536) {
         this.fVOKUGqYrf.clear();
      }

      this.fVOKUGqYrf.put(var3, var15);
      return var15;
   }

   void mxcIWCuoQb(CsHtdNXnNq.NOyIaostFi var1) {
      this.fCIWLMQOOi = fYYoTbqObt ? var1 : null;
   }

   int mAsbxDXDex(int var1, int var2) {
      int var3 = var1 & -4;
      int var4 = var2 & -4;
      CsHtdNXnNq.NOyIaostFi var5 = this.fCIWLMQOOi;
      if (var5 != null) {
         int var9 = var5.get(var3, var4);
         if (var9 == Integer.MIN_VALUE) {
            var9 = Mth.floor(this.fQTcJHnFWa.mizEFnHQJs(var3, var4));
            var5.mrtReItliI(var3, var4, var9);
         }

         return var9;
      } else {
         long var6 = (long)var3 << 32 | var4 & 4294967295L;
         int var8 = this.fepDVirIPy.get(var6);
         if (var8 == Integer.MAX_VALUE) {
            var8 = Mth.floor(this.fQTcJHnFWa.mizEFnHQJs(var3, var4));
            if (this.fepDVirIPy.size() > 65536) {
               this.fepDVirIPy.clear();
            }

            this.fepDVirIPy.put(var6, var8);
         }

         return var8;
      }
   }
}
