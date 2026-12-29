package mobius.sgvulkanite.compat.streams;

import dev.reflowing.api.v1.Companion;
import dev.reflowing.api.v1.Heights;
import dev.reflowing.api.v1.LakeRef;
import dev.reflowing.api.v1.PlateRef;
import dev.reflowing.api.v1.Plates;
import dev.reflowing.api.v1.Reflowing;
import dev.reflowing.api.v1.StreamPlan;
import dev.reflowing.api.v1.Streams;
import dev.reflowing.api.v1.Waters;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class StreamsStudy {
   private static final Logger LOGGER = LoggerFactory.getLogger("SGVulkanite");

   private StreamsStudy() {
   }

   static void run(MinecraftServer var0) {
      ServerLevel var1 = var0.overworld();
      Waters var2 = Reflowing.api().waters(var1);
      if (var2 == null) {
         LOGGER.warn("SGVulkanite streams study: no waters");
      } else {
         int var3 = Integer.getInteger("sgvulkanite.streamsstudyreach", 1536);
         Plates var4 = var2.plates();
         PlateRef[] var5 = var4.touchingBox(-var3, -var3, var3, var3);
         long var6 = System.nanoTime();
         var4.whenReady(var5).thenRunAsync(() -> {
            long var8 = System.nanoTime();
            Streams var10 = var2.streams();
            LinkedHashMap var11 = new LinkedHashMap();
            LinkedHashMap var12 = new LinkedHashMap();

            for (int var13 = -var3; var13 <= var3; var13 += 16) {
               for (int var14 = -var3; var14 <= var3; var14 += 16) {
                  PlateRef var15 = var4.atBlock(var13, var14);
                  StreamPlan var16 = var10.planWithin(var15, var13, var14);
                  long var17 = (long)Math.floorDiv(var13, 128) << 32 | Math.floorDiv(var14, 128) & 4294967295L;
                  if (!var16.none() && var16.inChannel()) {
                     var11.putIfAbsent(var17, new int[]{var13, var14});
                  } else if (var10.lakeAt(var4.near(var13, var14, 64.0), var13, var14) != null) {
                     var12.putIfAbsent(var17, new int[]{var13, var14});
                  }
               }
            }

            ArrayList var19 = new ArrayList();
            int var20 = Math.max(1, var11.size() / 24);
            int var22 = 0;

            for (int[] var27 : var11.values()) {
               if (var22++ % var20 == 0) {
                  var19.add(new int[]{var27[0], var27[1], 0});
               }
            }

            var22 = 0;
            var20 = Math.max(1, var12.size() / 8);

            for (int[] var28 : var12.values()) {
               if (var22++ % var20 == 0) {
                  var19.add(new int[]{var28[0], var28[1], 1});
               }
            }

            LOGGER.info("SGVK D0103 {} {} {} {} {}", new Object[]{var5.length, (var8 - var6) / 1000000L, var11.size(), var12.size(), var19.size()});
            Map var26 = companionReads(var1, var19);
            var0.execute(() -> measure(var0, var1, var2, var19, var26));
         }).exceptionally(var0x -> {
            LOGGER.warn("SGVulkanite streams study failed", var0x);
            return null;
         });
      }
   }

   private static Map<int[], int[][]> companionReads(ServerLevel var0, List<int[]> var1) {
      Companion var2 = Reflowing.api().companion();
      IdentityHashMap var3 = new IdentityHashMap();
      short var4 = 1024;
      boolean var5 = true;
      boolean var6 = true;

      for (int[] var8 : var1) {
         int[] var9 = new int[var4];
         int[] var10 = new int[var4];

         for (int var11 = 0; var11 < var4; var11++) {
            var9[var11] = var8[0] - 16 + (var11 & 31);
            var10[var11] = var8[1] - 16 + (var11 >> 5);
         }

         int[] var44 = filled(var4);
         int[] var12 = filled(var4);
         int[] var13 = filled(var4);
         int[] var14 = filled(var4);
         int[] var15 = filled(var4);
         double[] var16 = new double[var4];
         boolean var17 = var2.heightsExact(var0, var9, var10, var44);
         boolean var18 = var2.rawGround(var0, var9, var10, var12);
         boolean var19 = var2.largeDetailGround(var0, var9, var10, var13);
         boolean var20 = var2.heightsForStreams(var0, var9, var10, var16);
         int var21 = var8[0] - 16;
         int var22 = var8[1] - 16;
         int var23 = var8[0] + 15;
         int var24 = var8[1] + 15;
         String var25 = var2.finishedGroundMissing(var0, var21, var22, var23, var24);
         String var26 = var2.finishedGroundMissing(var0, var21 >> 4, var22 >> 4, var23 >> 4, var24 >> 4);
         int[] var27 = null;
         int[] var28 = null;

         try {
            CompletableFuture var29 = var2.whenFinishedGround(var0, var21, var22, var23, var24);
            var27 = var29 == null ? null : (int[])var29.get(60L, TimeUnit.SECONDS);
         } catch (Exception var43) {
            LOGGER.info("SGVK D0098 {}", var43.toString());
         }

         try {
            CompletableFuture var45 = var2.whenFinishedGround(var0, var21 >> 4, var22 >> 4, var23 >> 4, var24 >> 4);
            var28 = var45 == null ? null : (int[])var45.get(60L, TimeUnit.SECONDS);
         } catch (Exception var42) {
            LOGGER.info("SGVK D0099 {}", var42.toString());
         }

         if (var27 != null && var27.length == var4) {
            System.arraycopy(var27, 0, var14, 0, var4);
         }

         if (var28 != null && var28.length == var4) {
            System.arraycopy(var28, 0, var15, 0, var4);
         }

         if (var5) {
            var5 = false;
            LOGGER.info(
               "SGVK D0100 {} {} {} {} {} {} {} {} {} {} {}",
               new Object[]{
                  var17,
                  var18,
                  var19,
                  var20,
                  var16[0],
                  var16[1],
                  var25,
                  var26,
                  var27 == null ? "null" : var27.length + " " + Arrays.toString(Arrays.copyOf(var27, 8)),
                  var28 == null ? "null" : var28.length + " " + Arrays.toString(Arrays.copyOf(var28, 8)),
                  var2.planningSpacing(var0)
               }
            );
         }

         ChunkGenerator var46 = var0.getChunkSource().getGenerator();
         RandomState var30 = var0.getChunkSource().randomState();
         int[] var31 = filled(var4);
         int[] var32 = filled(var4);
         int[] var33 = filled(var4);
         Runnable var34 = () -> {
            for (int var7 = 0; var7 < var4; var7++) {
               var31[var7] = var46.getBaseHeight(var9[var7], var10[var7], Types.OCEAN_FLOOR_WG, var0, var30);
            }
         };
         Runnable var35 = () -> {
            for (int var7 = 0; var7 < var4; var7++) {
               var32[var7] = var46.getBaseHeight(var9[var7], var10[var7], Types.OCEAN_FLOOR_WG, var0, var30);
            }
         };
         Runnable var36 = () -> {
            for (int var7 = 0; var7 < var4; var7++) {
               var33[var7] = var46.getBaseHeight(var9[var7], var10[var7], Types.OCEAN_FLOOR_WG, var0, var30);
            }
         };
         var2.lodScope(var34);
         boolean var37 = var2.rawGroundScope(var35);
         boolean var38 = var2.largeDetailScope(var36);
         int[] var39 = filled(var4);
         var2.lodScope(() -> var2.heightsExact(var0, var9, var10, var39));
         if (var6) {
            var6 = false;
            LOGGER.info("SGVK D0101 {} {}", var37, var38);
         }

         int[] var40 = new int[var4];

         for (int var41 = 0; var41 < var4; var41++) {
            var40[var41] = (int)Math.floor(var16[var41]);
         }

         var3.put(var8, new int[][]{var44, var12, var13, var14, var15, var40, var31, var32, var33, var39});
      }

      return var3;
   }

   private static int[] filled(int var0) {
      int[] var1 = new int[var0];
      Arrays.fill(var1, Integer.MIN_VALUE);
      return var1;
   }

   private static void measure(MinecraftServer var0, ServerLevel var1, Waters var2, List<int[]> var3, Map<int[], int[][]> var4) {
      String var5 = System.getProperty("sgvulkanite.streamsstudyfile", "streams-study.txt");
      Streams var6 = var2.streams();
      Plates var7 = var2.plates();
      Heights var8 = var2.heights();
      StreamsFar var9 = new StreamsFar(var2);
      ChunkGenerator var10 = var1.getChunkSource().getGenerator();
      RandomState var11 = var1.getChunkSource().randomState();
      HashMap var12 = new HashMap();
      ChunkStatus[] var13 = new ChunkStatus[]{ChunkStatus.BIOMES, ChunkStatus.TERRAIN, ChunkStatus.FEATURES, ChunkStatus.FULL};

      for (int var14 = 0; var14 < var13.length; var14++) {
         for (int[] var16 : var3) {
            for (int var17 = -16; var17 < 16; var17++) {
               for (int var18 = -16; var18 < 16; var18++) {
                  int var19 = var16[0] + var17;
                  int var20 = var16[1] + var18;
                  ChunkAccess var21 = var1.getChunk(var19 >> 4, var20 >> 4, var13[var14], true);
                  int var22 = 0;

                  for (int var23 = var21.getMaxY(); var23 >= var21.getMinY(); var23--) {
                     BlockState var24 = var21.getBlockState(new BlockPos(var19, var23, var20));
                     if (var24.isSolid() && var24.getFluidState().isEmpty() && !var24.is(BlockTags.LEAVES) && !var24.is(BlockTags.LOGS)) {
                        var22 = var23 + 1;
                        break;
                     }
                  }

                  var12.computeIfAbsent((long)var19 << 32 | var20 & 4294967295L, var1x -> new int[var13.length])[var14] = var22;
               }
            }
         }
      }

      try (PrintWriter var32 = new PrintWriter(new FileWriter(var5))) {
         var32.println(
            "# spot kind x z | realFloor realTop topFluid topBlock | noise ground prepared planned | plan: none inChannel inCorridor waterY bedY distance width | lake | biome | exact raw large finished finishedChunks forStreams inLod inRaw inLarge exactInLod"
         );

         for (int[] var34 : var3) {
            for (int var35 = -16; var35 < 16; var35++) {
               for (int var36 = -16; var36 < 16; var36++) {
                  int var37 = var34[0] + var35;
                  int var38 = var34[1] + var36;
                  ChunkAccess var39 = var1.getChunk(var37 >> 4, var38 >> 4, ChunkStatus.FULL, true);
                  int var40 = var39.getHeight(Types.OCEAN_FLOOR, var37 & 15, var38 & 15);
                  int var41 = var39.getHeight(Types.WORLD_SURFACE, var37 & 15, var38 & 15);
                  BlockState var42 = var39.getBlockState(new BlockPos(var37, var41 - 1, var38));
                  boolean var25 = !var42.getFluidState().isEmpty();
                  int var26 = var10.getBaseHeight(var37, var38, Types.OCEAN_FLOOR_WG, var1, var11);
                  StreamPlan var27 = var6.planAt(var37, var38);
                  LakeRef var28 = var6.lakeAt(var7.near(var37, var38, 64.0), var37, var38);
                  var32.println(
                     var34[2]
                        + " "
                        + var37
                        + " "
                        + var38
                        + " | "
                        + var40
                        + " "
                        + var41
                        + " "
                        + (var25 ? 1 : 0)
                        + " "
                        + BuiltInRegistries.BLOCK.getKey(var42.getBlock()).getPath()
                        + " | "
                        + var26
                        + " "
                        + var8.ground(var37, var38)
                        + " "
                        + fmt(var8.prepared(var37, var38))
                        + " "
                        + fmt(var8.planned(var37, var38))
                        + " | "
                        + (var27.none() ? 1 : 0)
                        + " "
                        + (var27.inChannel() ? 1 : 0)
                        + " "
                        + (var27.inCorridor() ? 1 : 0)
                        + " "
                        + var27.waterSurfaceY()
                        + " "
                        + var27.bedY()
                        + " "
                        + fmt(var27.distance())
                        + " "
                        + fmt(var27.width())
                        + " | "
                        + (var28 == null ? "-" : String.valueOf(var28.level()))
                        + " | "
                        + var1.getBiome(new BlockPos(var37, var40, var38)).unwrapKey().map(var0x -> var0x.identifier().getPath()).orElse("?")
                        + " | "
                        + companionAt((int[][])var4.get(var34), (var36 + 16) * 32 + var35 + 16)
                        + " | "
                        + Arrays.toString((int[])var12.get((long)var37 << 32 | var38 & 4294967295L)).replaceAll("[\\[\\],]", "")
                        + " | "
                        + hook(var9.at(var37, var38, 1))
                  );
               }
            }
         }
      } catch (IOException var31) {
         LOGGER.warn("SGVulkanite streams study: could not write", var31);
      }

      LOGGER.info("SGVK D0102 {} {}", var3.size(), var5);
   }

   private static String hook(long var0) {
      return var0 == Long.MIN_VALUE ? "- -" : (int)(var0 >> 32) + " " + (int)var0;
   }

   private static String companionAt(int[][] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int[] var6 : var0) {
         var2.append(var6[var1] == Integer.MIN_VALUE ? "x" : String.valueOf(var6[var1])).append(' ');
      }

      return var2.toString().trim();
   }

   private static String fmt(double var0) {
      return Double.isNaN(var0) ? "nan" : String.format(Locale.ROOT, "%.2f", var0);
   }
}
