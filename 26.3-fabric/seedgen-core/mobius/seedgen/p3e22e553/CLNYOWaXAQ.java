package mobius.seedgen.p3e22e553;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;

final class CLNYOWaXAQ {
   private static final int fUqOoRCGhY = Integer.getInteger("seedgen.checkTrees", 0);
   private static final long fuyTZfFRSN = 100000L;
   private static final int fctyjinXHK = 12;
   private static final ThreadLocal<int[]> fUMJQitBTp = ThreadLocal.withInitial(() -> new int[1]);
   private static final ThreadLocal<CbYYtQCeyd.NHoXMwxlTG> fwtjMYqSBf = ThreadLocal.withInitial(CbYYtQCeyd.NHoXMwxlTG::new);
   private static final AtomicLong fCVyvtLhtf = new AtomicLong();
   private static final AtomicLong fywQNCqVnM = new AtomicLong();
   private static final AtomicInteger fGBQgcYpTq = new AtomicInteger();
   private static final long fIYVzdwJPw = 10000L;
   private static final AtomicLong fhdvIdbXBK = new AtomicLong();
   private static final AtomicLong fllAulNjTF = new AtomicLong();

   private CLNYOWaXAQ() {
   }

   static boolean mMNFReuLWv() {
      if (fUqOoRCGhY <= 0) {
         return false;
      }

      int[] var0 = fUMJQitBTp.get();
      var0[0]++;
      return var0[0] % fUqOoRCGhY == 0;
   }

   static CbYYtQCeyd.NHoXMwxlTG mHhBQxCsCi() {
      return fwtjMYqSBf.get();
   }

   static void mcZSUJvlac(int var0, int var1, CbYYtQCeyd.NHoXMwxlTG var2, CbYYtQCeyd.NHoXMwxlTG var3) {
      if (!movMSmPZhR(var2, var3)) {
         fywQNCqVnM.incrementAndGet();
         if (fGBQgcYpTq.getAndIncrement() < 12) {
            SeedGenCore.LOGGER.info("[trees] at {}, {}: placed {}, searched {}", new Object[]{var0, var1, mqhJqhNCWA(var2), mqhJqhNCWA(var3)});
         }
      }

      long var4 = fCVyvtLhtf.incrementAndGet();
      if (var4 % 100000L == 0L) {
         SeedGenCore.LOGGER.info("[trees] {} columns checked against their own search | {} look different", var4, fywQNCqVnM.get());
      }
   }

   static void mlARfeVniP(int var0, int var1, boolean var2, boolean var3) {
      if (var2 != var3) {
         fllAulNjTF.incrementAndGet();
         if (fGBQgcYpTq.getAndIncrement() < 12) {
            SeedGenCore.LOGGER.info("[ice] at {}, {}: found {}, worked out {}", new Object[]{var0, var1, var2, var3});
         }
      }

      long var4 = fhdvIdbXBK.incrementAndGet();
      if (var4 % 10000L == 0L) {
         SeedGenCore.LOGGER.info("[ice] {} columns checked against their plates worked out in full | {} differ", var4, fllAulNjTF.get());
      }
   }

   private static boolean movMSmPZhR(CbYYtQCeyd.NHoXMwxlTG var0, CbYYtQCeyd.NHoXMwxlTG var1) {
      if (var0.ffLOssmKGH != var1.ffLOssmKGH) {
         return false;
      } else if (!var0.ffLOssmKGH) {
         return true;
      } else if (var0.ftAQaGuRpZ != var1.ftAQaGuRpZ) {
         return false;
      } else {
         return var0.ftAQaGuRpZ != null
            ? var0.fjcOYtwTFP == var1.fjcOYtwTFP
            : var0.fbmybxPdzU == var1.fbmybxPdzU
               && var0.trunk == var1.trunk
               && var0.fhRLAygqDl == var1.fhRLAygqDl
               && var0.fAALvRgPzi == var1.fAALvRgPzi
               && var0.fmziQFovDW == var1.fmziQFovDW;
      }
   }

   private static String mqhJqhNCWA(CbYYtQCeyd.NHoXMwxlTG var0) {
      if (!var0.ffLOssmKGH) {
         return "nothing";
      } else {
         return var0.ftAQaGuRpZ != null
            ? "capture from " + var0.fjcOYtwTFP
            : var0.fbmybxPdzU + " trunk " + var0.trunk + " to " + var0.fhRLAygqDl + ", leaves " + var0.fAALvRgPzi + " to " + var0.fmziQFovDW;
      }
   }
}
