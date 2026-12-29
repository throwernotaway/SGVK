package mobius.seedgen.p548468a6;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.pc67daf3f.CcMAwUJJmj;

public final class CLSrKrsebh {
   private static final int fukcoGguhL = CcMAwUJJmj.fRWlhokDHj ? 64 : Integer.getInteger("seedgen.checkSurface", 0);
   private static final long fOPdfhBsxw = 1000L;
   private static final int fmSxwGVICa = 12;
   private static final ThreadLocal<int[]> fTuKHGCEYj = ThreadLocal.withInitial(() -> new int[1]);
   private static final AtomicLong fSfMuYijRn = new AtomicLong();
   private static final AtomicLong fguqZmzkJg = new AtomicLong();
   private static final AtomicLong fxjKbhVbPr = new AtomicLong();
   private static final AtomicLong frjXnEuWmO = new AtomicLong();
   private static final AtomicLong fpYWKdcjrm = new AtomicLong();
   private static final AtomicLong fENfLzILLX = new AtomicLong();
   private static final AtomicLong fgUvdywySo = new AtomicLong();
   private static final AtomicLong fFbvLlNuvn = new AtomicLong();
   private static final AtomicInteger fIUBoQYHAY = new AtomicInteger();

   private CLSrKrsebh() {
   }

   public static boolean mWrKFPRVDn() {
      if (fukcoGguhL <= 0) {
         return false;
      }

      int[] var0 = fTuKHGCEYj.get();
      var0[0]++;
      return var0[0] % fukcoGguhL == 0;
   }

   public static void mEoTbBFBQx(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (var3 != var2) {
         int var10 = Math.abs(var3 - var2);
         fguqZmzkJg.incrementAndGet();
         fxjKbhVbPr.addAndGet(var10);
         frjXnEuWmO.accumulateAndGet(var10, Math::max);
         if (fIUBoQYHAY.getAndIncrement() < 12) {
            SeedGenCore.LOGGER
               .info(
                  "[surface] at {}, {}: exact {}, search {}, old search {}, sky scan {}, estimates {} to {}",
                  new Object[]{var0, var1, var2, var3, var4, var5, var8, var9}
               );
         }
      }

      if (var4 != var2) {
         fpYWKdcjrm.incrementAndGet();
      }

      if (var5 != var2) {
         fENfLzILLX.incrementAndGet();
      }

      if (var6 != var2) {
         fgUvdywySo.incrementAndGet();
      }

      if (var7 != var2) {
         fFbvLlNuvn.incrementAndGet();
      }

      long var14 = fSfMuYijRn.incrementAndGet();
      if (var14 % 1000L == 0L) {
         long var12 = fguqZmzkJg.get();
         SeedGenCore.LOGGER
            .info(
               "[surface] {} checked against the exact surface | wrong: search {} (mean {} blocks, worst {}), old search {}, sky scan {}, no margin {}, half margin {}",
               new Object[]{
                  var14,
                  var12,
                  var12 == 0L ? "-" : String.format("%.1f", (double)fxjKbhVbPr.get() / var12),
                  frjXnEuWmO.get(),
                  fpYWKdcjrm.get(),
                  fENfLzILLX.get(),
                  fgUvdywySo.get(),
                  fFbvLlNuvn.get()
               }
            );
      }
   }
}
