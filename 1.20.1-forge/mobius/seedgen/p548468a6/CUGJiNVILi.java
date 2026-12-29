package mobius.seedgen.p548468a6;

import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;

public final class CUGJiNVILi {
   public static final boolean fCxczKqZzb = Boolean.getBoolean("seedgen.checkCrossing");
   private static final long fMjkxqDXBX = 200000L;
   private static final AtomicLong fzJQvNSycP = new AtomicLong();
   private static final AtomicLong EXACT = new AtomicLong();
   private static final AtomicLong fHpweMYoTQ = new AtomicLong();
   private static final AtomicLong fpDhJosMJt = new AtomicLong();
   private static final AtomicLong fWuEZvQqKo = new AtomicLong();

   private CUGJiNVILi() {
   }

   public static void mVIwWkHjLL(int var0, int var1, double var2, double var4, double var6, int var8) {
      double var9 = var2 - var4;
      if (!(var9 <= 0.0)) {
         double var11 = (var2 - var6) / var9;
         int var13 = var0 + (int)Math.floor(var11 * (var1 - var0));
         int var14 = Math.abs(var13 - var8);
         if (var14 == 0) {
            EXACT.incrementAndGet();
         }

         if (var14 <= 1) {
            fHpweMYoTQ.incrementAndGet();
         }

         fpDhJosMJt.addAndGet(var14);
         fWuEZvQqKo.accumulateAndGet(var14, Math::max);
         long var15 = fzJQvNSycP.incrementAndGet();
         if (var15 % 200000L == 0L) {
            SeedGenCore.LOGGER
               .info(
                  "[crossing] {} samples | exact {}% | within 1 block {}% | mean error {} | worst {}",
                  new Object[]{
                     var15,
                     String.format("%.2f", 100.0 * EXACT.get() / var15),
                     String.format("%.2f", 100.0 * fHpweMYoTQ.get() / var15),
                     String.format("%.3f", (double)fpDhJosMJt.get() / var15),
                     fWuEZvQqKo.get()
                  }
               );
         }
      }
   }
}
