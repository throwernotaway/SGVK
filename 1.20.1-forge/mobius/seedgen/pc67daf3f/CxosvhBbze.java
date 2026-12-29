package mobius.seedgen.pc67daf3f;

import java.util.Arrays;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import mobius.seedgen.p548468a6.CdxjPhsaIm;

public final class CxosvhBbze {
   public static final Queue<int[]> fAexXkDecw = new ConcurrentLinkedQueue<>();
   private static final boolean fbjNudSiHq = Boolean.getBoolean("seedgen.keepslabs");
   static final boolean fYfKrtUkVr = !"false".equals(System.getProperty("seedgen.slotrepair"));
   private static final int fthJZFicKV = Integer.getInteger("seedgen.slotdepth", 6);
   private static final int fhPYeElhRw = Integer.getInteger("seedgen.slotstride", 4);
   private static final int fAIixEGVsb = Integer.getInteger("seedgen.checkslots", 0);
   private static final AtomicLong fjMQEBPcwd = new AtomicLong();
   private static final AtomicLong fxcxjEHiPl = new AtomicLong();
   private static final AtomicLong fcmeUQoPoz = new AtomicLong();
   private static final AtomicLong fzCHWKtfMA = new AtomicLong();
   private static final AtomicLong fEEpiebWHW = new AtomicLong();
   private static final AtomicLong fHSuGskkCQ = new AtomicLong();
   private static final AtomicLong fyHfmunsaP = new AtomicLong();
   private static final AtomicLong ftmndFeECo = new AtomicLong();
   private static final AtomicLong fAMHQKlJKB = new AtomicLong();
   private static final AtomicInteger fwwtqfpfHv = new AtomicInteger();

   private CxosvhBbze() {
   }

   static boolean mbcEJWkHuE(int var0) {
      return fYfKrtUkVr && var0 <= fhPYeElhRw;
   }

   static int[] mCgwCgfTQC(CHGMGBDNqn var0, int var1, int var2, int var3, int var4) {
      int var5 = var3 / var4;
      int[] var6 = new int[var5 * var5];

      for (int var7 = 0; var7 < var6.length; var7++) {
         var6[var7] = var0.mLcUiNhgwD(var1 + var7 % var5 * var4, var2 + var7 / var5 * var4, CdxjPhsaIm.STANDARD, var4);
      }

      return var6;
   }

   static int[] mskKSqYJRV(int var0) {
      int[] var1 = new int[var0 * 2];
      Arrays.fill(var1, Integer.MIN_VALUE);
      return var1;
   }

   static boolean mQstNQcHaV(CHGMGBDNqn var0, int[] var1, int var2, int var3, int var4, int var5, int[] var6) {
      if (var5 > fhPYeElhRw) {
         return false;
      }

      int var7 = var4 / var5;
      int[] var8 = fAIixEGVsb > 0 ? (int[])var1.clone() : null;
      int[] var9 = null;
      int[] var10 = null;
      int var11 = 0;
      int var12 = var5 == 1 ? 2 : 1;

      for (int var13 = 0; var13 < var1.length; var13++) {
         int var14 = var13 % var7;
         int var15 = var13 / var7;
         int var16 = var1[var13];
         int var17 = Integer.MIN_VALUE;
         int var18 = Integer.MIN_VALUE;

         for (int var19 = 0; var19 < 2; var19++) {
            int var20 = Integer.MAX_VALUE;
            int var21 = Integer.MIN_VALUE;
            int var22 = (var19 == 0 ? var14 : var15) == 0 ? 1 : -1;

            for (int var23 = var22; var23 == var22 || var23 == -var22; var23 = var23 == var22 ? -var22 : 2) {
               int var24 = Integer.MIN_VALUE;

               for (int var25 = 1; var25 <= var12 && var24 < var16 + fthJZFicKV; var25++) {
                  int var26 = var19 == 0 ? var14 + var23 * var25 : var14;
                  int var27 = var19 == 1 ? var15 + var23 * var25 : var15;
                  var24 = Math.max(var24, mWGkJpQRKb(var0, var1, var7, var2, var3, var5, var26, var27, var16));
               }

               var20 = Math.min(var20, var24);
               var21 = Math.max(var21, var24);
               if (var20 < var16 + fthJZFicKV) {
                  break;
               }
            }

            if (var20 >= var16 + fthJZFicKV) {
               var17 = Math.max(var17, var21);
               var18 = Math.max(var18, var20);
            }
         }

         if (var17 != Integer.MIN_VALUE) {
            int var38 = mnfkZgFLOx(var0, var2 + var14 * var5, var3 + var15 * var5, var16, var18, var17);
            if (var38 != var16) {
               if (var9 == null) {
                  var9 = (int[])var1.clone();
                  var10 = new int[var1.length];
               }

               var9[var13] = var38;
               var10[var11++] = var13;
            }
         }
      }

      for (int var28 = 0; var28 < var11; var28++) {
         int var30 = var10[var28];
         int var32 = var30 % var7;
         int var34 = var30 / var7;

         for (int var36 = 0; var36 < 4; var36++) {
            int var37 = var32 + (var36 == 0 ? 1 : (var36 == 1 ? -1 : 0));
            int var39 = var34 + (var36 == 2 ? 1 : (var36 == 3 ? -1 : 0));
            if (var37 >= 0 && var39 >= 0 && var37 < var7 && var39 < var7) {
               int var40 = var39 * var7 + var37;
               int var41 = var9[var40];
               if (var41 == var1[var40] && var41 + fthJZFicKV <= var9[var30]) {
                  int var42 = mnfkZgFLOx(var0, var2 + var37 * var5, var3 + var39 * var5, var41, var9[var30], var9[var30]);
                  if (var42 != var41) {
                     var9[var40] = var42;
                     var10[var11++] = var40;
                  }
               }
            }
         }
      }

      if (var9 != null) {
         if (var6 != null) {
            for (int var29 = 0; var29 < var11; var29++) {
               int var31 = var10[var29];
               int var33 = var1[var31];
               int var35 = var0.mFaIjGdgCr(var2 + var31 % var7 * var5, var3 + var31 / var7 * var5, var9[var31], var33);
               if (var35 > var33 + 1 && !var0.mhVdJUwfoF(var2 + var31 % var7 * var5, var33 + var35 >> 1, var3 + var31 / var7 * var5)) {
                  var6[var31 * 2] = var33;
                  var6[var31 * 2 + 1] = var35;
                  if (fbjNudSiHq && fAexXkDecw.size() < 100000) {
                     fAexXkDecw.add(new int[]{var2 + var31 % var7 * var5, var3 + var31 / var7 * var5, var33, var35, var9[var31], var5});
                  }
               }
            }
         }

         System.arraycopy(var9, 0, var1, 0, var1.length);
      }

      if (var8 != null) {
         miLlUPPpwq(var0, var8, var1, var2, var3, var7, var5);
      }

      return var9 != null;
   }

   private static int mnfkZgFLOx(CHGMGBDNqn var0, int var1, int var2, int var3, int var4, int var5) {
      fzCHWKtfMA.incrementAndGet();
      if (!var0.mhDFtWXtzZ(var1, var4 - 2, var2) && !var0.mhDFtWXtzZ(var1, var3 + var4 >> 1, var2)) {
         return var3;
      }

      fHSuGskkCQ.incrementAndGet();
      int var6 = var0.mmNZfbqWZD(var1, var2, var3, var5 + 4);
      if (var6 != var3) {
         fEEpiebWHW.incrementAndGet();
      }

      return var6;
   }

   private static int mWGkJpQRKb(CHGMGBDNqn var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      return var6 >= 0 && var7 >= 0 && var6 < var2 && var7 < var2
         ? var1[var7 * var2 + var6]
         : var0.mLcUiNhgwD(var3 + var6 * var5, var4 + var7 * var5, CdxjPhsaIm.STANDARD, var5);
   }

   private static void miLlUPPpwq(CHGMGBDNqn var0, int[] var1, int[] var2, int var3, int var4, int var5, int var6) {
      for (int var7 = 0; var7 < var1.length; var7++) {
         if ((var3 + var4 + var7) % fAIixEGVsb == 0) {
            int var8 = var0.mixPJQCgBx(var3 + var7 % var5 * var6, var4 + var7 / var5 * var6);
            if (var8 - var1[var7] >= fthJZFicKV) {
               fxcxjEHiPl.incrementAndGet();
               if (var6 <= 4) {
                  ftmndFeECo.incrementAndGet();
               }
            }

            if (var6 <= 4 && var8 - var2[var7] >= fthJZFicKV) {
               fAMHQKlJKB.incrementAndGet();
            }

            if (var6 <= 4) {
               fyHfmunsaP.incrementAndGet();
            }

            if (var8 - var2[var7] >= fthJZFicKV) {
               fcmeUQoPoz.incrementAndGet();
               if (var6 <= 4 && fwwtqfpfHv.getAndIncrement() < 25) {
                  int var9 = var7 % var5;
                  int var10 = var7 / var5;
                  StringBuilder var11 = new StringBuilder();

                  for (int var12 = -2; var12 <= 2; var12++) {
                     for (int var13 = -2; var13 <= 2; var13++) {
                        var11.append(mWGkJpQRKb(var0, var2, var5, var3, var4, var6, var9 + var13, var10 + var12, 0)).append(var13 == 2 ? " | " : " ");
                     }
                  }

                  int var15 = var3 + var9 * var6;
                  int var16 = var4 + var10 * var6;
                  SeedGenCore.LOGGER
                     .info(
                        "[slots] miss at {} {} stride {}: found {} exact {}, around {} exact around x {} {} z {} {}",
                        new Object[]{
                           var15,
                           var16,
                           var6,
                           var2[var7],
                           var8,
                           var11,
                           var0.mixPJQCgBx(var15 - var6, var16),
                           var0.mixPJQCgBx(var15 + var6, var16),
                           var0.mixPJQCgBx(var15, var16 - var6),
                           var0.mixPJQCgBx(var15, var16 + var6)
                        }
                     );
               }
            }

            long var14 = fjMQEBPcwd.incrementAndGet();
            if (var14 % 20000L == 0L) {
               SeedGenCore.LOGGER
                  .info(
                     "[slots] {} checked against the exact top, {} or more under it: {} before the repair, {} after | {} candidates, {} w/ rock over them, {} raised | stride 4 and finer: {} checked, {} before, {} after",
                     new Object[]{
                        var14,
                        fthJZFicKV,
                        fxcxjEHiPl.get(),
                        fcmeUQoPoz.get(),
                        fzCHWKtfMA.get(),
                        fHSuGskkCQ.get(),
                        fEEpiebWHW.get(),
                        fyHfmunsaP.get(),
                        ftmndFeECo.get(),
                        fAMHQKlJKB.get()
                     }
                  );
            }
         }
      }
   }
}
