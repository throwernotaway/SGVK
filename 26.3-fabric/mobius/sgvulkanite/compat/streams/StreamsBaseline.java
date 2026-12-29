package mobius.sgvulkanite.compat.streams;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import mobius.sgvulkanite.platform.Events;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class StreamsBaseline {
   private static final Logger LOGGER = LoggerFactory.getLogger("SGVulkanite");

   private StreamsBaseline() {
   }

   public static void init() {
      String var0 = System.getProperty("sgvulkanite.streamsbaseline");
      if (var0 != null) {
         Events.SERVER_STARTED.add(var1 -> run(var1, var0));
      }
   }

   private static void run(MinecraftServer var0, String var1) {
      ServerLevel var2 = var0.overworld();
      ChunkGenerator var3 = var2.getChunkSource().getGenerator();
      RandomState var4 = var2.getChunkSource().randomState();

      String var7;
      try (
         BufferedReader var5 = new BufferedReader(new FileReader(var1));
         PrintWriter var6 = new PrintWriter(new FileWriter(var1 + ".base"));
      ) {
         while ((var7 = var5.readLine()) != null) {
            if (!var7.startsWith("#")) {
               String[] var8 = var7.split("\\|")[0].trim().split(" ");
               int var9 = Integer.parseInt(var8[1]);
               int var10 = Integer.parseInt(var8[2]);
               ChunkAccess var11 = var2.getChunk(var9 >> 4, var10 >> 4, ChunkStatus.FULL, true);
               var6.println(
                  var9
                     + " "
                     + var10
                     + " "
                     + var11.getHeight(Types.OCEAN_FLOOR, var9 & 15, var10 & 15)
                     + " "
                     + var11.getHeight(Types.WORLD_SURFACE, var9 & 15, var10 & 15)
                     + " "
                     + var3.getBaseHeight(var9, var10, Types.OCEAN_FLOOR_WG, var2, var4)
               );
            }
         }
      } catch (IOException var16) {
         LOGGER.warn("SGVulkanite streams baseline: failed", var16);
      }

      LOGGER.info("SGVulkanite streams study: done (baseline)");
   }
}
