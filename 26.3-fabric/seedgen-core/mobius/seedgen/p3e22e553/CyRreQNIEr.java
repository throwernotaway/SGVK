package mobius.seedgen.p3e22e553;

import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;

public final class CyRreQNIEr {
   public static final boolean fXkaiyqEBU = Boolean.getBoolean("seedgen.profileColumns");
   private static final int fdINzypLdN = Integer.getInteger("seedgen.profileColumnSample", 64);
   private static final long fkZIxTfuVb = Integer.getInteger("seedgen.profileColumnReport", 100000).intValue();
   private static final AtomicLong fjJaTZEkFV = new AtomicLong();
   private static final AtomicLong fUhfkXvlQw = new AtomicLong();
   private static final AtomicLong fhYpvDBDJv = new AtomicLong();
   private static final AtomicLong fJNEWrVqCq = new AtomicLong();
   private static final ThreadLocal<int[]> fGaQlKMVVa = ThreadLocal.withInitial(() -> new int[1]);

   private CyRreQNIEr() {
   }

   public static boolean mxfATjlokG() {
      if (!fXkaiyqEBU) {
         return false;
      }

      int[] var0 = fGaQlKMVVa.get();
      var0[0]++;
      return var0[0] % fdINzypLdN == 0;
   }

   public static void mpKiMCdaBs(long var0, long var2, long var4) {
      fUhfkXvlQw.addAndGet(var0);
      fhYpvDBDJv.addAndGet(var2);
      fJNEWrVqCq.addAndGet(var4);
      long var6 = fjJaTZEkFV.incrementAndGet();
      if (var6 % fkZIxTfuVb == 0L) {
         long var8 = fUhfkXvlQw.get();
         long var10 = fhYpvDBDJv.get();
         long var12 = fJNEWrVqCq.get();
         long var14 = Math.max(1L, var8 + var10 + var12);
         SeedGenCore.LOGGER
            .info(
               "[column] {} sampled | surface {}% ({}us) | biome {}% ({}us) | rest {}% ({}us)",
               new Object[]{
                  var6,
                  100L * var8 / var14,
                  String.format("%.2f", (double)var8 / var6 / 1000.0),
                  100L * var10 / var14,
                  String.format("%.2f", (double)var10 / var6 / 1000.0),
                  100L * var12 / var14,
                  String.format("%.2f", (double)var12 / var6 / 1000.0)
               }
            );
      }
   }
}
