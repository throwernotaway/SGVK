package mobius.seedgen.core;

import java.util.concurrent.atomic.AtomicLong;

public final class FrameGate {
   private static final boolean ON = !"false".equals(System.getProperty("seedgen.framegate"));
   private static volatile int allowed = Integer.MAX_VALUE;
   private static final ThreadLocal<int[]> NUMBER = ThreadLocal.withInitial(() -> new int[1]);
   private static final AtomicLong WAITS = new AtomicLong();
   private static final AtomicLong WAITED_NANOS = new AtomicLong();
   private static double average = -1.0;
   private static double floor = -1.0;
   private static long lastStep;
   private static long probeFrom;
   private static long probeUntil;
   private static long nextProbe;
   private static double probeSum;
   private static int probeFrames;
   private static int beforeProbe = Integer.MAX_VALUE;
   private static final long VIEW_SETTLE_NANOS = 2000000000L;

   private FrameGate() {
   }

   public static void number(int var0) {
      NUMBER.get()[0] = var0;
   }

   public static void viewChanged() {
      if (ON) {
         allowed = Integer.MAX_VALUE;
         floor = -1.0;
         average = -1.0;
         probeUntil = 0L;
         beforeProbe = Integer.MAX_VALUE;
         nextProbe = System.nanoTime() + 2000000000L;
      }
   }

   public static void frame(long var0, int var2) {
      if (ON && var0 > 0L && var0 <= 1000000000L) {
         double var3 = var0 / 1000000.0;
         average = average < 0.0 ? var3 : average + (var3 - average) * 0.1;
         long var5 = System.nanoTime();
         if (var5 >= nextProbe && probeUntil == 0L) {
            beforeProbe = allowed;
            allowed = 1;
            probeFrom = var5;
            probeUntil = var5 + 400000000L;
            probeSum = 0.0;
            probeFrames = 0;
         } else if (probeUntil != 0L) {
            if (var5 - probeFrom > 150000000L) {
               probeSum += var3;
               probeFrames++;
            }

            if (var5 >= probeUntil) {
               if (probeFrames > 0) {
                  floor = probeSum / probeFrames;
               }

               probeUntil = 0L;
               nextProbe = var5 + 8000000000L;
               allowed = beforeProbe;
               lastStep = var5;
            }
         } else if (!(floor < 0.0)) {
            int var7 = allowed;
            if (average > floor * 1.2 + 0.5) {
               if (var5 - lastStep > 200000000L) {
                  allowed = Math.max(1, Math.min(var7, var2) - 1);
                  lastStep = var5;
               }
            } else if (var7 != Integer.MAX_VALUE && average < floor * 1.1 + 0.25 && var5 - lastStep > 400000000L) {
               allowed = var7 + 1 > var2 ? Integer.MAX_VALUE : var7 + 1;
               lastStep = var5;
            }
         }
      }
   }

   public static void await() {
      if (ON) {
         int var0 = NUMBER.get()[0];
         if (var0 != 0 && var0 > allowed) {
            long var1 = System.nanoTime();
            WAITS.incrementAndGet();

            try {
               long var3 = var1 + 2000000000L;

               while (var0 > allowed && System.nanoTime() < var3) {
                  Thread.sleep(4L);
               }
            } catch (InterruptedException var8) {
               Thread.currentThread().interrupt();
            } finally {
               WAITED_NANOS.addAndGet(System.nanoTime() - var1);
            }
         }
      }
   }

   public static int allowed() {
      return allowed;
   }

   public static long[] counters() {
      return new long[]{WAITS.get(), WAITED_NANOS.get()};
   }
}
