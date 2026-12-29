package mobius.sgvulkanite.p3812cd76;

import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.p548468a6.COrrWDvnAF;
import mobius.seedgen.p548468a6.CXwsssHZTx;
import mobius.seedgen.p548468a6.CZJsdmWYOi;
import mobius.seedgen.p6946dc94.CyWlWsVhwU;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p75891403.CRvAFkowUi;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.Climate.ParameterList;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import org.jspecify.annotations.Nullable;

public interface CepSnOtSjj extends AutoCloseable {
   int COLUMNS = 1024;
   int MARGIN = 16;
   int CHECK_POINTS = 400;

   CepSnOtSjj.NlcUyqCFmX request(int var1, int var2, int var3);

   long tilesDone();

   String description();

   void pump();

   @Override
   void close();

   default void explain(int var1, int var2, int var3, int var4) {
   }

   static CompletableFuture<@Nullable CepSnOtSjj> start(ServerLevel var0, int var1) {
      return CRvAFkowUi.start(var0, var1);
   }

   private static int mvATlwkpMk(MultiNoiseBiomeSource var0, ParameterList<Holder<Biome>> var1, Sampler var2) {
      int var3 = 0;
      Random var4 = new Random(24301L);

      for (int var5 = 0; var5 < 400; var5++) {
         int var6 = QuartPos.m_175400_(var4.nextInt(40000) - 20000);
         int var7 = QuartPos.m_175400_(var4.nextInt(40000) - 20000);
         int var8 = QuartPos.m_175400_(new int[]{-32, 40, 64, 100, 160}[var5 % 5]);
         Holder var9 = var0.m_203407_(var6, var8, var7, var2);
         Holder var10 = (Holder)var1.m_204252_(var2.m_183445_(var6, var8, var7));
         if (var9 != var10) {
            var3++;
         }
      }

      return var3;
   }

   static CepSnOtSjj.@Nullable Compiled compile(ServerLevel var0, int var1) {
      if (var0.m_7726_().m_8481_() instanceof NoiseBasedChunkGenerator var2) {
         NoiseGeneratorSettings var15 = (NoiseGeneratorSettings)var2.m_224341_().m_203334_();
         RandomState var4 = var0.m_7726_().m_214994_();
         String var5 = var0.m_46472_().m_135782_().toString();

         try {
            NoiseRouter var6 = COrrWDvnAF.rawRouter(var4);
            DensityFunction var7 = COrrWDvnAF.rawTerrain(var6);
            if (var7 == null) {
               return null;
            }

            NoiseSettings var8 = var15.f_64439_();
            CyWlWsVhwU.NjSZhkZlPG var9 = null;
            if (var2.m_62218_() instanceof MultiNoiseBiomeSource var10) {
               ParameterList var17 = var10.m_274409_();
               int var12 = mvATlwkpMk(var10, var17, CZJsdmWYOi.mfAdaGgOdd(var4));
               if (var12 > 0) {
                  Multiplayer.LOGGER.info("SGVK D0134 {} {} {}", new Object[]{var5, var12, 400});
               } else {
                  var9 = new CyWlWsVhwU.NjSZhkZlPG(
                     var6.f_209384_(), var6.f_224392_(), var6.f_209386_(), var6.f_209387_(), var6.f_209388_(), var6.f_209389_(), var17, var15.f_64444_()
                  );
               }
            }

            DensityFunction var18 = CXwsssHZTx.of(var6, var8);

            CyWlWsVhwU var16;
            try {
               var16 = CyWlWsVhwU.mlJqqfqLLU(var7, var18, var8.f_158688_(), var8.f_64508_(), var8.m_189212_(), var1, false, true, var9);
            } catch (UnsupportedOperationException var13) {
               Multiplayer.LOGGER.info("SGVK D0135 {} {}", var5, var13.getMessage());
               var16 = CyWlWsVhwU.mrHGaLcPNc(var7, var18, var8.f_158688_(), var8.f_64508_(), var8.m_189212_(), var1, false, true);
            }

            String var19 = String.format(
               Locale.ROOT, "%d density nodes%s", var16.fCyRlVvMAR, var16.biomes.isEmpty() ? "" : ", " + var16.biomes.size() + " biomes"
            );
            return new CepSnOtSjj.Compiled(var16, var19, var5, var7, var18, var8);
         } catch (UnsupportedOperationException var14) {
            Multiplayer.LOGGER.info("SGVK D0136 {} {}", var5, var14.getMessage());
            return null;
         }
      } else {
         return null;
      }
   }

   record Compiled(CyWlWsVhwU program, String description, String dimension, DensityFunction terrain, DensityFunction preliminary, NoiseSettings noise) {
   }

   final class NHFlcEDgrb {
      public static final int fICvRYcxXS = Integer.getInteger("sgvulkanite.gpumoving", 16);
      public static volatile boolean moving;
      public static final AtomicLong fnmHDduJeN = new AtomicLong();
      public static final AtomicLong ftzvTrfoja = new AtomicLong();
      public static final AtomicLong fqwCdnScBr = new AtomicLong();
      public static volatile boolean fePHddIvvT = true;
      public static volatile boolean funBghqdbi = Boolean.getBoolean("sgvulkanite.integratedgpu");
      public static final double fmjGOULQEH = Double.parseDouble(System.getProperty("sgvulkanite.gpushare", "0.25"));
      private static final long[] fVqSXCbZtB = new long[4];
      private static final long[] fbXHmSMeXG = new long[4];
      private static int frafeRnoJn;
      private static volatile boolean fkmlzvoOjE;

      private NHFlcEDgrb() {
      }

      public static int mMdUjzPWGY(int var0, int var1) {
         if (funBghqdbi && mPpkHTbPom()) {
            return 0;
         } else {
            return moving ? fICvRYcxXS - var0 : var1;
         }
      }

      public static boolean mrpaxOFeuD() {
         return moving || funBghqdbi && fkmlzvoOjE;
      }

      private static synchronized boolean mPpkHTbPom() {
         long var0 = System.nanoTime();
         int var2 = frafeRnoJn - 1 & 3;
         if (frafeRnoJn == 0 || var0 - fVqSXCbZtB[var2] >= 250000000L) {
            fVqSXCbZtB[frafeRnoJn & 3] = var0;
            fbXHmSMeXG[frafeRnoJn & 3] = fnmHDduJeN.get();
            frafeRnoJn++;
         }

         int var3 = frafeRnoJn < 4 ? 0 : frafeRnoJn & 3;
         long var4 = var0 - fVqSXCbZtB[var3];
         fkmlzvoOjE = var4 > 0L && fnmHDduJeN.get() - fbXHmSMeXG[var3] > var4 * fmjGOULQEH;
         return fkmlzvoOjE;
      }
   }

   final class NlcUyqCFmX {
      public final int fkyPcAXKAf;
      public final int fQXlgMIyyY;
      public final int fVieLGCggC;
      private final CountDownLatch done = new CountDownLatch(1);
      private final AtomicInteger state = new AtomicInteger();
      private volatile int @Nullable [] heights;
      private volatile @Nullable Holder<Biome>[] biomes;

      public NlcUyqCFmX(int var1, int var2, int var3) {
         this.fkyPcAXKAf = var1;
         this.fQXlgMIyyY = var2;
         this.fVieLGCggC = var3;
      }

      public int @Nullable [] await(long var1) {
         try {
            if (!this.done.await(var1, TimeUnit.MILLISECONDS)) {
               return null;
            }
         } catch (InterruptedException var4) {
            Thread.currentThread().interrupt();
            return null;
         }

         return this.heights;
      }

      public boolean done() {
         return this.done.getCount() == 0L;
      }

      public boolean mIjhDNweUu() {
         return this.state.compareAndSet(0, 1);
      }

      public boolean mphoeNLZRB() {
         return this.state.compareAndSet(0, 2);
      }

      public @Nullable Holder<Biome>[] biomes() {
         return this.biomes;
      }

      public void complete(int @Nullable [] var1) {
         this.complete(var1, null);
      }

      public void complete(int @Nullable [] var1, @Nullable Holder<Biome>[] var2) {
         this.biomes = var2;
         this.heights = var1;
         this.done.countDown();
      }
   }
}
