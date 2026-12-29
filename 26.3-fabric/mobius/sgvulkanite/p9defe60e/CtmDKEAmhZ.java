package mobius.sgvulkanite.p9defe60e;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongConsumer;
import mobius.seedgen.p3e22e553.CGFHpkBWJI;
import mobius.seedgen.p3e22e553.CJxzxtYSLq;
import mobius.seedgen.p3e22e553.CNhGsBuggU;
import mobius.seedgen.p3e22e553.CeUEiMtqEF;
import mobius.seedgen.p3e22e553.ClGzyzFDqt;
import mobius.seedgen.p3e22e553.CoAFRdkcPM;
import mobius.seedgen.p3e22e553.CuqBXpKLyW;
import mobius.seedgen.p3e22e553.CJxzxtYSLq.NmFRzfEnyz;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import mobius.sgvulkanite.compat.terraforged.TerraForgedCompat;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p9b923859.CQcLIIrVsI;
import mobius.sgvulkanite.p9b923859.CmsamUmyQE;
import mobius.sgvulkanite.p9b923859.CuwVFBfMMU;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import mobius.sgvulkanite.pd4f252d9.CqbaioZOlu;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class CtmDKEAmhZ implements ChVQZCTouP {
   private static final boolean fSoXHoakWe = Boolean.getBoolean("sgvulkanite.exactchunks");
   private static final int fRafVbVUul = Integer.getInteger("sgvulkanite.gpuminstride", 2);
   private static final long fDniijKjPL = 250L;
   private static final long fCphFWWPsY = Long.getLong("sgvulkanite.movingwait", 0L);
   private final AtomicLong fnogpvkQNx = new AtomicLong();
   private final CJxzxtYSLq terrain;
   private final CGFHpkBWJI settings;
   private final ThreadLocal<CtmDKEAmhZ.NYXydrnIqh> fRoioqRjrG = ThreadLocal.withInitial(CtmDKEAmhZ.NYXydrnIqh::new);
   private final @Nullable CompletableFuture<@Nullable CRGVAdpMFZ> gpuStart;
   private final Map<Long, CRGVAdpMFZ.NFYeNeHRUL> fNrvDjyTYI = new ConcurrentHashMap<>();
   private final AtomicLong fCFloQlqZv = new AtomicLong();
   private final AtomicLong fLJJNuLRxp = new AtomicLong();
   private final AtomicLong fyqjTWvtIM = new AtomicLong();
   private volatile @Nullable CRGVAdpMFZ gpu;
   private static final int fxaTZPMauD = 6;
   private static final int faCHmCmXpl = 16;
   private final AtomicIntegerArray fGtoHtLAbm = new AtomicIntegerArray(32);
   private final AtomicLong fvewFCbzTy = new AtomicLong();
   private final AtomicIntegerArray fYIgrAtcMS = new AtomicIntegerArray(32);
   private volatile boolean fCzPukjEve;
   private static final Set<String> fShAsqNDVp = ConcurrentHashMap.newKeySet();
   private static final AtomicBoolean fWaDaILbYm = new AtomicBoolean();
   private final String fDsKtwTzVx;
   private static final long fgiDaxizRT = 33554432L;
   private final Map<Long, CRGVAdpMFZ.NFYeNeHRUL> ground = new ConcurrentHashMap<>();
   private volatile boolean fnHAiwymlr;
   private static final long ffDKpjWfwe = 30L;
   private final AtomicLong fJYrzqgiXt = new AtomicLong();
   private final AtomicLong fOSTpqKBGI = new AtomicLong();
   private final AtomicLong fLhnwXeFBp = new AtomicLong();
   private final AtomicLong fGcAtUawWL = new AtomicLong();
   private final ThreadLocal<Boolean> fLBzwRUPMQ = ThreadLocal.withInitial(() -> false);
   private final ConcurrentLinkedQueue<Long> fdgOzAcJtr = new ConcurrentLinkedQueue<>();
   private static final boolean fvjJvHyjey = Boolean.getBoolean("sgvulkanite.exactedgesoff");
   private final ThreadLocal<CtmDKEAmhZ.NRgXJmlEOy> fGqXzcUYUo = ThreadLocal.withInitial(() -> new CtmDKEAmhZ.NRgXJmlEOy());

   private CtmDKEAmhZ(CJxzxtYSLq var1, CGFHpkBWJI var2, @Nullable CompletableFuture<@Nullable CRGVAdpMFZ> var3, String var4) {
      this.terrain = var1;
      this.settings = var2;
      this.gpuStart = var3;
      this.fDsKtwTzVx = var4;
      this.fCzPukjEve = var3 != null && fShAsqNDVp.contains(var4);
   }

   public void gpuCompiled(long var1) throws InterruptedException {
      if (this.gpuStart != null) {
         try {
            this.gpuStart.get(var1, TimeUnit.MILLISECONDS);
         } catch (ExecutionException | TimeoutException | CancellationException var4) {
         }
      }
   }

   public static CtmDKEAmhZ tryCreate(ServerLevel var0, SGVulkaniteConfig var1) {
      try {
         CNhGsBuggU.exactTrees = var1.seedGenExactTrees;
         CJxzxtYSLq var2 = CJxzxtYSLq.mArWeNFKEu(var0);
         if (var2 == null) {
            Multiplayer.LOGGER.info("SGVK D0163 {}", var0.dimension().identifier());
            return null;
         } else {
            CqbaioZOlu.apply(var0);
            String var3 = var0.dimension().identifier() + " " + var0.getSeed();
            CompletableFuture var4 = var1.gpuGeneration() && var2.mQyQpZNXRL()
               ? (fShAsqNDVp.contains(var3) ? CompletableFuture.completedFuture(null) : CRGVAdpMFZ.start(var0, var2.mFtNbzOFav(16)))
               : null;
            return new CtmDKEAmhZ(
               var2,
               new CGFHpkBWJI(var1.seedGenStructures, var1.seedGenTrees, var1.seedGenWaterFeatures, var1.seedGenFoliage, var1.caves || fSoXHoakWe),
               var4,
               var3
            );
         }
      } catch (RuntimeException | LinkageError var5) {
         Multiplayer.LOGGER.warn("SGVK D0164 {}", var0.dimension().identifier(), var5);
         return null;
      }
   }

   public static @Nullable CtmDKEAmhZ fromSeed(CeUEiMtqEF var0, SGVulkaniteConfig var1) {
      try {
         CNhGsBuggU.exactTrees = var1.seedGenExactTrees;
         CJxzxtYSLq var2 = CJxzxtYSLq.myTXbeMRTf(var0);
         if (var2 == null) {
            Multiplayer.LOGGER.info("SGVK D0165 {}", var0.dimension().identifier());
            return null;
         } else {
            Identifier var3 = var0.generator().generatorSettings().unwrapKey().map(var0x -> var0x.identifier()).orElse(null);
            CqbaioZOlu.apply(
               var0.registries(),
               var3 != null && !"minecraft".equals(var3.getNamespace()) && var0.isOverworld()
                  ? "-gen_" + var3.toString().replace(':', '_').replace('/', '_')
                  : ""
            );
            return new CtmDKEAmhZ(
               var2,
               new CGFHpkBWJI(var1.seedGenStructures, var1.seedGenTrees, var1.seedGenWaterFeatures, var1.seedGenFoliage, var1.caves || fSoXHoakWe),
               null,
               var0.dimension().identifier() + " " + var0.seed()
            );
         }
      } catch (RuntimeException | LinkageError var4) {
         Multiplayer.LOGGER.warn("SGVK D0166 {}", var0.dimension().identifier(), var4);
         return null;
      }
   }

   @Override
   public String name() {
      return "SeedGen";
   }

   public CJxzxtYSLq terrain() {
      return this.terrain;
   }

   private static boolean mSrBGaHOLr(long var0) {
      long var2 = CuwVFBfMMU.mawNzrERSG(var0);
      long var4 = CuwVFBfMMU.mOVzPgZQHi(var0);
      long var6 = CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var0));
      return var2 >= -33554432L && var4 >= -33554432L && var2 + var6 <= 33554432L && var4 + var6 <= 33554432L;
   }

   @Override
   public void prefetch(long var1) {
      CRGVAdpMFZ var3 = this.gpu;
      int var4 = 1 << CuwVFBfMMU.miQpAOWzgo(var1);
      if (this.terrain.mCSGNnIAOU(this.settings, var4)) {
         this.terrain.mtQEiyGwEX(CuwVFBfMMU.mawNzrERSG(var1), CuwVFBfMMU.mOVzPgZQHi(var1), 32 * var4);
      } else if (this.terrain.mmHsrclpqD(this.settings, var4)) {
         this.terrain.mzYybBTLbU(CuwVFBfMMU.mawNzrERSG(var1), CuwVFBfMMU.mOVzPgZQHi(var1), 32 * var4);
      }

      if (var3 != null && (var4 >= fRafVbVUul || this.terrain.mVVGRxyvnr()) && this.terrain.myckgHTnxr(var4) && mSrBGaHOLr(var1)) {
         this.fNrvDjyTYI.put(var1, var3.request(CuwVFBfMMU.mawNzrERSG(var1), CuwVFBfMMU.mOVzPgZQHi(var1), var4));
      }

      if (var3 != null && fRafVbVUul <= 1 && ClGzyzFDqt.mjjrEJeatd(var4) != 0 && !this.fnHAiwymlr) {
         if (this.ground.size() > 8192) {
            this.ground.clear();
         }

         this.mxbSVzkGja(var1, var2 -> {
            if (!this.terrain.mwlRKZGcRh((int)(var2 >> 32), (int)var2) && !this.ground.containsKey(var2)) {
               this.ground.put(var2, var3.request((int)(var2 >> 32) << 5, (int)var2 << 5, 1));
            }
         });
      }
   }

   @Override
   public boolean prefetchDone(long var1) {
      CRGVAdpMFZ.NFYeNeHRUL var3 = this.fNrvDjyTYI.get(var1);
      if (var3 != null && !var3.done()) {
         return false;
      } else if (fRafVbVUul <= 1 && !this.fnHAiwymlr && !this.ground.isEmpty() && ClGzyzFDqt.mjjrEJeatd(1 << CuwVFBfMMU.miQpAOWzgo(var1)) != 0) {
         boolean[] var4 = new boolean[]{true};
         this.mxbSVzkGja(var1, var2 -> {
            CRGVAdpMFZ.NFYeNeHRUL var4x = this.ground.get(var2);
            if (var4x != null && !var4x.done()) {
               var4[0] = false;
            }
         });
         return var4[0];
      } else {
         return true;
      }
   }

   private void mxbSVzkGja(long var1, LongConsumer var3) {
      int var4 = CuwVFBfMMU.mawNzrERSG(var1);
      int var5 = CuwVFBfMMU.mOVzPgZQHi(var1);
      int var6 = 32 << CuwVFBfMMU.miQpAOWzgo(var1);

      for (int var7 = var4 - 48 >> 5; var7 <= var4 + var6 + 47 >> 5; var7++) {
         for (int var8 = var5 - 48 >> 5; var8 <= var5 + var6 + 47 >> 5; var8++) {
            var3.accept((long)var7 << 32 | var8 & 4294967295L);
         }
      }
   }

   private void mzoTTMlUWB(long var1) {
      this.mxbSVzkGja(var1, var1x -> {
         CRGVAdpMFZ.NFYeNeHRUL var3 = this.ground.remove(var1x);
         if (var3 != null && !this.fnHAiwymlr) {
            int[] var4 = var3.await(30L);
            if (var4 == null) {
               this.fOSTpqKBGI.incrementAndGet();
            } else {
               this.fJYrzqgiXt.incrementAndGet();
               if (!this.terrain.mFXNyYXoxz((int)(var1x >> 32) << 5, (int)var1x << 5, var4)) {
                  this.fnHAiwymlr = true;
               }
            }
         } else {
            (this.terrain.mwlRKZGcRh((int)(var1x >> 32), (int)var1x) ? this.fLhnwXeFBp : this.fGcAtUawWL).incrementAndGet();
         }
      });
   }

   @Override
   public int queueDepth(int var1) {
      return this.gpu != null ? var1 * 16 : var1 * 3;
   }

   @Override
   public void pump() {
      CRGVAdpMFZ var1 = this.gpu;
      if (var1 == null && !this.fCzPukjEve && this.gpuStart != null && this.gpuStart.isDone()) {
         var1 = this.gpuStart.getNow(null);
         this.gpu = var1;
      }

      if (var1 != null) {
         var1.pump();
      }
   }

   @Override
   public @Nullable String gpuStatus() {
      CRGVAdpMFZ var1 = this.gpu;
      if (var1 == null) {
         return this.gpuStart == null
            ? null
            : (
               this.fCzPukjEve
                  ? "GPU heights: off, they did not match the CPU"
                  : (this.gpuStart.isDone() ? "GPU heights: off (see log)" : "GPU heights: compiling")
            );
      }

      long var2 = Math.max(1L, this.fCFloQlqZv.get());
      return String.format(
         Locale.ROOT,
         "GPU heights: %,d tiles (%s), %,d fell back to the CPU (%,d taken back to leave the gpu to the frame), workers waited %.2f ms/tile, ground areas %,d taken %,d late %,d known %,d unasked",
         this.fCFloQlqZv.get(),
         var1.description(),
         this.fLJJNuLRxp.get(),
         this.fnogpvkQNx.get(),
         this.fyqjTWvtIM.get() / 1000000.0 / var2,
         this.fJYrzqgiXt.get(),
         this.fOSTpqKBGI.get(),
         this.fLhnwXeFBp.get(),
         this.fGcAtUawWL.get()
      );
   }

   public boolean gpuReady() {
      return this.gpu != null;
   }

   public long gpuWaitNanos() {
      return this.fyqjTWvtIM.get();
   }

   @Override
   public void forget(long var1) {
      CRGVAdpMFZ.NFYeNeHRUL var3 = this.fNrvDjyTYI.remove(var1);
      if (var3 != null) {
         var3.mBnkbusZOl();
      }
   }

   @Override
   public boolean lastComplete() {
      return !CJxzxtYSLq.mhFwdMvSXS() && !this.fLBzwRUPMQ.get();
   }

   @Override
   public void remakes(LongConsumer var1) {
      Long var2;
      while ((var2 = this.fdgOzAcJtr.poll()) != null) {
         var1.accept(var2);
      }
   }

   public boolean exactAt(int var1) {
      return this.terrain.mCSGNnIAOU(this.settings, 1 << var1);
   }

   @Override
   public boolean generate(CmsamUmyQE var1, CNFwdzIlkO var2, CvxQqsAFwj var3) {
      boolean var4 = CoAFRdkcPM.mJOjCaeOao();
      this.fLBzwRUPMQ.set(false);
      if (!var4) {
         return this.mXbSnnATNN(var1, var2, var3);
      }

      CoAFRdkcPM.mzzbucBZoB();

      try {
         return this.mXbSnnATNN(var1, var2, var3);
      } finally {
         CompletableFuture var10 = CoAFRdkcPM.mmhvxoLmLg();
         if (var10 != null) {
            this.fLBzwRUPMQ.set(true);
            long var11 = var1.mOfLUEpLeF();
            var10.whenComplete((var3x, var4x) -> this.fdgOzAcJtr.add(var11));
         }
      }
   }

   private boolean mXbSnnATNN(CmsamUmyQE var1, CNFwdzIlkO var2, CvxQqsAFwj var3) {
      if (ClGzyzFDqt.mjjrEJeatd(var1.frSateMnxE) != 0 && !this.fnHAiwymlr) {
         this.mzoTTMlUWB(var1.mOfLUEpLeF());
      }

      int[] var4 = null;
      Holder[] var5 = null;
      CRGVAdpMFZ.NFYeNeHRUL var6 = this.fNrvDjyTYI.remove(var1.mOfLUEpLeF());
      if (var6 != null) {
         long var7 = System.nanoTime();
         var4 = CRGVAdpMFZ.NyZgbJMtzR.mZqgPOExhh() && fCphFWWPsY == 0L ? null : var6.await(CRGVAdpMFZ.NyZgbJMtzR.mZqgPOExhh() ? fCphFWWPsY : 250L);
         if (var4 == null && var6.mBnkbusZOl()) {
            this.fnogpvkQNx.incrementAndGet();
         } else if (var4 == null) {
            var4 = var6.await(250L);
         }

         var5 = var6.biomes();
         this.fyqjTWvtIM.addAndGet(System.nanoTime() - var7);
         if (var4 != null && !this.mfDtTwoGYN(var1, var4)) {
            var4 = null;
            var5 = null;
         }

         if (var4 != null) {
            this.fCFloQlqZv.incrementAndGet();
         } else {
            this.fLJJNuLRxp.incrementAndGet();
         }
      }

      CtmDKEAmhZ.NYXydrnIqh var13 = this.fRoioqRjrG.get();
      var13.out = var1;
      var13.models = var2;
      var13.biomes = var3;
      var13.minY = this.terrain.minY();
      var13.skyLit = this.terrain.moSCNZXcoH();
      CJxzxtYSLq.mbHtlvdASS(CQcLIIrVsI.mVWEKnZrKV());

      try {
         boolean var8 = this.terrain.mBNFTrhDNd(var1.fHkdkoLqPE, var1.frKRHudmzb, 32 * var1.frSateMnxE, var1.frSateMnxE, this.settings, var13, var4, var5);
         if (CJxzxtYSLq.mBKwxvpGYV()) {
            CQcLIIrVsI.mFLdYwcTRD(CJxzxtYSLq.mhFwdMvSXS());
            if (!CJxzxtYSLq.mhFwdMvSXS() && !fvjJvHyjey) {
               CtmDKEAmhZ.NRgXJmlEOy var9 = this.fGqXzcUYUo.get();
               var9.real = var1.edges;
               var9.originX = var1.fHkdkoLqPE;
               var9.originZ = var1.frKRHudmzb;
               var9.width = 32 * var1.frSateMnxE;
               var9.sink = var13;
               var9.lastX = Integer.MIN_VALUE;
               var1.edges = var9;
            }
         }

         var1.fZGPjQUMPG = var8 && this.terrain.mNNgEYoPwG(var1.fHkdkoLqPE, var1.frKRHudmzb, var1.frSateMnxE, var1.ftuCnUPsSG);
         return var8;
      } finally {
         var13.out = null;
      }
   }

   private boolean mfDtTwoGYN(CmsamUmyQE var1, final int[] var2) {
      if (this.fCzPukjEve) {
         return false;
      }

      final int var3 = var1.frSateMnxE;
      int var4 = Integer.numberOfTrailingZeros(var3);
      int var5 = this.fGtoHtLAbm.getAndIncrement(var4);
      if (var5 >= 6) {
         return true;
      }

      final int var6 = var1.fHkdkoLqPE;
      final int var7 = var1.frKRHudmzb;
      final int[] var8 = new int[2];
      final int[] var9 = new int[3];
      this.terrain.mBNFTrhDNd(var6, var7, 16 * var3, var3, new CGFHpkBWJI(false, false, false, false), new NmFRzfEnyz() {
         public boolean wantsChunk(int var1, int var2x) {
            return true;
         }

         public void column(int var1, int var2x, int var3x, CuqBXpKLyW var4x) {
            int var5x = (var2x - var7) / var3 * 32 + (var1 - var6) / var3;
            if (var5x >= 0 && var5x < var2.length) {
               int var6x = Integer.MIN_VALUE;

               for (int var7x = var4x.count() - 1; var7x >= 0 && var6x == Integer.MIN_VALUE; var7x--) {
                  if (var4x.state(var7x).canOcclude()) {
                     var6x = var4x.top(var7x) + CtmDKEAmhZ.this.terrain.minY() - 1;
                  }
               }

               var8[1]++;
               if (var6x != Integer.MIN_VALUE && var2[var5x] - var6x > 16 && var8[0]++ == 0) {
                  var9[0] = var1;
                  var9[1] = var2x;
                  var9[2] = var6x;
               }
            }
         }

         public void chunkFinished(int var1, int var2x) {
         }
      }, null, null);
      int var10 = this.fYIgrAtcMS.accumulateAndGet(var4, var8[0], Math::max);
      if (var5 == 5) {
         Multiplayer.LOGGER.info("SGVK D0167 {} {} {} {}", new Object[]{var3, 6, var10, 16});
      }

      CRGVAdpMFZ var11 = this.gpu;
      if (var11 != null && Boolean.getBoolean("sgvulkanite.gpuexplain") && fWaDaILbYm.compareAndSet(false, true)) {
         var11.explain(var6, var7, var2[0], var2[0]);
      }

      if (var8[0] * 40 <= var8[1]) {
         return true;
      }

      int var12 = (var9[1] - var7) / var3 * 32 + (var9[0] - var6) / var3;
      Multiplayer.LOGGER
         .warn("SGVK D0168 {} {} {} {} {} {} {} {} {} {}", new Object[]{16, var8[0], var8[1], var6, var7, var3, var9[0], var9[1], var2[var12], var9[2]});
      if (var11 != null && fWaDaILbYm.compareAndSet(false, true)) {
         var11.explain(var9[0], var9[1], var2[var12], var9[2]);
      }

      if (this.fvewFCbzTy.incrementAndGet() >= 2L && fShAsqNDVp.add(this.fDsKtwTzVx)) {
         this.fCzPukjEve = true;
         this.gpu = null;
         this.fNrvDjyTYI.clear();
         SGVulkanite.tell("SGVulkanite: GPU generation is incompatible with this driver and was turned off.");
         Minecraft.getInstance().execute(SGVulkanite::rebuild);
      }

      return false;
   }

   public ChVQZCTouP groundOnly() {
      final CGFHpkBWJI var1 = new CGFHpkBWJI(false, false, false, false);
      return new ChVQZCTouP() {
         @Override
         public String name() {
            return "SGVulkanite ground";
         }

         @Override
         public boolean generate(CmsamUmyQE var1x, CNFwdzIlkO var2, CvxQqsAFwj var3) {
            CtmDKEAmhZ.NYXydrnIqh var4 = CtmDKEAmhZ.this.fRoioqRjrG.get();
            var4.out = var1x;
            var4.models = var2;
            var4.biomes = var3;
            var4.minY = CtmDKEAmhZ.this.terrain.minY();
            var4.skyLit = CtmDKEAmhZ.this.terrain.moSCNZXcoH();

            try {
               return CtmDKEAmhZ.this.terrain.mBNFTrhDNd(var1x.fHkdkoLqPE, var1x.frKRHudmzb, 32 * var1x.frSateMnxE, var1x.frSateMnxE, var1, var4, null, null);
            } finally {
               var4.out = null;
            }
         }
      };
   }

   public String[] biomeGrid(final int var1, final int var2, final int var3) {
      final String[] var4 = new String[1024];
      this.terrain.mBNFTrhDNd(var1, var2, 32 * var3, var3, this.settings, new NmFRzfEnyz() {
         public boolean wantsChunk(int var1x, int var2x) {
            return true;
         }

         public void column(int var1x, int var2x, int var3x, CuqBXpKLyW var4x) {
            int var5 = (var2x - var2) / var3 * 32 + (var1x - var1) / var3;
            if (var5 >= 0 && var5 < var4.length && var4x.count() > 0) {
               var4[var5] = var4x.mdFvDEYVkA(var4x.count() - 1).unwrapKey().map(var0 -> var0.identifier().getPath()).orElse("?");
            }
         }

         public void chunkFinished(int var1x, int var2x) {
         }
      }, null, null);
      return var4;
   }

   public String treeAudit(int var1, int var2, int var3) {
      CRGVAdpMFZ var4 = this.gpu;
      if (var4 == null) {
         return "no gpu";
      }

      CRGVAdpMFZ.NFYeNeHRUL var5 = var4.request(var1, var2, var3);
      var4.pump();
      int[] var6 = var5.await(5000L);
      if (var6 == null) {
         return "gpu timed out";
      }

      Holder[] var7 = var5.biomes();
      Object[][] var8 = this.mtoUYaMLpb(var1, var2, var3, var6, var7);
      Object[][] var9 = this.mtoUYaMLpb(var1, var2, var3, null, null);
      byte var10 = 0;
      byte var11 = 0;
      int var12 = 0;
      int var13 = 0;
      int var14 = 0;
      HashMap var15 = new HashMap();

      for (int var16 = 0; var16 < 1024; var16++) {
         if (var8[var16] != null && var9[var16] != null) {
            var14++;
            var10 += var8[var16][0] ? 1 : 0;
            var11 += var9[var16][0] ? 1 : 0;
            if (var8[var16][1] != var9[var16][1]) {
               var12++;
               var15.merge(var8[var16][1] + " vs " + var9[var16][1], 1, Integer::sum);
            }

            if (!var8[var16][2].equals(var9[var16][2])) {
               var13++;
            }
         }
      }

      StringBuilder var17 = new StringBuilder();
      var15.entrySet()
         .stream()
         .sorted((var0, var1x) -> (Integer)var1x.getValue() - (Integer)var0.getValue())
         .limit(4L)
         .forEach(var1x -> var17.append(" | ").append(var1x.getValue()).append(' ').append((String)var1x.getKey()));
      return String.format(
         Locale.ROOT,
         "stride %d: tree columns gpu %d cpu %d of %d, biome differs %d, ground differs %d%s",
         var3,
         Integer.valueOf(var10),
         Integer.valueOf(var11),
         var14,
         var12,
         var13,
         var17
      );
   }

   public String foliageDensity(final int var1, final int var2, int var3, final int var4, final String var5) {
      int var6 = 32 * var3;
      final TreeMap var7 = new TreeMap();
      final int[] var8 = new int[2];

      for (int var9 = Math.floorDiv(var1, var6) * var6; var9 < var1 + var4; var9 += var6) {
         for (int var10 = Math.floorDiv(var2, var6) * var6; var10 < var2 + var4; var10 += var6) {
            this.terrain
               .mBNFTrhDNd(
                  var9,
                  var10,
                  var6,
                  var3,
                  this.settings,
                  new NmFRzfEnyz() {
                     public boolean wantsChunk(int var1x, int var2x) {
                        return true;
                     }

                     public void column(int var1x, int var2x, int var3x, CuqBXpKLyW var4x) {
                        if (var1x >= var1 && var2x >= var2 && var1x < var1 + var4 && var2x < var2 + var4) {
                           int var5x = -1;

                           for (int var6x = var4x.count() - 1; var6x >= 0; var6x--) {
                              if (var4x.state(var6x).canOcclude() && !var4x.state(var6x).is(BlockTags.LEAVES) && !var4x.state(var6x).is(Blocks.SNOW)) {
                                 var5x = var6x;
                                 break;
                              }
                           }

                           if (var5x >= 0
                              && var4x.state(var5x).is(Blocks.GRASS_BLOCK)
                              && var4x.mdFvDEYVkA(var5x).unwrapKey().map(var1xxx -> var1xxx.identifier().getPath().equals(var5)).orElse(false)) {
                              var8[0]++;
                              if (var5x + 1 < var4x.count() && var4x.mUNhvbOtii(var5x + 1) == var4x.top(var5x)) {
                                 BlockState var7x = var4x.state(var5x + 1);
                                 if (!var7x.isAir() && !var7x.is(BlockTags.LEAVES) && !var7x.is(BlockTags.LOGS)) {
                                    var8[1]++;
                                    var7.merge(BuiltInRegistries.BLOCK.getKey(var7x.getBlock()).getPath(), 1, Integer::sum);
                                 }
                              }
                           }
                        }
                     }

                     public void chunkFinished(int var1x, int var2x) {
                     }
                  },
                  null,
                  null
               );
         }
      }

      return String.format(
         Locale.ROOT, "stride %d: %d of %d grass columns have a plant (%.0f%%) %s", var3, var8[1], var8[0], 100.0 * var8[1] / Math.max(1, var8[0]), var7
      );
   }

   public String treeDensity(int var1, int var2, int var3) {
      return this.treeDensity(var1, var2, var3, 1024);
   }

   public String treeDensity(int var1, int var2, int var3, int var4) {
      return this.treeDensity(var1, var2, var3, var4, null);
   }

   public String shapeCount(final int var1, final int var2, final int var3, final String var4, final int var5) {
      final int[] var6 = new int[4];

      for (int var7 = var1; var7 < var1 + var3; var7 += 32) {
         for (int var8 = var2; var8 < var2 + var3; var8 += 32) {
            this.terrain.mdPoipZKCl(var7, var8, 32, 1, this.settings, new NmFRzfEnyz() {
               public boolean wantsChunk(int var1x, int var2x) {
                  return true;
               }

               public void column(int var1x, int var2x, int var3x, CuqBXpKLyW var4x) {
                  if (var1x >= var1 && var2x >= var2 && var1x < var1 + var3 && var2x < var2 + var3) {
                     int var5x = 0;

                     for (int var6x = var4x.count() - 1; var6x >= 0; var6x--) {
                        BlockState var7x = var4x.state(var6x);
                        boolean var8x = BuiltInRegistries.BLOCK.getKey(var7x.getBlock()).getPath().equals(var4);
                        if (var8x) {
                           var5x += var4x.top(var6x) - var4x.mUNhvbOtii(var6x);
                        } else if (var7x.is(BlockTags.BLOCKS_MOTION) && !var7x.is(BlockTags.LEAVES) && !var7x.is(BlockTags.LOGS)) {
                           break;
                        }
                     }

                     if (var5x >= var5) {
                        var6[0]++;
                        var6[1] = var6[1] + var5x;
                        var6[2] = Math.max(var6[2], var5x);
                        var6[3] = var6[3] + (var5x > 16 ? 1 : 0);
                     }
                  }
               }

               public void chunkFinished(int var1x, int var2x) {
               }
            });
         }
      }

      return var6[0] + " columns, " + var6[1] + " blocks, highest " + var6[2] + ", " + var6[3] + " over 16";
   }

   public long exactHash(int var1, int var2, int var3) {
      final long[] var4 = new long[]{1125899906842597L};

      for (int var5 = var1; var5 < var1 + var3; var5 += 32) {
         for (int var6 = var2; var6 < var2 + var3; var6 += 32) {
            this.terrain.mdPoipZKCl(var5, var6, 32, 1, this.settings, new NmFRzfEnyz() {
               public boolean wantsChunk(int var1, int var2x) {
                  return true;
               }

               public void column(int var1, int var2x, int var3x, CuqBXpKLyW var4x) {
                  long var5x = var4[0] * 31L + var1 * 73856093L + var2x * 19349663L;

                  for (int var7 = 0; var7 < var4x.count(); var7++) {
                     var5x = var5x * 31L + var4x.mUNhvbOtii(var7);
                     var5x = var5x * 31L + var4x.top(var7);
                     var5x = var5x * 31L + var4x.state(var7).toString().hashCode();
                  }

                  var4[0] = var5x;
               }

               public void chunkFinished(int var1, int var2x) {
               }
            });
         }
      }

      return var4[0];
   }

   public Map<Long, String> trunks(int var1, int var2, int var3) {
      return this.trunks(var1, var2, var3, null);
   }

   public Map<Long, String> trunks(int var1, int var2, int var3, @Nullable String var4) {
      TreeMap var5 = new TreeMap();

      for (int var6 = var1; var6 < var1 + var3; var6 += 32) {
         for (int var7 = var2; var7 < var2 + var3; var7 += 32) {
            Object[][] var8 = this.mtoUYaMLpb(var6, var7, 1, null, null);

            for (int var9 = 0; var9 < 1024; var9++) {
               if (var8[var9] != null && (Boolean)var8[var9][3] && (var4 == null || var4.equals(var8[var9][1]))) {
                  var5.put((long)(var6 + (var9 & 31)) << 32 | var7 + (var9 >> 5) & 4294967295L, String.valueOf(var8[var9][4]));
               }
            }
         }
      }

      return var5;
   }

   public String groundDiff(int var1, int var2, int var3, int[] var4) {
      long var5 = 0L;
      int var7 = 0;
      byte var8 = 0;
      byte var9 = 0;
      byte var10 = 0;

      for (int var11 = var1; var11 < var1 + var3; var11 += 32) {
         for (int var12 = var2; var12 < var2 + var3; var12 += 32) {
            Object[][] var13 = this.mtoUYaMLpb(var11, var12, 1, null, null);

            for (int var14 = 0; var14 < 1024; var14++) {
               int var15 = var11 + (var14 & 31) - var1;
               int var16 = var12 + (var14 >> 5) - var2;
               int var17 = var4[var16 * var3 + var15];
               if (var17 != Integer.MIN_VALUE && var13[var14] != null && (Integer)var13[var14][2] != Integer.MIN_VALUE) {
                  int var18 = (Integer)var13[var14][2] - 1 + this.terrain.minY();
                  var7++;
                  var5 += Math.abs(var18 - var17);
                  var8 += var18 == var17 ? 1 : 0;
                  var9 += Math.abs(var18 - var17) <= 1 ? 1 : 0;
                  var10 += var18 > var17 ? 1 : 0;
               }
            }
         }
      }

      return String.format(
         Locale.ROOT,
         "ground vs real over %d columns: mean off %.2f, same %.0f%%, within 1 %.0f%%, seedgen higher %.0f%%",
         var7,
         (double)var5 / Math.max(1, var7),
         100.0 * var8 / Math.max(1, var7),
         100.0 * var9 / Math.max(1, var7),
         100.0 * var10 / Math.max(1, var7)
      );
   }

   public String treeDensity(int var1, int var2, int var3, int var4, @Nullable String var5) {
      int var6 = 32 * var3;
      int var7 = Math.floorDiv(var1 - var4 / 2, var6) * var6;
      int var8 = Math.floorDiv(var2 - var4 / 2, var6) * var6;
      int var9 = 0;
      byte var10 = 0;
      byte var11 = 0;

      for (int var12 = var7; var12 < var1 + var4 / 2; var12 += var6) {
         for (int var13 = var8; var13 < var2 + var4 / 2; var13 += var6) {
            for (Object[] var17 : this.mtoUYaMLpb(var12, var13, var3, null, null)) {
               if (var17 != null && (var5 == null ? String.valueOf(var17[1]).endsWith("forest") : var5.equals(var17[1]))) {
                  var9++;
                  var10 += var17[0] ? 1 : 0;
                  var11 += var17.length > 3 && var17[3] ? 1 : 0;
               }
            }
         }
      }

      return String.format(
         Locale.ROOT,
         "stride %d: %d of %d forest columns have trees (%.0f%%), %d trunks",
         var3,
         Integer.valueOf(var10),
         var9,
         100.0 * var10 / Math.max(1, var9),
         Integer.valueOf(var11)
      );
   }

   public String spikeAudit(int var1, int var2, int var3, final int var4) {
      int var5 = 32 * var4;
      final int var6 = Math.floorDiv(var1 - var3, var5) * var5;
      final int var7 = Math.floorDiv(var2 - var3, var5) * var5;
      final int var8 = (Math.floorDiv(var1 + var3, var5) * var5 + var5 - var6) / var4;
      int var9 = (Math.floorDiv(var2 + var3, var5) * var5 + var5 - var7) / var4;
      StringBuilder var10 = new StringBuilder("stride " + var4 + ", " + var8 * var9 + " columns:");
      int[][] var11 = new int[2][];
      String[][] var12 = new String[2][];
      CRGVAdpMFZ var13 = this.gpu;

      for (int var14 = 0; var14 < 2; var14++) {
         if (var14 == 1 && (var13 == null || var4 < fRafVbVUul && !this.terrain.mVVGRxyvnr() || !this.terrain.myckgHTnxr(var4))) {
            var10.append(" (no gpu heights at this stride)");
            break;
         }

         final int[] var15 = new int[var8 * var9];
         final String[] var16 = new String[var8 * var9];
         var11[var14] = var15;
         var12[var14] = var16;
         Arrays.fill(var15, Integer.MIN_VALUE);

         for (int var17 = var6; var17 < var6 + var8 * var4; var17 += var5) {
            for (int var18 = var7; var18 < var7 + var9 * var4; var18 += var5) {
               int[] var19 = null;
               Holder[] var20 = null;
               if (var14 == 1) {
                  CRGVAdpMFZ.NFYeNeHRUL var21 = var13.request(var17, var18, var4);
                  var13.pump();
                  var19 = var21.await(5000L);
                  var20 = var21.biomes();
                  if (var19 == null) {
                     continue;
                  }
               }

               this.terrain
                  .mBNFTrhDNd(
                     var17,
                     var18,
                     var5,
                     var4,
                     this.settings,
                     new NmFRzfEnyz() {
                        public boolean wantsChunk(int var1, int var2x) {
                           return true;
                        }

                        public void column(int var1, int var2x, int var3x, CuqBXpKLyW var4x) {
                           int var5x = (var2x - var7) / var4 * var8 + (var1 - var6) / var4;

                           for (int var6x = var4x.count() - 1; var6x >= 0; var6x--) {
                              BlockState var7x = var4x.state(var6x);
                              if (!var7x.isAir() && var7x.isSolid() && !var7x.is(BlockTags.LEAVES)) {
                                 var15[var5x] = var4x.top(var6x) + CtmDKEAmhZ.this.terrain.minY();
                                 StringBuilder var8x = new StringBuilder();

                                 for (int var9x = var6x; var9x >= 0 && var9x >= var6x - 3; var9x--) {
                                    var8x.append(' ')
                                       .append(BuiltInRegistries.BLOCK.getKey(var4x.state(var9x).getBlock()).getPath())
                                       .append('[')
                                       .append(var4x.mUNhvbOtii(var9x) + CtmDKEAmhZ.this.terrain.minY())
                                       .append(',')
                                       .append(var4x.top(var9x) + CtmDKEAmhZ.this.terrain.minY())
                                       .append(')');
                                 }

                                 var16[var5x] = var8x.toString();
                                 return;
                              }
                           }
                        }

                        public void chunkFinished(int var1, int var2x) {
                        }
                     },
                     var19,
                     var20
                  );
            }
         }

         int var26 = 0;
         StringBuilder var27 = new StringBuilder();

         for (int var28 = 1; var28 < var9 - 1; var28++) {
            for (int var29 = 1; var29 < var8 - 1; var29++) {
               int var30 = var15[var28 * var8 + var29];
               int var22 = Math.max(
                  Math.max(var15[var28 * var8 + var29 - 1], var15[var28 * var8 + var29 + 1]),
                  Math.max(var15[(var28 - 1) * var8 + var29], var15[(var28 + 1) * var8 + var29])
               );
               if (var30 != Integer.MIN_VALUE
                  && var22 != Integer.MIN_VALUE
                  && var30 - var22 >= 4
                  && !var16[var28 * var8 + var29].contains("coral")
                  && !var16[var28 * var8 + var29].contains("water")
                  && !var16[var28 * var8 + var29].contains("ice")
                  && !var16[var28 * var8 + var29].startsWith(" x")
                  && !var16[var28 * var8 + var29].split("\\[")[0].endsWith("_log")
                  && var26++ < 15) {
                  var27.append("\n  ")
                     .append(var6 + var29 * var4)
                     .append(' ')
                     .append(var7 + var28 * var4)
                     .append(" +")
                     .append(var30 - var22)
                     .append(':')
                     .append(var16[var28 * var8 + var29]);
                  if (var26 <= 6) {
                     var27.append("\n     west")
                        .append(var16[var28 * var8 + var29 - 1])
                        .append("\n     east")
                        .append(var16[var28 * var8 + var29 + 1])
                        .append("\n     north")
                        .append(var16[(var28 - 1) * var8 + var29])
                        .append("\n     south")
                        .append(var16[(var28 + 1) * var8 + var29]);
                  }
               }
            }
         }

         var10.append(var14 == 0 ? "\n cpu " : "\n gpu ").append(var26).append(" dry spikes").append(var27);
      }

      if (var11[1] != null) {
         int var23 = 0;
         StringBuilder var24 = new StringBuilder();

         for (int var25 = 0; var25 < var8 * var9; var25++) {
            if (var11[0][var25] != Integer.MIN_VALUE
               && var11[1][var25] != Integer.MIN_VALUE
               && Math.abs(var11[1][var25] - var11[0][var25]) >= 4
               && var23++ < 15) {
               var24.append("\n  ")
                  .append(var6 + var25 % var8 * var4)
                  .append(' ')
                  .append(var7 + var25 / var8 * var4)
                  .append(" cpu")
                  .append(var12[0][var25])
                  .append(" | gpu")
                  .append(var12[1][var25]);
            }
         }

         var10.append("\n cpu vs gpu ground 4+ apart: ").append(var23).append(var24);
      }

      return var10.toString();
   }

   public String trunkAudit(int var1, int var2, int var3, int var4) {
      int var5 = 32 * var4;
      int var6 = Math.floorDiv(var1 - var3, var5) * var5;
      int var7 = Math.floorDiv(var2 - var3, var5) * var5;
      final TreeMap var8 = new TreeMap();
      final TreeMap var9 = new TreeMap();
      final ArrayList var10 = new ArrayList();

      for (int var11 = var6; var11 < var1 + var3; var11 += var5) {
         for (int var12 = var7; var12 < var2 + var3; var12 += var5) {
            this.terrain
               .mBNFTrhDNd(
                  var11,
                  var12,
                  var5,
                  var4,
                  this.settings,
                  new NmFRzfEnyz() {
                     public boolean wantsChunk(int var1, int var2x) {
                        return true;
                     }

                     public void column(int var1, int var2x, int var3x, CuqBXpKLyW var4x) {
                        boolean var5x = false;

                        for (int var6x = var4x.count() - 1; var6x >= 0; var6x--) {
                           BlockState var7x = var4x.state(var6x);
                           if (!var7x.isAir()) {
                              if (!var7x.is(BlockTags.LEAVES)) {
                                 if (var7x.is(BlockTags.LOGS)) {
                                    String var8x = BuiltInRegistries.BLOCK.getKey(var7x.getBlock()).getPath()
                                       + " in "
                                       + var4x.mdFvDEYVkA(var6x).unwrapKey().map(var0 -> var0.identifier().getPath()).orElse("?");
                                    var9.merge(var8x, 1, Integer::sum);
                                    if (!var5x && var4x.top(var6x) - var4x.mUNhvbOtii(var6x) >= 6) {
                                       var8.merge(var8x, 1, Integer::sum);
                                       if (var10.size() < 12) {
                                          StringBuilder var9x = new StringBuilder("\n  " + var1 + " " + var2x + ":");

                                          for (int var10x = var6x; var10x >= 0 && var10x >= var6x - 3; var10x--) {
                                             var9x.append(' ')
                                                .append(BuiltInRegistries.BLOCK.getKey(var4x.state(var10x).getBlock()).getPath())
                                                .append('[')
                                                .append(var4x.mUNhvbOtii(var10x) + CtmDKEAmhZ.this.terrain.minY())
                                                .append(',')
                                                .append(var4x.top(var10x) + CtmDKEAmhZ.this.terrain.minY())
                                                .append(')');
                                          }

                                          var10.add(var9x.toString());
                                       }
                                    }
                                 }

                                 return;
                              }

                              var5x = true;
                           }
                        }
                     }

                     public void chunkFinished(int var1, int var2x) {
                     }
                  },
                  null,
                  null
               );
         }
      }

      return "stride " + var4 + ": bare trunks " + var8 + "\n top logs " + var9 + String.join("", var10);
   }

   public String iceAudit(int var1, int var2, final int var3) {
      int var4 = 32 * var3;
      int var5 = 32 * var3 * 2;
      final int var6 = Math.floorDiv(var1 - var5, var4) * var4;
      final int var7 = Math.floorDiv(var2 - var5, var4) * var4;
      final int var8 = (Math.floorDiv(var1 + var5, var4) * var4 + var4 - var6) / var3;
      int var9 = (Math.floorDiv(var2 + var5, var4) * var4 + var4 - var7) / var3;
      final String[] var10 = new String[var8 * var9];

      for (int var11 = var6; var11 < var6 + var8 * var3; var11 += var4) {
         for (int var12 = var7; var12 < var7 + var9 * var3; var12 += var4) {
            this.terrain.mBNFTrhDNd(var11, var12, var4, var3, this.settings, new NmFRzfEnyz() {
               public boolean wantsChunk(int var1, int var2x) {
                  return true;
               }

               public void column(int var1, int var2x, int var3x, CuqBXpKLyW var4x) {
                  for (int var5x = var4x.count() - 1; var5x >= 0; var5x--) {
                     if (!var4x.state(var5x).isAir()) {
                        var10[(var2x - var7) / var3 * var8 + (var1 - var6) / var3] = BuiltInRegistries.BLOCK.getKey(var4x.state(var5x).getBlock()).getPath();
                        return;
                     }
                  }
               }

               public void chunkFinished(int var1, int var2x) {
               }
            }, null, null);
         }
      }

      int var21 = 0;
      int var22 = 0;
      TreeMap var13 = new TreeMap();

      for (int var14 = 1; var14 < var9 - 1; var14++) {
         for (int var15 = 1; var15 < var8 - 1; var15++) {
            String var16 = var10[var14 * var8 + var15];
            var21 += "ice".equals(var16) ? 1 : 0;
            boolean var17 = "ice".equals(var10[(var14 - 1) * var8 + var15]) && "ice".equals(var10[(var14 + 1) * var8 + var15]);
            boolean var18 = "ice".equals(var10[var14 * var8 + var15 - 1]) && "ice".equals(var10[var14 * var8 + var15 + 1]);
            if ("water".equals(var16) && (var17 || var18)) {
               var22++;
               int var19 = var6 + var15 * var3;
               int var20 = var7 + var14 * var3;
               var13.merge(var17 ? "z%32=" + Math.floorMod(var20, 32 * var3) / var3 : "x%32=" + Math.floorMod(var19, 32 * var3) / var3, 1, Integer::sum);
            }
         }
      }

      return "stride " + var3 + ": ice " + var21 + ", water boxed in by ice " + var22 + " at " + var13;
   }

   public String columnProbe(final int var1, final int var2) {
      final StringBuilder var3 = new StringBuilder();
      int var4 = Math.floorDiv(var1, 32) * 32;
      int var5 = Math.floorDiv(var2, 32) * 32;
      this.terrain
         .mBNFTrhDNd(
            var4,
            var5,
            32,
            1,
            this.settings,
            new NmFRzfEnyz() {
               public boolean wantsChunk(int var1x, int var2x) {
                  return true;
               }

               public void column(int var1x, int var2x, int var3x, CuqBXpKLyW var4x) {
                  if (var1x == var1 && var2x == var2) {
                     for (int var5x = var4x.count() - 1; var5x >= 0 && var5x >= var4x.count() - 4; var5x--) {
                        var3.append(' ')
                           .append(BuiltInRegistries.BLOCK.getKey(var4x.state(var5x).getBlock()).getPath())
                           .append('[')
                           .append(var4x.mUNhvbOtii(var5x) + CtmDKEAmhZ.this.terrain.minY())
                           .append(',')
                           .append(var4x.top(var5x) + CtmDKEAmhZ.this.terrain.minY())
                           .append(')');
                     }
                  }
               }

               public void chunkFinished(int var1x, int var2x) {
               }
            },
            null,
            null
         );
      return var3.toString();
   }

   public int groundProbe(final int var1, final int var2) {
      final int[] var3 = new int[]{this.terrain.minY() - 1};
      int var4 = Math.floorDiv(var1, 32) * 32;
      int var5 = Math.floorDiv(var2, 32) * 32;
      this.terrain.mBNFTrhDNd(var4, var5, 32, 1, this.settings, new NmFRzfEnyz() {
         public boolean wantsChunk(int var1x, int var2x) {
            return true;
         }

         public void column(int var1x, int var2x, int var3x, CuqBXpKLyW var4x) {
            if (var1x == var1 && var2x == var2) {
               for (int var5x = var4x.count() - 1; var5x >= 0; var5x--) {
                  if (CtmDKEAmhZ.groundBlock(var4x.state(var5x))) {
                     var3[0] = var4x.top(var5x) - 1 + CtmDKEAmhZ.this.terrain.minY();
                     return;
                  }
               }
            }
         }

         public void chunkFinished(int var1x, int var2x) {
         }
      }, null, null);
      return var3[0];
   }

   public static boolean groundBlock(BlockState var0) {
      return !var0.isAir() && var0.getFluidState().isEmpty() && !var0.is(BlockTags.LEAVES) && !var0.is(BlockTags.LOGS) && !var0.canBeReplaced();
   }

   public String plantAudit(int var1, int var2, int var3) {
      int var4 = 32 * var3;
      int var5 = Math.floorDiv(var1, var4) * var4;
      int var6 = Math.floorDiv(var2, var4) * var4;
      StringBuilder var7 = new StringBuilder("stride " + var3);
      CRGVAdpMFZ var8 = this.gpu;

      for (int var9 = 0; var9 < 2; var9++) {
         int[] var10 = null;
         Holder[] var11 = null;
         if (var9 == 1) {
            if (var8 == null || var3 < fRafVbVUul && !this.terrain.mVVGRxyvnr() || !this.terrain.myckgHTnxr(var3)) {
               continue;
            }

            CRGVAdpMFZ.NFYeNeHRUL var12 = var8.request(var5, var6, var3);
            var8.pump();
            var10 = var12.await(5000L);
            var11 = var12.biomes();
         }

         final TreeMap var13 = new TreeMap();
         this.terrain.mBNFTrhDNd(var5, var6, var4, var3, this.settings, new NmFRzfEnyz() {
            public boolean wantsChunk(int var1, int var2x) {
               return true;
            }

            public void column(int var1, int var2x, int var3x, CuqBXpKLyW var4x) {
               for (int var5x = 0; var5x < var4x.count(); var5x++) {
                  BlockState var6x = var4x.state(var5x);
                  if (var6x.is(Blocks.GRASS_BLOCK)) {
                     var13.merge("(grass_block)", 1, Integer::sum);
                  }

                  if (!var6x.isAir() && !var6x.canOcclude() && var6x.getFluidState().isEmpty() && !var6x.is(BlockTags.LEAVES)) {
                     var13.merge(BuiltInRegistries.BLOCK.getKey(var6x.getBlock()).getPath(), 1, Integer::sum);
                  }
               }
            }

            public void chunkFinished(int var1, int var2x) {
            }
         }, var10, var11);
         var7.append(var9 == 0 ? " cpu " : " gpu ").append(var13);
      }

      return var7.toString();
   }

   public String leafAudit(int var1, int var2, int var3, final String var4) {
      int var5 = 32 * var3;
      final TreeMap var6 = new TreeMap();
      int var7 = 0;

      for (int var8 = Math.floorDiv(var1 - 256, var5) * var5; var8 < var1 + 256; var8 += var5) {
         for (int var9 = Math.floorDiv(var2 - 256, var5) * var5; var9 < var2 + 256; var9 += var5) {
            final int[] var10 = new int[]{0};
            this.terrain.mBNFTrhDNd(var8, var9, var5, var3, this.settings, new NmFRzfEnyz() {
               public boolean wantsChunk(int var1, int var2x) {
                  return true;
               }

               public void column(int var1, int var2x, int var3x, CuqBXpKLyW var4x) {
                  boolean var5x = false;

                  for (int var6x = 0; var6x < var4x.count(); var6x++) {
                     var5x |= var4x.mdFvDEYVkA(var6x).unwrapKey().map(var1x -> var1x.identifier().getPath().equals(var4)).orElse(false);
                  }

                  if (var5x) {
                     var10[0]++;

                     for (int var8x = 0; var8x < var4x.count(); var8x++) {
                        BlockState var7x = var4x.state(var8x);
                        if (var7x.is(BlockTags.LEAVES) || var7x.is(BlockTags.LOGS)) {
                           var6.merge(BuiltInRegistries.BLOCK.getKey(var7x.getBlock()).getPath(), 1, Integer::sum);
                        }
                     }
                  }
               }

               public void chunkFinished(int var1, int var2x) {
               }
            }, null, null);
            var7 += var10[0];
         }
      }

      return "stride " + var3 + " " + var4 + " columns " + var7 + ": " + var6;
   }

   private Object[][] mtoUYaMLpb(final int var1, final int var2, final int var3, int[] var4, Holder<Biome>[] var5) {
      final Object[][] var6 = new Object[1024][];
      this.terrain.mBNFTrhDNd(var1, var2, 32 * var3, var3, this.settings, new NmFRzfEnyz() {
         public boolean wantsChunk(int var1x, int var2x) {
            return true;
         }

         public void column(int var1x, int var2x, int var3x, CuqBXpKLyW var4x) {
            int var5x = (var2x - var2) / var3 * 32 + (var1x - var1) / var3;
            if (var5x >= 0 && var5x < 1024) {
               boolean var6x = false;
               boolean var7 = false;
               String var8 = null;
               int var9 = Integer.MIN_VALUE;
               Object var10 = null;

               for (int var11 = 0; var11 < var4x.count(); var11++) {
                  BlockState var12 = var4x.state(var11);
                  if (var12.is(BlockTags.LEAVES) || var12.is(BlockTags.LOGS)) {
                     var6x = true;
                     if (var12.is(BlockTags.LOGS) && var4x.mUNhvbOtii(var11) == var9 && var4x.top(var11) - var4x.mUNhvbOtii(var11) >= 2) {
                        var7 = true;
                        var8 = BuiltInRegistries.BLOCK.getKey(var12.getBlock()).getPath();
                     }
                  } else if (var12.canOcclude()) {
                     var9 = var4x.top(var11);
                     var10 = var4x.mdFvDEYVkA(var11).unwrapKey().map(var0 -> var0.identifier().getPath()).orElse("?");
                  }
               }

               var6[var5x] = new Object[]{var6x, var10, var9, var7, var8};
            }
         }

         public void chunkFinished(int var1x, int var2x) {
         }
      }, var4, var5);
      return var6;
   }

   @Override
   public void close() {
      CRGVAdpMFZ var1 = this.gpu;
      if (var1 == null && this.gpuStart != null) {
         this.gpuStart.thenAccept(var0 -> {
            if (var0 != null) {
               RenderSystem.queueFencedTask(var0::close);
            }
         });
      } else if (var1 != null) {
         var1.close();
      }

      this.fNrvDjyTYI.clear();
   }

   static {
      TerraForgedCompat.register();
   }

   private final class NRgXJmlEOy implements CmsamUmyQE.NlEivWTkcx {
      CmsamUmyQE.@Nullable NlEivWTkcx real;
      int originX;
      int originZ;
      int width;
      CtmDKEAmhZ.NYXydrnIqh sink;
      int lastX;
      int lastZ;
      private int[] faZacJwzCF = new int[256];
      private int fxbOTdGSmO;
      private BlockState[] blocks = new BlockState[0];
      private byte[] frYPgIgOxo = new byte[0];

      @Override
      public int runsInto(int var1, int var2, int[] var3) {
         if (this.real != null) {
            int var4 = this.real.runsInto(var1, var2, var3);
            if (var4 >= 0) {
               return var4;
            }
         }

         if (var1 != this.lastX || var2 != this.lastZ) {
            this.fxbOTdGSmO = this.mGdcKHaDIW(var1, var2);
            this.lastX = var1;
            this.lastZ = var2;
         }

         if (this.fxbOTdGSmO >= 0 && this.fxbOTdGSmO <= var3.length) {
            System.arraycopy(this.faZacJwzCF, 0, var3, 0, this.fxbOTdGSmO);
            return this.fxbOTdGSmO;
         } else {
            return this.fxbOTdGSmO;
         }
      }

      private int mGdcKHaDIW(int var1, int var2) {
         CJxzxtYSLq var3 = CtmDKEAmhZ.this.terrain;
         int var4 = var3.mdpNkBdvhb();
         int var5 = Math.max(this.originX, Math.min(this.originX + this.width - 1, var1));
         int var6 = Math.max(this.originZ, Math.min(this.originZ + this.width - 1, var2));
         if (var4 != 0 && (var5 != var1 || var6 != var2)) {
            if (this.blocks.length < var4) {
               this.blocks = new BlockState[var4];
               this.frYPgIgOxo = new byte[var4];
            }

            if (!var3.miVBbjLYGG(var1, var2, var5, var6, this.blocks, this.frYPgIgOxo)) {
               return -1;
            }

            int var7 = var3.minY();
            int var8 = 0;
            int var9 = 0;

            while (var9 < var4) {
               int var10 = this.blocks[var9] == null ? 0 : this.sink.mJCMbUHPmX(this.blocks[var9]);
               int var11 = this.frYPgIgOxo[var9] & 255;
               int var12 = var9 + 1;

               while (
                  var12 < var4
                     && (this.blocks[var12] == null ? 0 : this.sink.mJCMbUHPmX(this.blocks[var12])) == var10
                     && (this.frYPgIgOxo[var12] & 255) == var11
               ) {
                  var12++;
               }

               if (var8 + 4 > this.faZacJwzCF.length) {
                  this.faZacJwzCF = Arrays.copyOf(this.faZacJwzCF, this.faZacJwzCF.length * 2);
               }

               this.faZacJwzCF[var8++] = var7 + var9;
               this.faZacJwzCF[var8++] = var7 + var12;
               this.faZacJwzCF[var8++] = var10;
               this.faZacJwzCF[var8++] = var11;
               var9 = var12;
            }

            return var8;
         } else {
            return -1;
         }
      }
   }

   private static final class NYXydrnIqh implements NmFRzfEnyz {
      CmsamUmyQE out;
      CNFwdzIlkO models;
      CvxQqsAFwj biomes;
      int minY;
      boolean skyLit = true;
      private final Object[] fPElLaNONn = new Object[2048];
      private final int[] fhnyCEOHJx = new int[2048];
      private final Object[] fWqKdTOTuY = new Object[64];
      private final int[] fzihDruuBf = new int[64];
      private CNFwdzIlkO fSnVhpQyjo;
      private CvxQqsAFwj fZLNJcQBDE;
      private int worldX;
      private int worldZ;

      private int mJCMbUHPmX(BlockState var1) {
         int var2 = System.identityHashCode(var1) & 2047;
         if (this.fPElLaNONn[var2] != var1) {
            this.fhnyCEOHJx[var2] = this.models.idFor(var1);
            this.fPElLaNONn[var2] = var1;
         }

         return this.fhnyCEOHJx[var2];
      }

      private int mxpPIsxXIl(Holder<Biome> var1) {
         int var2 = System.identityHashCode(var1) & 63;
         if (this.fWqKdTOTuY[var2] != var1) {
            this.fzihDruuBf[var2] = this.biomes.mlqIFTRVjG(var1);
            this.fWqKdTOTuY[var2] = var1;
         }

         int var3 = this.fzihDruuBf[var2];
         return this.biomes.mExieVgQEy(var1, var3, this.worldX, this.worldZ);
      }

      public boolean wantsChunk(int var1, int var2) {
         return true;
      }

      public void column(int var1, int var2, int var3, CuqBXpKLyW var4) {
         int var5 = this.out.mhypWPXUdW(var1, var2);
         if (var5 >= 0 && !this.out.mRTSrzhtWT(var5)) {
            this.worldX = var1;
            this.worldZ = var2;
            if (this.fSnVhpQyjo != this.models || this.fZLNJcQBDE != this.biomes) {
               Arrays.fill(this.fPElLaNONn, null);
               Arrays.fill(this.fWqKdTOTuY, null);
               this.fSnVhpQyjo = this.models;
               this.fZLNJcQBDE = this.biomes;
            }

            int var6 = -1;

            for (int var7 = var4.count() - 1; var7 >= 0 && var6 < 0; var7--) {
               if (this.mJCMbUHPmX(var4.state(var7)) != 0) {
                  var6 = var7;
               }
            }

            int var13 = 0;

            for (int var8 = var4.count(); var13 < var8; var13++) {
               int var9 = this.mJCMbUHPmX(var4.state(var13));
               int var10 = var4.mQGtGiwAim(var13);
               if (var9 != 0) {
                  this.out
                     .mOWLyGFBsx(
                        var5,
                        this.minY + var4.mUNhvbOtii(var13),
                        this.minY + var4.top(var13),
                        var9,
                        this.mxpPIsxXIl(var4.mdFvDEYVkA(var13)),
                        this.models.containsWater(var9) ? this.out.mrFOJlAiPs(var10) : var10
                     );
               } else if (var10 != 15) {
                  boolean var11 = var13 > 0 && var4.top(var13 - 1) == var4.mUNhvbOtii(var13) && this.mJCMbUHPmX(var4.state(var13 - 1)) != 0;
                  boolean var12 = var13 < var6;
                  this.out
                     .mevJSdEijo(
                        var5,
                        this.minY + var4.mUNhvbOtii(var13),
                        this.minY + var4.top(var13),
                        this.mxpPIsxXIl(var4.mdFvDEYVkA(var13)),
                        var10,
                        var11,
                        var12,
                        this.skyLit
                     );
               }
            }
         }
      }

      public void chunkFinished(int var1, int var2) {
      }
   }
}
