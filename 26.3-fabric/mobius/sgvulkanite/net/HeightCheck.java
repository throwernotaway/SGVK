package mobius.sgvulkanite.net;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.io.IOException;
import java.nio.file.Path;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import jdk.jfr.Configuration;
import jdk.jfr.Recording;
import mobius.seedgen.p3e22e553.CGFHpkBWJI;
import mobius.seedgen.p3e22e553.CJxzxtYSLq;
import mobius.seedgen.p3e22e553.CMAbmpcerI;
import mobius.seedgen.p3e22e553.CuqBXpKLyW;
import mobius.seedgen.p3e22e553.CJxzxtYSLq.NmFRzfEnyz;
import mobius.seedgen.p53590c83.CClxoHvmmM;
import mobius.seedgen.p53590c83.CIfaQTBrHF;
import mobius.seedgen.p53590c83.CJmkkotuUV;
import mobius.seedgen.p53590c83.CXzGRVAOwj;
import mobius.seedgen.p53590c83.CjulYTRZIG;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import mobius.sgvulkanite.p9b923859.CPxCaHxYRh;
import mobius.sgvulkanite.pf1225590.CJhtKGBxko;
import mobius.sgvulkanite.pf1225590.CbZqYuqlcK;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;

public final class HeightCheck {
   private static final int COLUMNS = Integer.getInteger("sgvulkanite.heightcheck", 0);
   private static final int RANGE = Integer.getInteger("sgvulkanite.heightcheck.range", 8000);
   private static final int TILES = Integer.getInteger("sgvulkanite.tilebench", 0);
   private static final int REBUILT_AREAS = Integer.getInteger("sgvulkanite.rebuiltprobe", 0);
   private static final int QUICK_AREAS = Integer.getInteger("sgvulkanite.quickcheck", 0);

   private HeightCheck() {
   }

   private static void tiles(ServerLevel var0) {
      CJxzxtYSLq var1 = CJxzxtYSLq.mArWeNFKEu(var0);
      if (var1 == null) {
         Multiplayer.LOGGER.info("[tilebench] no seedgen");
      } else {
         CGFHpkBWJI var2 = new CGFHpkBWJI(true, true, true, true);
         final long[] var3 = new long[1];
         NmFRzfEnyz var4 = new NmFRzfEnyz() {
            public boolean wantsChunk(int var1, int var2x) {
               return true;
            }

            public void column(int var1, int var2x, int var3x, CuqBXpKLyW var4x) {
               var3[0] = var3[0] + var4x.count();
            }

            public void chunkFinished(int var1, int var2x) {
            }
         };
         String var5 = System.getProperty("sgvulkanite.tilebench.jfr");
         Recording var6 = null;

         for (int var7 = 0; var7 < 4; var7++) {
            if (var7 == Integer.getInteger("sgvulkanite.tilebench.jfrfrom", 1) && var5 != null) {
               try {
                  var6 = new Recording(Configuration.getConfiguration("profile"));
                  var6.setDestination(Path.of(var5));
                  var6.start();
               } catch (IOException | ParseException var19) {
                  Multiplayer.LOGGER.info("[tilebench] no recording: {}", var19.toString());
               }
            }

            StringBuilder var8 = new StringBuilder("[tilebench] round " + var7 + ", ms a tile by level:");
            long var9 = System.nanoTime();

            for (int var11 = 0; var11 <= 6; var11++) {
               int var12 = 1 << var11;
               int var13 = 32 * var12;
               long var14 = 0L;

               for (int var16 = 0; var16 <= TILES; var16++) {
                  long var17 = System.nanoTime();
                  var1.mdPoipZKCl(40000 + var7 * 300000 + var16 * var13, 40000 + var11 * 8192, var13, var12, var2, var4);
                  if (var16 > 0) {
                     var14 += System.nanoTime() - var17;
                  }
               }

               var8.append(String.format(Locale.ROOT, " %d: %.1f", var11, var14 / 1000000.0 / TILES));
            }

            var8.append(String.format(Locale.ROOT, " (%.1f s)", (System.nanoTime() - var9) / 1.0E9));
            var8.append(
               " structure heights: "
                  + CMAbmpcerI.ASKED.sumThenReset()
                  + " asked, "
                  + CMAbmpcerI.MADE.sumThenReset()
                  + " noise chunks, "
                  + CMAbmpcerI.NANOS.sumThenReset() / 1000000L
                  + " ms"
            );
            Multiplayer.LOGGER.info(var8.toString());
         }

         if (var6 != null) {
            var6.stop();
            var6.close();
         }

         Multiplayer.LOGGER.info("[heightcheck] done");
      }
   }

   private static void rebuiltProbe(ServerLevel var0) {
      ExecutorService var1 = Executors.newFixedThreadPool(Math.max(1, Runtime.getRuntime().availableProcessors() / 2));

      try {
         CJhtKGBxko var2 = new CJhtKGBxko(var0, var1);
         CbZqYuqlcK.NKWvXcpzFy var3 = new CbZqYuqlcK.NKWvXcpzFy(0, 0);
         int var4 = (int)Math.ceil(Math.sqrt(REBUILT_AREAS));
         double var5 = 0.0;

         for (int var7 = 0; var7 < REBUILT_AREAS; var7++) {
            int var8 = (var7 % var4 - var4 / 2) * 40;
            int var9 = (var7 / var4 - var4 / 2) * 40;
            long var10 = System.nanoTime();
            Long2ObjectOpenHashMap var12 = var2.mCtzSyNtpm(var8, var9, 4);
            CbZqYuqlcK.NKWvXcpzFy var13 = CbZqYuqlcK.count(var12, var2.mgsVjlwAdk(), var2.mtbbmuZCbd(), var2.mcfAmFhTmW());
            var3 = var3.plus(var13);
            var5 = Math.max(var5, var13.share());
            Multiplayer.LOGGER.info("[rebuiltprobe] area {} {}: {} ({} ms)", new Object[]{var8, var9, var13, (System.nanoTime() - var10) / 1000000L});
         }

         Multiplayer.LOGGER.info(String.format(Locale.ROOT, "[rebuiltprobe] all: %s, worst area %.1f%%", var3, var5 * 100.0));
      } catch (RuntimeException | LinkageError var17) {
         Multiplayer.LOGGER.warn("[rebuiltprobe] failed", var17);
      } finally {
         var1.shutdownNow();
      }

      Multiplayer.LOGGER.info("[heightcheck] done");
   }

   private static void quickCheck(ServerLevel var0) {
      ChunkGenerator var1 = var0.getChunkSource().getGenerator();
      RandomState var2 = var0.getChunkSource().randomState();
      BiomeResolver var3 = var1.getBiomeSource().createResolver(CwNwAzyQpf.mrkrzahnkA(var2));
      Random var4 = new Random(4321L);
      int var5 = 0;
      int var6 = 0;
      byte var7 = 0;
      long var8 = 0L;
      int var10 = 0;
      TreeMap var11 = new TreeMap();
      long var12 = 0L;
      long var14 = 0L;

      for (int var16 = 0; var16 < QUICK_AREAS; var16++) {
         int var17 = var4.nextInt(6000) - 3000;
         int var18 = var4.nextInt(6000) - 3000;

         for (int var19 = 0; var19 < 64; var19++) {
            int var20 = var17 + var4.nextInt(128);
            int var21 = var18 + var4.nextInt(128);
            int[] var22 = new int[2];
            String[] var23 = new String[2];

            for (int var24 = 0; var24 < 2; var24++) {
               boolean var25 = CPxCaHxYRh.mHCwKqlvRY(var24 == 0);
               long var26 = System.nanoTime();

               try {
                  var22[var24] = var1.getBaseHeight(var20, var21, Types.OCEAN_FLOOR_WG, var0, var2);
                  var23[var24] = var3.getNoiseBiome(var20 >> 2, var22[var24] >> 2, var21 >> 2).getRegisteredName();
               } finally {
                  CPxCaHxYRh.mHCwKqlvRY(var25);
               }

               if (var24 == 0) {
                  var12 += System.nanoTime() - var26;
               } else {
                  var14 += System.nanoTime() - var26;
               }
            }

            var5++;
            int var31 = Math.abs(var22[0] - var22[1]);
            var8 += var31;
            var10 = Math.max(var10, var31);
            var7 += var31 > 0 ? 1 : 0;
            if (!var23[0].equals(var23[1])) {
               var6++;
               var11.merge(var23[1] + " -> " + var23[0], 1, Integer::sum);
            }
         }
      }

      Multiplayer.LOGGER
         .info(
            String.format(
               Locale.ROOT,
               "[quickcheck] %d columns: biome differs %d (%.2f%%), height differs %d (%.2f%%), mean %.2f, worst %d, quick %.1f s, full %.1f s",
               var5,
               var6,
               100.0 * var6 / var5,
               Integer.valueOf(var7),
               100.0 * var7 / var5,
               (double)var8 / var5,
               var10,
               var12 / 1.0E9,
               var14 / 1.0E9
            )
         );
      Multiplayer.LOGGER.info("[quickcheck] full -> quick: " + var11);
   }

   static void maybeRun(MinecraftServer var0) {
      if (REBUILT_AREAS > 0) {
         ServerLevel var6 = var0.overworld();
         Thread var9 = new Thread(() -> rebuiltProbe(var6), "SGVulkanite rebuilt probe");
         var9.setDaemon(true);
         var9.start();
      } else if (QUICK_AREAS > 0) {
         ServerLevel var5 = var0.overworld();
         Thread var8 = new Thread(() -> quickCheck(var5), "SGVulkanite quick path check");
         var8.setDaemon(true);
         var8.start();
      } else if (TILES > 0) {
         String var4 = System.getProperty("sgvulkanite.tilebench.dim");
         ServerLevel var7 = var4 == null ? var0.overworld() : var0.getLevel(ResourceKey.create(Registries.DIMENSION, Identifier.parse(var4)));
         Thread var3 = new Thread(() -> tiles(var7), "SGVulkanite tile bench");
         var3.setDaemon(true);
         var3.start();
      } else if (COLUMNS > 0) {
         ServerLevel var1 = var0.overworld();
         Thread var2 = new Thread(() -> run(var1), "SGVulkanite height check");
         var2.setDaemon(true);
         var2.start();
      }
   }

   private static void profiles(List<String> var0, NoiseBasedChunkGenerator var1, RandomState var2, ServerLevel var3) {
      NoiseGeneratorSettings var4 = (NoiseGeneratorSettings)var1.generatorSettings().value();
      CXzGRVAOwj var5 = CXzGRVAOwj.create(var2, var4, true);
      CXzGRVAOwj var6 = CXzGRVAOwj.create(var2, var4, false);
      DensitySampler var7 = var2.getSampler(var4.noiseRouter().finalDensity());
      SamplerContext var8 = SamplerContext.EMPTY_UNCACHED;

      for (String var10 : var0.subList(0, Math.min(6, var0.size()))) {
         String[] var11 = var10.split(" ");
         int var12 = Integer.parseInt(var11[0]);
         int var13 = Integer.parseInt(var11[1]);
         int var14 = Integer.parseInt(var11[3].replace(":", ""));
         int var15 = Integer.parseInt(var11[var11.length - 1]);
         ChunkAccess var16 = (ChunkAccess)var3.getServer().submit(() -> var3.getChunk(var12 >> 4, var13 >> 4, ChunkStatus.TERRAIN, true)).join();
         int var17 = var3.getMaxY();
         MutableBlockPos var18 = new MutableBlockPos();

         while (var17 > var3.getMinY() && var16.getBlockState(var18.set(var12, var17, var13)).isAir()) {
            var17--;
         }

         double[] var19 = CIfaQTBrHF.density(var2, var4, var12, var13);
         StringBuilder var20 = new StringBuilder(
            "[heightcheck] profile "
               + var12
               + " "
               + var13
               + " (real "
               + var14
               + ", seedgen "
               + var15
               + ", chunk ocean floor "
               + var16.getHeight(Types.OCEAN_FLOOR_WG, var12 & 15, var13 & 15)
               + ", top block "
               + var17
               + " "
               + var16.getBlockState(var18.set(var12, var17, var13))
               + "), y: noise chunk / vanilla point / compiled / plain / compiled interpolated"
         );

         for (int var21 = Math.max(var14, var15) + 6; var21 >= Math.min(var14, var15) - 6; var21 -= 2) {
            double var22 = var7.sampleValue(var8, var12, var21, var13);
            var5.mExGNNTrxW(false);
            var6.mExGNNTrxW(false);
            CJmkkotuUV var24 = new CJmkkotuUV();
            var24.set(var12, var21, var13);
            double var25 = var5.mVLNccAUJN(CjulYTRZIG.FULL).compute(var24);
            double var27 = var6.mVLNccAUJN(CjulYTRZIG.FULL).compute(var24);
            var5.mExGNNTrxW(true);
            double var29 = var5.mVLNccAUJN(CjulYTRZIG.FULL).compute(var24);
            var20.append(
               String.format(
                  Locale.ROOT, "\n    %d: %.4f / %.4f / %.4f / %.4f / %.4f", var21, var19[var21 - var4.noiseSettings().minY()], var22, var25, var27, var29
               )
            );
         }

         Multiplayer.LOGGER.info(var20.toString());
         if (Math.abs(var14 - var15) > 20 && Boolean.getBoolean("sgvulkanite.heightcheck.parts")) {
            int var31 = var12 & -4;
            int var32 = var13 & -4;
            double[] var23 = CIfaQTBrHF.density(var2, var4, var31, var32);
            StringBuilder var33 = new StringBuilder(
               "[heightcheck] corner " + var31 + " " + var32 + ": noise chunk / point / compiled interpolated / plain interpolated"
            );
            var5.mExGNNTrxW(true);
            var6.mExGNNTrxW(true);

            for (int var34 = Math.max(var14, var15) + 8 & -8; var34 >= Math.min(var14, var15) - 8; var34 -= 8) {
               CJmkkotuUV var26 = new CJmkkotuUV();
               var26.set(var31, var34, var32);
               var33.append(
                  String.format(
                     Locale.ROOT,
                     "\n    %d: %.4f / %.4f / %.4f / %.4f",
                     var34,
                     var23[var34 - var4.noiseSettings().minY()],
                     var7.sampleValue(var8, var31, var34, var32),
                     var5.mVLNccAUJN(CjulYTRZIG.FULL).compute(var26),
                     var6.mVLNccAUJN(CjulYTRZIG.FULL).compute(var26)
                  )
               );
            }

            Multiplayer.LOGGER.info(var33.toString());
         }
      }
   }

   private static void run(ServerLevel var0) {
      long var1 = System.nanoTime();
      CJxzxtYSLq var3 = CJxzxtYSLq.mArWeNFKEu(var0);
      if (var3 == null) {
         Multiplayer.LOGGER.info("[heightcheck] no seedgen for {}", var0.dimension().identifier());
      } else {
         CsHtdNXnNq var4 = var3.sampler();
         ChunkGenerator var5 = var0.getChunkSource().getGenerator();
         RandomState var6 = var0.getChunkSource().randomState();
         List var7 = List.of(
            new HeightCheck.Way("exact", CClxoHvmmM.EXACT, 1),
            new HeightCheck.Way("standard 1", CClxoHvmmM.STANDARD, 1),
            new HeightCheck.Way("standard 4", CClxoHvmmM.STANDARD, 4),
            new HeightCheck.Way("standard 16", CClxoHvmmM.STANDARD, 16),
            new HeightCheck.Way("standard 64", CClxoHvmmM.STANDARD, 64)
         );
         int[] var8 = new int[var7.size()];
         int[] var9 = new int[var7.size()];
         long[] var10 = new long[var7.size()];
         int[] var11 = new int[var7.size()];
         int[] var12 = new int[var7.size()];
         byte var13 = 0;
         ArrayList var14 = new ArrayList();
         Random var15 = new Random(12345L);
         long var16 = 0L;
         int[] var18 = new int[256];
         long var19 = 0L;

         for (int var21 = 0; var21 < COLUMNS; var21++) {
            int var22 = var15.nextInt(2 * RANGE) - RANGE;
            int var23 = var15.nextInt(2 * RANGE) - RANGE;
            long var24 = System.nanoTime();
            int var26 = var5.getBaseHeight(var22, var23, Types.OCEAN_FLOOR_WG, var0, var6) - 1;
            long var27 = System.nanoTime();
            var16 += var27 - var24;
            boolean var29 = var26 > 140;
            var13 += var29 ? 1 : 0;
            StringBuilder var30 = null;

            for (int var31 = 0; var31 < var7.size(); var31++) {
               HeightCheck.Way var32 = (HeightCheck.Way)var7.get(var31);
               int var33 = var4.mYDNvUxeWR(var22, var23, var32.quality, var32.stride);
               int var34 = Math.abs(var33 - var26);
               if (var34 != 0) {
                  var8[var31]++;
                  var10[var31] += var34;
                  var11[var31] = Math.max(var11[var31], var34);
                  if (var34 > 8) {
                     var9[var31]++;
                     var12[var31] += var29 ? 1 : 0;
                  }

                  if (var34 > 8 && var31 <= 1) {
                     if (var30 == null) {
                        var30 = new StringBuilder(String.format(Locale.ROOT, "%d %d real %d:", var22, var23, var26));
                     }

                     var30.append(' ').append(var32.name).append(' ').append(var33);
                  }
               }
            }

            int var46 = var4.mYmiXcAtkd(var22, var23);
            var18[Math.max(0, Math.min(var18.length - 1, var46 + 64))]++;
            var19 += System.nanoTime() - var27;
            if (var30 != null && var14.size() < 16) {
               var14.add(var30.toString());
            }
         }

         Multiplayer.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[heightcheck] %d columns +- %d blocks (%d over y 140), generator %s, %.1f s (real %.1f s, seedgen %.1f s)",
                  COLUMNS,
                  RANGE,
                  Integer.valueOf(var13),
                  var5.getClass().getSimpleName(),
                  (System.nanoTime() - var1) / 1.0E9,
                  var16 / 1.0E9,
                  var19 / 1.0E9
               )
            );

         for (int var35 = 0; var35 < var7.size(); var35++) {
            Multiplayer.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "[heightcheck] %-11s wrong %5d (%.2f%%), mean %.1f, worst %d, over 8 blocks off %d (%d of them over y 140)",
                     ((HeightCheck.Way)var7.get(var35)).name,
                     var8[var35],
                     100.0 * var8[var35] / COLUMNS,
                     var8[var35] == 0 ? 0.0 : (double)var10[var35] / var8[var35],
                     var11[var35],
                     var9[var35],
                     var12[var35]
                  )
               );
         }

         var14.forEach(var0x -> Multiplayer.LOGGER.info("[heightcheck]   {}", var0x));

         for (int var43 : new int[]{1, 4, 1, 4}) {
            long var25 = System.nanoTime();
            int var44 = 0;

            for (int var28 = 20000; var28 < 20512; var28 += var43) {
               for (int var45 = 20000; var45 < 20512; var45 += var43) {
                  var4.mYDNvUxeWR(var28, var45, CClxoHvmmM.STANDARD, var43);
                  var44++;
               }
            }

            Multiplayer.LOGGER
               .info(String.format(Locale.ROOT, "[heightcheck] speed stride %d: %.2f us a column", var43, (System.nanoTime() - var25) / 1000.0 / var44));
         }

         StringBuilder var37 = new StringBuilder("[heightcheck] ground over the estimate (search margin " + var4.mRfyCgvtVc() + "):");
         int var39 = 0;

         for (int var41 = var18.length - 1; var41 >= 0 && var39 < COLUMNS * 0.05; var41--) {
            if (var18[var41] > 0) {
               var37.append(' ').append(var41 - 64).append('x').append(var18[var41]);
               var39 += var18[var41];
            }
         }

         Multiplayer.LOGGER.info(var37.toString());
         if (var5 instanceof NoiseBasedChunkGenerator var42) {
            profiles(var14, var42, var6, var0);
         }

         Multiplayer.LOGGER.info("[heightcheck] done");
      }
   }

   private record Way(String name, CClxoHvmmM quality, int stride) {
   }
}
