package mobius.sgvulkanite.p70db3921;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.Arrays;

public final class Quads {
   public static final int INTS = 4;
   public static final int BYTES = 16;
   public static final int PACKED_INTS = 2;
   public static final int MAX_SIZE = 32;
   public static final int MAX_HEIGHT = 32;
   public static final int PACKED_MAX_HEIGHT = 32;
   public static final int PACKED_MAX_MODEL = 8192;
   public static final int PACKED_MAX_Y = 2048;
   public static final int STRIP = 16384;
   public static final int PACKED_STRIP = Integer.MIN_VALUE;
   public static final int MODEL_MASK = 16383;
   public static final int GROUP = 64;
   public static final int FLAT_TINT = 32768;
   public static final int GROUP_FLAT_TINT = 4194304;
   private static final ThreadLocal<Quads.Scratch> SCRATCH = ThreadLocal.withInitial(Quads.Scratch::new);

   public static int packY(int var0, int var1) {
      return var1 << 8 | var0 + 32768 << 16;
   }

   public static int packBase(int var0) {
      return (var0 >>> 16) - 32768;
   }

   public static int packShift(int var0) {
      return var0 >>> 8 & 0xFF;
   }

   private Quads() {
   }

   public static void put(IntArrayList var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      put(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, false);
   }

   public static void put(IntArrayList var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, boolean var11) {
      var0.add(var1);
      var0.add(var3);
      var0.add(var2 + 4096 & 16383 | var4 << 14 | var5 - 1 << 17 | var6 - 1 << 22 | var7 << 27);
      var0.add(var8 & 16383 | (var11 ? 16384 : 0) | (var9 & 0xFF) << 16 | (var10 & 0xFF) << 24);
   }

   public static void putPacked(IntArrayList var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      putPacked(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, false);
   }

   public static void putPacked(IntArrayList var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10) {
      var0.add(var1 & 31 | (var2 & 31) << 5 | (var3 & 2047) << 10 | var4 << 21 | (var9 & 0xFF) << 24);
      var0.add(var5 - 1 & 31 | (var6 - 1 & 31) << 5 | (var8 & 0xFF) << 10 | (var7 & 8191) << 18 | (var10 ? Integer.MIN_VALUE : 0));
   }

   public static void groupBox(int[] var0, int var1, int var2, int[] var3, int var4, int var5) {
      int var6 = 32;
      int var7 = 32;
      int var8 = 0;
      int var9 = 0;
      int var10 = Integer.MAX_VALUE;
      int var11 = 0;

      for (int var12 = var1; var12 < var1 + var2; var12++) {
         int var13 = var0[var12 * 2];
         int var14 = var0[var12 * 2 + 1];
         int var15 = var13 & 31;
         int var16 = var13 >>> 5 & 31;
         int var17 = var13 >>> 10 & 2047;
         int var18 = var13 >>> 21 & 7;
         int var19 = (var14 & 31) + 1;
         int var20 = (var14 >>> 5 & 31) + 1;
         int var21 = var20 + (1 << var5) - 1 >> var5;
         int var22;
         int var23;
         int var24;
         int var25;
         if (var18 < 2) {
            var22 = var15 + var19;
            var23 = var16 + var20;
            var24 = var17 - 1;
            var25 = var17 + 1;
         } else if (var18 < 4) {
            var22 = var15 + var19;
            var23 = var16 + 1;
            var24 = var17;
            var25 = var17 + var21;
         } else {
            var22 = var15 + 1;
            var23 = var16 + var19;
            var24 = var17;
            var25 = var17 + var21;
         }

         var6 = Math.min(var6, var15);
         var7 = Math.min(var7, var16);
         var8 = Math.max(var8, Math.min(32, var22));
         var9 = Math.max(var9, Math.min(32, var23));
         var10 = Math.min(var10, var24 - 1);
         var11 = Math.max(var11, var25 + 1);
      }

      var3[var4] = var6 | var7 << 5 | var8 << 10 | var9 << 16;
      var3[var4 + 1] = Math.max(0, var10) & 65535 | (var11 & 65535) << 16;
   }

   public static void sortSpatially(IntArrayList var0, boolean var1, int var2, int var3, int var4) {
      int var5 = var1 ? 2 : 4;
      int var6 = var0.size() / var5;
      if (var6 >= 2) {
         int[] var7 = var0.elements();
         Quads.Scratch var8 = SCRATCH.get();
         long[] var9 = var8.keys(var6);

         for (int var10 = 0; var10 < var6; var10++) {
            int var11;
            int var12;
            int var13;
            if (var1) {
               int var14 = var7[var10 * 2];
               var11 = var14 & 31;
               var12 = var14 >>> 5 & 31;
               var13 = var14 >>> 10 & 2047;
            } else {
               var11 = var7[var10 * 4] - var2 >> var4 & 31;
               var12 = var7[var10 * 4 + 1] - var3 >> var4 & 31;
               var13 = var7[var10 * 4 + 2] & 16383;
            }

            var9[var10] = (long)(spread(var11) | spread(var12) << 1) << 44 | (long)var13 << 32 | var10;
         }

         sortKeys(var9, var6, var8);
         int[] var15 = var8.ints(var6 * var5);

         for (int var16 = 0; var16 < var6; var16++) {
            System.arraycopy(var7, (int)var9[var16] * var5, var15, var16 * var5, var5);
         }

         System.arraycopy(var15, 0, var7, 0, var6 * var5);
      }
   }

   private static void sortKeys(long[] var0, int var1, Quads.Scratch var2) {
      if (var1 < 512) {
         Arrays.sort(var0, 0, var1);
      } else {
         long[] var3 = var2.other(var1);
         int[] var4 = var2.counts;
         long[] var5 = var0;
         long[] var6 = var3;

         for (byte var7 = 32; var7 < 64; var7 += 11) {
            Arrays.fill(var4, 0);

            for (int var8 = 0; var8 < var1; var8++) {
               var4[(int)(var5[var8] >>> var7 & 2047L) + 1]++;
            }

            if (var4[(int)(var5[0] >>> var7 & 2047L) + 1] != var1) {
               for (int var11 = 0; var11 < 2048; var11++) {
                  var4[var11 + 1] = var4[var11 + 1] + var4[var11];
               }

               for (int var12 = 0; var12 < var1; var12++) {
                  long var9 = var5[var12];
                  var6[var4[(int)(var9 >>> var7 & 2047L)]++] = var9;
               }

               long[] var13 = var5;
               var5 = var6;
               var6 = var13;
            }
         }

         if (var5 != var0) {
            System.arraycopy(var5, 0, var0, 0, var1);
         }
      }
   }

   private static int spread(int var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < 5; var2++) {
         var1 |= (var0 >> var2 & 1) << var2 * 2;
      }

      return var1;
   }

   public static int[] solidFirst(int[] var0, int[] var1, Quads.Cuts var2, int[] var3) {
      int[] var4 = new int[var0.length];
      int var5 = 0;

      for (int var6 = 0; var6 < 6; var6++) {
         int var7 = var5;
         int var8 = var1[var6];
         int var9 = var7 * 4;

         for (int var10 = 0; var10 < 2; var10++) {
            for (int var11 = var7; var11 < var7 + var8; var11++) {
               int var12 = var0[var11 * 4 + 3] & 16383;
               boolean var13 = (var0[var11 * 4 + 2] >>> 27 & 31) == 0;
               if (var2.cuts(var12, var6, var13) == (var10 == 1)) {
                  System.arraycopy(var0, var11 * 4, var4, var9, 4);
                  var9 += 4;
               }
            }

            if (var10 == 0) {
               var3[var6] = var9 / 4 - var7;
            }
         }

         var5 += var8;
      }

      System.arraycopy(var0, var5 * 4, var4, var5 * 4, var0.length - var5 * 4);
      return var4;
   }

   public static int[][] fullGroupBoxes(int[] var0, int[] var1) {
      int[][] var2 = new int[6][];
      int var3 = 0;

      for (int var4 = 0; var4 < 6; var4++) {
         int var5 = (var1[var4] + 64 - 1) / 64;
         int[] var6 = new int[var5 * 6];

         for (int var7 = 0; var7 < var5; var7++) {
            int var8 = Integer.MAX_VALUE;
            int var9 = Integer.MAX_VALUE;
            int var10 = Integer.MAX_VALUE;
            int var11 = Integer.MIN_VALUE;
            int var12 = Integer.MIN_VALUE;
            int var13 = Integer.MIN_VALUE;
            int var14 = Math.min(var1[var4], (var7 + 1) * 64);

            for (int var15 = var3 + var7 * 64; var15 < var3 + var14; var15++) {
               int var16 = var0[var15 * 4];
               int var17 = var0[var15 * 4 + 1];
               int var18 = var0[var15 * 4 + 2];
               int var19 = (var18 & 16383) - 4096;
               int var20 = var18 >>> 14 & 7;
               int var21 = 1 << (var18 >>> 27 & 31);
               int var22 = ((var18 >>> 17 & 31) + 1) * var21;
               int var23 = (var18 >>> 22 & 31) + 1;
               int var24;
               int var25;
               int var26;
               int var27;
               if (var20 < 2) {
                  var24 = var16 + var22;
                  var27 = var17 + var23 * var21;
                  var25 = var19 - 1;
                  var26 = var19 + 1;
               } else if (var20 < 4) {
                  var24 = var16 + var22;
                  var27 = var17 + var21;
                  var25 = var19;
                  var26 = var19 + var23;
               } else {
                  var24 = var16 + var21;
                  var27 = var17 + var22;
                  var25 = var19;
                  var26 = var19 + var23;
               }

               var8 = Math.min(var8, var16);
               var10 = Math.min(var10, var17);
               var11 = Math.max(var11, var24);
               var13 = Math.max(var13, var27);
               var9 = Math.min(var9, var25 - 1);
               var12 = Math.max(var12, var26 + 1);
            }

            var6[var7 * 6] = var8;
            var6[var7 * 6 + 1] = var9;
            var6[var7 * 6 + 2] = var10;
            var6[var7 * 6 + 3] = var11;
            var6[var7 * 6 + 4] = var12;
            var6[var7 * 6 + 5] = var13;
         }

         var2[var4] = var6;
         var3 += var1[var4];
      }

      return var2;
   }

   public static int[] expand(int[] var0, int var1, int var2, int var3, int var4) {
      int var5 = var0.length / 2;
      int[] var6 = new int[var5 * 4];
      int var7 = 1 << var3;

      for (int var8 = 0; var8 < var5; var8++) {
         int var9 = var0[var8 * 2];
         int var10 = var0[var8 * 2 + 1];
         int var11 = ((var9 >>> 10 & 2047) << packShift(var4)) + packBase(var4);
         var6[var8 * 4] = var1 + (var9 & 31) * var7;
         var6[var8 * 4 + 1] = var2 + (var9 >>> 5 & 31) * var7;
         var6[var8 * 4 + 2] = var11 + 4096 & 16383 | (var9 >>> 21 & 7) << 14 | (var10 & 31) << 17 | (var10 >>> 5 & 31) << 22 | var3 << 27;
         var6[var8 * 4 + 3] = var10 >>> 18 & 8191 | ((var10 & -2147483648) != 0 ? 16384 : 0) | (var10 >>> 10 & 0xFF) << 16 | (var9 >>> 24 & 0xFF) << 24;
      }

      return var6;
   }

   public interface Cuts {
      boolean cuts(int var1, int var2, boolean var3);
   }

   private static final class Scratch {
      long[] keys = new long[0];
      long[] other = new long[0];
      int[] ints = new int[0];
      final int[] counts = new int[2049];

      long[] keys(int var1) {
         if (this.keys.length < var1) {
            this.keys = new long[Math.max(var1, this.keys.length * 3 / 2)];
         }

         return this.keys;
      }

      long[] other(int var1) {
         if (this.other.length < var1) {
            this.other = new long[Math.max(var1, this.other.length * 3 / 2)];
         }

         return this.other;
      }

      int[] ints(int var1) {
         if (this.ints.length < var1) {
            this.ints = new int[Math.max(var1, this.ints.length * 3 / 2)];
         }

         return this.ints;
      }
   }
}
