package mobius.seedgen.p548468a6;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import java.util.Locale;
import java.util.concurrent.atomic.LongAdder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.OverworldBiomeBuilder;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.DensityFunction.SinglePointContext;

public final class CpMLfGkzEC {
   public static final boolean foOPJPRzSC = !"false".equals(System.getProperty("seedgen.aquifers"));
   private static final boolean fsQGbfroyG = !"false".equals(System.getProperty("seedgen.aquiferbarriers"));
   private static final boolean fxQryZMQUa = !"false".equals(System.getProperty("seedgen.aquiferwalk"));
   private static final int fYkpWckppZ = Integer.MIN_VALUE;
   private static final int fGPxTAirsh = -54;
   private static final int NONE = DimensionType.f_188294_;
   private static final int[][] fheTWytezP = new int[][]{
      {0, 0}, {-2, -1}, {-1, -1}, {0, -1}, {1, -1}, {-3, 0}, {-2, 0}, {-1, 0}, {1, 0}, {-2, 1}, {-1, 1}, {0, 1}, {1, 1}
   };
   private static final int fWuOIVCNyh = 65536;
   private final CBQnDDEsxr fvalwYXbxw;
   private final PositionalRandomFactory fPXJNUYnfo;
   private final DensityFunction fUfNUGxbMp;
   private final DensityFunction fAUhMRraLD;
   private final DensityFunction fpdvtaUFPs;
   private final DensityFunction fDvXhuxLuR;
   private final DensityFunction erosion;
   private final DensityFunction depth;
   private final int fASkJwmIUC;
   private final Long2LongOpenHashMap fOhYrtnYXY = new Long2LongOpenHashMap();
   private final Long2IntOpenHashMap levels = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap fffKQlSYwM = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap ftAHsLbjOp = new Long2IntOpenHashMap();
   private final long[] fTTlxXIcOm = new long[4];
   private final int[] fHKiDYiBiR = new int[4];
   public static final int fAMIdzEIWi = Integer.MAX_VALUE;
   private static final LongAdder fIDkYHIZDI = new LongAdder();
   private static final LongAdder fVGvhXhXtk = new LongAdder();
   private static final int ffFAHvBZoy = 0;
   private static final int fWpxmgQkDL = 1;
   private static final int faXxVKxlOk = 2;
   private static final int fFhXALnyNj = 3;
   private final long[] fyrNSMHGIo = new long[12];
   private final long[] fwPmEWecaN = new long[12];
   private int fKpjkLaSqD = Integer.MIN_VALUE;
   private int flfQajPEql;
   private int fdzSeiaxzg;
   private final long[] fbuJyDywQv = new long[4];
   private CHGMGBDNqn.NXWowydEld fUSwZvjIMN;
   private static final boolean fFxfoiLfQp = !"false".equals(System.getProperty("seedgen.sharedaquifers"));

   private CpMLfGkzEC(CBQnDDEsxr var1, RandomState var2, int var3) {
      NoiseRouter var4 = var2.m_224578_();
      this.fvalwYXbxw = var1;
      this.fPXJNUYnfo = var2.m_224581_();
      this.fUfNUGxbMp = var4.f_209379_();
      this.fAUhMRraLD = var4.f_209380_();
      this.fpdvtaUFPs = var4.f_209381_();
      this.fDvXhuxLuR = var4.f_209378_();
      this.erosion = var4.f_209387_();
      this.depth = var4.f_209388_();
      this.fASkJwmIUC = var3;
      this.fOhYrtnYXY.defaultReturnValue(Long.MAX_VALUE);
      this.levels.defaultReturnValue(Integer.MAX_VALUE);
      this.fffKQlSYwM.defaultReturnValue(Integer.MAX_VALUE);
      this.ftAHsLbjOp.defaultReturnValue(Integer.MAX_VALUE);
   }

   static CpMLfGkzEC mURKJdLSCb(CBQnDDEsxr var0, RandomState var1, NoiseGeneratorSettings var2) {
      return foOPJPRzSC && var2.m_158567_() && var2.f_64441_().m_60713_(Blocks.f_49990_) ? new CpMLfGkzEC(var0, var1, var2.f_64444_()) : null;
   }

   public int mbXfZNqfjP(int var1, int var2, int var3) {
      if (var2 < Math.min(-54, this.fASkJwmIUC)) {
         return Integer.MIN_VALUE;
      }

      this.maQurNBgoT(var1, var2, var3);
      int var4 = this.status(0);
      return !miZWhfkZOv(var4) && var2 < mmaSlNNsUe(var4) ? mmaSlNNsUe(var4) : Integer.MIN_VALUE;
   }

   public boolean musMryZRdt(int var1, int var2, int var3) {
      return this.murabQwsPi(var1, var2, var3, Integer.MAX_VALUE) == 3;
   }

   public int mgNsFEAQOo(int var1, int var2, int var3) {
      int var4 = this.murabQwsPi(var1, var2, var3, Integer.MAX_VALUE);
      if (var4 == 3) {
         return Integer.MAX_VALUE;
      }

      if (var2 < Math.min(-54, this.fASkJwmIUC)) {
         return -107;
      }

      int var5 = this.status(0);
      return var2 < mmaSlNNsUe(var5) ? var5 : Integer.MIN_VALUE;
   }

   public int mlsrTWdnhz(int var1, int var2, int var3) {
      this.maQurNBgoT(var1, var2, var3);
      int var4 = this.status(0);
      return var2 < mmaSlNNsUe(var4) ? var4 : Integer.MIN_VALUE;
   }

   public long mboHzjGnje(int var1, int var2, int var3, int var4) {
      long var5 = System.nanoTime();

      try {
         return this.muTIQymPSW(var1, var2, var3, var4);
      } finally {
         fIDkYHIZDI.increment();
         fVGvhXhXtk.add(System.nanoTime() - var5);
      }
   }

   static void reset() {
      fIDkYHIZDI.reset();
      fVGvhXhXtk.reset();
   }

   public static String mqTuvtrRMB() {
      long var0 = fIDkYHIZDI.sum();
      return String.format(
         Locale.ROOT, "%d cave columns, %.1f ms, %.1f us each", var0, fVGvhXhXtk.sum() / 1000000.0, fVGvhXhXtk.sum() / 1000.0 / Math.max(1L, var0)
      );
   }

   private long muTIQymPSW(int var1, int var2, int var3, int var4) {
      if (!fxQryZMQUa) {
         int var11 = this.mbXfZNqfjP(var1, var2 + 1, var3);
         return (long)var2 << 32 | (var11 == Integer.MIN_VALUE ? var2 + 1 : var11) & 4294967295L;
      }

      int var5 = this.fASkJwmIUC + 4;
      int var6 = var4 <= 2 && this.mRhmmLjbzh(var1, var3) + 31 <= var5 ? this.mXAyXekISf(var1, var3) : Integer.MAX_VALUE;
      int var7 = var2;
      int var8 = Integer.MIN_VALUE;

      for (int var9 = var5; var9 > var2; var9--) {
         int var10 = this.murabQwsPi(var1, var9, var3, var6);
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

   private int murabQwsPi(int var1, int var2, int var3, int var4) {
      int var5 = Math.min(-54, this.fASkJwmIUC);
      if (var2 > var4) {
         return var2 < this.fASkJwmIUC ? (var2 < var5 ? 2 : 1) : 0;
      }

      if (var2 < var5) {
         return 2;
      }

      this.maQurNBgoT(var1, var2, var3);
      int var6 = this.status(0);
      int var7 = mFjKoWHLiv(var6, var2);
      double var8 = mGDtwmSuwk(this.fHKiDYiBiR[0], this.fHKiDYiBiR[1]);
      if (fsQGbfroyG && !(var8 <= 0.0)) {
         if (var7 == 1 && var2 - 1 < var5) {
            return var7;
         }

         double[] var10 = new double[]{Double.NaN};
         double[] var11 = new double[]{Double.NaN};
         int var12 = this.status(1);
         if (this.mmPtWILdbj(var1, var2, var3, var8 * this.moRmWVzyHj(var1, var2, var3, var10, var6, var12), var11)) {
            return 3;
         }

         int var13 = this.status(2);
         double var14 = mGDtwmSuwk(this.fHKiDYiBiR[0], this.fHKiDYiBiR[2]);
         if (var14 > 0.0 && this.mmPtWILdbj(var1, var2, var3, var8 * var14 * this.moRmWVzyHj(var1, var2, var3, var10, var6, var13), var11)) {
            return 3;
         }

         double var16 = mGDtwmSuwk(this.fHKiDYiBiR[1], this.fHKiDYiBiR[2]);
         return var16 > 0.0 && this.mmPtWILdbj(var1, var2, var3, var8 * var16 * this.moRmWVzyHj(var1, var2, var3, var10, var12, var13), var11) ? 3 : var7;
      } else {
         return var7;
      }
   }

   private boolean mmPtWILdbj(int var1, int var2, int var3, double var4, double[] var6) {
      if (!(var4 > 0.0)) {
         return false;
      }

      if (Double.isNaN(var6[0])) {
         var6[0] = this.fvalwYXbxw.mASyURstZY(var1, var2, var3);
      }

      return var6[0] + var4 > 0.0;
   }

   private static double mGDtwmSuwk(int var0, int var1) {
      return 1.0 - (var1 - var0) / 25.0;
   }

   private double moRmWVzyHj(int var1, int var2, int var3, double[] var4, int var5, int var6) {
      int var7 = mFjKoWHLiv(var5, var2);
      int var8 = mFjKoWHLiv(var6, var2);
      if ((var7 != 2 || var8 != 1) && (var7 != 1 || var8 != 2)) {
         int var9 = mmaSlNNsUe(var5);
         int var10 = mmaSlNNsUe(var6);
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
               var4[0] = this.fDvXhuxLuR.m_207386_(new SinglePointContext(var1, var2, var3));
            }

            var22 = var4[0];
         }

         return 2.0 * (var22 + var18);
      } else {
         return 2.0;
      }
   }

   private long location(int var1, int var2, int var3, long var4) {
      long var6 = this.fOhYrtnYXY.get(var4);
      if (var6 == Long.MAX_VALUE) {
         RandomSource var8 = this.fPXJNUYnfo.m_213715_(var1, var2, var3);
         var6 = BlockPos.m_121882_((var1 << 4) + var8.m_188503_(10), var2 * 12 + var8.m_188503_(9), (var3 << 4) + var8.m_188503_(10));
         if (this.fOhYrtnYXY.size() > 65536) {
            this.fOhYrtnYXY.clear();
         }

         this.fOhYrtnYXY.put(var4, var6);
      }

      return var6;
   }

   private void maQurNBgoT(int var1, int var2, int var3) {
      int var4 = var1 - 5 >> 4;
      int var5 = Math.floorDiv(var2 + 1, 12);
      int var6 = var3 - 5 >> 4;
      long[] var7 = this.fyrNSMHGIo;
      long[] var8 = this.fwPmEWecaN;
      if (var4 != this.fKpjkLaSqD || var5 != this.flfQajPEql || var6 != this.fdzSeiaxzg) {
         int var9 = 0;

         for (int var10 = 0; var10 <= 1; var10++) {
            for (int var11 = -1; var11 <= 1; var11++) {
               for (int var12 = 0; var12 <= 1; var12++) {
                  int var13 = var4 + var10;
                  int var14 = var5 + var11;
                  int var15 = var6 + var12;
                  long var16 = BlockPos.m_121882_(var13, var14, var15);
                  var7[var9] = var16;
                  var8[var9++] = this.location(var13, var14, var15, var16);
               }
            }
         }

         this.fKpjkLaSqD = var4;
         this.flfQajPEql = var5;
         this.fdzSeiaxzg = var6;
      }

      int[] var21 = this.fHKiDYiBiR;
      long[] var22 = this.fTTlxXIcOm;
      long[] var23 = this.fbuJyDywQv;
      var21[0] = var21[1] = var21[2] = var21[3] = Integer.MAX_VALUE;

      for (int var24 = 0; var24 < 12; var24++) {
         long var25 = var7[var24];
         long var26 = var8[var24];
         int var17 = BlockPos.m_121983_(var26) - var1;
         int var18 = BlockPos.m_122008_(var26) - var2;
         int var19 = BlockPos.m_122015_(var26) - var3;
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

   private static int mmaSlNNsUe(int var0) {
      return var0 >> 1;
   }

   private static boolean miZWhfkZOv(int var0) {
      return (var0 & 1) != 0;
   }

   private static int mFjKoWHLiv(int var0, int var1) {
      return var1 < mmaSlNNsUe(var0) ? (miZWhfkZOv(var0) ? 2 : 1) : 0;
   }

   private int status(int var1) {
      long var2 = this.fTTlxXIcOm[var1];
      int var4 = this.levels.get(var2);
      if (var4 == Integer.MAX_VALUE) {
         long var5 = this.fbuJyDywQv[var1];
         var4 = this.muEIigFOcA(BlockPos.m_121983_(var5), BlockPos.m_122008_(var5), BlockPos.m_122015_(var5));
         if (this.levels.size() > 65536) {
            this.levels.clear();
         }

         this.levels.put(var2, var4);
      }

      return var4;
   }

   private int mQkvckVTcF(int var1) {
      return var1 < Math.min(-54, this.fASkJwmIUC) ? -107 : this.fASkJwmIUC << 1;
   }

   private int muEIigFOcA(int var1, int var2, int var3) {
      int var4 = this.mQkvckVTcF(var2);
      int var5 = Integer.MAX_VALUE;
      int var6 = var2 + 12;
      int var7 = var2 - 12;
      boolean var8 = false;

      for (int[] var12 : fheTWytezP) {
         int var13 = var1 + (var12[0] << 4);
         int var14 = var3 + (var12[1] << 4);
         int var15 = this.mRhmmLjbzh(var13, var14);
         int var16 = var15 + 8;
         boolean var17 = var12[0] == 0 && var12[1] == 0;
         if (var17 && var7 > var16) {
            return var4;
         }

         boolean var18 = var6 > var16;
         if (var18 || var17) {
            int var19 = this.mQkvckVTcF(var16);
            if (mFjKoWHLiv(var19, var16) != 0) {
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

      SinglePointContext var24 = new SinglePointContext(var1, var2, var3);
      int var25 = var5 + 8 - var2;
      double var27 = var8 ? Mth.m_144851_(var25, 0.0, 64.0, 1.0, 0.0) : 0.0;
      double var29 = Mth.m_14008_(this.fUfNUGxbMp.m_207386_(var24), -1.0, 1.0);
      double var30 = var29 - Mth.m_144914_(var27, 1.0, 0.0, -0.3, 0.8);
      double var31 = var29 - Mth.m_144914_(var27, 1.0, 0.0, -0.8, 0.4);
      int var23;
      if (var30 > 0.0) {
         var23 = mmaSlNNsUe(var4);
      } else if (var31 > 0.0) {
         int var20 = Math.floorDiv(var2, 40);
         double var21 = this.fAUhMRraLD.m_207386_(new SinglePointContext(Math.floorDiv(var1, 16), var20, Math.floorDiv(var3, 16))) * 10.0;
         var23 = Math.min(var5, var20 * 40 + 20 + Mth.m_184628_(var21, 3));
      } else {
         var23 = NONE;
      }

      if (var23 != NONE && OverworldBiomeBuilder.m_246093_(this.erosion, this.depth, var24)) {
         var23 = NONE;
      }

      boolean var26 = miZWhfkZOv(var4);
      if (var23 <= -10 && var23 != NONE && !var26) {
         var27 = this.fpdvtaUFPs.m_207386_(new SinglePointContext(Math.floorDiv(var1, 64), Math.floorDiv(var2, 40), Math.floorDiv(var3, 64)));
         var26 = Math.abs(var27) > 0.3;
      }

      return var23 << 1 | (var26 ? 1 : 0);
   }

   private int mXAyXekISf(int var1, int var2) {
      long var3 = (long)(var1 >> 4) << 32 | var2 >> 4 & 4294967295L;
      int var5 = this.ftAHsLbjOp.get(var3);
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
            var12 = Math.max(var12, this.mRhmmLjbzh(var14, var13));
         }
      }

      int var15 = (Math.floorDiv(var12 + 8 + 12, 12) + 1) * 12 + 11 - 1;
      if (this.ftAHsLbjOp.size() > 65536) {
         this.ftAHsLbjOp.clear();
      }

      this.ftAHsLbjOp.put(var3, var15);
      return var15;
   }

   void meQUkgUWBl(CHGMGBDNqn.NXWowydEld var1) {
      this.fUSwZvjIMN = fFxfoiLfQp ? var1 : null;
   }

   int mRhmmLjbzh(int var1, int var2) {
      int var3 = var1 & -4;
      int var4 = var2 & -4;
      CHGMGBDNqn.NXWowydEld var5 = this.fUSwZvjIMN;
      if (var5 != null) {
         int var9 = var5.get(var3, var4);
         if (var9 == Integer.MIN_VALUE) {
            var9 = Mth.m_14107_(this.fvalwYXbxw.mhDySRwOAv(var3, var4));
            var5.mjKsQdzJYU(var3, var4, var9);
         }

         return var9;
      } else {
         long var6 = (long)var3 << 32 | var4 & 4294967295L;
         int var8 = this.fffKQlSYwM.get(var6);
         if (var8 == Integer.MAX_VALUE) {
            var8 = Mth.m_14107_(this.fvalwYXbxw.mhDySRwOAv(var3, var4));
            if (this.fffKQlSYwM.size() > 65536) {
               this.fffKQlSYwM.clear();
            }

            this.fffKQlSYwM.put(var6, var8);
         }

         return var8;
      }
   }
}
