package mobius.seedgen.pc67daf3f;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.SeedGenCore;

final class CSINZLpWMO {
   private static final int fITJhjPXEc = Integer.getInteger("seedgen.checkTrees", 0);
   private static final long fyuQSIhiJH = 100000L;
   private static final int fLqHVzXVlA = 12;
   private static final ThreadLocal<int[]> feWWkayHtl = ThreadLocal.withInitial(() -> new int[1]);
   private static final ThreadLocal<ChCnTdxhgr.NbSwRQLmwp> frYYcYAMTh = ThreadLocal.withInitial(ChCnTdxhgr.NbSwRQLmwp::new);
   private static final AtomicLong ftQsugUouz = new AtomicLong();
   private static final AtomicLong fAGJgFXgdI = new AtomicLong();
   private static final AtomicInteger fOtYKAxfxb = new AtomicInteger();
   private static final long fSXKbzAfdS = 10000L;
   private static final AtomicLong fcYEMyjVuB = new AtomicLong();
   private static final AtomicLong fYrrsThiNY = new AtomicLong();

   private CSINZLpWMO() {
   }

   static boolean mtUalrzSPe() {
      if (fITJhjPXEc <= 0) {
         return false;
      }

      int[] var0 = feWWkayHtl.get();
      var0[0]++;
      return var0[0] % fITJhjPXEc == 0;
   }

   static ChCnTdxhgr.NbSwRQLmwp mHWehyrPjS() {
      return frYYcYAMTh.get();
   }

   static void mMbqvgWbjP(int var0, int var1, ChCnTdxhgr.NbSwRQLmwp var2, ChCnTdxhgr.NbSwRQLmwp var3) {
      if (!mUwzyJFQuo(var2, var3)) {
         fAGJgFXgdI.incrementAndGet();
         if (fOtYKAxfxb.getAndIncrement() < 12) {
            SeedGenCore.LOGGER.info("[trees] at {}, {}: placed {}, searched {}", new Object[]{var0, var1, mKgqrgOJwr(var2), mKgqrgOJwr(var3)});
         }
      }

      long var4 = ftQsugUouz.incrementAndGet();
      if (var4 % 100000L == 0L) {
         SeedGenCore.LOGGER.info("[trees] {} columns checked against their own search | {} look different", var4, fAGJgFXgdI.get());
      }
   }

   static void mXDQMJcrdS(int var0, int var1, boolean var2, boolean var3) {
      if (var2 != var3) {
         fYrrsThiNY.incrementAndGet();
         if (fOtYKAxfxb.getAndIncrement() < 12) {
            SeedGenCore.LOGGER.info("[ice] at {}, {}: found {}, worked out {}", new Object[]{var0, var1, var2, var3});
         }
      }

      long var4 = fcYEMyjVuB.incrementAndGet();
      if (var4 % 10000L == 0L) {
         SeedGenCore.LOGGER.info("[ice] {} columns checked against their plates worked out in full | {} differ", var4, fYrrsThiNY.get());
      }
   }

   private static boolean mUwzyJFQuo(ChCnTdxhgr.NbSwRQLmwp var0, ChCnTdxhgr.NbSwRQLmwp var1) {
      if (var0.fhXHMShIWx != var1.fhXHMShIWx) {
         return false;
      } else if (!var0.fhXHMShIWx) {
         return true;
      } else if (var0.fEMLhMukTy != var1.fEMLhMukTy) {
         return false;
      } else {
         return var0.fEMLhMukTy != null
            ? var0.fIyMykpLej == var1.fIyMykpLej
            : var0.fuFXyzBszB == var1.fuFXyzBszB
               && var0.trunk == var1.trunk
               && var0.fPCuoocQnF == var1.fPCuoocQnF
               && var0.fHpTDYaWTG == var1.fHpTDYaWTG
               && var0.fRnrVdgejS == var1.fRnrVdgejS;
      }
   }

   private static String mKgqrgOJwr(ChCnTdxhgr.NbSwRQLmwp var0) {
      if (!var0.fhXHMShIWx) {
         return "nothing";
      } else {
         return var0.fEMLhMukTy != null
            ? "capture from " + var0.fIyMykpLej
            : var0.fuFXyzBszB + " trunk " + var0.trunk + " to " + var0.fPCuoocQnF + ", leaves " + var0.fHpTDYaWTG + " to " + var0.fRnrVdgejS;
      }
   }
}
