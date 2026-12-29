package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import mobius.seedgen.p53590c83.CsHtdNXnNq;

final class CPRaRMGbri {
   private static final int fqDwZWPqHo = 2048;
   private final CsHtdNXnNq sampler;
   private final CPRaRMGbri.NNbXqSiAcU density;
   private final int minY;
   private final int maxY;
   private final Long2ObjectOpenHashMap<double[]> kept = new Long2ObjectOpenHashMap();
   private int fbCTRstapQ = 8;
   private int up = 4;
   private int levels;
   private boolean empty;
   private double[] fLegcwlcgS = new double[0];

   CPRaRMGbri(CsHtdNXnNq var1) {
      this(var1, var1::mMBeobAEid);
   }

   CPRaRMGbri(CsHtdNXnNq var1, CPRaRMGbri.NNbXqSiAcU var2) {
      this.sampler = var1;
      this.density = var2;
      this.minY = var1.minY();
      this.maxY = var1.maxY();
      this.scale(1);
   }

   private void scale(int var1) {
      int var2 = Math.max(this.sampler.mfSdDPvaAA(), var1 * 4);
      int var3 = Math.max(Math.max(1, this.sampler.mAebPbyebc()), Math.min(32, var1 * 2));
      if (var2 != this.fbCTRstapQ || var3 != this.up || this.levels == 0) {
         this.fbCTRstapQ = var2;
         this.up = var3;
         this.levels = (this.maxY - 1 - this.minY) / var3 + 2;
         this.kept.clear();
      }
   }

   void mKCzHYOPvq(int var1, int var2, int var3, int var4) {
      this.scale(var4);
      boolean var5 = false;
      int var6 = Math.floorDiv(var1, this.fbCTRstapQ);
      int var7 = Math.floorDiv(var2, this.fbCTRstapQ);
      int var8 = Math.floorDiv(var1 + var3 - 1, this.fbCTRstapQ) + 1;
      int var9 = Math.floorDiv(var2 + var3 - 1, this.fbCTRstapQ) + 1;

      for (int var10 = var7; var10 <= var9; var10++) {
         for (int var11 = var6; var11 <= var8; var11++) {
            for (double var15 : this.mroWfhMTqr(var11, var10)) {
               var5 |= var15 > 0.0;
            }
         }
      }

      this.empty = !var5;
   }

   boolean empty() {
      return this.empty;
   }

   private double[] mroWfhMTqr(int var1, int var2) {
      long var3 = (long)var1 << 32 | var2 & 4294967295L;
      double[] var5 = (double[])this.kept.get(var3);
      if (var5 == null) {
         var5 = new double[this.levels];

         for (int var6 = 0; var6 < this.levels; var6++) {
            var5[var6] = this.density.at(var1 * this.fbCTRstapQ, this.minY + var6 * this.up, var2 * this.fbCTRstapQ);
         }

         if (this.kept.size() >= 2048) {
            this.kept.clear();
         }

         this.kept.put(var3, var5);
      }

      return var5;
   }

   private void mTdhEYUCsL(int var1, int var2, double[] var3) {
      int var4 = Math.floorDiv(var1, this.fbCTRstapQ);
      int var5 = Math.floorDiv(var2, this.fbCTRstapQ);
      double var6 = (double)(var1 - var4 * this.fbCTRstapQ) / this.fbCTRstapQ;
      double var8 = (double)(var2 - var5 * this.fbCTRstapQ) / this.fbCTRstapQ;
      double[] var10 = this.mroWfhMTqr(var4, var5);
      double[] var11 = this.mroWfhMTqr(var4 + 1, var5);
      double[] var12 = this.mroWfhMTqr(var4, var5 + 1);
      double[] var13 = this.mroWfhMTqr(var4 + 1, var5 + 1);

      for (int var14 = 0; var14 < this.levels; var14++) {
         var3[var14] = (var10[var14] * (1.0 - var6) + var11[var14] * var6) * (1.0 - var8) + (var12[var14] * (1.0 - var6) + var13[var14] * var6) * var8;
      }
   }

   private double[] mGwFTdgGmt() {
      if (this.fLegcwlcgS.length < this.levels) {
         this.fLegcwlcgS = new double[this.levels];
      }

      return this.fLegcwlcgS;
   }

   private int mMRlHBkjDx(int var1, double var2, double var4) {
      return this.minY + var1 * this.up + (int)(this.up * var2 / (var2 - var4));
   }

   int mrrhBxgHKz(int var1, int var2, int[] var3) {
      double[] var4 = this.mGwFTdgGmt();
      this.mTdhEYUCsL(var1, var2, var4);
      int var5 = 0;
      int var6 = this.minY;
      boolean var7 = var4[0] > 0.0;

      for (int var8 = 1; var8 < this.levels; var8++) {
         boolean var9 = var4[var8] > 0.0;
         if (var9 != var7) {
            int var10 = this.mMRlHBkjDx(var8 - 1, var4[var8 - 1], var4[var8]);
            if (var7) {
               var5 = mzVOTZhJMW(var3, var5, var6, Math.max(var6, var10));
            } else {
               var6 = var10 + 1;
            }

            var7 = var9;
         }
      }

      return var7 ? mzVOTZhJMW(var3, var5, var6, this.maxY - 1) : var5;
   }

   private static int mzVOTZhJMW(int[] var0, int var1, int var2, int var3) {
      if (var1 == var0.length / 2) {
         System.arraycopy(var0, 2, var0, 0, var0.length - 2);
         var1--;
      }

      var0[2 * var1] = var2;
      var0[2 * var1 + 1] = var3;
      return var1 + 1;
   }

   int surface(int var1, int var2) {
      double[] var3 = this.mGwFTdgGmt();
      this.mTdhEYUCsL(var1, var2, var3);
      if (var3[this.levels - 1] > 0.0) {
         return this.maxY - 1;
      }

      for (int var4 = this.levels - 2; var4 >= 0; var4--) {
         if (var3[var4] > 0.0) {
            return this.mMRlHBkjDx(var4, var3[var4], var3[var4 + 1]);
         }
      }

      return Integer.MIN_VALUE;
   }

   interface NNbXqSiAcU {
      double at(int var1, int var2, int var3);
   }
}
