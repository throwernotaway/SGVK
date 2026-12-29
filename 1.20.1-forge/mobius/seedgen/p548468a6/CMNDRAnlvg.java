package mobius.seedgen.p548468a6;

import java.util.Arrays;
import java.util.Locale;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;

public final class CMNDRAnlvg {
   private static final int[] fEJhYHkTLl = new int[]{1, 2, 4, 8, 16};
   private static final int foWMufnhLy = 5;
   private static final int fdQqCyCwfY = 8;
   private static final int[][] ffMUntqLeS = new int[][]{{-20480, 8192}, {12288, -30720}, {40960, 22528}, {-36864, -14336}};
   private static final int[][] fyEooiaARp = new int[][]{{90112, 90112}};
   private static final int[] foNVIJtTGs = new int[]{16, 8};
   private static final long fizYqPincg = 10000000000L;
   private static final String fWxByabpfr = "SGVulkanite sampler profile";
   private static volatile boolean finished;

   private CMNDRAnlvg() {
   }

   public static boolean finished() {
      return finished;
   }

   public static void run(ServerLevel var0, int var1) {
      try {
         mmKYqYJdlA(var0, var1);
         if (Boolean.getBoolean("seedgen.benchProfile")) {
            profile(var0, var1);
         }
      } catch (Error | RuntimeException var6) {
         SeedGenCore.LOGGER.error("[bench] failed", var6);
      } finally {
         finished = true;
      }
   }

   private static void mmKYqYJdlA(ServerLevel var0, int var1) {
      CMNDRAnlvg.NviMDmhQsf var2 = CMNDRAnlvg.NviMDmhQsf.of(var0);
      if (var2 == null) {
         SeedGenCore.LOGGER.info("[bench] {} is not noise-based", var0.m_46472_().m_135782_());
      } else {
         String var3 = COrrWDvnAF.compiledMismatch(var2.randomState(), var2.settings());
         SeedGenCore.LOGGER.info("[bench] compiled fields against vanillas: {}", var3 == null ? "no difference" : var3);
         int var4 = mnYhYGzCva(var1);
         SeedGenCore.LOGGER
            .info(
               "[bench] seed {}, {} columns per stride, {} patches of {} by {}, fastest of {} rounds",
               new Object[]{var0.m_7328_(), var4 * var4 * ffMUntqLeS.length, ffMUntqLeS.length, var4, var4, 5}
            );

         for (int var5 = 0; var5 < 2; var5++) {
            for (CMNDRAnlvg.Variant var9 : CMNDRAnlvg.Variant.values()) {
               for (int var13 : fEJhYHkTLl) {
                  mWIhOojizo(var2.sampler(var9), mOExMSNsgE(fyEooiaARp, var4, var13), var13);
               }
            }
         }

         CMNDRAnlvg.Variant[] var28 = CMNDRAnlvg.Variant.values();

         for (int var32 : fEJhYHkTLl) {
            int[] var33 = mOExMSNsgE(ffMUntqLeS, var4, var32);
            int var34 = var33.length / 2;
            long[] var35 = new long[var28.length];
            Arrays.fill(var35, Long.MAX_VALUE);
            long[] var36 = new long[var28.length];
            long[] var14 = new long[var28.length];
            int[][] var15 = new int[var28.length][];
            long[] var16 = new long[var28.length];
            String[] var17 = new String[var28.length];

            for (int var18 = 0; var18 < 5; var18++) {
               for (CMNDRAnlvg.Variant var22 : var28) {
                  CHGMGBDNqn var23 = var2.sampler(var22);
                  CaCuEFYWTm.miQLnASPVC();
                  long var24 = System.nanoTime();
                  int[] var26 = mWIhOojizo(var23, var33, var32);
                  var35[var22.ordinal()] = Math.min(var35[var22.ordinal()], System.nanoTime() - var24);
                  var36[var22.ordinal()] = var23.mItFUOARsS().fTxPaGuYsY;
                  var14[var22.ordinal()] = var23.mItFUOARsS().fTvBtdBlNZ;
                  var16[var22.ordinal()] = CaCuEFYWTm.fjewlvmaaJ;
                  var17[var22.ordinal()] = mfxbGIEvFP();
                  var15[var22.ordinal()] = var26;
               }
            }

            StringBuilder var37 = new StringBuilder();

            for (CMNDRAnlvg.Variant var44 : var28) {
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
                     var44 == CMNDRAnlvg.Variant.OLD ? "" : ", " + var47 + " differ"
                  )
               );
            }

            CHGMGBDNqn var39 = var2.sampler(CMNDRAnlvg.Variant.OLD);
            int[] var41 = new int[var28.length];
            int var43 = 0;

            for (byte var45 = 0; var45 < var34; var45 += 8) {
               int var48 = var39.mjyTATyUkh(var33[2 * var45], var33[2 * var45 + 1], var32);
               var43++;

               for (CMNDRAnlvg.Variant var27 : var28) {
                  if (var15[var27.ordinal()][var45] != var48) {
                     var41[var27.ordinal()]++;
                  }
               }
            }

            StringBuilder var46 = new StringBuilder();

            for (CMNDRAnlvg.Variant var55 : var28) {
               var46.append(var55 == CMNDRAnlvg.Variant.OLD ? "" : ", ").append(var55.label).append(' ').append(var41[var55.ordinal()]);
            }

            SeedGenCore.LOGGER.info("[bench] stride {}{} | wrong of {} checked: {}", new Object[]{var32, var37, var43, var46});
         }

         SeedGenCore.LOGGER.info("[bench] done");
      }
   }

   private static void profile(ServerLevel var0, int var1) {
      CMNDRAnlvg.NviMDmhQsf var2 = CMNDRAnlvg.NviMDmhQsf.of(var0);
      if (var2 != null) {
         int var3 = mnYhYGzCva(var1);
         Thread var4 = new Thread(() -> {
            for (int var5x : foNVIJtTGs) {
               int[] var6 = mOExMSNsgE(ffMUntqLeS, var3, var5x);
               long var7x = System.nanoTime() + 10000000000L;

               while (System.nanoTime() < var7x) {
                  mWIhOojizo(var2.sampler(CMNDRAnlvg.Variant.NEW), var6, var5x);
               }
            }
         }, "SGVulkanite sampler profile");
         CSkEZZZQxC.NuGnDqnFWb var5 = CSkEZZZQxC.start();
         var4.start();

         try {
            var4.join();
         } catch (InterruptedException var7) {
            Thread.currentThread().interrupt();
         }

         CSkEZZZQxC.report(var5, "SGVulkanite sampler profile");
      }
   }

   private static String mfxbGIEvFP() {
      if (CaCuEFYWTm.fqPFpWClkS && CaCuEFYWTm.fIwXRWOLal != 0L && CaCuEFYWTm.fEzucVQUzm != 0L) {
         StringBuilder var0 = new StringBuilder();
         long var1 = 0L;

         for (int var3 = 0; var3 < CaCuEFYWTm.frcQzYtFES.length; var3++) {
            long var4 = CaCuEFYWTm.frcQzYtFES[var3];
            var1 += var4;
            if (var4 > 0L) {
               var0.append(var0.isEmpty() ? "" : "/").append(100L * var4 / CaCuEFYWTm.fIwXRWOLal).append('%');
            }
         }

         var0.append(var0.isEmpty() ? "nothing" : "")
            .append(", ")
            .append(100L * (CaCuEFYWTm.fIwXRWOLal - var1) / CaCuEFYWTm.fIwXRWOLal)
            .append("% worked out in full");
         return var0.toString();
      } else {
         return null;
      }
   }

   private static int mnYhYGzCva(int var0) {
      return Math.max(16, Integer.highestOneBit((int)Math.sqrt(Math.max(1, var0 / ffMUntqLeS.length))));
   }

   private static int[] mWIhOojizo(CHGMGBDNqn var0, int[] var1, int var2) {
      int[] var3 = new int[var1.length / 2];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = var0.mLcUiNhgwD(var1[2 * var4], var1[2 * var4 + 1], CdxjPhsaIm.STANDARD, var2);
      }

      return var3;
   }

   private static int[] mOExMSNsgE(int[][] var0, int var1, int var2) {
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

   private record NviMDmhQsf(NoiseGeneratorSettings settings, RandomState randomState, BiomeSource biomes) {
      static CMNDRAnlvg.NviMDmhQsf of(ServerLevel var0) {
         ChunkGenerator var1 = var0.m_7726_().m_8481_();
         return var1 instanceof NoiseBasedChunkGenerator var2
            ? new CMNDRAnlvg.NviMDmhQsf((NoiseGeneratorSettings)var2.m_224341_().m_203334_(), var0.m_7726_().m_214994_(), var1.m_62218_())
            : null;
      }

      CHGMGBDNqn sampler(CMNDRAnlvg.Variant var1) {
         CaCuEFYWTm.fRbcyaJNld = var1.rounds;
         CHGMGBDNqn var2 = CHGMGBDNqn.create(this.randomState, this.settings, this.biomes, null, var1.compiled);
         var2.mItFUOARsS().fhEpSGldNd = var1.ownEstimate;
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

      Variant(String var3, boolean var4, boolean var5, int... var6) {
         this.label = var3;
         this.compiled = var4;
         this.ownEstimate = var5;
         this.rounds = var6;
      }
   }
}
