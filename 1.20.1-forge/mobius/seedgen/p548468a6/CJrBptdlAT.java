package mobius.seedgen.p548468a6;

import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.pc67daf3f.CcMAwUJJmj;

public final class CJrBptdlAT {
   private static final long fiPoHiabHc = 200000L;
   private static final ThreadLocal<int[]> fAlLUGGoxN = ThreadLocal.withInitial(() -> new int[1]);
   private static final AtomicLong faAHDnvFDU = new AtomicLong();
   private static final AtomicLong ftRsnONGaE = new AtomicLong();
   private static final AtomicLong fWamsdLFcU = new AtomicLong();
   private static final AtomicLong ffLPEmYhCx = new AtomicLong();
   private static final AtomicLong facTyIOzDi = new AtomicLong();

   private CJrBptdlAT() {
   }

   public static void mCFdLUSRGQ() {
      if (CcMAwUJJmj.fRWlhokDHj) {
         fAlLUGGoxN.get()[0]++;
      }
   }

   public static void mGIBglHdzp() {
      if (CcMAwUJJmj.fRWlhokDHj) {
         fWamsdLFcU.incrementAndGet();
      }
   }

   public static void msxRmAHaZH() {
      if (CcMAwUJJmj.fRWlhokDHj) {
         ffLPEmYhCx.incrementAndGet();
      }
   }

   public static void mXZwjTlYqW() {
      if (CcMAwUJJmj.fRWlhokDHj) {
         int[] var0 = fAlLUGGoxN.get();
         ftRsnONGaE.addAndGet(var0[0]);
         var0[0] = 0;
         long var1 = faAHDnvFDU.incrementAndGet();
         if (var1 % 200000L == 0L) {
            SeedGenCore.LOGGER
               .info(
                  "[search] {} columns | {} evaluations each | {} descent steps | {} climb steps",
                  new Object[]{
                     var1,
                     String.format("%.2f", (double)ftRsnONGaE.get() / var1),
                     String.format("%.2f", (double)fWamsdLFcU.get() / var1),
                     String.format("%.3f", (double)ffLPEmYhCx.get() / var1)
                  }
               );
         }
      }
   }
}
