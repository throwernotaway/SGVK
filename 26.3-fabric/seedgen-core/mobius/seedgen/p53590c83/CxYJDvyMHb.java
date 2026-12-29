package mobius.seedgen.p53590c83;

import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;

public final class CxYJDvyMHb {
   public static final boolean fHEarLgLFp = Boolean.getBoolean("seedgen.checkCrossing");
   private static final long fljKYDmkCZ = 200000L;
   private static final AtomicLong fWeIPeFAzm = new AtomicLong();
   private static final AtomicLong EXACT = new AtomicLong();
   private static final AtomicLong fZDZtQXBkG = new AtomicLong();
   private static final AtomicLong faIZmvaAzz = new AtomicLong();
   private static final AtomicLong fZZOqTvmXB = new AtomicLong();

   private CxYJDvyMHb() {
   }

   public static void mDLNCoioPb(int var0, int var1, double var2, double var4, double var6, int var8) {
      double var9 = var2 - var4;
      if (!(var9 <= 0.0)) {
         double var11 = (var2 - var6) / var9;
         int var13 = var0 + (int)Math.floor(var11 * (var1 - var0));
         int var14 = Math.abs(var13 - var8);
         if (var14 == 0) {
            EXACT.incrementAndGet();
         }

         if (var14 <= 1) {
            fZDZtQXBkG.incrementAndGet();
         }

         faIZmvaAzz.addAndGet(var14);
         fZZOqTvmXB.accumulateAndGet(var14, Math::max);
         long var15 = fWeIPeFAzm.incrementAndGet();
         if (var15 % 200000L == 0L) {
            SeedGenCore.LOGGER
               .info(
                  "[crossing] {} samples | exact {}% | within 1 block {}% | mean error {} | worst {}",
                  new Object[]{
                     var15,
                     String.format("%.2f", 100.0 * EXACT.get() / var15),
                     String.format("%.2f", 100.0 * fZDZtQXBkG.get() / var15),
                     String.format("%.3f", (double)faIZmvaAzz.get() / var15),
                     fZZOqTvmXB.get()
                  }
               );
         }
      }
   }
}
