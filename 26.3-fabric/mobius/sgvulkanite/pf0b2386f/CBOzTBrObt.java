package mobius.sgvulkanite.pf0b2386f;

import java.io.IOException;
import java.util.Arrays;

final class CBOzTBrObt {
   private CBOzTBrObt() {
   }

   static byte[] mzVPoMMmAE(byte[] var0) {
      int var1 = var0[0] & 255 | (var0[1] & 255) << 8 | (var0[2] & 255) << 16 | (var0[3] & 255) << 24;
      if (var1 >= 0 && var1 <= 16777216) {
         return mIJBUskmiP(var0, 4, var1);
      } else {
         throw new IllegalArgumentException("lz4 size " + var1);
      }
   }

   static byte[] mZXknkYTYs(byte[] var0, int var1) {
      if (var1 >= 0 && var1 <= 67108864) {
         return mIJBUskmiP(var0, 0, var1);
      } else {
         throw new IllegalArgumentException("lz4 size " + var1);
      }
   }

   static byte[] mTmffmMRSs(byte[] var0) throws IOException {
      byte[] var1 = new byte[Math.max(256, var0.length * 4)];
      int var2 = 0;
      int var3 = 0;

      label68:
      while (var3 + 7 <= var0.length) {
         int var4 = mwIWYCMIwW(var0, var3);
         if ((var4 & -16) == 407710288) {
            var3 += 8 + mwIWYCMIwW(var0, var3 + 4);
         } else {
            if (var4 != 407708164) {
               throw new IOException("not lz4 frames");
            }

            var3 += 4;
            int var5 = var0[var3] & 255;
            var3 += 2;
            if ((var5 & 8) != 0) {
               var3 += 8;
            }

            if ((var5 & 1) != 0) {
               var3 += 4;
            }

            var3++;
            boolean var6 = (var5 & 16) != 0;

            while (var3 + 4 <= var0.length) {
               int var7 = mwIWYCMIwW(var0, var3);
               var3 += 4;
               if (var7 == 0) {
                  if ((var5 & 4) != 0) {
                     var3 += 4;
                  }
                  continue label68;
               }

               boolean var8 = var7 < 0;
               var7 &= Integer.MAX_VALUE;
               if (var7 > var0.length - var3) {
                  throw new IOException("lz4 block past the end");
               }

               if (var8) {
                  var1 = mTnmvklNsM(var1, var2 + var7);
                  System.arraycopy(var0, var3, var1, var2, var7);
                  var2 += var7;
               } else {
                  int[] var9 = new int[]{var2};
                  var1 = mKULwHMWpY(var0, var3, var3 + var7, var1, var9);
                  var2 = var9[0];
               }

               var3 += var7 + (var6 ? 4 : 0);
            }

            throw new IOException("lz4 frame ended early");
         }
      }

      return Arrays.copyOf(var1, var2);
   }

   private static int mwIWYCMIwW(byte[] var0, int var1) {
      return var0[var1] & 0xFF | (var0[var1 + 1] & 0xFF) << 8 | (var0[var1 + 2] & 0xFF) << 16 | (var0[var1 + 3] & 0xFF) << 24;
   }

   private static byte[] mTnmvklNsM(byte[] var0, int var1) {
      return var1 <= var0.length ? var0 : Arrays.copyOf(var0, Math.max(var1, var0.length * 2));
   }

   private static byte[] mKULwHMWpY(byte[] var0, int var1, int var2, byte[] var3, int[] var4) throws IOException {
      int var5 = var4[0];

      while (var1 < var2) {
         int var6 = var0[var1++] & 255;
         int var7 = var6 >>> 4;
         int var8;
         if (var7 == 15) {
            do {
               var8 = var0[var1++] & 255;
               var7 += var8;
            } while (var8 == 255);
         }

         var3 = mTnmvklNsM(var3, var5 + var7);
         System.arraycopy(var0, var1, var3, var5, var7);
         var1 += var7;
         var5 += var7;
         if (var1 < var2) {
            var8 = var0[var1] & 255 | (var0[var1 + 1] & 255) << 8;
            var1 += 2;
            int var9 = var6 & 15;
            int var10;
            if (var9 == 15) {
               do {
                  var10 = var0[var1++] & 255;
                  var9 += var10;
               } while (var10 == 255);
            }

            var9 += 4;
            if (var8 != 0 && var8 <= var5) {
               var3 = mTnmvklNsM(var3, var5 + var9);

               for (int var15 = 0; var15 < var9; var15++) {
                  var3[var5 + var15] = var3[var5 - var8 + var15];
               }

               var5 += var9;
               continue;
            }

            throw new IOException("lz4 offset " + var8);
         }
         break;
      }

      var4[0] = var5;
      return var3;
   }

   private static byte[] mIJBUskmiP(byte[] var0, int var1, int var2) {
      byte[] var3 = new byte[var2];
      int var4 = var1;
      int var5 = 0;

      while (var4 < var0.length) {
         int var6 = var0[var4++] & 255;
         int var7 = var6 >>> 4;
         int var8;
         if (var7 == 15) {
            do {
               var8 = var0[var4++] & 255;
               var7 += var8;
            } while (var8 == 255);
         }

         System.arraycopy(var0, var4, var3, var5, var7);
         var4 += var7;
         var5 += var7;
         if (var4 >= var0.length) {
            break;
         }

         var8 = var0[var4] & 255 | (var0[var4 + 1] & 255) << 8;
         var4 += 2;
         int var9 = var6 & 15;
         int var10;
         if (var9 == 15) {
            do {
               var10 = var0[var4++] & 255;
               var9 += var10;
            } while (var10 == 255);
         }

         var9 += 4;

         for (int var16 = 0; var16 < var9; var16++) {
            var3[var5 + var16] = var3[var5 - var8 + var16];
         }

         var5 += var9;
      }

      return var3;
   }
}
