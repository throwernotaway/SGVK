package mobius.sgvulkanite.compat.streams;

import dev.reflowing.api.v1.Reflowing;
import dev.reflowing.api.v1.ReflowingApi;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.platform.Events;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class StreamsCompat {
   private static final Logger LOGGER = LoggerFactory.getLogger("SGVulkanite");
   public static volatile boolean active;

   private StreamsCompat() {
   }

   public static void init() {
      if (Loader.IT.isModLoaded("reflowing")) {
         try {
            ReflowingApi var0 = Reflowing.api();
            LOGGER.info("SGVK D0086 {} {} {} {}", new Object[]{var0.revision(), 12, var0.companion().accepted(), var0.streamsCarved()});
            active = true;
            Events.SERVER_STARTED.add(StreamsFar::serverStarted);
            Events.SERVER_STOPPING.add(StreamsFar::serverStopping);
         } catch (RuntimeException | LinkageError var1) {
            LOGGER.warn("SGVulkanite streams: the reflowing api did not answer", var1);
         }
      }
   }
}
