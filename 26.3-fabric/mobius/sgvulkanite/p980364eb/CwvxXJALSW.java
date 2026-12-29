package mobius.sgvulkanite.p980364eb;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import mobius.sgvulkanite.pc9507663.CMTbfRszSn;

public final class CwvxXJALSW {
   static final int fafvHSTIrX = 32768;
   static final int fqMbMkOoJK = 134217728;
   static final int fUzinSawxp = 268435456;
   static final boolean fCMmbwylAw = !"false".equals(System.getProperty("sgvulkanite.mergemodels"));
   private static final int fPyuIeiawh = 8192;
   private static final int fhrSyDLFDn = 16384;
   static final boolean ON = !"false".equals(System.getProperty("sgvulkanite.bakemodellight"));
   private static final int[][] fjDcFqZbJd = new int[][]{{0, -1, 0}, {0, 1, 0}, {0, 0, -1}, {0, 0, 1}, {-1, 0, 0}, {1, 0, 0}};
   private static final int[] fOwdbgNmfZ = new int[]{4, 5, 2, 3, 5, 4, 2, 3, 1, 0, 5, 4, 4, 5, 0, 1, 1, 0, 2, 3, 0, 1, 2, 3};
   private static final int fwVvFZcscY = 16;
   static final AtomicLong fMFoDvvSTL = new AtomicLong();
   static final AtomicLong DONE = new AtomicLong();
   private final int[] faSBRLCNEA;
   private final int frkMDqhYhC;
   private final int fPSgHYCVzO;
   private float fgFlqXtuxl;
   private float fjSMAXRUot;
   private final float[][] foFLxtCabI = new float[10][4];
   private final float[] fttNOqvJLH = new float[2];
   private final float[] fkFUtyqyVt = new float[4];
   private final float[] fiugqdAPdA = new float[4];
   private final float[] fgYMEdkgxA = new float[4];
   private final float[] fvCTKkLTDW = new float[3];
   static final AtomicLong fqZMpobobP = new AtomicLong();

   public static String stats() {
      long var0 = fMFoDvvSTL.get();
      return DONE.get()
         + " of "
         + var0
         + " model quads w/ baked light ("
         + (var0 == 0L ? 0L : DONE.get() * 100L / var0)
         + "%), "
         + fqZMpobobP.get()
         + " joined into tall ones";
   }

   private CwvxXJALSW(int[] var1, int var2, int var3) {
      this.faSBRLCNEA = var1;
      this.frkMDqhYhC = var2;
      this.fPSgHYCVzO = var3;
   }

   static void mvRvaMAzOI(int[] var0, int[] var1, int var2, int var3, CMTbfRszSn var4) {
      int[] var5 = var4.geometryData();
      if (var5 != null) {
         CwvxXJALSW var6 = new CwvxXJALSW(var1, var2, var3);

         for (byte var7 = 0; var7 + 8 <= var0.length; var7 += 8) {
            int var8 = var0[var7];
            int var9 = var0[var7 + 1];
            int var10 = var8 - var2;
            int var11 = var9 - var3;
            if (var10 >= 1 && var11 >= 1 && var10 <= 30 && var11 <= 30) {
               int var12 = var0[var7 + 3] & 16383;
               if (var4.blockLight(var12) == 0) {
                  int var13 = var0[var7 + 2] >>> 14 & 8191;
                  if (var13 < var4.geometryQuads(var12)) {
                     int var14 = (var4.geometryFirst(var12) + var13) * 16;
                     if (var14 + 32 <= var5.length) {
                        int var15 = var5[var14 + 1] >>> 16;
                        boolean var16 = (var15 & 32768) != 0;
                        int var17 = (var0[var7 + 2] & 16383) - 4096;
                        int var18 = var0[var7 + 3] >>> 24 & 0xFF;
                        var6.fgFlqXtuxl = (var18 & 15) * 16.0F;
                        var6.fjSMAXRUot = (var18 >> 4) * 16.0F;
                        boolean var19 = (var15 & 512) != 0;
                        if (!var16 || (var5[var14 + 16 + 1] >>> 16 & 512) != 0 == var19) {
                           long var20 = var6.mVrXJAjAEy(var5, var14, var8, var17, var9);
                           long var22 = var16 ? var6.mVrXJAjAEy(var5, var14 + 16, var8, var17, var9) : 0L;
                           if (var20 >= 0L && var22 >= 0L) {
                              var0[var7 + 3] = var0[var7 + 3] | 32768;
                              if (!var19) {
                                 var0[var7 + 2] = var0[var7 + 2] | 134217728;
                              }

                              DONE.incrementAndGet();
                              var0[var7 + 4] = (int)var20;
                              var0[var7 + 5] = (int)(var20 >>> 32);
                              var0[var7 + 6] = (int)var22;
                              var0[var7 + 7] = (int)(var22 >>> 32);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private long mVrXJAjAEy(int[] var1, int var2, int var3, int var4, int var5) {
      int var6 = var1[var2 + 1] >>> 16;
      if ((var6 & 8192) != 0) {
         return -1L;
      }

      int var7 = var6 & 7;
      boolean var8 = (var6 & 512) != 0;
      float[] var9 = new float[4];
      float[] var10 = new float[4];
      float[] var11 = new float[4];
      float var12 = 1.0E9F;
      float var13 = 1.0E9F;
      float var14 = 1.0E9F;
      float var15 = -1.0E9F;
      float var16 = -1.0E9F;
      float var17 = -1.0E9F;

      for (int var18 = 0; var18 < 4; var18++) {
         int var19 = var1[var2 + var18 * 4];
         int var20 = var1[var2 + var18 * 4 + 1];
         var9[var18] = (var19 & 65535) / 8192.0F - 1.0F;
         var10[var18] = (var19 >>> 16) / 8192.0F - 1.0F;
         var11[var18] = (var20 & 65535) / 8192.0F - 1.0F;
         if (var9[var18] < -1.0F || var9[var18] >= 2.0F || var11[var18] < -1.0F || var11[var18] >= 2.0F) {
            return -1L;
         }

         var12 = Math.min(var12, var9[var18]);
         var13 = Math.min(var13, var10[var18]);
         var14 = Math.min(var14, var11[var18]);
         var15 = Math.max(var15, var9[var18]);
         var16 = Math.max(var16, var10[var18]);
         var17 = Math.max(var17, var11[var18]);
      }

      long var28 = 0L;

      for (int var29 = 0; var29 < 4; var29++) {
         if (!var8) {
            int[] var21 = fjDcFqZbJd[var7];
            float var22 = var9[var29] * var21[0] + var10[var29] * var21[1] + var11[var29] * var21[2];
            boolean var23 = Math.abs(var22 - (float)Math.floor(var22 + 0.5F)) > 0.002F;
            float var24 = var23 ? -0.001F : 0.5F;
            int var25 = this.mvxuKaEXnN(
               var3 + (int)Math.floor(var9[var29] + var21[0] * var24),
               var4 + (int)Math.floor(var10[var29] + var21[1] * var24),
               var5 + (int)Math.floor(var11[var29] + var21[2] * var24)
            );
            int var26 = var25 > 255 ? Math.round(this.fgFlqXtuxl / 16.0F) : var25 & 15;
            int var27 = var25 > 255 ? Math.round(this.fjSMAXRUot / 16.0F) : var25 >> 4;
            var28 |= (long)(var26 * 4 | var27 * 4 << 6) << var29 * 16;
         } else {
            this.mGckbzImrE(var3, var4, var5, var7, var9[var29], var10[var29], var11[var29], var12, var13, var14, var15, var16, var17);
            int var30 = Math.clamp(Math.round(this.fvCTKkLTDW[1] * 0.25F), 0, 63);
            int var31 = Math.clamp(Math.round(this.fvCTKkLTDW[2] * 0.25F), 0, 63);
            int var32 = Math.clamp(Math.round((1.0F - this.fvCTKkLTDW[0]) * 20.0F), 0, 15);
            var28 |= (long)(var30 | var31 << 6 | var32 << 12) << var29 * 16;
         }
      }

      return var28;
   }

   private void cell(int var1, int var2, int var3, float[] var4) {
      var4[0] = 1.0F;
      var4[1] = 0.0F;
      var4[2] = this.fgFlqXtuxl;
      var4[3] = this.fjSMAXRUot;
      int var5 = var1 - this.frkMDqhYhC;
      int var6 = var3 - this.fPSgHYCVzO;
      if (var5 >= 0 && var6 >= 0 && var5 < 32 && var6 < 32) {
         int[] var7 = this.faSBRLCNEA;
         int var8 = var6 << 5 | var5;
         int var9 = var7[1024 + var8];
         if (var9 != 0) {
            if ((var9 & 1073741824) != 0) {
               int var10 = (var9 & 4095) - 2048;
               if (var2 >= var10 && var2 < var10 + (var9 >>> 12 & 4095)) {
                  solid(var4);
                  return;
               }
            } else {
               int var17 = 2049 + (var9 & 1048575);
               int var11 = Math.min(var9 >>> 20 & 2047, 64);

               for (int var12 = 0; var12 < var11; var12++) {
                  int var13 = var7[var17 + var12];
                  int var14 = (var13 & 4095) - 2048;
                  if (var2 < var14) {
                     break;
                  }

                  if (var2 < var14 + (var13 >>> 12 & 4095)) {
                     solid(var4);
                     return;
                  }
               }
            }
         }

         var9 = var7[var8];
         if (var9 != 0) {
            int var18 = 2049 + (var9 & 1048575);
            int var19 = Math.min(var9 >>> 20 & 2047, 64);

            for (int var20 = 0; var20 < var19; var20++) {
               int var21 = var7[var18 + var20];
               int var22 = (var21 & 4095) - 2048;
               if (var2 < var22) {
                  break;
               }

               if (var2 < var22 + (var21 >>> 12 & 4095)) {
                  int var15 = var21 >>> 24;
                  var4[2] = (var15 & 15) * 16.0F;
                  var4[3] = (var15 >> 4) * 16.0F;
                  return;
               }
            }
         }
      }
   }

   private int mvxuKaEXnN(int var1, int var2, int var3) {
      int var4 = var1 - this.frkMDqhYhC;
      int var5 = var3 - this.fPSgHYCVzO;
      if (var4 >= 0 && var5 >= 0 && var4 < 32 && var5 < 32) {
         int var6 = this.faSBRLCNEA[var5 << 5 | var4];
         if (var6 == 0) {
            return 256;
         }

         int var7 = 2049 + (var6 & 1048575);
         int var8 = Math.min(var6 >>> 20 & 2047, 64);

         for (int var9 = 0; var9 < var8; var9++) {
            int var10 = this.faSBRLCNEA[var7 + var9];
            int var11 = (var10 & 4095) - 2048;
            if (var2 < var11) {
               break;
            }

            if (var2 < var11 + (var10 >>> 12 & 4095)) {
               return var10 >>> 24;
            }
         }

         return 256;
      } else {
         return 256;
      }
   }

   static int[] mJEqpbvAhO(int[] var0, CMTbfRszSn var1) {
      int[] var2 = var1.geometryData();
      int var3 = var0.length / 8;
      if (var2 != null && var3 >= 2 && fCMmbwylAw) {
         int[] var4 = new int[var0.length];
         int var5 = 0;
         int var6 = 0;

         while (var6 < var3) {
            int var7 = var6 * 8;
            long var8 = mDIbCSJjqf(var0, var7, var1, var2);
            int var10 = 1;
            if (var8 != -1L) {
               while (var6 + var10 < var3) {
                  int var11 = (var6 + var10) * 8;
                  if (var0[var11] != var0[var7]
                     || var0[var11 + 1] != var0[var7 + 1]
                     || var0[var11 + 3] != var0[var7 + 3]
                     || (var0[var11 + 2] & -16384) != (var0[var7 + 2] & -16384)
                     || (var0[var11 + 2] & 16383) != (var0[var7 + 2] + var10 & 16383)
                     || mDIbCSJjqf(var0, var11, var1, var2) != var8) {
                     break;
                  }

                  var10++;
               }
            }

            int var12 = var5 * 8;
            System.arraycopy(var0, var7, var4, var12, 8);
            if (var10 > 1) {
               var4[var12 + 2] = var4[var12 + 2] | 268435456;
               var4[var12 + 4] = (int)var8;
               var4[var12 + 5] = (int)(var8 >>> 32);
               var4[var12 + 6] = var10;
               var4[var12 + 7] = 0;
               fqZMpobobP.addAndGet(var10 - 1);
            }

            var5++;
            var6 += var10;
         }

         return Arrays.copyOf(var4, var5 * 8);
      } else {
         return var0;
      }
   }

   private static long mDIbCSJjqf(int[] var0, int var1, CMTbfRszSn var2, int[] var3) {
      if ((var0[var1 + 3] & 32768) != 0 && (var0[var1 + 2] & 268435456) == 0) {
         int var4 = var0[var1 + 3] & 16383;
         int var5 = var0[var1 + 2] >>> 14 & 8191;
         int var6 = (var2.geometryFirst(var4) + var5) * 16;
         boolean var7 = (var3[var6 + 1] >>> 16 & 32768) != 0;
         int var8 = mffAZANtQj(var3, var6, var0[var1 + 4], var0[var1 + 5]);
         if (var8 == -1) {
            return -1L;
         }

         if (!var7) {
            return var8 & 4294967295L;
         }

         int var9 = mffAZANtQj(var3, var6 + 16, var0[var1 + 6], var0[var1 + 7]);
         return var9 == -1 ? -1L : var8 & 4294967295L | (long)var9 << 32;
      } else {
         return -1L;
      }
   }

   private static int mffAZANtQj(int[] var0, int var1, int var2, int var3) {
      int var4 = 0;

      for (int var5 = 0; var5 < 4; var5++) {
         int var6 = var0[var1 + var5 * 4] >>> 16;
         if (var6 == 8192) {
            var4++;
         } else if (var6 != 16384) {
            return -1;
         }
      }

      if (var4 != 2) {
         return -1;
      }

      int[] var17 = new int[]{var2 & 65535, var2 >>> 16, var3 & 65535, var3 >>> 16};
      int var18 = 0;
      int var7 = 0;
      boolean var8 = false;
      boolean var9 = false;
      int var10 = -1;
      int var11 = -1;

      for (int var12 = 0; var12 < 4; var12++) {
         int var13 = var0[var1 + var12 * 4] >>> 16;
         int var14 = var0[var1 + var12 * 4 + 3];
         if (var13 == 8192) {
            if (var8 && var14 != var18) {
               return -1;
            }

            var18 = var14;
            var8 = true;
         } else {
            if (var9 && var14 != var7) {
               return -1;
            }

            var7 = var14;
            var9 = true;
         }

         int var15 = -1;

         for (int var16 = 0; var16 < 4; var16++) {
            if (var16 != var12
               && var0[var1 + var16 * 4] >>> 16 != var13
               && (var0[var1 + var16 * 4] & 65535) == (var0[var1 + var12 * 4] & 65535)
               && (var0[var1 + var16 * 4 + 1] & 65535) == (var0[var1 + var12 * 4 + 1] & 65535)) {
               var15 = var16;
            }
         }

         if (var15 < 0 || var0[var1 + var15 * 4 + 2] != var0[var1 + var12 * 4 + 2] || var17[var15] != var17[var12]) {
            return -1;
         }

         boolean var19 = (var0[var1] & 65535) == (var0[var1 + var12 * 4] & 65535) && (var0[var1 + 1] & 65535) == (var0[var1 + var12 * 4 + 1] & 65535);
         if (var19) {
            var10 = var17[var12];
         } else {
            var11 = var17[var12];
         }
      }

      return var18 != var7 && var10 >= 0 && var11 >= 0 ? var10 | var11 << 16 : -1;
   }

   private static void solid(float[] var0) {
      var0[0] = 0.2F;
      var0[1] = 1.0F;
      var0[2] = 0.0F;
      var0[3] = 0.0F;
   }

   private static float mLPIXJCTzj(float var0, float var1) {
      return var0 == 0.0F ? var1 : (var1 == 0.0F ? var0 : Math.min(var0, var1));
   }

   private static float mgtTISvzQz(float var0, float var1, float var2, float var3) {
      if (var0 == 0.0F || var1 == 0.0F || var2 == 0.0F || var3 == 0.0F) {
         float var4 = mLPIXJCTzj(mLPIXJCTzj(var0, var1), mLPIXJCTzj(var2, var3));
         var0 = Math.max(var0, var4);
         var1 = Math.max(var1, var4);
         var2 = Math.max(var2, var4);
         var3 = Math.max(var3, var4);
      }

      return (float)Math.floor((var0 + var1 + var2 + var3) * 0.25F);
   }

   private void mnGxWlkhVo(int var1, int var2, int var3, int var4, boolean var5) {
      int[] var6 = fjDcFqZbJd[var4];
      int var7 = var5 ? var1 + var6[0] : var1;
      int var8 = var5 ? var2 + var6[1] : var2;
      int var9 = var5 ? var3 + var6[2] : var3;
      float[][] var10 = this.foFLxtCabI;
      float[] var11 = var10[0];
      this.cell(var7, var8, var9, var11);
      if (var5 && var11[1] > 0.5F) {
         this.cell(var1, var2, var3, var10[9]);
         this.fttNOqvJLH[0] = var10[9][2];
         this.fttNOqvJLH[1] = var10[9][3];
      } else {
         this.fttNOqvJLH[0] = var11[2];
         this.fttNOqvJLH[1] = var11[3];
      }

      int[] var12 = fjDcFqZbJd[fOwdbgNmfZ[var4 * 4]];
      int[] var13 = fjDcFqZbJd[fOwdbgNmfZ[var4 * 4 + 1]];
      int[] var14 = fjDcFqZbJd[fOwdbgNmfZ[var4 * 4 + 2]];
      int[] var15 = fjDcFqZbJd[fOwdbgNmfZ[var4 * 4 + 3]];
      float[] var16 = var10[1];
      float[] var17 = var10[2];
      float[] var18 = var10[3];
      float[] var19 = var10[4];
      this.cell(var7 + var12[0], var8 + var12[1], var9 + var12[2], var16);
      this.cell(var7 + var13[0], var8 + var13[1], var9 + var13[2], var17);
      this.cell(var7 + var14[0], var8 + var14[1], var9 + var14[2], var18);
      this.cell(var7 + var15[0], var8 + var15[1], var9 + var15[2], var19);
      float[] var20 = this.mlClApbjaF(var18, var16, var16, var7, var8, var9, var12, var14, var10[5]);
      float[] var21 = this.mlClApbjaF(var19, var16, var16, var7, var8, var9, var12, var15, var10[6]);
      float[] var22 = this.mlClApbjaF(var18, var17, var17, var7, var8, var9, var13, var14, var10[7]);
      float[] var23 = this.mlClApbjaF(var19, var17, var17, var7, var8, var9, var13, var15, var10[8]);
      this.fkFUtyqyVt[0] = (var19[0] + var16[0] + var21[0] + var11[0]) * 0.25F;
      this.fkFUtyqyVt[1] = (var18[0] + var16[0] + var20[0] + var11[0]) * 0.25F;
      this.fkFUtyqyVt[2] = (var18[0] + var17[0] + var22[0] + var11[0]) * 0.25F;
      this.fkFUtyqyVt[3] = (var19[0] + var17[0] + var23[0] + var11[0]) * 0.25F;

      for (int var24 = 0; var24 < 2; var24++) {
         float[] var25 = var24 == 0 ? this.fiugqdAPdA : this.fgYMEdkgxA;
         int var26 = 2 + var24;
         float var27 = this.fttNOqvJLH[var24];
         var25[0] = mgtTISvzQz(var19[var26], var16[var26], var21[var26], var27);
         var25[1] = mgtTISvzQz(var18[var26], var16[var26], var20[var26], var27);
         var25[2] = mgtTISvzQz(var18[var26], var17[var26], var22[var26], var27);
         var25[3] = mgtTISvzQz(var19[var26], var17[var26], var23[var26], var27);
      }
   }

   private float[] mlClApbjaF(float[] var1, float[] var2, float[] var3, int var4, int var5, int var6, int[] var7, int[] var8, float[] var9) {
      if (var1[1] > 0.5F && var2[1] > 0.5F) {
         return var3;
      }

      this.cell(var4 + var7[0] + var8[0], var5 + var7[1] + var8[1], var6 + var7[2] + var8[2], var9);
      return var9;
   }

   private static float mQSTiUoEld(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   private void mGckbzImrE(
      int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, float var13
   ) {
      boolean var14;
      boolean var15;
      if (var4 < 2) {
         var14 = var9 == var12;
         var15 = var4 == 0 ? var9 < 1.0E-4F : var12 > 0.9999F;
      } else if (var4 < 4) {
         var14 = var10 == var13;
         var15 = var4 == 2 ? var10 < 1.0E-4F : var13 > 0.9999F;
      } else {
         var14 = var8 == var11;
         var15 = var4 == 4 ? var8 < 1.0E-4F : var11 > 0.9999F;
      }

      float var16 = mQSTiUoEld(var5);
      float var17 = mQSTiUoEld(var6);
      float var18 = mQSTiUoEld(var7);
      float var19;
      if (!var14 || !var15 && !(this.shade(var1, var2, var3) < 1.0F)) {
         var19 = var4 == 0 ? var17 : (var4 == 1 ? 1.0F - var17 : (var4 == 2 ? var18 : (var4 == 3 ? 1.0F - var18 : (var4 == 4 ? var16 : 1.0F - var16))));
      } else {
         var19 = 0.0F;
      }

      float var20;
      float var21;
      switch (var4) {
         case 0:
            var20 = var18;
            var21 = 1.0F - var16;
            break;
         case 1:
            var20 = var18;
            var21 = var16;
            break;
         case 2:
            var20 = 1.0F - var16;
            var21 = var17;
            break;
         case 3:
            var20 = var17;
            var21 = 1.0F - var16;
            break;
         case 4:
            var20 = var18;
            var21 = var17;
            break;
         default:
            var20 = var18;
            var21 = 1.0F - var17;
      }

      float var22 = var21 * var20;
      float var23 = var21 * (1.0F - var20);
      float var24 = (1.0F - var21) * (1.0F - var20);
      float var25 = (1.0F - var21) * var20;
      float var26 = 0.0F;
      float var27 = 0.0F;
      float var28 = 0.0F;
      float var29 = 0.0F;
      float var30 = 0.0F;
      float var31 = 0.0F;
      if (var19 < 0.99999F) {
         this.mnGxWlkhVo(var1, var2, var3, var4, true);
         var26 = mjwLzesYPw(this.fkFUtyqyVt, var22, var23, var24, var25);
         var27 = mjwLzesYPw(this.fiugqdAPdA, var22, var23, var24, var25);
         var28 = mjwLzesYPw(this.fgYMEdkgxA, var22, var23, var24, var25);
      }

      if (var19 > 1.0E-5F) {
         this.mnGxWlkhVo(var1, var2, var3, var4, false);
         var29 = mjwLzesYPw(this.fkFUtyqyVt, var22, var23, var24, var25);
         var30 = mjwLzesYPw(this.fiugqdAPdA, var22, var23, var24, var25);
         var31 = mjwLzesYPw(this.fgYMEdkgxA, var22, var23, var24, var25);
      }

      float var32;
      float var33;
      float var34;
      if (Math.abs(var19) < 1.0E-5F) {
         var32 = var26;
         var33 = var27;
         var34 = var28;
      } else if (Math.abs(var19 - 1.0F) < 1.0E-5F) {
         var32 = var29;
         var33 = var30;
         var34 = var31;
      } else {
         var32 = var29 * var19 + var26 * (1.0F - var19);
         var33 = var30 * var19 + var27 * (1.0F - var19);
         var34 = var31 * var19 + var28 * (1.0F - var19);
      }

      this.fvCTKkLTDW[0] = var32;
      this.fvCTKkLTDW[1] = (float)Math.floor(var33);
      this.fvCTKkLTDW[2] = (float)Math.floor(var34);
   }

   private static float mjwLzesYPw(float[] var0, float var1, float var2, float var3, float var4) {
      return var0[0] * var1 + var0[1] * var2 + var0[2] * var3 + var0[3] * var4;
   }

   private float shade(int var1, int var2, int var3) {
      float[] var4 = this.foFLxtCabI[9];
      this.cell(var1, var2, var3, var4);
      return var4[0];
   }
}
