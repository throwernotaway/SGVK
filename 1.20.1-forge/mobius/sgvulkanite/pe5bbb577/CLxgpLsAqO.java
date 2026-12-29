package mobius.sgvulkanite.pe5bbb577;

import com.sun.management.OperatingSystemMXBean;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicLong;
import mobius.sgvulkanite.SGVulkanite;

public final class CLxgpLsAqO {
   private static final long fPGYgBTini = Long.getLong("sgvulkanite.stallwatchms", 1000L) * 1000000L;
   private static volatile long fuiBPEDfAY = System.nanoTime();
   private static volatile Thread fevjDUuIHU;
   private static final AtomicLong fbDxCrmGUh = new AtomicLong();
   private static final AtomicLong fkywSkErln = new AtomicLong();
   private static final long fvwbVAFSTY = Long.getLong("sgvulkanite.stalldumpms", 3000L) * 1000000L;

   private CLxgpLsAqO() {
   }

   public static boolean on() {
      return Boolean.parseBoolean(System.getProperty("sgvulkanite.stallwatch", "true"));
   }

   public static long mwMmIcGoBG() {
      return fbDxCrmGUh.get();
   }

   public static long mDFzYpfchX() {
      return fkywSkErln.get();
   }

   public static void muFFjEuvtJ() {
      if (fevjDUuIHU == null) {
         start(Thread.currentThread());
      }

      fuiBPEDfAY = System.nanoTime();
   }

   private static synchronized void start(Thread var0) {
      if (fevjDUuIHU == null) {
         fevjDUuIHU = var0;
         Thread var1 = new Thread(CLxgpLsAqO::modXShZBph, "SGVulkanite stall watch");
         var1.setDaemon(true);
         var1.start();
      }
   }

   private static void modXShZBph() {
      while (true) {
         try {
            Thread.sleep(50L);
         } catch (InterruptedException var24) {
            return;
         }

         long var0 = fuiBPEDfAY;
         if (System.nanoTime() - var0 >= fPGYgBTini) {
            long var2 = mhNuRAYuqF();
            long var4 = 0L;
            HashMap var6 = new HashMap();
            HashMap var7 = new HashMap();
            HashMap var8 = new HashMap();
            HashMap var9 = new HashMap();
            Thread var10 = Thread.getAllStackTraces().keySet().stream().filter(var0x -> "Server thread".equals(var0x.getName())).findFirst().orElse(null);
            ThreadMXBean var11 = ManagementFactory.getThreadMXBean();
            Map var12 = mWUHrXiolm(var11);
            String var13 = null;
            boolean var14 = false;
            int var15 = 0;

            while (fuiBPEDfAY == var0) {
               if (!var14 && System.nanoTime() - var0 > fvwbVAFSTY) {
                  var14 = true;
                  var13 = mPWwShuEqC(var11, var12, System.nanoTime() - var0);
               }

               StackTraceElement[] var16 = fevjDUuIHU.getStackTrace();
               var15++;
               var4 = Math.max(var4, Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory());
               var7.merge(path(var16, false), 1, Integer::sum);
               var6.merge(path(var16, true), 1, Integer::sum);
               if (var10 != null && var10.isAlive()) {
                  StackTraceElement[] var17 = var10.getStackTrace();
                  var9.merge(path(var17, false), 1, Integer::sum);
                  var8.merge(path(var17, true), 1, Integer::sum);
               }

               try {
                  Thread.sleep(50L);
               } catch (InterruptedException var23) {
                  return;
               }
            }

            long var25 = (System.nanoTime() - var0) / 1000000L;
            fbDxCrmGUh.incrementAndGet();
            fkywSkErln.accumulateAndGet(var25, Math::max);
            StringBuilder var18 = new StringBuilder();
            long var19 = mhNuRAYuqF() - var2;
            long var21 = Runtime.getRuntime().maxMemory();
            var18.append("SGVulkanite stall: the render thread did not answer for ")
               .append(var25)
               .append(" ms (")
               .append(var15)
               .append(" samples), garbage collection ")
               .append(var19)
               .append(" ms of it, heap up to ")
               .append(var4 >> 20)
               .append(" of ")
               .append(var21 >> 20)
               .append(" mb, cpu ")
               .append(cpu())
               .append(", ")
               .append(Thread.activeCount())
               .append(" threads");
            mdpRMRvxGU(var18, "  render thread, sgvk code:", var6, var15);
            mdpRMRvxGU(var18, "  render thread, game code:", var7, var15);
            if (!var9.isEmpty()) {
               mdpRMRvxGU(var18, "  server thread, sgvk code:", var8, var15);
               mdpRMRvxGU(var18, "  server thread, game code:", var9, var15);
            }

            if (var13 != null) {
               var18.append("\n  every thread written to ").append(var13);
            }

            SGVulkanite.LOGGER.warn(var18.toString());
         }
      }
   }

   private static Map<Long, Long> mWUHrXiolm(ThreadMXBean var0) {
      HashMap var1 = new HashMap();
      if (var0.isThreadCpuTimeSupported()) {
         for (long var5 : var0.getAllThreadIds()) {
            long var7 = var0.getThreadCpuTime(var5);
            if (var7 >= 0L) {
               var1.put(var5, var7);
            }
         }
      }

      return var1;
   }

   private static String mPWwShuEqC(ThreadMXBean var0, Map<Long, Long> var1, long var2) {
      try {
         Path var4 = Path.of("logs");
         Files.createDirectories(var4);
         String var5 = "sgvulkanite-stall-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH.mm.ss")) + ".txt";
         Map var6 = mWUHrXiolm(var0);
         Map var7 = Thread.getAllStackTraces();
         ArrayList var8 = new ArrayList(var7.keySet());
         var8.sort((var2x, var3) -> Long.compare(mUygYRsDnF(var6, var1, var3), mUygYRsDnF(var6, var1, var2x)));
         long var9 = Runtime.getRuntime().maxMemory();
         long var11 = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
         StringBuilder var13 = new StringBuilder();
         var13.append("SGVulkanite stall dump, ").append(var2 / 1000000L).append(" ms into a stall of the render thread\n");
         var13.append("heap ")
            .append(var11 >> 20)
            .append(" of ")
            .append(var9 >> 20)
            .append(" mb, garbage collection so far ")
            .append(mhNuRAYuqF())
            .append(" ms, cpu ")
            .append(cpu())
            .append(", ")
            .append(var7.size())
            .append(" threads, java ")
            .append(System.getProperty("java.version"))
            .append(", ")
            .append(System.getProperty("os.name"))
            .append("\njvm arguments: ")
            .append(ManagementFactory.getRuntimeMXBean().getInputArguments())
            .append("\n\n");
         var13.append("cpu ms each thread used in the stall:\n");

         for (Thread var15 : var8) {
            long var16 = mUygYRsDnF(var6, var1, var15) / 1000000L;
            if (var16 > 0L) {
               var13.append(String.format(Locale.ROOT, "  %6d ms  %s (%s, priority %d)%n", var16, var15.getName(), var15.getState(), var15.getPriority()));
            }
         }

         for (Thread var22 : var8) {
            var13.append("\n\"")
               .append(var22.getName())
               .append("\" ")
               .append(var22.getState())
               .append(", cpu in the stall ")
               .append(mUygYRsDnF(var6, var1, var22) / 1000000L)
               .append(" ms\n");

            for (StackTraceElement var19 : (StackTraceElement[])var7.get(var22)) {
               var13.append("    at ").append(var19).append('\n');
            }
         }

         Files.writeString(var4.resolve(var5), var13.toString());
         return "logs/" + var5;
      } catch (Exception | LinkageError var20) {
         SGVulkanite.LOGGER.warn("SGVulkanite could not write the stall dump", var20);
         return null;
      }
   }

   private static long mUygYRsDnF(Map<Long, Long> var0, Map<Long, Long> var1, Thread var2) {
      long var3 = var2.getId();
      Long var5 = (Long)var0.get(var3);
      return var5 == null ? 0L : var5 - var1.getOrDefault(var3, 0L);
   }

   private static String cpu() {
      return ManagementFactory.getOperatingSystemMXBean() instanceof OperatingSystemMXBean var0
         ? Math.round(var0.getCpuLoad() * 100.0)
            + "% (the game "
            + Math.round(var0.getProcessCpuLoad() * 100.0)
            + "%) of "
            + var0.getAvailableProcessors()
            + " cores"
         : "unknown";
   }

   private static long mhNuRAYuqF() {
      long var0 = 0L;

      for (GarbageCollectorMXBean var3 : ManagementFactory.getGarbageCollectorMXBeans()) {
         var0 += Math.max(0L, var3.getCollectionTime());
      }

      return var0;
   }

   private static void mdpRMRvxGU(StringBuilder var0, String var1, Map<String, Integer> var2, int var3) {
      var0.append('\n').append(var1);
      var2.entrySet()
         .stream()
         .sorted(Entry.comparingByValue().reversed())
         .limit(6L)
         .forEach(var2x -> var0.append("\n    ").append((Integer)var2x.getValue() * 100 / Math.max(1, var3)).append("% ").append((String)var2x.getKey()));
   }

   private static String path(StackTraceElement[] var0, boolean var1) {
      StringBuilder var2 = new StringBuilder();
      int var3 = 0;

      for (StackTraceElement var7 : var0) {
         String var8 = var7.getClassName();
         boolean var9 = var1
            ? var8.startsWith("mobius.")
            : !var8.startsWith("java.")
               && !var8.startsWith("jdk.")
               && !var8.startsWith("sun.")
               && !var8.startsWith("org.lwjgl.")
               && !var8.startsWith("com.google.");
         if (var9) {
            if (var3 > 0) {
               var2.append(" < ");
            }

            var2.append(mYgejTHOpf(var7));
            if (++var3 == 3) {
               break;
            }
         }
      }

      if (var3 == 0) {
         return var1 ? "(no sgvk code on the stack)" : (var0.length > 0 ? mYgejTHOpf(var0[0]) : "(empty)");
      } else {
         return var2.toString();
      }
   }

   private static String mYgejTHOpf(StackTraceElement var0) {
      String var1 = var0.getClassName();
      return var1.substring(var1.lastIndexOf(46) + 1) + "." + var0.getMethodName() + ":" + var0.getLineNumber();
   }
}
