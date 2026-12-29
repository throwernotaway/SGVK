package mobius.seedgen.pc67daf3f;

import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;

public final class CcMAwUJJmj {
   public static final boolean fRWlhokDHj = Boolean.getBoolean("seedgen.profileColumns");
   private static final int fAYWrueNyq = Integer.getInteger("seedgen.profileColumnSample", 64);
   private static final long fhWBdGqpuZ = Integer.getInteger("seedgen.profileColumnReport", 100000).intValue();
   private static final AtomicLong fCsBZPlIpF = new AtomicLong();
   private static final AtomicLong fsdjhdZGPB = new AtomicLong();
   private static final AtomicLong fYtbKEzqSE = new AtomicLong();
   private static final AtomicLong fFWwwYiBhO = new AtomicLong();
   private static final ThreadLocal<int[]> fDnaEdYTHX = ThreadLocal.withInitial(() -> new int[1]);

   private CcMAwUJJmj() {
   }

   public static boolean mSBcHmHHry() {
      if (!fRWlhokDHj) {
         return false;
      }

      int[] var0 = fDnaEdYTHX.get();
      var0[0]++;
      return var0[0] % fAYWrueNyq == 0;
   }

   public static void mVmVEMixWb(long var0, long var2, long var4) {
      fsdjhdZGPB.addAndGet(var0);
      fYtbKEzqSE.addAndGet(var2);
      fFWwwYiBhO.addAndGet(var4);
      long var6 = fCsBZPlIpF.incrementAndGet();
      if (var6 % fhWBdGqpuZ == 0L) {
         long var8 = fsdjhdZGPB.get();
         long var10 = fYtbKEzqSE.get();
         long var12 = fFWwwYiBhO.get();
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
