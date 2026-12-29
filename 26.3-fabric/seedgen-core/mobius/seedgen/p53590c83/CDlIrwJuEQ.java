package mobius.seedgen.p53590c83;

import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p3e22e553.CyRreQNIEr;

public final class CDlIrwJuEQ {
   private static final long fipplzwLaD = 200000L;
   private static final ThreadLocal<int[]> fPtTSMWTZW = ThreadLocal.withInitial(() -> new int[1]);
   private static final AtomicLong fZroWFqVjM = new AtomicLong();
   private static final AtomicLong fJzfkRCTED = new AtomicLong();
   private static final AtomicLong fCufJOjHDT = new AtomicLong();
   private static final AtomicLong furaDJCykx = new AtomicLong();
   private static final AtomicLong fpXvIyvRfM = new AtomicLong();

   private CDlIrwJuEQ() {
   }

   public static void mjgKkkHJcG() {
      if (CyRreQNIEr.fXkaiyqEBU) {
         fPtTSMWTZW.get()[0]++;
      }
   }

   public static void mERetrdqfl() {
      if (CyRreQNIEr.fXkaiyqEBU) {
         fCufJOjHDT.incrementAndGet();
      }
   }

   public static void mpupWuXMYM() {
      if (CyRreQNIEr.fXkaiyqEBU) {
         furaDJCykx.incrementAndGet();
      }
   }

   public static void mpShOjLWOL() {
      if (CyRreQNIEr.fXkaiyqEBU) {
         int[] var0 = fPtTSMWTZW.get();
         fJzfkRCTED.addAndGet(var0[0]);
         var0[0] = 0;
         long var1 = fZroWFqVjM.incrementAndGet();
         if (var1 % 200000L == 0L) {
            SeedGenCore.LOGGER
               .info(
                  "[search] {} columns | {} evaluations each | {} descent steps | {} climb steps",
                  new Object[]{
                     var1,
                     String.format("%.2f", (double)fJzfkRCTED.get() / var1),
                     String.format("%.2f", (double)fCufJOjHDT.get() / var1),
                     String.format("%.3f", (double)furaDJCykx.get() / var1)
                  }
               );
         }
      }
   }
}
