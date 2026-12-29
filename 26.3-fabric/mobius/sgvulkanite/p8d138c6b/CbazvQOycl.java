package mobius.sgvulkanite.p8d138c6b;

import java.util.Arrays;

public final class CbazvQOycl {
   private static long[] fxHwLQwBUJ = new long[4096];
   private static int count;
   private static boolean fPPvyVeiMs = true;
   private static long fNhkpqRoDX;
   private static long fDAtjlgXzr = 1L;
   private static int fsUtkLbZaQ = -1;
   private static boolean ftZKPEOZVT = true;
   private static int[] columns = new int[0];
   private static int fpRnxEwauj;
   private static int fjzrHDaXQX;
   private static int fXaDwdgBsg;
   public static volatile boolean feahkgAeUV;
   private static long[] fGiBEiYTOd = new long[0];
   private static int[] fKTpoNPcZC = new int[64];
   private static long fdTNeCsaSn;
   private static int flohtXsmNZ = -1;

   private CbazvQOycl() {
   }

   public static void reset() {
      count = 0;
      fNhkpqRoDX = 0L;
      fPPvyVeiMs = true;
   }

   public static void mvrXdrLKWh(int var0, int var1, int var2) {
      if (count == fxHwLQwBUJ.length) {
         fxHwLQwBUJ = Arrays.copyOf(fxHwLQwBUJ, count * 2);
      }

      long var3 = (long)(var0 + 2097152) << 42 | (long)(var2 + 2097152) << 20 | var1 + 524288;
      fxHwLQwBUJ[count++] = var3;
      fNhkpqRoDX = fNhkpqRoDX * -7046029254386353131L + var3;
      fPPvyVeiMs = true;
   }

   public static void mFMZRwjIaM(int[] var0, int var1, int var2, int var3) {
      columns = var0;
      fpRnxEwauj = var1;
      fjzrHDaXQX = var2;
      fXaDwdgBsg = var3;
      ftZKPEOZVT = true;
      fPPvyVeiMs = true;
   }

   public static String msPjwgCZHY() {
      StringBuilder var0 = new StringBuilder();
      int[] var1 = mFfNKHqisg();

      for (byte var2 = 0; var2 + 3 < var1.length; var2 += 4) {
         var0.append(var1[var2]).append(',').append(var1[var2 + 2]).append(':').append(var1[var2 + 1]).append('-').append(var1[var2 + 3]).append(' ');
      }

      return var0.toString();
   }

   public static boolean mSeyGnQOKg(int var0, int var1, int var2) {
      long var3 = (long)(var0 + 2097152) << 42 | (long)(var2 + 2097152) << 20 | var1 + 524288;

      for (int var5 = 0; var5 < count; var5++) {
         if (fxHwLQwBUJ[var5] == var3) {
            return true;
         }
      }

      return false;
   }

   public static int mjHgXkcswe() {
      return count;
   }

   public static void mmhoxEsKGO() {
      fPPvyVeiMs = true;
   }

   public static boolean mAQZTWTfqa() {
      boolean var0 = fPPvyVeiMs;
      fPPvyVeiMs = false;
      return var0;
   }

   public static int[] mFfNKHqisg() {
      return Arrays.copyOf(fKTpoNPcZC, mHGvdCNpgp());
   }

   public static int[] mFaNjRcPrq() {
      return fKTpoNPcZC;
   }

   public static long maGatMFMAh() {
      return fdTNeCsaSn;
   }

   public static int mHGvdCNpgp() {
      if (!ftZKPEOZVT && !feahkgAeUV && fNhkpqRoDX == fDAtjlgXzr && count == fsUtkLbZaQ && flohtXsmNZ >= 0) {
         return flohtXsmNZ;
      }

      ftZKPEOZVT = false;
      fDAtjlgXzr = fNhkpqRoDX;
      fsUtkLbZaQ = count;
      flohtXsmNZ = mmyrGayGCd();
      return flohtXsmNZ;
   }

   private static int mmyrGayGCd() {
      if (fGiBEiYTOd.length < count) {
         fGiBEiYTOd = new long[Math.max(count, fGiBEiYTOd.length * 2)];
      }

      System.arraycopy(fxHwLQwBUJ, 0, fGiBEiYTOd, 0, count);
      Arrays.sort(fGiBEiYTOd, 0, count);
      int var0 = Math.max(4, (count + fpRnxEwauj) * 4);
      if (fKTpoNPcZC.length < var0) {
         fKTpoNPcZC = new int[Math.max(var0, fKTpoNPcZC.length * 2)];
      }

      int[] var1 = fKTpoNPcZC;
      int var2 = 0;
      int var3 = 0;

      while (var3 < count) {
         long var4 = fGiBEiYTOd[var3] >>> 20;
         int var6 = (int)(fGiBEiYTOd[var3] & 1048575L);
         int var7 = var6 + 1;

         int var8;
         for (var8 = var3 + 1; var8 < count && fGiBEiYTOd[var8] >>> 20 == var4 && (int)(fGiBEiYTOd[var8] & 1048575L) <= var7; var8++) {
            var7 = Math.max(var7, (int)(fGiBEiYTOd[var8] & 1048575L) + 1);
         }

         var1[var2++] = (int)(var4 >>> 22) - 2097152;
         var1[var2++] = var6 - 524288;
         var1[var2++] = (int)(var4 & 4194303L) - 2097152;
         var1[var2++] = var7 - 524288;
         var3 = var8;
      }

      var3 = var2;

      for (int var16 = 0; var16 < fpRnxEwauj; var16++) {
         int var5 = columns[var16 * 2];
         int var18 = columns[var16 * 2 + 1];
         int var20 = feahkgAeUV ? Integer.MIN_VALUE : meWiLldyxb(var1, var3, var5, var18);
         int var21 = var20 == Integer.MIN_VALUE ? fjzrHDaXQX : Math.max(fjzrHDaXQX, var20);
         var1[var2++] = var5;
         var1[var2++] = var21;
         var1[var2++] = var18;
         var1[var2++] = fXaDwdgBsg;
      }

      long var17 = var2;

      for (int var19 = 0; var19 < var2; var19++) {
         var17 = var17 * -7046029254386353131L + var1[var19];
      }

      fdTNeCsaSn = var17;
      return var2;
   }

   private static int meWiLldyxb(int[] var0, int var1, int var2, int var3) {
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
