package mobius.seedgen.pc67daf3f;

import java.util.Arrays;

final class CcfLINwsCh {
   private int fXMVCBzznk;
   private int fbQdZdboWi;
   private byte[] fHetzeWmvV = new byte[0];
   private byte[] fFyPfEjdDH = new byte[0];
   private final int[][] fbucwWMgGC = new int[16][];
   private final int[] fOasFlrKFS = new int[16];
   static final int fGQLrKHNVW = Integer.getInteger("seedgen.lightacross", 4);

   void reset(int var1, int var2) {
      this.fXMVCBzznk = var1;
      this.fbQdZdboWi = var2;
      int var3 = var1 * var1 * var2;
      if (this.fHetzeWmvV.length < var3) {
         this.fHetzeWmvV = new byte[var3];
         this.fFyPfEjdDH = new byte[var3];
      } else {
         Arrays.fill(this.fHetzeWmvV, 0, var3, (byte)0);
         Arrays.fill(this.fFyPfEjdDH, 0, var3, (byte)0);
      }

      Arrays.fill(this.fOasFlrKFS, 0);
   }

   void mLncDePXZM(int var1, int var2, int var3, int var4) {
      int var5 = var1 * this.fbQdZdboWi + var2;
      this.fHetzeWmvV[var5] = (byte)var3;
      if (var4 > this.fFyPfEjdDH[var5]) {
         this.fFyPfEjdDH[var5] = (byte)var4;
         if (var4 > 1) {
            this.mvgJUzZgCy(var4, var5);
         }
      }
   }

   byte[] mPjQkaDoyu() {
      return this.fFyPfEjdDH;
   }

   int myfxeCDcjb(int var1, int var2) {
      return this.fFyPfEjdDH[var1 * this.fbQdZdboWi + var2];
   }

   void mUlSvPveWd(int var1) {
      int var2 = this.fbQdZdboWi;
      int var3 = this.fXMVCBzznk;
      int var4 = var3 * var2;
      byte[] var5 = this.fFyPfEjdDH;
      byte[] var6 = this.fHetzeWmvV;
      if (fGQLrKHNVW > 0) {
         var1 = Math.min(var1, fGQLrKHNVW);
      }

      for (int var7 = 15; var7 > 1; var7--) {
         int[] var8 = this.fbucwWMgGC[var7];

         for (int var9 = 0; var9 < this.fOasFlrKFS[var7]; var9++) {
            int var10 = var8[var9];
            if (var5[var10] == var7) {
               int var11 = var10 % var2;
               int var12 = var10 / var2;
               int var13 = var12 % var3;
               int var14 = var12 / var3;
               if (var11 > 0) {
                  this.mQhcyVgmOc(var10 - 1, var7 - Math.max(1, var6[var10 - 1]));
               }

               if (var11 < var2 - 1) {
                  this.mQhcyVgmOc(var10 + 1, var7 - Math.max(1, var6[var10 + 1]));
               }

               if (var1 < 15) {
                  if (var13 > 0) {
                     this.mQhcyVgmOc(var10 - var2, var7 - var1 * Math.max(1, var6[var10 - var2]));
                  }

                  if (var13 < var3 - 1) {
                     this.mQhcyVgmOc(var10 + var2, var7 - var1 * Math.max(1, var6[var10 + var2]));
                  }

                  if (var14 > 0) {
                     this.mQhcyVgmOc(var10 - var4, var7 - var1 * Math.max(1, var6[var10 - var4]));
                  }

                  if (var14 < var3 - 1) {
                     this.mQhcyVgmOc(var10 + var4, var7 - var1 * Math.max(1, var6[var10 + var4]));
                  }
               }
            }
         }
      }
   }

   private void mQhcyVgmOc(int var1, int var2) {
      if (var2 > this.fFyPfEjdDH[var1]) {
         this.fFyPfEjdDH[var1] = (byte)var2;
         if (var2 > 1) {
            this.mvgJUzZgCy(var2, var1);
         }
      }
   }

   private void mvgJUzZgCy(int var1, int var2) {
      int[] var3 = this.fbucwWMgGC[var1];
      if (var3 == null || this.fOasFlrKFS[var1] == var3.length) {
         this.fbucwWMgGC[var1] = var3 = Arrays.copyOf(var3 == null ? new int[0] : var3, Math.max(1024, var3 == null ? 0 : var3.length * 2));
      }

      var3[this.fOasFlrKFS[var1]++] = var2;
   }
}
