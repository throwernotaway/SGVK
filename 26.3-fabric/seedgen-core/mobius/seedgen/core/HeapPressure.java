package mobius.seedgen.core;

import com.sun.management.GarbageCollectionNotificationInfo;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryPoolMXBean;
import java.lang.management.MemoryType;
import java.lang.management.MemoryUsage;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.management.NotificationEmitter;
import javax.management.openmbean.CompositeData;

public final class HeapPressure {
   private static final boolean ON = !"false".equals(System.getProperty("seedgen.heappressure"));
   private static final long MAX = Runtime.getRuntime().maxMemory();
   private static final long HIGH = MAX / 100L * Integer.getInteger("seedgen.heappressurehigh", 70).intValue();
   private static final long LOW = MAX / 100L * Integer.getInteger("seedgen.heappressurelow", 50).intValue();
   private static final int WINDOW = 6;
   private static final long[] after = new long[6];
   private static int seen;
   private static volatile boolean tight;
   private static volatile long lastAfter;
   private static final CopyOnWriteArrayList<Runnable> LISTENERS = new CopyOnWriteArrayList<>();
   private static boolean installed;

   private HeapPressure() {
   }

   public static boolean tight() {
      return tight;
   }

   public static long lastAfter() {
      return lastAfter;
   }

   public static synchronized void listen(Runnable var0) {
      LISTENERS.add(var0);
      install();
   }

   public static void forget(Runnable var0) {
      LISTENERS.remove(var0);
   }

   private static synchronized void install() {
      if (!installed && ON) {
         installed = true;

         try {
            HashSet var0 = new HashSet();

            for (MemoryPoolMXBean var2 : ManagementFactory.getMemoryPoolMXBeans()) {
               if (var2.getType() == MemoryType.HEAP) {
                  var0.add(var2.getName());
               }
            }

            for (GarbageCollectorMXBean var6 : ManagementFactory.getGarbageCollectorMXBeans()) {
               if (var6 instanceof NotificationEmitter var3) {
                  var3.addNotificationListener((var1, var2x) -> {
                     if ("com.sun.management.gc.notification".equals(var1.getType())) {
                        GarbageCollectionNotificationInfo var3x = GarbageCollectionNotificationInfo.from((CompositeData)var1.getUserData());
                        long var4x = 0L;

                        for (Entry var7 : var3x.getGcInfo().getMemoryUsageAfterGc().entrySet()) {
                           if (var0.contains(var7.getKey())) {
                              var4x += ((MemoryUsage)var7.getValue()).getUsed();
                           }
                        }

                        if (var4x > 0L && !var3x.getGcName().contains("Pauses")) {
                           collected(var4x);
                        }
                     }
                  }, null, null);
               }
            }
         } catch (RuntimeException | LinkageError var4) {
         }
      }
   }

   private static void collected(long var0) {
      boolean var2;
      synchronized (after) {
         after[seen++ % 6] = var0;
         long var4 = Long.MAX_VALUE;

         for (int var6 = 0; var6 < Math.min(seen, 6); var6++) {
            var4 = Math.min(var4, after[var6]);
         }

         lastAfter = var0;
         var2 = tight ? var4 > LOW : seen >= 2 && var4 > HIGH;
      }

      if (var2 != tight) {
         tight = var2;

         for (Runnable var11 : LISTENERS) {
            try {
               var11.run();
            } catch (RuntimeException var8) {
            }
         }
      }
   }
}
