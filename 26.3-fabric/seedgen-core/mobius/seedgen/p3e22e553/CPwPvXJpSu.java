package mobius.seedgen.p3e22e553;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.state.BlockState;
import org.slf4j.LoggerFactory;

public final class CPwPvXJpSu {
   public static final boolean ON = System.getProperty("sgvulkanite.tracechunk") != null || System.getProperty("sgvulkanite.tracepos") != null;
   public static volatile long target = Long.MIN_VALUE;
   public static volatile Thread run;
   public static volatile boolean anyRun;
   public static final long ALL = Long.MAX_VALUE;
   public static final Map<Long, List<String>> GAME_BY_CHUNK = new ConcurrentHashMap<>();
   public static final Map<Long, List<String>> RUN_BY_CHUNK = new ConcurrentHashMap<>();
   public static final List<String> GAME = Collections.synchronizedList(new ArrayList<>());
   public static final List<String> RUN = Collections.synchronizedList(new ArrayList<>());
   public static final ThreadLocal<List<String>> CURRENT = new ThreadLocal<>();
   public static final long POS = System.getProperty("sgvulkanite.tracepos") == null
      ? Long.MIN_VALUE
      : BlockPos.asLong(
         Integer.parseInt(System.getProperty("sgvulkanite.tracepos").split(",")[0]),
         Integer.parseInt(System.getProperty("sgvulkanite.tracepos").split(",")[1]),
         Integer.parseInt(System.getProperty("sgvulkanite.tracepos").split(",")[2])
      );
   public static final ThreadLocal<String> CHUNK = new ThreadLocal<>();
   public static final ThreadLocal<String> FEATURE = new ThreadLocal<>();

   private CPwPvXJpSu() {
   }

   public static void note(String var0) {
      List var1 = CURRENT.get();
      if (var1 != null) {
         var1.add(var0);
      }
   }

   public static String name(BlockState var0) {
      return BuiltInRegistries.BLOCK.getKey(var0.getBlock()).getPath();
   }

   public static void summed(boolean var0, long var1, String var3, int var4, int var5, int var6, boolean var7, List<String> var8) {
      (var0 ? GAME_BY_CHUNK : RUN_BY_CHUNK)
         .computeIfAbsent(var1, var0x -> Collections.synchronizedList(new ArrayList<>()))
         .add(var3 + " " + var4 + "," + var5 + "," + var6 + (var7 ? " grew" : " no") + " draws " + var8.size() + " #" + Integer.toHexString(var8.hashCode()));
   }

   public static void placed(boolean var0, String var1, int var2, int var3, int var4, boolean var5, List<String> var6) {
      (var0 ? GAME : RUN).add(var1 + " " + var2 + "," + var3 + "," + var4 + (var5 ? " grew" : " no") + " draws " + var6.size() + " " + String.join(" ", var6));
   }

   public static long state(Object var0) {
      return state(var0, 0);
   }

   private static long state(Object var0, int var1) {
      if (var0 != null && var1 <= 3) {
         long var2 = 0L;

         for (Class var4 = var0.getClass(); var4 != null && var4 != Object.class; var4 = var4.getSuperclass()) {
            for (Field var8 : var4.getDeclaredFields()) {
               if (!Modifier.isStatic(var8.getModifiers())) {
                  try {
                     var8.setAccessible(true);
                     Object var9 = var8.get(var0);
                     if (var9 instanceof Long var10) {
                        var2 = var2 * 31L + var10;
                     } else if (var9 instanceof Integer var11) {
                        var2 = var2 * 31L + var11.intValue();
                     } else if (var9 instanceof AtomicLong var12) {
                        var2 = var2 * 31L + var12.get();
                     } else if (var9 != null
                        && !var8.getType().isPrimitive()
                        && (var9.getClass().getName().contains("Random") || var9.getClass().getName().contains("Xoroshiro"))) {
                        var2 = var2 * 31L + state(var9, var1 + 1);
                     }
                  } catch (ReflectiveOperationException | RuntimeException var13) {
                  }
               }
            }
         }

         return var2;
      } else {
         return 0L;
      }
   }

   public static void atPos(String var0, Object var1) {
      StringBuilder var2 = new StringBuilder();

      for (StackTraceElement var6 : Thread.currentThread().getStackTrace()) {
         if (var6.getClassName().startsWith("mobius") || var6.getClassName().contains("Feature")) {
            var2.append("\n      ")
               .append(var6.getClassName().substring(var6.getClassName().lastIndexOf(46) + 1))
               .append('.')
               .append(var6.getMethodName())
               .append(':')
               .append(var6.getLineNumber());
         }
      }

      LoggerFactory.getLogger("SGVulkanite")
         .info(
            "tracepos {} space {} thread {} chunk {}{}", new Object[]{var0, System.identityHashCode(var1), Thread.currentThread().getName(), CHUNK.get(), var2}
         );
   }
}
