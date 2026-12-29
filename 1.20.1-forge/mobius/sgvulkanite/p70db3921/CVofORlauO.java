package mobius.sgvulkanite.p70db3921;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import mobius.sgvulkanite.p22eee3a4.CcxnCVONeT;

public final class CVofORlauO {
   public static final boolean ON = !"false".equals(System.getProperty("sgvulkanite.bakedlight"));
   static final int fKMGfGIApY = 4;
   static final AtomicLong fdGbmolULz = new AtomicLong();
   static final AtomicLong ffIIQYTdFy = new AtomicLong();
   private static final int[][] fXnecgXKTj = new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}, {-1, -1}, {1, -1}, {-1, 1}, {1, 1}};
   private static final ThreadLocal<int[]> fTzyxYvWDI = ThreadLocal.withInitial(() -> new int[4096]);
   private static final int[][] fTWzGdpFzM = new int[][]{{0, -1, 0}, {0, 1, 0}, {0, 0, -1}, {0, 0, 1}, {-1, 0, 0}, {1, 0, 0}};

   public static String stats() {
      return fdGbmolULz.get() + " baked face cells, " + ffIIQYTdFy.get() * 4L / 1024L + " kb";
   }

   private CVofORlauO() {
   }

   static int[] mLYdkYqghE(int[] var0, int[] var1, int var2, int var3, CcxnCVONeT var4) {
      if (var0.length != 0 && var1.length != 0) {
         int[] var5 = fTzyxYvWDI.get();
         int var6 = 0;

         for (byte var7 = 0; var7 + 4 <= var1.length; var7 += 4) {
            int var8 = var1[var7 + 2];
            int var9 = var8 >>> 14 & 7;
            if (var9 <= 5 && (var8 >>> 27 & 31) == 0) {
               int var10 = var1[var7 + 3] & 16383;
               int var11 = var4.gpuFlags(var10);
               if (((var11 & 32) == 0 || var9 < 2) && (var11 & 128) == 0) {
                  boolean var12 = (var11 & 4096) != 0;
                  int var13 = var4.faceMeta(var10, var9) >>> 16 & 31;
                  float var14 = var13 >= 24 ? (32 - var13) / 9.0F : var13 / 16.0F;
                  int var15 = var1[var7];
                  int var16 = var1[var7 + 1];
                  int var17 = (var8 & 16383) - 4096;
                  int var18 = (var8 >>> 17 & 31) + 1;
                  int var19 = (var8 >>> 22 & 31) + 1;
                  int[] var20 = fTWzGdpFzM[var9];

                  for (int var21 = 0; var21 < var18; var21++) {
                     for (int var22 = 0; var22 < var19; var22++) {
                        float var23 = var21 + 0.5F;
                        float var24 = var22 + 0.5F;
                        float var25;
                        float var26;
                        float var27;
                        switch (var9) {
                           case 0:
                              var25 = var23;
                              var26 = var14;
                              var27 = var24;
                              break;
                           case 1:
                              var25 = var23;
                              var26 = -var14;
                              var27 = var24;
                              break;
                           case 2:
                              var25 = var23;
                              var26 = var24;
                              var27 = var14;
                              break;
                           case 3:
                              var25 = var23;
                              var26 = var24;
                              var27 = 1.0F - var14;
                              break;
                           case 4:
                              var25 = var14;
                              var26 = var24;
                              var27 = var23;
                              break;
                           default:
                              var25 = 1.0F - var14;
                              var26 = var24;
                              var27 = var23;
                        }

                        float var28 = var25 * var20[0] + var26 * var20[1] + var27 * var20[2];
                        boolean var29 = !var12 && Math.abs(var28 - (float)Math.floor(var28 + 0.5F)) > 0.002F;
                        float var30 = var29 ? -0.001F : 0.5F;
                        int var31 = var15 + (int)Math.floor(var25 + var20[0] * var30);
                        int var32 = var17 + (int)Math.floor(var26 + var20[1] * var30);
                        int var33 = var16 + (int)Math.floor(var27 + var20[2] * var30);
                        int var34 = var31 - var2;
                        int var35 = var33 - var3;
                        if (var34 >= 1 && var35 >= 1 && var34 <= 30 && var35 <= 30 && var32 >= -2048 && var32 <= 2047) {
                           if (var6 == var5.length) {
                              var5 = Arrays.copyOf(var5, var5.length * 2);
                              fTzyxYvWDI.set(var5);
                           }

                           var5[var6++] = (var35 << 5 | var34) << 14 | var9 >> 1 << 12 | var32 + 2048;
                        }
                     }
                  }
               }
            }
         }

         if (var6 == 0) {
            return var0;
         }

         Arrays.sort(var5, 0, var6);
         int var39 = 1;

         for (int var40 = 1; var40 < var6; var40++) {
            if (var5[var40] != var5[var39 - 1]) {
               var5[var39++] = var5[var40];
            }
         }

         int[] var41 = var5;
         int var42 = var39;
         short var43 = 1024;
         int[] var44 = Arrays.copyOf(var0, var0.length + var43 + var42 * 4);
         var44[2048] = var0.length;
         int var45 = var0.length + var43;
         int var46 = -1;
         int var47 = 0;

         for (int var48 = 0; var48 < var42; var48++) {
            int var49 = var41[var48];
            int var50 = var49 >>> 14;
            if (var50 != var46) {
               var46 = var50;
               var47 = var48;
            }

            int var51 = var48 - var47 + 1;
            if (var51 < 4096) {
               var44[var0.length + var50] = var47 | var51 << 20;
            }

            int var52 = var50 & 31;
            int var53 = var50 >>> 5;
            int var54 = var49 >>> 12 & 3;
            int var55 = (var49 & 4095) - 2048;
            int var56 = var54 < 2 ? 1 : 0;
            int var57 = var54 < 2 ? 0 : 1;
            int var58 = var54 == 0 ? 0 : 1;
            int var59 = var54 == 0 ? 1 : 0;
            int var60 = var55 + 2048 | var54 << 12;
            int var61 = 0;
            int var62 = 0;

            for (int[] var69 : fXnecgXKTj) {
               if (solid(var0, var52 + var69[0] * var56, var55 + var69[1] * var58, var53 + var69[0] * var57 + var69[1] * var59)) {
                  var61 |= 1 << var62;
               }

               var62++;
            }

            int var64 = 0;
            int var66 = 0;
            int var68 = 0;
            int var70 = 0;

            for (int var71 = -1; var71 <= 1; var71++) {
               for (int var72 = -1; var72 <= 1; var72++) {
                  int var36 = var72 + 1 + (var71 + 1) * 3;
                  int var37 = mjZURiKJfQ(var0, var52 + var72 * var56, var55 + var71 * var58, var53 + var72 * var57 + var71 * var59);
                  if (var37 <= 255) {
                     var64 |= 1 << var36;
                     int var38 = var37 << (var36 & 3) * 8;
                     if (var36 < 4) {
                        var66 |= var38;
                     } else if (var36 < 8) {
                        var68 |= var38;
                     } else {
                        var70 |= var38;
                     }
                  }
               }
            }

            var44[var45] = var60 | var61 << 14 | var64 << 22;
            var44[var45 + 1] = var66;
            var44[var45 + 2] = var68;
            var44[var45 + 3] = var70;
            var45 += 4;
         }

         fdGbmolULz.addAndGet(var42);
         ffIIQYTdFy.addAndGet(var44.length - var0.length);
         return var44;
      } else {
         return var0;
      }
   }

   private static int mjZURiKJfQ(int[] var0, int var1, int var2, int var3) {
      int var4 = var0[var3 << 5 | var1];
      if (var4 == 0) {
         return 256;
      }

      int var5 = 2049 + (var4 & 1048575);
      int var6 = Math.min(var4 >>> 20 & 2047, 64);

      for (int var7 = 0; var7 < var6; var7++) {
         int var8 = var0[var5 + var7];
         int var9 = (var8 & 4095) - 2048;
         if (var2 < var9) {
            break;
         }

         if (var2 < var9 + (var8 >>> 12 & 4095)) {
            return var8 >>> 24;
         }
      }

      return 256;
   }

   private static boolean solid(int[] var0, int var1, int var2, int var3) {
      int var4 = var0[1024 + (var3 << 5 | var1)];
      if (var4 == 0) {
         return false;
      }

      if ((var4 & 1073741824) != 0) {
         int var10 = (var4 & 4095) - 2048;
         return var2 >= var10 && var2 < var10 + (var4 >>> 12 & 4095);
      }

      int var5 = 2049 + (var4 & 1048575);
      int var6 = Math.min(var4 >>> 20 & 2047, 64);

      for (int var7 = 0; var7 < var6; var7++) {
         int var8 = var0[var5 + var7];
         int var9 = (var8 & 4095) - 2048;
         if (var2 < var9) {
            break;
         }

         if (var2 < var9 + (var8 >>> 12 & 4095)) {
            return true;
         }
      }

      return false;
   }
}
