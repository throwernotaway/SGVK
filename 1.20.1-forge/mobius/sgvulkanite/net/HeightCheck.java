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
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import jdk.jfr.Configuration;
import jdk.jfr.Recording;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import mobius.seedgen.p548468a6.COrrWDvnAF;
import mobius.seedgen.p548468a6.CdxjPhsaIm;
import mobius.seedgen.p548468a6.CpzDFjjoRY;
import mobius.seedgen.p548468a6.CsAXyEwdiF;
import mobius.seedgen.p548468a6.CxOlFdheOc;
import mobius.seedgen.pc67daf3f.COGRzFzblz;
import mobius.seedgen.pc67daf3f.CUMsyulCnK;
import mobius.seedgen.pc67daf3f.CbtZMaEVcB;
import mobius.seedgen.pc67daf3f.CdsZevemoJ;
import mobius.sgvulkanite.p0be83a4f.COdjUeeqzs;
import mobius.sgvulkanite.p0be83a4f.CpfqMYBwHy;
import mobius.sgvulkanite.pe5bbb577.CChjTdTlJe;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.DensityFunction.SinglePointContext;
import net.minecraft.world.level.levelgen.Heightmap.Types;

public final class HeightCheck {
   private static final int COLUMNS = Integer.getInteger("sgvulkanite.heightcheck", 0);
   private static final int RANGE = Integer.getInteger("sgvulkanite.heightcheck.range", 8000);
   private static final int TILES = Integer.getInteger("sgvulkanite.tilebench", 0);
   public static volatile boolean done;
   private static final int REBUILT_AREAS = Integer.getInteger("sgvulkanite.rebuiltprobe", 0);
   private static final int QUICK_AREAS = Integer.getInteger("sgvulkanite.quickcheck", 0);

   private HeightCheck() {
   }

   private static void tiles(ServerLevel var0) {
      COGRzFzblz var1 = COGRzFzblz.mJZeZyzbsq(var0);
      if (var1 == null) {
         Multiplayer.LOGGER.info("[tilebench] no seedgen");
      } else {
         CdsZevemoJ var2 = new CdsZevemoJ(true, true, true, true);
         final long[] var3 = new long[1];
         COGRzFzblz.NZKBScwbjs var4 = new COGRzFzblz.NZKBScwbjs() {
            @Override
            public boolean wantsChunk(int var1, int var2x) {
               return true;
            }

            @Override
            public void column(int var1, int var2x, int var3x, CbtZMaEVcB var4x) {
               var3[0] = var3[0] + var4x.count();
            }

            @Override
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
                  var1.myupLjEYBB(40000 + var7 * 300000 + var16 * var13, 40000 + var11 * 8192, var13, var12, var2, var4);
                  if (var16 > 0) {
                     var14 += System.nanoTime() - var17;
                  }
               }

               var8.append(String.format(Locale.ROOT, " %d: %.1f", var11, var14 / 1000000.0 / TILES));
            }

            var8.append(String.format(Locale.ROOT, " (%.1f s)", (System.nanoTime() - var9) / 1.0E9));
            var8.append(
               " structure heights: "
                  + CUMsyulCnK.ASKED.sumThenReset()
                  + " asked, "
                  + CUMsyulCnK.MADE.sumThenReset()
                  + " noise chunks, "
                  + CUMsyulCnK.NANOS.sumThenReset() / 1000000L
                  + " ms"
            );
            Multiplayer.LOGGER.info(var8.toString());
         }

         if (var6 != null) {
            var6.stop();
            var6.close();
         }

         Multiplayer.LOGGER.info("[heightcheck] done");
         done = true;
      }
   }

   private static void rebuiltProbe(ServerLevel var0) {
      ExecutorService var1 = Executors.newFixedThreadPool(Math.max(1, Runtime.getRuntime().availableProcessors() / 2));

      try {
         CpfqMYBwHy var2 = new CpfqMYBwHy(var0, var1);
         COdjUeeqzs.NAxgvRqGTJ var3 = new COdjUeeqzs.NAxgvRqGTJ(0, 0);
         int var4 = (int)Math.ceil(Math.sqrt(REBUILT_AREAS));
         double var5 = 0.0;

         for (int var7 = 0; var7 < REBUILT_AREAS; var7++) {
            int var8 = (var7 % var4 - var4 / 2) * 40;
            int var9 = (var7 / var4 - var4 / 2) * 40;
            long var10 = System.nanoTime();
            Long2ObjectOpenHashMap var12 = var2.mCIzlwqeTa(var8, var9, 4);
            COdjUeeqzs.NAxgvRqGTJ var13 = COdjUeeqzs.count(var12, var2.mZHrKeoXJH(), var2.mtsGPBiycm(), var2.mNrZyxdxMM());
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
      ChunkGenerator var1 = var0.m_7726_().m_8481_();
      RandomState var2 = var0.m_7726_().m_214994_();
      BiomeSource var3 = var1.m_62218_();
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
               boolean var25 = CChjTdTlJe.mKoJbrIjus(var24 == 0);
               long var26 = System.nanoTime();

               try {
                  var22[var24] = var1.m_214096_(var20, var21, Types.OCEAN_FLOOR_WG, var0, var2);
                  var23[var24] = var3.m_203407_(var20 >> 2, var22[var24] >> 2, var21 >> 2, var2.m_224579_())
                     .m_203543_()
                     .map(var0x -> var0x.m_135782_().toString())
                     .orElse("?");
               } finally {
                  CChjTdTlJe.mKoJbrIjus(var25);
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
         ServerLevel var6 = var0.m_129783_();
         Thread var9 = new Thread(() -> rebuiltProbe(var6), "SGVulkanite rebuilt probe");
         var9.setDaemon(true);
         var9.start();
      } else if (QUICK_AREAS > 0) {
         ServerLevel var5 = var0.m_129783_();
         Thread var8 = new Thread(() -> quickCheck(var5), "SGVulkanite quick path check");
         var8.setDaemon(true);
         var8.start();
      } else if (TILES > 0) {
         String var4 = System.getProperty("sgvulkanite.tilebench.dim");
         ServerLevel var7 = var4 == null ? var0.m_129783_() : var0.m_129880_(ResourceKey.m_135785_(Registries.f_256858_, new ResourceLocation(var4)));
         Thread var3 = new Thread(() -> {
            try {
               tiles(var7);
            } catch (RuntimeException | LinkageError var5x) {
               Multiplayer.LOGGER.warn("[tilebench] failed", var5x);
            } finally {
               done = true;
            }
         }, "SGVulkanite tile bench");
         var3.setDaemon(true);
         var3.start();
      } else if (COLUMNS > 0) {
         ServerLevel var1 = var0.m_129783_();
         Thread var2 = new Thread(() -> run(var1), "SGVulkanite height check");
         var2.setDaemon(true);
         var2.start();
      }
   }

   private static void profiles(List<String> var0, NoiseBasedChunkGenerator var1, RandomState var2, ServerLevel var3) {
      NoiseGeneratorSettings var4 = (NoiseGeneratorSettings)var1.m_224341_().m_203334_();
      COrrWDvnAF var5 = COrrWDvnAF.create(var2, var4, true);
      COrrWDvnAF var6 = COrrWDvnAF.create(var2, var4, false);
      DensityFunction var7 = var2.m_224578_().f_209391_();

      for (String var9 : var0.subList(0, Math.min(6, var0.size()))) {
         String[] var10 = var9.split(" ");
         int var11 = Integer.parseInt(var10[0]);
         int var12 = Integer.parseInt(var10[1]);
         int var13 = Integer.parseInt(var10[3].replace(":", ""));
         int var14 = Integer.parseInt(var10[var10.length - 1]);
         ChunkAccess var15 = (ChunkAccess)var3.m_7654_().m_18691_(() -> var3.m_6522_(var11 >> 4, var12 >> 4, ChunkStatus.f_62319_, true)).join();
         int var16 = var3.m_151558_() - 1;
         MutableBlockPos var17 = new MutableBlockPos();

         while (var16 > var3.m_141937_() && var15.m_8055_(var17.m_122178_(var11, var16, var12)).m_60795_()) {
            var16--;
         }

         double[] var18 = CsAXyEwdiF.density(var2, var4, var11, var12);
         StringBuilder var19 = new StringBuilder(
            "[heightcheck] profile "
               + var11
               + " "
               + var12
               + " (real "
               + var13
               + ", seedgen "
               + var14
               + ", chunk ocean floor "
               + var15.m_5885_(Types.OCEAN_FLOOR_WG, var11 & 15, var12 & 15)
               + ", top block "
               + var16
               + " "
               + var15.m_8055_(var17.m_122178_(var11, var16, var12))
               + "), y: noise chunk / vanilla point / compiled / plain / compiled interpolated"
         );

         for (int var20 = Math.max(var13, var14) + 6; var20 >= Math.min(var13, var14) - 6; var20 -= 2) {
            double var21 = var7.m_207386_(new SinglePointContext(var11, var20, var12));
            var5.setInterpolationEnabled(false);
            var6.setInterpolationEnabled(false);
            CxOlFdheOc var23 = new CxOlFdheOc();
            var23.set(var11, var20, var12);
            double var24 = var5.densityFor(CpzDFjjoRY.FULL).m_207386_(var23);
            double var26 = var6.densityFor(CpzDFjjoRY.FULL).m_207386_(var23);
            var5.setInterpolationEnabled(true);
            double var28 = var5.densityFor(CpzDFjjoRY.FULL).m_207386_(var23);
            var19.append(
               String.format(
                  Locale.ROOT, "\n    %d: %.4f / %.4f / %.4f / %.4f / %.4f", var20, var18[var20 - var4.f_64439_().f_158688_()], var21, var24, var26, var28
               )
            );
         }

         Multiplayer.LOGGER.info(var19.toString());
         if (Math.abs(var13 - var14) > 20 && Boolean.getBoolean("sgvulkanite.heightcheck.parts")) {
            int var32 = var11 & -4;
            int var33 = var12 & -4;
            double[] var22 = CsAXyEwdiF.density(var2, var4, var32, var33);
            StringBuilder var34 = new StringBuilder(
               "[heightcheck] corner " + var32 + " " + var33 + ": noise chunk / point / compiled interpolated / plain interpolated"
            );
            var5.setInterpolationEnabled(true);
            var6.setInterpolationEnabled(true);

            for (int var35 = Math.max(var13, var14) + 8 & -8; var35 >= Math.min(var13, var14) - 8; var35 -= 8) {
               CxOlFdheOc var25 = new CxOlFdheOc();
               var25.set(var32, var35, var33);
               var34.append(
                  String.format(
                     Locale.ROOT,
                     "\n    %d: %.4f / %.4f / %.4f / %.4f",
                     var35,
                     var22[var35 - var4.f_64439_().f_158688_()],
                     var7.m_207386_(new SinglePointContext(var32, var35, var33)),
                     var5.densityFor(CpzDFjjoRY.FULL).m_207386_(var25),
                     var6.densityFor(CpzDFjjoRY.FULL).m_207386_(var25)
                  )
               );
            }

            Multiplayer.LOGGER.info(var34.toString());
            int var36 = Math.max(var13, var14) - 8 & -8;
            StringBuilder var37 = new StringBuilder(
               "[heightcheck] parts at corner " + var32 + " " + var33 + ", y " + var36 + " (differing only): noise chunk / point"
            );

            for (Entry var27 : CsAXyEwdiF.parts(var7, 40)) {
               double var39 = CsAXyEwdiF.density(var2, var4, var32, var33, (DensityFunction)var27.getValue())[var36 - var4.f_64439_().f_158688_()];
               double var30 = ((DensityFunction)var27.getValue()).m_207386_(new SinglePointContext(var32, var36, var33));
               if (Math.abs(var39 - var30) > 1.0E-6) {
                  var37.append(String.format(Locale.ROOT, "\n    %s: %.4f / %.4f", var27.getKey(), var39, var30));
               }
            }

            Multiplayer.LOGGER.info(var37.toString());
         }
      }
   }

   private static void run(ServerLevel var0) {
      long var1 = System.nanoTime();
      COGRzFzblz var3 = COGRzFzblz.mJZeZyzbsq(var0);
      if (var3 == null) {
         Multiplayer.LOGGER.info("[heightcheck] no seedgen for {}", var0.m_46472_().m_135782_());
      } else {
         CHGMGBDNqn var4 = var3.mAcsIPtmRR();
         ChunkGenerator var5 = var0.m_7726_().m_8481_();
         RandomState var6 = var0.m_7726_().m_214994_();
         List var7 = List.of(
            new HeightCheck.Way("exact", CdxjPhsaIm.EXACT, 1),
            new HeightCheck.Way("standard 1", CdxjPhsaIm.STANDARD, 1),
            new HeightCheck.Way("standard 4", CdxjPhsaIm.STANDARD, 4),
            new HeightCheck.Way("standard 16", CdxjPhsaIm.STANDARD, 16),
            new HeightCheck.Way("standard 64", CdxjPhsaIm.STANDARD, 64)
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
            int var26 = var5.m_214096_(var22, var23, Types.OCEAN_FLOOR_WG, var0, var6) - 1;
            long var27 = System.nanoTime();
            var16 += var27 - var24;
            boolean var29 = var26 > 140;
            var13 += var29 ? 1 : 0;
            StringBuilder var30 = null;

            for (int var31 = 0; var31 < var7.size(); var31++) {
               HeightCheck.Way var32 = (HeightCheck.Way)var7.get(var31);
               int var33 = var4.mLcUiNhgwD(var22, var23, var32.quality, var32.stride);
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

            int var46 = var4.mBevLbYoNa(var22, var23);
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
                  var4.mLcUiNhgwD(var28, var45, CdxjPhsaIm.STANDARD, var43);
                  var44++;
               }
            }

            Multiplayer.LOGGER
               .info(String.format(Locale.ROOT, "[heightcheck] speed stride %d: %.2f us a column", var43, (System.nanoTime() - var25) / 1000.0 / var44));
         }

         StringBuilder var37 = new StringBuilder("[heightcheck] ground over the estimate (search margin " + var4.mWZFzmHEwB() + "):");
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

   private record Way(String name, CdxjPhsaIm quality, int stride) {
   }
}
