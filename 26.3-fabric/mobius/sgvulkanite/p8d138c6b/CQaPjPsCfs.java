package mobius.sgvulkanite.p8d138c6b;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.SGVulkanite;

public final class CQaPjPsCfs {
   private static final Set<Object> fUJtqAVFWm = ConcurrentHashMap.newKeySet();

   private CQaPjPsCfs() {
   }

   public static void register() {
      Function var0 = var0x -> {
         Object var1 = new Object();
         return var1x -> {
            if (Boolean.TRUE.equals(var1x)) {
               fUJtqAVFWm.add(var1);
            } else {
               fUJtqAVFWm.remove(var1);
            }
         };
      };

      for (Consumer var2 : Loader.IT.entrypoints("frex_flawless_frames", Consumer.class)) {
         try {
            var2.accept(var0);
         } catch (RuntimeException | LinkageError var4) {
            SGVulkanite.LOGGER.warn("SGVK D0325 {}", var2.getClass().getName(), var4);
         }
      }
   }

   public static boolean mwrRdFPsYG() {
      return !fUJtqAVFWm.isEmpty();
   }
}
