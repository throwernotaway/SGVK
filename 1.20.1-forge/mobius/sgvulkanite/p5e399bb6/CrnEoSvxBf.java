package mobius.sgvulkanite.p5e399bb6;

import java.util.Arrays;

public final class CrnEoSvxBf {
   private static long[] sections = new long[4096];
   private static int count;
   private static boolean fSziVxnGUv = true;
   private static long fnBljelVtv;
   private static long fQyQbjeVLC = 1L;
   private static int frJaJrXyvH = -1;
   private static boolean fwQsWJcPwp = true;
   private static int[] columns = new int[0];
   private static int fMcHqiatVF;
   private static int fTutPHgAwO;
   private static int fiACEUHXtu;
   public static volatile boolean fXmdeaBjgC;
   private static long[] fnTkcCSbEZ = new long[0];
   private static int[] fcgQhdRGWu = new int[64];
   private static long fzWjvqPOda;
   private static int fsharKGbUe = -1;

   private CrnEoSvxBf() {
   }

   public static void reset() {
      count = 0;
      fnBljelVtv = 0L;
      fSziVxnGUv = true;
   }

   public static void mEpGzahYjS(int var0, int var1, int var2) {
      if (count == sections.length) {
         sections = Arrays.copyOf(sections, count * 2);
      }

      long var3 = (long)(var0 + 2097152) << 42 | (long)(var2 + 2097152) << 20 | var1 + 524288;
      sections[count++] = var3;
      fnBljelVtv = fnBljelVtv * -7046029254386353131L + var3;
      fSziVxnGUv = true;
   }

   public static void mKdBMzKYnX(int[] var0, int var1, int var2, int var3) {
      columns = var0;
      fMcHqiatVF = var1;
      fTutPHgAwO = var2;
      fiACEUHXtu = var3;
      fwQsWJcPwp = true;
      fSziVxnGUv = true;
   }

   public static String mzeApKhJiU() {
      StringBuilder var0 = new StringBuilder();
      int[] var1 = mFNwkMcBue();

      for (byte var2 = 0; var2 + 3 < var1.length; var2 += 4) {
         var0.append(var1[var2]).append(',').append(var1[var2 + 2]).append(':').append(var1[var2 + 1]).append('-').append(var1[var2 + 3]).append(' ');
      }

      return var0.toString();
   }

   public static boolean mQwhwnZyxc(int var0, int var1, int var2) {
      long var3 = (long)(var0 + 2097152) << 42 | (long)(var2 + 2097152) << 20 | var1 + 524288;

      for (int var5 = 0; var5 < count; var5++) {
         if (sections[var5] == var3) {
            return true;
         }
      }

      return false;
   }

   public static int mGrINSWEUX() {
      return count;
   }

   public static void mgGBMnLwNi() {
      fSziVxnGUv = true;
   }

   public static boolean mcKHedlSdL() {
      boolean var0 = fSziVxnGUv;
      fSziVxnGUv = false;
      return var0;
   }

   public static int[] mFNwkMcBue() {
      return Arrays.copyOf(fcgQhdRGWu, mGTvxjszmF());
   }

   public static int[] mBvpNzqJvp() {
      return fcgQhdRGWu;
   }

   public static long mQOwGOZKYY() {
      return fzWjvqPOda;
   }

   public static int mGTvxjszmF() {
      if (!fwQsWJcPwp && !fXmdeaBjgC && fnBljelVtv == fQyQbjeVLC && count == frJaJrXyvH && fsharKGbUe >= 0) {
         return fsharKGbUe;
      }

      fwQsWJcPwp = false;
      fQyQbjeVLC = fnBljelVtv;
      frJaJrXyvH = count;
      fsharKGbUe = mVfsTgBeEr();
      return fsharKGbUe;
   }

   private static int mVfsTgBeEr() {
      if (fnTkcCSbEZ.length < count) {
         fnTkcCSbEZ = new long[Math.max(count, fnTkcCSbEZ.length * 2)];
      }

      System.arraycopy(sections, 0, fnTkcCSbEZ, 0, count);
      Arrays.sort(fnTkcCSbEZ, 0, count);
      int var0 = Math.max(4, (count + fMcHqiatVF) * 4);
      if (fcgQhdRGWu.length < var0) {
         fcgQhdRGWu = new int[Math.max(var0, fcgQhdRGWu.length * 2)];
      }

      int[] var1 = fcgQhdRGWu;
      int var2 = 0;
      int var3 = 0;

      while (var3 < count) {
         long var4 = fnTkcCSbEZ[var3] >>> 20;
         int var6 = (int)(fnTkcCSbEZ[var3] & 1048575L);
         int var7 = var6 + 1;

         int var8;
         for (var8 = var3 + 1; var8 < count && fnTkcCSbEZ[var8] >>> 20 == var4 && (int)(fnTkcCSbEZ[var8] & 1048575L) <= var7; var8++) {
            var7 = Math.max(var7, (int)(fnTkcCSbEZ[var8] & 1048575L) + 1);
         }

         var1[var2++] = (int)(var4 >>> 22) - 2097152;
         var1[var2++] = var6 - 524288;
         var1[var2++] = (int)(var4 & 4194303L) - 2097152;
         var1[var2++] = var7 - 524288;
         var3 = var8;
      }

      var3 = var2;

      for (int var16 = 0; var16 < fMcHqiatVF; var16++) {
         int var5 = columns[var16 * 2];
         int var18 = columns[var16 * 2 + 1];
         int var20 = fXmdeaBjgC ? Integer.MIN_VALUE : mfdyNIEujP(var1, var3, var5, var18);
         int var21 = var20 == Integer.MIN_VALUE ? fTutPHgAwO : Math.max(fTutPHgAwO, var20);
         var1[var2++] = var5;
         var1[var2++] = var21;
         var1[var2++] = var18;
         var1[var2++] = fiACEUHXtu;
      }

      long var17 = var2;

      for (int var19 = 0; var19 < var2; var19++) {
         var17 = var17 * -7046029254386353131L + var1[var19];
      }

      fzWjvqPOda = var17;
      return var2;
   }

   private static int mfdyNIEujP(int[] var0, int var1, int var2, int var3) {
      int var4 = 0;
      int var5 = var1 / 4;

      while (var4 < var5) {
         int var6 = var4 + var5 >>> 1;
         int var7 = var0[var6 * 4];
         int var8 = var0[var6 * 4 + 2];
         if (var7 >= var2 && (var7 != var2 || var8 >= var3)) {
            var5 = var6;
         } else {
            var4 = var6 + 1;
         }
      }

      return var4 < var1 / 4 && var0[var4 * 4] == var2 && var0[var4 * 4 + 2] == var3 ? var0[var4 * 4 + 1] : Integer.MIN_VALUE;
   }
}
