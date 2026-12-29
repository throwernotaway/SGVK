package mobius.seedgen.p53590c83;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p3e22e553.CyRreQNIEr;

public final class CmqzPrMaWn {
   private static final int fIdmUguYzh = CyRreQNIEr.fXkaiyqEBU ? 64 : Integer.getInteger("seedgen.checkSurface", 0);
   private static final long fxGhzYDBiu = 1000L;
   private static final int fjTesCswvD = 12;
   private static final ThreadLocal<int[]> fCaFabnyMt = ThreadLocal.withInitial(() -> new int[1]);
   private static final AtomicLong fcKBLAhntn = new AtomicLong();
   private static final AtomicLong fwcZkjaxXT = new AtomicLong();
   private static final AtomicLong fNnLiptPZR = new AtomicLong();
   private static final AtomicLong fnAqVwVNkE = new AtomicLong();
   private static final AtomicLong fSRSSayPGe = new AtomicLong();
   private static final AtomicLong fEVfSIUDuW = new AtomicLong();
   private static final AtomicLong fwSaxgdgLG = new AtomicLong();
   private static final AtomicLong fgNDCvhNHe = new AtomicLong();
   private static final AtomicInteger fmvSrUjbNk = new AtomicInteger();

   private CmqzPrMaWn() {
   }

   public static boolean mnLKiLGQsq() {
      if (fIdmUguYzh <= 0) {
         return false;
      }

      int[] var0 = fCaFabnyMt.get();
      var0[0]++;
      return var0[0] % fIdmUguYzh == 0;
   }

   public static void mFOfcdIeKO(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (var3 != var2) {
         int var10 = Math.abs(var3 - var2);
         fwcZkjaxXT.incrementAndGet();
         fNnLiptPZR.addAndGet(var10);
         fnAqVwVNkE.accumulateAndGet(var10, Math::max);
         if (fmvSrUjbNk.getAndIncrement() < 12) {
            SeedGenCore.LOGGER
               .info(
                  "[surface] at {}, {}: exact {}, search {}, old search {}, sky scan {}, estimates {} to {}",
                  new Object[]{var0, var1, var2, var3, var4, var5, var8, var9}
               );
         }
      }

      if (var4 != var2) {
         fSRSSayPGe.incrementAndGet();
      }

      if (var5 != var2) {
         fEVfSIUDuW.incrementAndGet();
      }

      if (var6 != var2) {
         fwSaxgdgLG.incrementAndGet();
      }

      if (var7 != var2) {
         fgNDCvhNHe.incrementAndGet();
      }

      long var14 = fcKBLAhntn.incrementAndGet();
      if (var14 % 1000L == 0L) {
         long var12 = fwcZkjaxXT.get();
         SeedGenCore.LOGGER
            .info(
               "[surface] {} checked against the exact surface | wrong: search {} (mean {} blocks, worst {}), old search {}, sky scan {}, no margin {}, half margin {}",
               new Object[]{
                  var14,
                  var12,
                  var12 == 0L ? "-" : String.format("%.1f", (double)fNnLiptPZR.get() / var12),
                  fnAqVwVNkE.get(),
                  fSRSSayPGe.get(),
                  fEVfSIUDuW.get(),
                  fwSaxgdgLG.get(),
                  fgNDCvhNHe.get()
               }
            );
      }
   }
}
