package mobius.seedgen.core;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public final class HeapGate {
   private static final boolean ON = !"false".equals(System.getProperty("seedgen.heapgate")) && concurrentCollector();
   private static final long MAX = Runtime.getRuntime().maxMemory();
   private static final long HIGH = MAX / 100L * Integer.getInteger("seedgen.heapgatehigh", 85).intValue();
   private static final long LOW = MAX / 100L * Integer.getInteger("seedgen.heapgatelow", 70).intValue();
   private static final long MAX_WAIT_MS = 1000L;
   private static final List<GarbageCollectorMXBean> CYCLES = ManagementFactory.getGarbageCollectorMXBeans()
      .stream()
      .filter(var0 -> var0.getName().contains("Cycles"))
      .toList();
   private static final AtomicLong WAITS = new AtomicLong();
   private static final AtomicLong WAITED_NANOS = new AtomicLong();

   private HeapGate() {
   }

   private static boolean concurrentCollector() {
      for (GarbageCollectorMXBean var1 : ManagementFactory.getGarbageCollectorMXBeans()) {
         String var2 = var1.getName();
         if (var2.startsWith("ZGC") || var2.startsWith("Shenandoah")) {
            return true;
         }
      }

      return false;
   }

   private static long cycles() {
      long var0 = 0L;

      for (GarbageCollectorMXBean var3 : CYCLES) {
         var0 += var3.getCollectionCount();
      }

      return var0;
   }

   private static long used() {
      Runtime var0 = Runtime.getRuntime();
      return var0.totalMemory() - var0.freeMemory();
   }

   public static boolean on() {
      return ON;
   }

   public static void await() {
      if (ON && used() >= HIGH) {
         long var0 = System.nanoTime();
         long var2 = var0 + 1000000000L;
         WAITS.incrementAndGet();
         long var4 = cycles();

         try {
            while (System.nanoTime() < var2) {
               long var6 = used();
               if (var6 < LOW || var6 < HIGH && cycles() != var4) {
                  break;
               }

               Thread.sleep(2L);
            }
         } catch (InterruptedException var11) {
            Thread.currentThread().interrupt();
         } finally {
            WAITED_NANOS.addAndGet(System.nanoTime() - var0);
         }
      }
   }

   public static long[] counters() {
      return new long[]{WAITS.get(), WAITED_NANOS.get()};
   }
}
