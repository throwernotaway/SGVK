package mobius.seedgen.p548468a6;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import jdk.jfr.Recording;
import jdk.jfr.consumer.RecordedEvent;
import jdk.jfr.consumer.RecordedFrame;
import jdk.jfr.consumer.RecordedStackTrace;
import jdk.jfr.consumer.RecordedThread;
import jdk.jfr.consumer.RecordingFile;
import mobius.seedgen.core.SeedGenCore;

public final class CSkEZZZQxC {
   private static final int fpUgkIaHZZ = 30;

   private CSkEZZZQxC() {
   }

   public static CSkEZZZQxC.NuGnDqnFWb mLvtTUUxsY() {
      return Boolean.getBoolean("seedgen.profileFill") ? start(Duration.ofMillis(5L)) : null;
   }

   public static void mzXHkoegXH(CSkEZZZQxC.NuGnDqnFWb var0) {
      if (var0 != null) {
         report(var0, "SGVulkanite ");
      }
   }

   static CSkEZZZQxC.NuGnDqnFWb start() {
      return start(Duration.ofMillis(1L));
   }

   static CSkEZZZQxC.NuGnDqnFWb start(Duration var0) {
      Recording var1 = new Recording();
      var1.enable("jdk.ExecutionSample").withPeriod(var0);
      var1.start();
      return new CSkEZZZQxC.NuGnDqnFWb(var1);
   }

   static void report(CSkEZZZQxC.NuGnDqnFWb var0, String var1) {
      Recording var2 = var0.recording();
      var2.stop();
      HashMap var3 = new HashMap();
      HashMap var4 = new HashMap();
      int var5 = 0;
      int var6 = 0;

      label143: {
         try {
            Path var7 = Files.createTempFile("sgvulkanite-profile", ".jfr");
            var2.dump(var7);

            try (RecordingFile var8 = new RecordingFile(var7)) {
               while (var8.hasMoreEvents()) {
                  RecordedEvent var9 = var8.readEvent();
                  if ("jdk.ExecutionSample".equals(var9.getEventType().getName())) {
                     RecordedThread var10 = var9.getThread("sampledThread");
                     RecordedStackTrace var11 = var9.getStackTrace();
                     if (var10 != null && var11 != null && var10.getJavaName() != null && var10.getJavaName().startsWith(var1)) {
                        List var12 = var11.getFrames();
                        if (!var12.isEmpty()) {
                           var5++;
                           if (var11.isTruncated()) {
                              var6++;
                           }

                           var3.merge(name((RecordedFrame)var12.get(0)), 1, Integer::sum);
                           HashSet var13 = new HashSet();

                           for (RecordedFrame var15 : var12) {
                              String var16 = name(var15);
                              if (var13.add(var16)) {
                                 var4.merge(var16, 1, Integer::sum);
                              }
                           }
                        }
                     }
                  }
               }
            }

            Files.deleteIfExists(var7);
            break label143;
         } catch (IOException var24) {
            SeedGenCore.LOGGER.warn("[profile] could not read the recording", var24);
         } finally {
            var2.close();
         }

         return;
      }

      SeedGenCore.LOGGER.info("[profile] {} samples of {}, {} with the stack cut short", new Object[]{var5, var1, var6});
      log("self", var3, var5);
      log("with callees", var4, var5);
   }

   private static void log(String var0, Map<String, Integer> var1, int var2) {
      var1.entrySet()
         .stream()
         .sorted(Entry.comparingByValue().reversed())
         .limit(30L)
         .forEach(
            var2x -> SeedGenCore.LOGGER
               .info(
                  "[profile] {} {}% {}",
                  new Object[]{var0, String.format(Locale.ROOT, "%5.1f", 100.0 * ((Integer)var2x.getValue()).intValue() / Math.max(1, var2)), var2x.getKey()}
               )
         );
   }

   private static String name(RecordedFrame var0) {
      String var1 = var0.getMethod().getType().getName();
      return var1.substring(var1.lastIndexOf(46) + 1) + "." + var0.getMethod().getName();
   }

   public record NuGnDqnFWb(Recording recording) {
   }
}
