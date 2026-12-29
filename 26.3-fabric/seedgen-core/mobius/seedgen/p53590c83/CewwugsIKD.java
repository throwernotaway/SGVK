package mobius.seedgen.p53590c83;

import java.util.Arrays;
import java.util.Locale;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;

public final class CewwugsIKD {
   private static final int[] fWaiehzIqA = new int[]{1, 2, 4, 8, 16};
   private static final int fpKxbMgNit = 5;
   private static final int ftXZyhZYvq = 8;
   private static final int[][] foTvqgdxCj = new int[][]{{-20480, 8192}, {12288, -30720}, {40960, 22528}, {-36864, -14336}};
   private static final int[][] fuymiguhrH = new int[][]{{90112, 90112}};
   private static final int[] ftkxWqZwiQ = new int[]{16, 8};
   private static final long flbrMQGqvN = 10000000000L;
   private static final String fFFMUfCqYN = "SGVulkanite sampler profile";
   private static volatile boolean fQukqfAtVJ;

   private CewwugsIKD() {
   }

   public static boolean mJwbjTiKZx() {
      return fQukqfAtVJ;
   }

   public static void run(ServerLevel var0, int var1) {
      try {
         mehzfEOZSe(var0, var1);
         if (Boolean.getBoolean("seedgen.benchProfile")) {
            profile(var0, var1);
         }
      } catch (Error | RuntimeException var6) {
         SeedGenCore.LOGGER.error("[bench] failed", var6);
      } finally {
         fQukqfAtVJ = true;
      }
   }

   private static void mehzfEOZSe(ServerLevel var0, int var1) {
      CewwugsIKD.NDjAfAkrrP var2 = CewwugsIKD.NDjAfAkrrP.of(var0);
      if (var2 == null) {
         SeedGenCore.LOGGER.info("[bench] {} is not noise-based", var0.dimension().identifier());
      } else {
         String var3 = CXzGRVAOwj.mJWcsViAbj(var2.randomState(), var2.settings());
         SeedGenCore.LOGGER.info("[bench] compiled fields against vanillas: {}", var3 == null ? "no difference" : var3);
         int var4 = mZTpopkHHi(var1);
         SeedGenCore.LOGGER
            .info(
               "[bench] seed {}, {} columns per stride, {} patches of {} by {}, fastest of {} rounds",
               new Object[]{var0.getSeed(), var4 * var4 * foTvqgdxCj.length, foTvqgdxCj.length, var4, var4, 5}
            );

         for (int var5 = 0; var5 < 2; var5++) {
            for (CewwugsIKD.Variant var9 : CewwugsIKD.Variant.values()) {
               for (int var13 : fWaiehzIqA) {
                  mwcUgUqEkG(var2.sampler(var9), mCgtAgXIqe(fuymiguhrH, var4, var13), var13);
               }
            }
         }

         CewwugsIKD.Variant[] var28 = CewwugsIKD.Variant.values();

         for (int var32 : fWaiehzIqA) {
            int[] var33 = mCgtAgXIqe(foTvqgdxCj, var4, var32);
            int var34 = var33.length / 2;
            long[] var35 = new long[var28.length];
            Arrays.fill(var35, Long.MAX_VALUE);
            long[] var36 = new long[var28.length];
            long[] var14 = new long[var28.length];
            int[][] var15 = new int[var28.length][];
            long[] var16 = new long[var28.length];
            String[] var17 = new String[var28.length];

            for (int var18 = 0; var18 < 5; var18++) {
               for (CewwugsIKD.Variant var22 : var28) {
                  CsHtdNXnNq var23 = var2.sampler(var22);
                  CksmDKGMlw.mVNicrHbka();
                  long var24 = System.nanoTime();
                  int[] var26 = mwcUgUqEkG(var23, var33, var32);
                  var35[var22.ordinal()] = Math.min(var35[var22.ordinal()], System.nanoTime() - var24);
                  var36[var22.ordinal()] = var23.molluBzosJ().fmKeOCbzBV;
                  var14[var22.ordinal()] = var23.molluBzosJ().fhxYpfphBe;
                  var16[var22.ordinal()] = CksmDKGMlw.fEDXwPKQzT;
                  var17[var22.ordinal()] = mHFTuxUTjW();
                  var15[var22.ordinal()] = var26;
               }
            }

            StringBuilder var37 = new StringBuilder();

            for (CewwugsIKD.Variant var44 : var28) {
               int var47 = 0;

               for (int var50 = 0; var50 < var34; var50++) {
                  if (var15[var44.ordinal()][var50] != var15[0][var50]) {
                     var47++;
                  }
               }

               var37.append(
                  String.format(
                     Locale.ROOT,
                     " | %s %.2f us, %.2f evaluations, %.2f estimates%s%s%s",
                     var44.label,
                     var35[var44.ordinal()] / 1000.0 / var34,
                     (double)var36[var44.ordinal()] / var34,
                     (double)var14[var44.ordinal()] / var34,
                     var16[var44.ordinal()] == 0L ? "" : String.format(Locale.ROOT, ", %.1f octaves", (double)var16[var44.ordinal()] / var34),
                     var17[var44.ordinal()] == null ? "" : ", settled " + var17[var44.ordinal()],
                     var44 == CewwugsIKD.Variant.OLD ? "" : ", " + var47 + " differ"
                  )
               );
            }

            CsHtdNXnNq var39 = var2.sampler(CewwugsIKD.Variant.OLD);
            int[] var41 = new int[var28.length];
            int var43 = 0;

            for (byte var45 = 0; var45 < var34; var45 += 8) {
               int var48 = var39.mNOEMZKzOD(var33[2 * var45], var33[2 * var45 + 1], var32);
               var43++;

               for (CewwugsIKD.Variant var27 : var28) {
                  if (var15[var27.ordinal()][var45] != var48) {
                     var41[var27.ordinal()]++;
                  }
               }
            }

            StringBuilder var46 = new StringBuilder();

            for (CewwugsIKD.Variant var55 : var28) {
               var46.append(var55 == CewwugsIKD.Variant.OLD ? "" : ", ").append(var55.label).append(' ').append(var41[var55.ordinal()]);
            }

            SeedGenCore.LOGGER.info("[bench] stride {}{} | wrong of {} checked: {}", new Object[]{var32, var37, var43, var46});
         }

         SeedGenCore.LOGGER.info("[bench] done");
      }
   }

   private static void profile(ServerLevel var0, int var1) {
      CewwugsIKD.NDjAfAkrrP var2 = CewwugsIKD.NDjAfAkrrP.of(var0);
      if (var2 != null) {
         int var3 = mZTpopkHHi(var1);
         Thread var4 = new Thread(() -> {
            for (int var5x : ftkxWqZwiQ) {
               int[] var6 = mCgtAgXIqe(foTvqgdxCj, var3, var5x);
               long var7x = System.nanoTime() + 10000000000L;

               while (System.nanoTime() < var7x) {
                  mwcUgUqEkG(var2.sampler(CewwugsIKD.Variant.NEW), var6, var5x);
               }
            }
         }, "SGVulkanite sampler profile");
         CMIJBybvwu.NGzFATiQkO var5 = CMIJBybvwu.start();
         var4.start();

         try {
            var4.join();
         } catch (InterruptedException var7) {
            Thread.currentThread().interrupt();
         }

         CMIJBybvwu.report(var5, "SGVulkanite sampler profile");
      }
   }

   private static String mHFTuxUTjW() {
      if (CksmDKGMlw.fWlnkgnsUt && CksmDKGMlw.fMSvVeZBDc != 0L && CksmDKGMlw.fkBkTKAFgm != 0L) {
         StringBuilder var0 = new StringBuilder();
         long var1 = 0L;

         for (int var3 = 0; var3 < CksmDKGMlw.fsVBPGwYJB.length; var3++) {
            long var4 = CksmDKGMlw.fsVBPGwYJB[var3];
            var1 += var4;
            if (var4 > 0L) {
               var0.append(var0.isEmpty() ? "" : "/").append(100L * var4 / CksmDKGMlw.fMSvVeZBDc).append('%');
            }
         }

         var0.append(var0.isEmpty() ? "nothing" : "")
            .append(", ")
            .append(100L * (CksmDKGMlw.fMSvVeZBDc - var1) / CksmDKGMlw.fMSvVeZBDc)
            .append("% worked out in full");
         return var0.toString();
      } else {
         return null;
      }
   }

   private static int mZTpopkHHi(int var0) {
      return Math.max(16, Integer.highestOneBit((int)Math.sqrt(Math.max(1, var0 / foTvqgdxCj.length))));
   }

   private static int[] mwcUgUqEkG(CsHtdNXnNq var0, int[] var1, int var2) {
      int[] var3 = new int[var1.length / 2];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = var0.mYDNvUxeWR(var1[2 * var4], var1[2 * var4 + 1], CClxoHvmmM.STANDARD, var2);
      }

      return var3;
   }

   private static int[] mCgtAgXIqe(int[][] var0, int var1, int var2) {
      int var3 = var1 * var2;
      int var4 = Math.min(128, var3);
      int[] var5 = new int[2 * var1 * var1 * var0.length];
      int var6 = 0;

      for (int[] var10 : var0) {
         for (int var11 = 0; var11 < var3; var11 += var4) {
            for (int var12 = 0; var12 < var3; var12 += var4) {
               for (int var13 = var11; var13 < var11 + var4; var13 += 16) {
                  for (int var14 = var12; var14 < var12 + var4; var14 += 16) {
                     for (int var15 = 0; var15 < 16; var15 += var2) {
                        for (int var16 = 0; var16 < 16; var16 += var2) {
                           var5[var6++] = var10[0] + var13 + var15;
                           var5[var6++] = var10[1] + var14 + var16;
                        }
                     }
                  }
               }
            }
         }
      }

      return var5;
   }

   private record NDjAfAkrrP(NoiseGeneratorSettings settings, RandomState randomState, BiomeSource biomes) {
      static CewwugsIKD.NDjAfAkrrP of(ServerLevel var0) {
         ChunkGenerator var1 = var0.getChunkSource().getGenerator();
         return var1 instanceof NoiseBasedChunkGenerator var2
            ? new CewwugsIKD.NDjAfAkrrP((NoiseGeneratorSettings)var2.generatorSettings().value(), var0.getChunkSource().randomState(), var1.getBiomeSource())
            : null;
      }

      CsHtdNXnNq sampler(CewwugsIKD.Variant var1) {
         CksmDKGMlw.fQiygZuEhd = var1.rounds;
         CsHtdNXnNq var2 = CsHtdNXnNq.create(this.randomState, this.settings, this.biomes, null, var1.compiled);
         var2.molluBzosJ().faJHQgtRUi = var1.ownEstimate;
         return var2;
      }
   }

   private enum Variant {
      OLD("old", false, false),
      COMPILED("compiled", true, false),
      OWN_ESTIMATE("own estimate", false, true),
      NEW("both", true, true),
      REFINED("both, octaves 4 then 8", true, true, 4, 8),
      REFINED_SIX("both, octaves 6", true, true, 6),
      REFINED_EIGHT("both, octaves 8", true, true, 8),
      REFINED_NONE("both, bounds only", true, true, 0);

      final String label;
      final boolean compiled;
      final boolean ownEstimate;
      final int[] rounds;

      Variant(String nullxx, boolean nullxxx, boolean nullxxxx, int... nullxxxxx) {
         this.label = nullxx;
         this.compiled = nullxxx;
         this.ownEstimate = nullxxxx;
         this.rounds = nullxxxxx;
      }
   }
}
