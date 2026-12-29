package mobius.seedgen.p3e22e553;

import java.util.Arrays;

final class CyzKOxcDvQ {
   private int feQaVrNIzB;
   private int layers;
   private byte[] fCUTEQSGTb = new byte[0];
   private byte[] flPBgIgghd = new byte[0];
   private final int[][] fUooNeSfBI = new int[16][];
   private final int[] ftyaTxqfLr = new int[16];

   void reset(int var1, int var2) {
      this.feQaVrNIzB = var1;
      this.layers = var2;
      int var3 = var1 * var1 * var2;
      if (this.fCUTEQSGTb.length < var3) {
         this.fCUTEQSGTb = new byte[var3];
         this.flPBgIgghd = new byte[var3];
      } else {
         Arrays.fill(this.fCUTEQSGTb, 0, var3, (byte)0);
         Arrays.fill(this.flPBgIgghd, 0, var3, (byte)0);
      }

      Arrays.fill(this.ftyaTxqfLr, 0);
   }

   void mYPGxaFWSn(int var1, int var2, int var3, int var4) {
      int var5 = var1 * this.layers + var2;
      this.fCUTEQSGTb[var5] = (byte)var3;
      if (var4 > this.flPBgIgghd[var5]) {
         this.flPBgIgghd[var5] = (byte)var4;
         if (var4 > 1) {
            this.mkWmVfFlLW(var4, var5);
         }
      }
   }

   byte[] mFTwRzCiwb() {
      return this.flPBgIgghd;
   }

   int mFObiUqsRd(int var1, int var2) {
      return this.flPBgIgghd[var1 * this.layers + var2];
   }

   void muwnoalpts(int var1) {
      int var2 = this.layers;
      int var3 = this.feQaVrNIzB;
      int var4 = var3 * var2;
      byte[] var5 = this.flPBgIgghd;
      byte[] var6 = this.fCUTEQSGTb;

      for (int var7 = 15; var7 > 1; var7--) {
         int[] var8 = this.fUooNeSfBI[var7];

         for (int var9 = 0; var9 < this.ftyaTxqfLr[var7]; var9++) {
            int var10 = var8[var9];
            if (var5[var10] == var7) {
               int var11 = var10 % var2;
               int var12 = var10 / var2;
               int var13 = var12 % var3;
               int var14 = var12 / var3;
               if (var11 > 0) {
                  this.mLmapdmYvz(var10 - 1, var7 - Math.max(1, var6[var10 - 1]));
               }

               if (var11 < var2 - 1) {
                  this.mLmapdmYvz(var10 + 1, var7 - Math.max(1, var6[var10 + 1]));
               }

               if (var1 < 15) {
                  if (var13 > 0) {
                     this.mLmapdmYvz(var10 - var2, var7 - var1 * Math.max(1, var6[var10 - var2]));
                  }

                  if (var13 < var3 - 1) {
                     this.mLmapdmYvz(var10 + var2, var7 - var1 * Math.max(1, var6[var10 + var2]));
                  }

                  if (var14 > 0) {
                     this.mLmapdmYvz(var10 - var4, var7 - var1 * Math.max(1, var6[var10 - var4]));
                  }

                  if (var14 < var3 - 1) {
                     this.mLmapdmYvz(var10 + var4, var7 - var1 * Math.max(1, var6[var10 + var4]));
                  }
               }
            }
         }
      }
   }

   private void mLmapdmYvz(int var1, int var2) {
      if (var2 > this.flPBgIgghd[var1]) {
         this.flPBgIgghd[var1] = (byte)var2;
         if (var2 > 1) {
            this.mkWmVfFlLW(var2, var1);
         }
      }
   }

   private void mkWmVfFlLW(int var1, int var2) {
      int[] var3 = this.fUooNeSfBI[var1];
      if (var3 == null || this.ftyaTxqfLr[var1] == var3.length) {
         this.fUooNeSfBI[var1] = var3 = Arrays.copyOf(var3 == null ? new int[0] : var3, Math.max(1024, var3 == null ? 0 : var3.length * 2));
      }

      var3[this.ftyaTxqfLr[var1]++] = var2;
   }
}
