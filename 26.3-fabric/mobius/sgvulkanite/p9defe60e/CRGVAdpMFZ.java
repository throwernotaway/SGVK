package mobius.sgvulkanite.p9defe60e;

import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BooleanSupplier;
import mobius.seedgen.p36a3510a.CajPVdwCXO;
import mobius.seedgen.p36a3510a.CajPVdwCXO.NyaiSIqlKn;
import mobius.seedgen.p53590c83.CXzGRVAOwj;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import mobius.seedgen.paf941fad.CnsxyjvciQ;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p07a3b245.CMmsCFhYtw;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import mobius.sgvulkanite.pb2026c75.CbdkYGMmtY;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.Climate.ParameterList;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import org.jspecify.annotations.Nullable;

public interface CRGVAdpMFZ extends AutoCloseable {
   int COLUMNS = 1024;
   ExecutorService HOST_INPUTS = Executors.newFixedThreadPool(Math.max(1, Runtime.getRuntime().availableProcessors() / 4), var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite GPU terrain inputs");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   });
   int MARGIN = 16;
   int CHECK_POINTS = 400;

   CRGVAdpMFZ.NFYeNeHRUL request(int var1, int var2, int var3);

   static void queue(CajPVdwCXO var0, CRGVAdpMFZ.NFYeNeHRUL var1, int var2, Queue<CRGVAdpMFZ.NFYeNeHRUL> var3, BooleanSupplier var4) {
      if (var0.hostInputCount() == 0) {
         var3.add(var1);
      } else {
         HOST_INPUTS.execute(() -> {
            if (var1.mFLlUsqQlp()) {
               try {
                  var1.inputs = var0.hostInputs(var1.faWxycVqRt, var1.fIjCbmUyTc, var1.fDrgxXGFGm, var2);
               } catch (RuntimeException var6) {
                  Multiplayer.LOGGER.warn("SGVK D0153 {} {}", new Object[]{var1.faWxycVqRt, var1.fIjCbmUyTc, var6});
                  var1.complete(null);
                  return;
               }
            }

            if (var4.getAsBoolean()) {
               var1.complete(null);
            } else {
               var3.add(var1);
            }
         });
      }
   }

   long tilesDone();

   String description();

   void pump();

   @Override
   void close();

   default void explain(int var1, int var2, int var3, int var4) {
   }

   static CompletableFuture<@Nullable CRGVAdpMFZ> start(ServerLevel var0, int var1) {
      return CVoUnjoBDF.device() != null ? CMmsCFhYtw.start(var0, var1).thenApply(var0x -> (CRGVAdpMFZ)var0x) : CbdkYGMmtY.start(var0, var1);
   }

   private static int mdCYOpuGvZ(MultiNoiseBiomeSource var0, ParameterList<Holder<Biome>> var1, Sampler var2) {
      int var3 = 0;
      BiomeResolver var4 = var0.createResolver(var2);
      Random var5 = new Random(24301L);

      for (int var6 = 0; var6 < 400; var6++) {
         int var7 = QuartPos.fromBlock(var5.nextInt(40000) - 20000);
         int var8 = QuartPos.fromBlock(var5.nextInt(40000) - 20000);
         int var9 = QuartPos.fromBlock(new int[]{-32, 40, 64, 100, 160}[var6 % 5]);
         Holder var10 = var4.getNoiseBiome(var7, var9, var8);
         Holder var11 = (Holder)var1.findValue(var2.sample(var7, var9, var8));
         if (var10 != var11) {
            var3++;
         }
      }

      return var3;
   }

   static CRGVAdpMFZ.@Nullable NQAJYHzWiM compile(ServerLevel var0, int var1) {
      if (var0.getChunkSource().getGenerator() instanceof NoiseBasedChunkGenerator var2) {
         NoiseGeneratorSettings var17 = (NoiseGeneratorSettings)var2.generatorSettings().value();
         RandomState var4 = var0.getChunkSource().randomState();
         String var5 = var0.dimension().identifier().toString();

         try {
            CnsxyjvciQ var6 = CXzGRVAOwj.mnigpRywug(var4, var17);
            CsFjBlYQJR var7 = CXzGRVAOwj.mbxatomfgo(var6);
            if (var7 == null) {
               return null;
            }

            NoiseSettings var8 = var17.noiseSettings();
            NyaiSIqlKn var9 = null;
            if (var2.getBiomeSource() instanceof MultiNoiseBiomeSource var10) {
               Method var19 = MultiNoiseBiomeSource.class.getDeclaredMethod("parameters");
               var19.setAccessible(true);
               ParameterList var12 = (ParameterList)var19.invoke(var10);
               int var13 = mdCYOpuGvZ(var10, var12, CwNwAzyQpf.mrkrzahnkA(var4));
               if (var13 > 0) {
                  Multiplayer.LOGGER.info("SGVK D0150 {} {} {}", new Object[]{var5, var13, 400});
               } else {
                  var9 = new NyaiSIqlKn(
                     var6.temperature(), var6.vegetation(), var6.continents(), var6.erosion(), var6.depth(), var6.ridges(), var12, var17.seaLevel()
                  );
               }
            }

            CajPVdwCXO var18;
            try {
               var18 = CajPVdwCXO.compile(var7, var6.preliminarySurfaceLevel(), var8.minY(), var8.height(), var6.cellHeight(), var1, false, true, var9);
            } catch (UnsupportedOperationException var14) {
               Multiplayer.LOGGER.info("SGVK D0151 {} {}", var5, var14.getMessage());
               var18 = CajPVdwCXO.compile(var7, var6.preliminarySurfaceLevel(), var8.minY(), var8.height(), var6.cellHeight(), var1, false, true);
            }

            String var20 = String.format(
               Locale.ROOT, "%d density nodes%s", var18.nodeCount, var18.biomes.isEmpty() ? "" : ", " + var18.biomes.size() + " biomes"
            );
            return new CRGVAdpMFZ.NQAJYHzWiM(var18, var20, var5, var7, var6.preliminarySurfaceLevel(), var8, var6.cellHeight());
         } catch (ReflectiveOperationException var15) {
            Multiplayer.LOGGER.warn("GPU terrain could not read the biome source of {}", var5, var15);
            return null;
         } catch (UnsupportedOperationException var16) {
            Multiplayer.LOGGER.info("SGVK D0152 {} {}", var5, var16.getMessage());
            return null;
         }
      } else {
         return null;
      }
   }

   final class NFYeNeHRUL {
      public final int faWxycVqRt;
      public final int fIjCbmUyTc;
      public final int fDrgxXGFGm;
      private final CountDownLatch done = new CountDownLatch(1);
      private final AtomicInteger state = new AtomicInteger();
      private volatile int @Nullable [] heights;
      private volatile @Nullable Holder<Biome>[] biomes;
      public volatile float @Nullable [] inputs;

      public NFYeNeHRUL(int var1, int var2, int var3) {
         this.faWxycVqRt = var1;
         this.fIjCbmUyTc = var2;
         this.fDrgxXGFGm = var3;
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

      public boolean mtVrJabJUC() {
         return this.state.compareAndSet(0, 1);
      }

      public boolean mFLlUsqQlp() {
         return this.state.get() == 0;
      }

      public boolean mBnkbusZOl() {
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

   record NQAJYHzWiM(CajPVdwCXO program, String description, String dimension, CsFjBlYQJR terrain, CsFjBlYQJR preliminary, NoiseSettings noise, int cellHeight) {
   }

   final class NyZgbJMtzR {
      public static final int fiKJBORrfT = Integer.getInteger("sgvulkanite.gpumoving", 16);
      public static volatile boolean moving;
      public static final AtomicLong ffrcjVFCYF = new AtomicLong();
      public static final AtomicLong fkWCATXqoE = new AtomicLong();
      public static final AtomicLong fPRZHrRbhb = new AtomicLong();
      public static volatile boolean fdjvRGSHmi = true;
      public static volatile boolean fLraHvHofc;
      public static final double fFFmsnyBBv = Double.parseDouble(System.getProperty("sgvulkanite.gpushare", "0.25"));
      private static final long[] fwKNBVHAeg = new long[4];
      private static final long[] fDkRVdMVHA = new long[4];
      private static int fSwJbJmqwu;
      private static volatile boolean fclhemYyUm;

      private NyZgbJMtzR() {
      }

      public static int mFuTiAEFij(int var0, int var1) {
         if (fLraHvHofc && msbUwxyeXj()) {
            return 0;
         } else {
            return moving ? fiKJBORrfT - var0 : var1;
         }
      }

      public static boolean mZqgPOExhh() {
         return moving || fLraHvHofc && fclhemYyUm;
      }

      private static synchronized boolean msbUwxyeXj() {
         long var0 = System.nanoTime();
         int var2 = fSwJbJmqwu - 1 & 3;
         if (fSwJbJmqwu == 0 || var0 - fwKNBVHAeg[var2] >= 250000000L) {
            fwKNBVHAeg[fSwJbJmqwu & 3] = var0;
            fDkRVdMVHA[fSwJbJmqwu & 3] = ffrcjVFCYF.get();
            fSwJbJmqwu++;
         }

         int var3 = fSwJbJmqwu < 4 ? 0 : fSwJbJmqwu & 3;
         long var4 = var0 - fwKNBVHAeg[var3];
         fclhemYyUm = var4 > 0L && ffrcjVFCYF.get() - fDkRVdMVHA[var3] > var4 * fFFmsnyBBv;
         return fclhemYyUm;
      }
   }
}
