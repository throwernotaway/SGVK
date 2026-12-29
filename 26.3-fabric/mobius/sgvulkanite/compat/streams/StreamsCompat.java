package mobius.sgvulkanite.compat.streams;

import dev.reflowing.api.v1.Companion;
import dev.reflowing.api.v1.Heights;
import dev.reflowing.api.v1.PlateRef;
import dev.reflowing.api.v1.Plates;
import dev.reflowing.api.v1.Reflowing;
import dev.reflowing.api.v1.ReflowingApi;
import dev.reflowing.api.v1.StreamPlan;
import dev.reflowing.api.v1.Waters;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.platform.Events;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class StreamsCompat {
   private static final Logger LOGGER = LoggerFactory.getLogger("SGVulkanite");
   public static volatile boolean active;

   private StreamsCompat() {
   }

   public static void init() {
      StreamsBaseline.init();
      if (Loader.IT.isModLoaded("reflowing")) {
         try {
            ReflowingApi var0 = Reflowing.api();
            LOGGER.info(
               "SGVK D0093 {} {} {} {} {}", new Object[]{var0.revision(), 12, var0.companion().accepted(), var0.streamsCarved(), var0.densityFunctionTypes()}
            );
            active = true;
            Events.SERVER_STARTED.add(StreamsFar::serverStarted);
            Events.SERVER_STOPPING.add(StreamsFar::serverStopping);
            if (Boolean.getBoolean("sgvulkanite.streamsprobe")) {
               Events.SERVER_STARTED.add(StreamsCompat::started);
            }

            if (Boolean.getBoolean("sgvulkanite.streamsstudy")) {
               Events.SERVER_STARTED.add(StreamsStudy::run);
            }
         } catch (RuntimeException | LinkageError var1) {
            LOGGER.warn("SGVulkanite streams: the reflowing api did not answer", var1);
         }
      }
   }

   private static void started(MinecraftServer var0) {
      try {
         ServerLevel var1 = var0.overworld();
         ReflowingApi var2 = Reflowing.api();
         Companion var3 = var2.companion();
         Waters var4 = var2.waters(var1);
         LOGGER.info("SGVK D0094 {} {} {}", new Object[]{var4 != null, var3.accepted(), var3.planningSpacing(var1)});
         if (var4 == null) {
            return;
         }

         Heights var5 = var4.heights();
         short var6 = 4096;
         int[] var7 = new int[var6];
         int[] var8 = new int[var6];
         int[] var9 = new int[var6];

         for (int var10 = 0; var10 < var6; var10++) {
            var7[var10] = (var10 & 63) * 37 - 1200;
            var8[var10] = (var10 >> 6) * 37 - 1200;
         }

         long var21 = System.nanoTime();
         var5.ground(var7, var8, var9, var6);
         long var12 = System.nanoTime();
         int[] var14 = new int[var6];
         var5.ground(var7, var8, var14, var6);
         long var15 = System.nanoTime();
         StringBuilder var17 = new StringBuilder();

         for (short var18 = 0; var18 < var6; var18 += 512) {
            int var19 = var1.getChunkSource()
               .getGenerator()
               .getBaseHeight(var7[var18], var8[var18], Types.OCEAN_FLOOR_WG, var1, var1.getChunkSource().randomState());
            var17.append(' ').append(var9[var18] - var19);
         }

         LOGGER.info("SGVK D0095 {} {} {} {}", new Object[]{Integer.valueOf(var6), (var12 - var21) / 1000000.0, (var15 - var12) / 1000000.0, var17});
         findStream(var4);
      } catch (RuntimeException | LinkageError var20) {
         LOGGER.warn("SGVulkanite streams: reading the reflowing api failed", var20);
      }
   }

   private static void findStream(Waters var0) {
      Plates var1 = var0.plates();
      PlateRef[] var2 = var1.touchingBox(-512, -512, 512, 512);
      var1.whenReady(var2).thenRunAsync(() -> {
         short var2x = 0;
         short var3 = 0;
         int var4 = 0;
         int var5 = 0;
         double var6 = -1.0;

         for (short var8 = -512; var8 <= 512; var8 += 4) {
            for (short var9 = -512; var9 <= 512; var9 += 4) {
               StreamPlan var10 = var0.streams().planWithin(var1.atBlock(var8, var9), var8, var9);
               if (!var10.none() && var10.inChannel()) {
                  var5++;
                  if (var10.width() > var6) {
                     var6 = var10.width();
                     var2x = var8;
                     var3 = var9;
                     var4 = var10.waterSurfaceY();
                  }
               }
            }
         }

         LOGGER.info("SGVK D0096 {} {} {} {} {}", new Object[]{var5, var6, Integer.valueOf(var2x), var4, Integer.valueOf(var3)});
      }).exceptionally(var0x -> {
         LOGGER.warn("SGVulkanite streams: no plates near the origin", var0x);
         return null;
      });
   }
}
