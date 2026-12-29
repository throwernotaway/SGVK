package mobius.sgvulkanite.p3812cd76;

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
import mobius.seedgen.pc67daf3f.CDYOdGJOCo;
import mobius.seedgen.pc67daf3f.CMbyHNvHHS;
import mobius.seedgen.pc67daf3f.COGRzFzblz;
import mobius.seedgen.pc67daf3f.CbtZMaEVcB;
import mobius.seedgen.pc67daf3f.CdsZevemoJ;
import mobius.seedgen.pc67daf3f.CpPlackNGF;
import mobius.seedgen.pc67daf3f.CqJHARWxaT;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.compat.terraforged.TerraForgedCompat;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.p5c08d3e6.CrYiZJjtaT;
import mobius.sgvulkanite.pe5bbb577.Cikeqxiaas;
import mobius.sgvulkanite.pe5bbb577.CqDxvKXvBA;
import mobius.sgvulkanite.pe5bbb577.CutaKGufcl;
import mobius.sgvulkanite.pe5bbb577.CwXxShgCBY;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class CtoLeuhcCk implements CgTRNVKFMm {
   private static final AtomicBoolean fMShnUKVEK = new AtomicBoolean();
   private static final boolean fXYhughnKJ = Boolean.getBoolean("sgvulkanite.exactchunks");
   private static final int fpchxwTjdB = Integer.getInteger("sgvulkanite.gpuminstride", 2);
   private static final long fbEkoINSqn = 250L;
   private static final long fbdbPteCeM = Long.getLong("sgvulkanite.movingwait", 0L);
   private final AtomicLong fzYtLNybSW = new AtomicLong();
   private final COGRzFzblz terrain;
   private final CdsZevemoJ settings;
   private final ThreadLocal<CtoLeuhcCk.NiJqZggpyg> fYqVAWGzxt = ThreadLocal.withInitial(CtoLeuhcCk.NiJqZggpyg::new);
   private final @Nullable CompletableFuture<@Nullable CepSnOtSjj> gpuStart;
   private final Map<Long, CepSnOtSjj.NlcUyqCFmX> fWuFlxxKTZ = new ConcurrentHashMap<>();
   private final AtomicLong fWeYVxbwBf = new AtomicLong();
   private final AtomicLong fQIidroOsv = new AtomicLong();
   private final AtomicLong fWfgJpEknH = new AtomicLong();
   private volatile @Nullable CepSnOtSjj gpu;
   private static final int fnAvDCneIM = 6;
   private static final int fGuKZlBsYx = 16;
   private final AtomicIntegerArray fGyEALwGmk = new AtomicIntegerArray(32);
   private final AtomicLong fSPNBWTjHv = new AtomicLong();
   private final AtomicIntegerArray fSFLIHDXLU = new AtomicIntegerArray(32);
   private volatile boolean fVpgolnApB;
   private static final Set<String> fpcFYubMOR = ConcurrentHashMap.newKeySet();
   private final String fZdRTiBBLj;
   private static final long fMXUpxpiVG = 33554432L;
   private final Map<Long, CepSnOtSjj.NlcUyqCFmX> ground = new ConcurrentHashMap<>();
   private volatile boolean fxMacNpWaP;
   private static final long fKjrmYVLaE = 30L;
   private final AtomicLong fTvqSvIzNc = new AtomicLong();
   private final AtomicLong fXCLSyuIAb = new AtomicLong();
   private final AtomicLong fJsRZwTQsV = new AtomicLong();
   private final AtomicLong fRtfiCsiUP = new AtomicLong();
   private final ThreadLocal<Boolean> frxIHFFGuS = ThreadLocal.withInitial(() -> false);
   private final ConcurrentLinkedQueue<Long> fdRkldHXDj = new ConcurrentLinkedQueue<>();
   private static final boolean fXleTnRtYR = Boolean.getBoolean("sgvulkanite.exactedgesoff");
   private final ThreadLocal<CtoLeuhcCk.NiZmxgBOSV> fkOBCQVnlx = ThreadLocal.withInitial(() -> new CtoLeuhcCk.NiZmxgBOSV());

   private CtoLeuhcCk(COGRzFzblz var1, CdsZevemoJ var2, @Nullable CompletableFuture<@Nullable CepSnOtSjj> var3, String var4) {
      this.terrain = var1;
      this.settings = var2;
      this.gpuStart = var3;
      this.fZdRTiBBLj = var4;
      this.fVpgolnApB = var3 != null && fpcFYubMOR.contains(var4);
   }

   public void gpuCompiled(long var1) throws InterruptedException {
      if (this.gpuStart != null) {
         try {
            this.gpuStart.get(var1, TimeUnit.MILLISECONDS);
         } catch (ExecutionException | TimeoutException | CancellationException var4) {
         }
      }
   }

   public static CtoLeuhcCk tryCreate(ServerLevel var0, SGVulkaniteConfig var1) {
      try {
         CqJHARWxaT.exactTrees = var1.seedGenExactTrees;
         COGRzFzblz var2 = COGRzFzblz.mJZeZyzbsq(var0);
         if (var2 == null) {
            Multiplayer.LOGGER.info("SGVK D0146 {}", var0.m_46472_().m_135782_());
            return null;
         } else {
            CrYiZJjtaT.apply(var0);
            String var3 = var0.m_46472_().m_135782_() + " " + var0.m_7328_();
            CompletableFuture var4 = var1.gpuGeneration() && var2.mJXUolpPOJ()
               ? (fpcFYubMOR.contains(var3) ? CompletableFuture.completedFuture(null) : CepSnOtSjj.start(var0, var2.mSxWSHSKFZ(16)))
               : null;
            return new CtoLeuhcCk(
               var2,
               new CdsZevemoJ(var1.seedGenStructures, var1.seedGenTrees, var1.seedGenWaterFeatures, var1.seedGenFoliage, var1.caves || fXYhughnKJ),
               var4,
               var3
            );
         }
      } catch (RuntimeException | LinkageError var5) {
         Multiplayer.LOGGER.warn("SGVK D0147 {}", var0.m_46472_().m_135782_(), var5);
         return null;
      }
   }

   public static @Nullable CtoLeuhcCk fromSeed(CpPlackNGF var0, SGVulkaniteConfig var1) {
      try {
         CqJHARWxaT.exactTrees = var1.seedGenExactTrees;
         COGRzFzblz var2 = COGRzFzblz.mPOaLkpWPQ(var0);
         if (var2 == null) {
            Multiplayer.LOGGER.info("SGVK D0148 {}", var0.dimension().m_135782_());
            return null;
         } else {
            ResourceLocation var3 = var0.generator().m_224341_().m_203543_().map(var0x -> var0x.m_135782_()).orElse(null);
            CrYiZJjtaT.apply(
               var0.registries(),
               var3 != null && !"minecraft".equals(var3.m_135827_()) && var0.isOverworld() ? "-gen_" + var3.toString().replace(':', '_').replace('/', '_') : ""
            );
            return new CtoLeuhcCk(
               var2,
               new CdsZevemoJ(var1.seedGenStructures, var1.seedGenTrees, var1.seedGenWaterFeatures, var1.seedGenFoliage, var1.caves || fXYhughnKJ),
               null,
               var0.dimension().m_135782_() + " " + var0.seed()
            );
         }
      } catch (RuntimeException | LinkageError var4) {
         Multiplayer.LOGGER.warn("SGVK D0149 {}", var0.dimension().m_135782_(), var4);
         return null;
      }
   }

   @Override
   public String name() {
      return "SeedGen";
   }

   public COGRzFzblz terrain() {
      return this.terrain;
   }

   private static boolean mDppAidTlD(long var0) {
      long var2 = CqDxvKXvBA.mOJNjArjJy(var0);
      long var4 = CqDxvKXvBA.myXvDAMGur(var0);
      long var6 = CqDxvKXvBA.mTGmsjlVvp(CqDxvKXvBA.maJATEUhNT(var0));
      return var2 >= -33554432L && var4 >= -33554432L && var2 + var6 <= 33554432L && var4 + var6 <= 33554432L;
   }

   @Override
   public void prefetch(long var1) {
      CepSnOtSjj var3 = this.gpu;
      int var4 = 1 << CqDxvKXvBA.maJATEUhNT(var1);
      if (this.terrain.mnFopThtia(this.settings, var4)) {
         this.terrain.mKpnHZmtEj(CqDxvKXvBA.mOJNjArjJy(var1), CqDxvKXvBA.myXvDAMGur(var1), 32 * var4);
      } else if (this.terrain.mrEMQGLwJn(this.settings, var4)) {
         this.terrain.mAVfTQgJOh(CqDxvKXvBA.mOJNjArjJy(var1), CqDxvKXvBA.myXvDAMGur(var1), 32 * var4);
      }

      if (var3 != null && (var4 >= fpchxwTjdB || this.terrain.mwxPouRLFG()) && this.terrain.mckNorYpiT(var4) && mDppAidTlD(var1)) {
         this.fWuFlxxKTZ.put(var1, var3.request(CqDxvKXvBA.mOJNjArjJy(var1), CqDxvKXvBA.myXvDAMGur(var1), var4));
      }

      if (var3 != null && fpchxwTjdB <= 1 && CMbyHNvHHS.mArvlaEUxA(var4) != 0 && !this.fxMacNpWaP) {
         if (this.ground.size() > 8192) {
            this.ground.clear();
         }

         this.mKUhLtBTTw(var1, var2 -> {
            if (!this.terrain.mnfzUYtyiG((int)(var2 >> 32), (int)var2) && !this.ground.containsKey(var2)) {
               this.ground.put(var2, var3.request((int)(var2 >> 32) << 5, (int)var2 << 5, 1));
            }
         });
      }
   }

   @Override
   public boolean prefetchDone(long var1) {
      CepSnOtSjj.NlcUyqCFmX var3 = this.fWuFlxxKTZ.get(var1);
      if (var3 != null && !var3.done()) {
         return false;
      } else if (fpchxwTjdB <= 1 && !this.fxMacNpWaP && !this.ground.isEmpty() && CMbyHNvHHS.mArvlaEUxA(1 << CqDxvKXvBA.maJATEUhNT(var1)) != 0) {
         boolean[] var4 = new boolean[]{true};
         this.mKUhLtBTTw(var1, var2 -> {
            CepSnOtSjj.NlcUyqCFmX var4x = this.ground.get(var2);
            if (var4x != null && !var4x.done()) {
               var4[0] = false;
            }
         });
         return var4[0];
      } else {
         return true;
      }
   }

   private void mKUhLtBTTw(long var1, LongConsumer var3) {
      int var4 = CqDxvKXvBA.mOJNjArjJy(var1);
      int var5 = CqDxvKXvBA.myXvDAMGur(var1);
      int var6 = 32 << CqDxvKXvBA.maJATEUhNT(var1);

      for (int var7 = var4 - 48 >> 5; var7 <= var4 + var6 + 47 >> 5; var7++) {
         for (int var8 = var5 - 48 >> 5; var8 <= var5 + var6 + 47 >> 5; var8++) {
            var3.accept((long)var7 << 32 | var8 & 4294967295L);
         }
      }
   }

   private void mGqyiuOeFH(long var1) {
      this.mKUhLtBTTw(var1, var1x -> {
         CepSnOtSjj.NlcUyqCFmX var3 = this.ground.remove(var1x);
         if (var3 != null && !this.fxMacNpWaP) {
            int[] var4 = var3.await(30L);
            if (var4 == null) {
               this.fXCLSyuIAb.incrementAndGet();
            } else {
               this.fTvqSvIzNc.incrementAndGet();
               if (!this.terrain.mKupEmpkPU((int)(var1x >> 32) << 5, (int)var1x << 5, var4)) {
                  this.fxMacNpWaP = true;
               }
            }
         } else {
            (this.terrain.mnfzUYtyiG((int)(var1x >> 32), (int)var1x) ? this.fJsRZwTQsV : this.fRtfiCsiUP).incrementAndGet();
         }
      });
   }

   @Override
   public int queueDepth(int var1) {
      return this.gpu != null ? var1 * 16 : var1 * 3;
   }

   @Override
   public void pump() {
      CepSnOtSjj var1 = this.gpu;
      if (var1 == null && !this.fVpgolnApB && this.gpuStart != null && this.gpuStart.isDone()) {
         var1 = this.gpuStart.getNow(null);
         this.gpu = var1;
      }

      if (var1 != null) {
         var1.pump();
      }
   }

   @Override
   public @Nullable String gpuStatus() {
      CepSnOtSjj var1 = this.gpu;
      if (var1 == null) {
         return this.gpuStart == null
            ? null
            : (
               this.fVpgolnApB
                  ? "GPU heights: off, they did not match the CPU"
                  : (this.gpuStart.isDone() ? "GPU heights: off (see log)" : "GPU heights: compiling")
            );
      }

      long var2 = Math.max(1L, this.fWeYVxbwBf.get());
      return String.format(
         Locale.ROOT,
         "GPU heights: %,d tiles (%s), %,d fell back to the CPU (%,d taken back while moving), workers waited %.2f ms/tile, ground areas %,d taken %,d late %,d known %,d unasked",
         this.fWeYVxbwBf.get(),
         var1.description(),
         this.fQIidroOsv.get(),
         this.fzYtLNybSW.get(),
         this.fWfgJpEknH.get() / 1000000.0 / var2,
         this.fTvqSvIzNc.get(),
         this.fXCLSyuIAb.get(),
         this.fJsRZwTQsV.get(),
         this.fRtfiCsiUP.get()
      );
   }

   public boolean gpuReady() {
      return this.gpu != null;
   }

   public long gpuWaitNanos() {
      return this.fWfgJpEknH.get();
   }

   @Override
   public void forget(long var1) {
      CepSnOtSjj.NlcUyqCFmX var3 = this.fWuFlxxKTZ.remove(var1);
      if (var3 != null) {
         var3.mphoeNLZRB();
      }
   }

   @Override
   public boolean lastComplete() {
      return !COGRzFzblz.maZwCwpUsd() && !this.frxIHFFGuS.get();
   }

   @Override
   public void remakes(LongConsumer var1) {
      Long var2;
      while ((var2 = this.fdRkldHXDj.poll()) != null) {
         var1.accept(var2);
      }
   }

   public boolean exactAt(int var1) {
      return this.terrain.mnFopThtia(this.settings, 1 << var1);
   }

   @Override
   public boolean generate(CwXxShgCBY var1, CtsZTmlPsa var2, Cikeqxiaas var3) {
      boolean var4 = CDYOdGJOCo.mfMhieiTPw();
      this.frxIHFFGuS.set(false);
      if (!var4) {
         return this.muxhPhRiOA(var1, var2, var3);
      }

      CDYOdGJOCo.mFJunWmrCc();

      try {
         return this.muxhPhRiOA(var1, var2, var3);
      } finally {
         CompletableFuture var10 = CDYOdGJOCo.mMvVkaHjxq();
         if (var10 != null) {
            this.frxIHFFGuS.set(true);
            long var11 = var1.miIQJDHcdj();
            var10.whenComplete((var3x, var4x) -> this.fdRkldHXDj.add(var11));
         }
      }
   }

   private boolean muxhPhRiOA(CwXxShgCBY var1, CtsZTmlPsa var2, Cikeqxiaas var3) {
      if (CMbyHNvHHS.mArvlaEUxA(var1.fJYJIUJYPe) != 0 && !this.fxMacNpWaP) {
         this.mGqyiuOeFH(var1.miIQJDHcdj());
      }

      int[] var4 = null;
      Holder[] var5 = null;
      CepSnOtSjj.NlcUyqCFmX var6 = this.fWuFlxxKTZ.remove(var1.miIQJDHcdj());
      if (var6 != null) {
         long var7 = System.nanoTime();
         var4 = CepSnOtSjj.NHFlcEDgrb.mrpaxOFeuD() && fbdbPteCeM == 0L ? null : var6.await(CepSnOtSjj.NHFlcEDgrb.mrpaxOFeuD() ? fbdbPteCeM : 250L);
         if (var4 == null && var6.mphoeNLZRB()) {
            this.fzYtLNybSW.incrementAndGet();
         } else if (var4 == null) {
            var4 = var6.await(250L);
         }

         var5 = var6.biomes();
         this.fWfgJpEknH.addAndGet(System.nanoTime() - var7);
         if (var4 != null && !this.mJiXBkvdnO(var1, var4)) {
            var4 = null;
            var5 = null;
         }

         if (var4 != null) {
            this.fWeYVxbwBf.incrementAndGet();
         } else {
            this.fQIidroOsv.incrementAndGet();
         }
      }

      CtoLeuhcCk.NiJqZggpyg var13 = this.fYqVAWGzxt.get();
      var13.out = var1;
      var13.models = var2;
      var13.biomes = var3;
      var13.minY = this.terrain.minY();
      var13.skyLit = this.terrain.mLxnpRSkaf();
      COGRzFzblz.msRcGmscHy(CutaKGufcl.mINjMTcudN());

      try {
         boolean var8 = this.terrain.mJQKBNuDKC(var1.flTmwsbifn, var1.fqTsxLUCjG, 32 * var1.fJYJIUJYPe, var1.fJYJIUJYPe, this.settings, var13, var4, var5);
         if (COGRzFzblz.mymKBEMDFM()) {
            CutaKGufcl.mcSBDuimtN(COGRzFzblz.maZwCwpUsd());
            if (!COGRzFzblz.maZwCwpUsd() && !fXleTnRtYR) {
               CtoLeuhcCk.NiZmxgBOSV var9 = this.fkOBCQVnlx.get();
               var9.real = var1.edges;
               var9.originX = var1.flTmwsbifn;
               var9.originZ = var1.fqTsxLUCjG;
               var9.width = 32 * var1.fJYJIUJYPe;
               var9.sink = var13;
               var9.lastX = Integer.MIN_VALUE;
               var1.edges = var9;
            }
         }

         var1.ffkGyRpAKO = var8 && this.terrain.mStHxbLHtW(var1.flTmwsbifn, var1.fqTsxLUCjG, var1.fJYJIUJYPe, var1.frgJDEzcSn);
         return var8;
      } finally {
         var13.out = null;
      }
   }

   private boolean mJiXBkvdnO(CwXxShgCBY var1, final int[] var2) {
      if (this.fVpgolnApB) {
         return false;
      }

      final int var3 = var1.fJYJIUJYPe;
      int var4 = Integer.numberOfTrailingZeros(var3);
      int var5 = this.fGyEALwGmk.getAndIncrement(var4);
      if (var5 >= 6) {
         return true;
      }

      final int var6 = var1.flTmwsbifn;
      final int var7 = var1.fqTsxLUCjG;
      final int[] var8 = new int[2];
      final int[] var9 = new int[3];
      this.terrain.mJQKBNuDKC(var6, var7, 16 * var3, var3, new CdsZevemoJ(false, false, false, false), new COGRzFzblz.NZKBScwbjs() {
         @Override
         public boolean wantsChunk(int var1, int var2x) {
            return true;
         }

         @Override
         public void column(int var1, int var2x, int var3x, CbtZMaEVcB var4x) {
            int var5x = (var2x - var7) / var3 * 32 + (var1 - var6) / var3;
            if (var5x >= 0 && var5x < var2.length) {
               int var6x = Integer.MIN_VALUE;

               for (int var7x = var4x.count() - 1; var7x >= 0 && var6x == Integer.MIN_VALUE; var7x--) {
                  if (var4x.state(var7x).m_60815_()) {
                     var6x = var4x.top(var7x) + CtoLeuhcCk.this.terrain.minY() - 1;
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

         @Override
         public void chunkFinished(int var1, int var2x) {
         }
      }, null, null);
      int var10 = this.fSFLIHDXLU.accumulateAndGet(var4, var8[0], Math::max);
      if (var5 == 5) {
         Multiplayer.LOGGER.info("SGVK D0150 {} {} {} {}", new Object[]{var3, 6, var10, 16});
      }

      CepSnOtSjj var11 = this.gpu;
      if (var11 != null && Boolean.getBoolean("sgvulkanite.gpuexplain") && fMShnUKVEK.compareAndSet(false, true)) {
         var11.explain(var6, var7, var2[0], var2[0]);
      }

      if (var8[0] * 40 <= var8[1]) {
         return true;
      }

      int var12 = (var9[1] - var7) / var3 * 32 + (var9[0] - var6) / var3;
      Multiplayer.LOGGER
         .warn("SGVK D0151 {} {} {} {} {} {} {} {} {} {}", new Object[]{16, var8[0], var8[1], var6, var7, var3, var9[0], var9[1], var2[var12], var9[2]});
      if (var11 != null && fMShnUKVEK.compareAndSet(false, true)) {
         var11.explain(var9[0], var9[1], var2[var12], var9[2]);
      }

      if (this.fSPNBWTjHv.incrementAndGet() >= 2L && fpcFYubMOR.add(this.fZdRTiBBLj)) {
         this.fVpgolnApB = true;
         this.gpu = null;
         this.fWuFlxxKTZ.clear();
         SGVulkanite.tell("SGVulkanite: GPU generation is incompatible with this driver and was turned off.");
         Minecraft.m_91087_().execute(SGVulkanite::rebuild);
      }

      return false;
   }

   public CgTRNVKFMm groundOnly() {
      final CdsZevemoJ var1 = new CdsZevemoJ(false, false, false, false);
      return new CgTRNVKFMm() {
         @Override
         public String name() {
            return "SGVulkanite ground";
         }

         @Override
         public boolean generate(CwXxShgCBY var1x, CtsZTmlPsa var2, Cikeqxiaas var3) {
            CtoLeuhcCk.NiJqZggpyg var4 = CtoLeuhcCk.this.fYqVAWGzxt.get();
            var4.out = var1x;
            var4.models = var2;
            var4.biomes = var3;
            var4.minY = CtoLeuhcCk.this.terrain.minY();
            var4.skyLit = CtoLeuhcCk.this.terrain.mLxnpRSkaf();

            try {
               return CtoLeuhcCk.this.terrain.mJQKBNuDKC(var1x.flTmwsbifn, var1x.fqTsxLUCjG, 32 * var1x.fJYJIUJYPe, var1x.fJYJIUJYPe, var1, var4, null, null);
            } finally {
               var4.out = null;
            }
         }
      };
   }

   public String[] biomeGrid(final int var1, final int var2, final int var3) {
      final String[] var4 = new String[1024];
      this.terrain.mJQKBNuDKC(var1, var2, 32 * var3, var3, this.settings, new COGRzFzblz.NZKBScwbjs() {
         @Override
         public boolean wantsChunk(int var1x, int var2x) {
            return true;
         }

         @Override
         public void column(int var1x, int var2x, int var3x, CbtZMaEVcB var4x) {
            int var5 = (var2x - var2) / var3 * 32 + (var1x - var1) / var3;
            if (var5 >= 0 && var5 < var4.length && var4x.count() > 0) {
               var4[var5] = var4x.mRrcQXCDOe(var4x.count() - 1).m_203543_().map(var0 -> var0.m_135782_().m_135815_()).orElse("?");
            }
         }

         @Override
         public void chunkFinished(int var1x, int var2x) {
         }
      }, null, null);
      return var4;
   }

   public String treeAudit(int var1, int var2, int var3) {
      CepSnOtSjj var4 = this.gpu;
      if (var4 == null) {
         return "no gpu";
      }

      CepSnOtSjj.NlcUyqCFmX var5 = var4.request(var1, var2, var3);
      var4.pump();
      int[] var6 = var5.await(5000L);
      if (var6 == null) {
         return "gpu timed out";
      }

      Holder[] var7 = var5.biomes();
      Object[][] var8 = this.mEwPBJgEAd(var1, var2, var3, var6, var7);
      Object[][] var9 = this.mEwPBJgEAd(var1, var2, var3, null, null);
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
               .mJQKBNuDKC(
                  var9,
                  var10,
                  var6,
                  var3,
                  this.settings,
                  new COGRzFzblz.NZKBScwbjs() {
                     @Override
                     public boolean wantsChunk(int var1x, int var2x) {
                        return true;
                     }

                     @Override
                     public void column(int var1x, int var2x, int var3x, CbtZMaEVcB var4x) {
                        if (var1x >= var1 && var2x >= var2 && var1x < var1 + var4 && var2x < var2 + var4) {
                           int var5x = -1;

                           for (int var6x = var4x.count() - 1; var6x >= 0; var6x--) {
                              if (var4x.state(var6x).m_60815_()
                                 && !var4x.state(var6x).m_204336_(BlockTags.f_13035_)
                                 && !var4x.state(var6x).m_60713_(Blocks.f_50125_)) {
                                 var5x = var6x;
                                 break;
                              }
                           }

                           if (var5x >= 0
                              && var4x.state(var5x).m_60713_(Blocks.f_50440_)
                              && var4x.mRrcQXCDOe(var5x).m_203543_().map(var1xxx -> var1xxx.m_135782_().m_135815_().equals(var5)).orElse(false)) {
                              var8[0]++;
                              if (var5x + 1 < var4x.count() && var4x.maXKElgpKA(var5x + 1) == var4x.top(var5x)) {
                                 BlockState var7x = var4x.state(var5x + 1);
                                 if (!var7x.m_60795_() && !var7x.m_204336_(BlockTags.f_13035_) && !var7x.m_204336_(BlockTags.f_13106_)) {
                                    var8[1]++;
                                    var7.merge(BuiltInRegistries.f_256975_.m_7981_(var7x.m_60734_()).m_135815_(), 1, Integer::sum);
                                 }
                              }
                           }
                        }
                     }

                     @Override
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
            this.terrain.myupLjEYBB(var7, var8, 32, 1, this.settings, new COGRzFzblz.NZKBScwbjs() {
               @Override
               public boolean wantsChunk(int var1x, int var2x) {
                  return true;
               }

               @Override
               public void column(int var1x, int var2x, int var3x, CbtZMaEVcB var4x) {
                  if (var1x >= var1 && var2x >= var2 && var1x < var1 + var3 && var2x < var2 + var3) {
                     int var5x = 0;

                     for (int var6x = var4x.count() - 1; var6x >= 0; var6x--) {
                        BlockState var7x = var4x.state(var6x);
                        boolean var8x = BuiltInRegistries.f_256975_.m_7981_(var7x.m_60734_()).m_135815_().equals(var4);
                        if (var8x) {
                           var5x += var4x.top(var6x) - var4x.maXKElgpKA(var6x);
                        } else if (var7x.m_280555_() && !var7x.m_204336_(BlockTags.f_13035_) && !var7x.m_204336_(BlockTags.f_13106_)) {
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

               @Override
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
            this.terrain.myupLjEYBB(var5, var6, 32, 1, this.settings, new COGRzFzblz.NZKBScwbjs() {
               @Override
               public boolean wantsChunk(int var1, int var2x) {
                  return true;
               }

               @Override
               public void column(int var1, int var2x, int var3x, CbtZMaEVcB var4x) {
                  long var5x = var4[0] * 31L + var1 * 73856093L + var2x * 19349663L;

                  for (int var7 = 0; var7 < var4x.count(); var7++) {
                     var5x = var5x * 31L + var4x.maXKElgpKA(var7);
                     var5x = var5x * 31L + var4x.top(var7);
                     var5x = var5x * 31L + var4x.state(var7).toString().hashCode();
                  }

                  var4[0] = var5x;
               }

               @Override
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
            Object[][] var8 = this.mEwPBJgEAd(var6, var7, 1, null, null);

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
            Object[][] var13 = this.mEwPBJgEAd(var11, var12, 1, null, null);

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
            for (Object[] var17 : this.mEwPBJgEAd(var12, var13, var3, null, null)) {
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
      CepSnOtSjj var13 = this.gpu;

      for (int var14 = 0; var14 < 2; var14++) {
         if (var14 == 1 && (var13 == null || var4 < fpchxwTjdB && !this.terrain.mwxPouRLFG() || !this.terrain.mckNorYpiT(var4))) {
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
                  CepSnOtSjj.NlcUyqCFmX var21 = var13.request(var17, var18, var4);
                  var13.pump();
                  var19 = var21.await(5000L);
                  var20 = var21.biomes();
                  if (var19 == null) {
                     continue;
                  }
               }

               this.terrain
                  .mJQKBNuDKC(
                     var17,
                     var18,
                     var5,
                     var4,
                     this.settings,
                     new COGRzFzblz.NZKBScwbjs() {
                        @Override
                        public boolean wantsChunk(int var1, int var2x) {
                           return true;
                        }

                        @Override
                        public void column(int var1, int var2x, int var3x, CbtZMaEVcB var4x) {
                           int var5x = (var2x - var7) / var4 * var8 + (var1 - var6) / var4;

                           for (int var6x = var4x.count() - 1; var6x >= 0; var6x--) {
                              BlockState var7x = var4x.state(var6x);
                              if (!var7x.m_60795_() && var7x.m_280296_() && !var7x.m_204336_(BlockTags.f_13035_)) {
                                 var15[var5x] = var4x.top(var6x) + CtoLeuhcCk.this.terrain.minY();
                                 StringBuilder var8x = new StringBuilder();

                                 for (int var9x = var6x; var9x >= 0 && var9x >= var6x - 3; var9x--) {
                                    var8x.append(' ')
                                       .append(BuiltInRegistries.f_256975_.m_7981_(var4x.state(var9x).m_60734_()).m_135815_())
                                       .append('[')
                                       .append(var4x.maXKElgpKA(var9x) + CtoLeuhcCk.this.terrain.minY())
                                       .append(',')
                                       .append(var4x.top(var9x) + CtoLeuhcCk.this.terrain.minY())
                                       .append(')');
                                 }

                                 var16[var5x] = var8x.toString();
                                 return;
                              }
                           }
                        }

                        @Override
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
               .mJQKBNuDKC(
                  var11,
                  var12,
                  var5,
                  var4,
                  this.settings,
                  new COGRzFzblz.NZKBScwbjs() {
                     @Override
                     public boolean wantsChunk(int var1, int var2x) {
                        return true;
                     }

                     @Override
                     public void column(int var1, int var2x, int var3x, CbtZMaEVcB var4x) {
                        boolean var5x = false;

                        for (int var6x = var4x.count() - 1; var6x >= 0; var6x--) {
                           BlockState var7x = var4x.state(var6x);
                           if (!var7x.m_60795_()) {
                              if (!var7x.m_204336_(BlockTags.f_13035_)) {
                                 if (var7x.m_204336_(BlockTags.f_13106_)) {
                                    String var8x = BuiltInRegistries.f_256975_.m_7981_(var7x.m_60734_()).m_135815_()
                                       + " in "
                                       + var4x.mRrcQXCDOe(var6x).m_203543_().map(var0 -> var0.m_135782_().m_135815_()).orElse("?");
                                    var9.merge(var8x, 1, Integer::sum);
                                    if (!var5x && var4x.top(var6x) - var4x.maXKElgpKA(var6x) >= 6) {
                                       var8.merge(var8x, 1, Integer::sum);
                                       if (var10.size() < 12) {
                                          StringBuilder var9x = new StringBuilder("\n  " + var1 + " " + var2x + ":");

                                          for (int var10x = var6x; var10x >= 0 && var10x >= var6x - 3; var10x--) {
                                             var9x.append(' ')
                                                .append(BuiltInRegistries.f_256975_.m_7981_(var4x.state(var10x).m_60734_()).m_135815_())
                                                .append('[')
                                                .append(var4x.maXKElgpKA(var10x) + CtoLeuhcCk.this.terrain.minY())
                                                .append(',')
                                                .append(var4x.top(var10x) + CtoLeuhcCk.this.terrain.minY())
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

                     @Override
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
            this.terrain
               .mJQKBNuDKC(
                  var11,
                  var12,
                  var4,
                  var3,
                  this.settings,
                  new COGRzFzblz.NZKBScwbjs() {
                     @Override
                     public boolean wantsChunk(int var1, int var2x) {
                        return true;
                     }

                     @Override
                     public void column(int var1, int var2x, int var3x, CbtZMaEVcB var4x) {
                        for (int var5x = var4x.count() - 1; var5x >= 0; var5x--) {
                           if (!var4x.state(var5x).m_60795_()) {
                              var10[(var2x - var7) / var3 * var8 + (var1 - var6) / var3] = BuiltInRegistries.f_256975_
                                 .m_7981_(var4x.state(var5x).m_60734_())
                                 .m_135815_();
                              return;
                           }
                        }
                     }

                     @Override
                     public void chunkFinished(int var1, int var2x) {
                     }
                  },
                  null,
                  null
               );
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
         .mJQKBNuDKC(
            var4,
            var5,
            32,
            1,
            this.settings,
            new COGRzFzblz.NZKBScwbjs() {
               @Override
               public boolean wantsChunk(int var1x, int var2x) {
                  return true;
               }

               @Override
               public void column(int var1x, int var2x, int var3x, CbtZMaEVcB var4x) {
                  if (var1x == var1 && var2x == var2) {
                     for (int var5x = var4x.count() - 1; var5x >= 0 && var5x >= var4x.count() - 4; var5x--) {
                        var3.append(' ')
                           .append(BuiltInRegistries.f_256975_.m_7981_(var4x.state(var5x).m_60734_()).m_135815_())
                           .append('[')
                           .append(var4x.maXKElgpKA(var5x) + CtoLeuhcCk.this.terrain.minY())
                           .append(',')
                           .append(var4x.top(var5x) + CtoLeuhcCk.this.terrain.minY())
                           .append(')');
                     }
                  }
               }

               @Override
               public void chunkFinished(int var1x, int var2x) {
               }
            },
            null,
            null
         );
      return var3.toString();
   }

   public String plantAudit(int var1, int var2, int var3) {
      int var4 = 32 * var3;
      int var5 = Math.floorDiv(var1, var4) * var4;
      int var6 = Math.floorDiv(var2, var4) * var4;
      StringBuilder var7 = new StringBuilder("stride " + var3);
      CepSnOtSjj var8 = this.gpu;

      for (int var9 = 0; var9 < 2; var9++) {
         int[] var10 = null;
         Holder[] var11 = null;
         if (var9 == 1) {
            if (var8 == null || var3 < fpchxwTjdB && !this.terrain.mwxPouRLFG() || !this.terrain.mckNorYpiT(var3)) {
               continue;
            }

            CepSnOtSjj.NlcUyqCFmX var12 = var8.request(var5, var6, var3);
            var8.pump();
            var10 = var12.await(5000L);
            var11 = var12.biomes();
         }

         final TreeMap var13 = new TreeMap();
         this.terrain.mJQKBNuDKC(var5, var6, var4, var3, this.settings, new COGRzFzblz.NZKBScwbjs() {
            @Override
            public boolean wantsChunk(int var1, int var2x) {
               return true;
            }

            @Override
            public void column(int var1, int var2x, int var3x, CbtZMaEVcB var4x) {
               for (int var5x = 0; var5x < var4x.count(); var5x++) {
                  BlockState var6x = var4x.state(var5x);
                  if (var6x.m_60713_(Blocks.f_50440_)) {
                     var13.merge("(grass_block)", 1, Integer::sum);
                  }

                  if (!var6x.m_60795_() && !var6x.m_60815_() && var6x.m_60819_().m_76178_() && !var6x.m_204336_(BlockTags.f_13035_)) {
                     var13.merge(BuiltInRegistries.f_256975_.m_7981_(var6x.m_60734_()).m_135815_(), 1, Integer::sum);
                  }
               }
            }

            @Override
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
            this.terrain.mJQKBNuDKC(var8, var9, var5, var3, this.settings, new COGRzFzblz.NZKBScwbjs() {
               @Override
               public boolean wantsChunk(int var1, int var2x) {
                  return true;
               }

               @Override
               public void column(int var1, int var2x, int var3x, CbtZMaEVcB var4x) {
                  boolean var5x = false;

                  for (int var6x = 0; var6x < var4x.count(); var6x++) {
                     var5x |= var4x.mRrcQXCDOe(var6x).m_203543_().map(var1x -> var1x.m_135782_().m_135815_().equals(var4)).orElse(false);
                  }

                  if (var5x) {
                     var10[0]++;

                     for (int var8x = 0; var8x < var4x.count(); var8x++) {
                        BlockState var7x = var4x.state(var8x);
                        if (var7x.m_204336_(BlockTags.f_13035_) || var7x.m_204336_(BlockTags.f_13106_)) {
                           var6.merge(BuiltInRegistries.f_256975_.m_7981_(var7x.m_60734_()).m_135815_(), 1, Integer::sum);
                        }
                     }
                  }
               }

               @Override
               public void chunkFinished(int var1, int var2x) {
               }
            }, null, null);
            var7 += var10[0];
         }
      }

      return "stride " + var3 + " " + var4 + " columns " + var7 + ": " + var6;
   }

   private Object[][] mEwPBJgEAd(final int var1, final int var2, final int var3, int[] var4, Holder<Biome>[] var5) {
      final Object[][] var6 = new Object[1024][];
      this.terrain.mJQKBNuDKC(var1, var2, 32 * var3, var3, this.settings, new COGRzFzblz.NZKBScwbjs() {
         @Override
         public boolean wantsChunk(int var1x, int var2x) {
            return true;
         }

         @Override
         public void column(int var1x, int var2x, int var3x, CbtZMaEVcB var4x) {
            int var5x = (var2x - var2) / var3 * 32 + (var1x - var1) / var3;
            if (var5x >= 0 && var5x < 1024) {
               boolean var6x = false;
               boolean var7 = false;
               String var8 = null;
               int var9 = Integer.MIN_VALUE;
               Object var10 = null;

               for (int var11 = 0; var11 < var4x.count(); var11++) {
                  BlockState var12 = var4x.state(var11);
                  if (var12.m_204336_(BlockTags.f_13035_) || var12.m_204336_(BlockTags.f_13106_)) {
                     var6x = true;
                     if (var12.m_204336_(BlockTags.f_13106_) && var4x.maXKElgpKA(var11) == var9 && var4x.top(var11) - var4x.maXKElgpKA(var11) >= 2) {
                        var7 = true;
                        var8 = BuiltInRegistries.f_256975_.m_7981_(var12.m_60734_()).m_135815_();
                     }
                  } else if (var12.m_60815_()) {
                     var9 = var4x.top(var11);
                     var10 = var4x.mRrcQXCDOe(var11).m_203543_().map(var0 -> var0.m_135782_().m_135815_()).orElse("?");
                  }
               }

               var6[var5x] = new Object[]{var6x, var10, var9, var7, var8};
            }
         }

         @Override
         public void chunkFinished(int var1x, int var2x) {
         }
      }, var4, var5);
      return var6;
   }

   @Override
   public void close() {
      CepSnOtSjj var1 = this.gpu;
      if (var1 == null && this.gpuStart != null) {
         this.gpuStart.thenAccept(var0 -> {
            if (var0 != null) {
               CPvxafAVlw.mMzjYIHQUY(var0::close);
            }
         });
      } else if (var1 != null) {
         var1.close();
      }

      this.fWuFlxxKTZ.clear();
   }

   static {
      TerraForgedCompat.register();
   }

   private static final class NiJqZggpyg implements COGRzFzblz.NZKBScwbjs {
      CwXxShgCBY out;
      CtsZTmlPsa models;
      Cikeqxiaas biomes;
      int minY;
      boolean skyLit = true;
      private final Object[] ftBKDqqBqO = new Object[2048];
      private final int[] fpmXRBaWOf = new int[2048];
      private final Object[] fqvXPrXxUg = new Object[64];
      private final int[] biomeIds = new int[64];
      private CtsZTmlPsa fNdYKXfgdQ;
      private Cikeqxiaas feChJfoZDt;
      private int worldX;
      private int worldZ;

      private int mYcgpIXsau(BlockState var1) {
         int var2 = System.identityHashCode(var1) & 2047;
         if (this.ftBKDqqBqO[var2] != var1) {
            this.fpmXRBaWOf[var2] = this.models.idFor(var1);
            this.ftBKDqqBqO[var2] = var1;
         }

         return this.fpmXRBaWOf[var2];
      }

      private int mBifnQUToQ(Holder<Biome> var1) {
         int var2 = System.identityHashCode(var1) & 63;
         if (this.fqvXPrXxUg[var2] != var1) {
            this.biomeIds[var2] = this.biomes.mxDiFndUXe(var1);
            this.fqvXPrXxUg[var2] = var1;
         }

         int var3 = this.biomeIds[var2];
         return this.biomes.mfutIYgmOA(var1, var3, this.worldX, this.worldZ);
      }

      @Override
      public boolean wantsChunk(int var1, int var2) {
         return true;
      }

      @Override
      public void column(int var1, int var2, int var3, CbtZMaEVcB var4) {
         int var5 = this.out.mWSzykpBsJ(var1, var2);
         if (var5 >= 0 && !this.out.mVtdYfdCBB(var5)) {
            this.worldX = var1;
            this.worldZ = var2;
            if (this.fNdYKXfgdQ != this.models || this.feChJfoZDt != this.biomes) {
               Arrays.fill(this.ftBKDqqBqO, null);
               Arrays.fill(this.fqvXPrXxUg, null);
               this.fNdYKXfgdQ = this.models;
               this.feChJfoZDt = this.biomes;
            }

            int var6 = -1;

            for (int var7 = var4.count() - 1; var7 >= 0 && var6 < 0; var7--) {
               if (this.mYcgpIXsau(var4.state(var7)) != 0) {
                  var6 = var7;
               }
            }

            int var13 = 0;

            for (int var8 = var4.count(); var13 < var8; var13++) {
               int var9 = this.mYcgpIXsau(var4.state(var13));
               int var10 = var4.mbifFCStvl(var13);
               if (var9 != 0) {
                  this.out
                     .mUCswTbKRc(
                        var5,
                        this.minY + var4.maXKElgpKA(var13),
                        this.minY + var4.top(var13),
                        var9,
                        this.mBifnQUToQ(var4.mRrcQXCDOe(var13)),
                        this.models.containsWater(var9) ? this.out.mQqbnJuyTo(var10) : var10
                     );
               } else if (var10 != 15) {
                  boolean var11 = var13 > 0 && var4.top(var13 - 1) == var4.maXKElgpKA(var13) && this.mYcgpIXsau(var4.state(var13 - 1)) != 0;
                  boolean var12 = var13 < var6;
                  this.out
                     .moQxUizJww(
                        var5,
                        this.minY + var4.maXKElgpKA(var13),
                        this.minY + var4.top(var13),
                        this.mBifnQUToQ(var4.mRrcQXCDOe(var13)),
                        var10,
                        var11,
                        var12,
                        this.skyLit
                     );
               }
            }
         }
      }

      @Override
      public void chunkFinished(int var1, int var2) {
      }
   }

   private final class NiZmxgBOSV implements CwXxShgCBY.NgqLQWnaAS {
      CwXxShgCBY.@Nullable NgqLQWnaAS real;
      int originX;
      int originZ;
      int width;
      CtoLeuhcCk.NiJqZggpyg sink;
      int lastX;
      int lastZ;
      private int[] fEaoKYRiLL = new int[256];
      private int fALNzEyORa;
      private BlockState[] blocks = new BlockState[0];
      private byte[] fUDNXXCzgh = new byte[0];

      @Override
      public int runsInto(int var1, int var2, int[] var3) {
         if (this.real != null) {
            int var4 = this.real.runsInto(var1, var2, var3);
            if (var4 >= 0) {
               return var4;
            }
         }

         if (var1 != this.lastX || var2 != this.lastZ) {
            this.fALNzEyORa = this.mjVRGcLUyn(var1, var2);
            this.lastX = var1;
            this.lastZ = var2;
         }

         if (this.fALNzEyORa >= 0 && this.fALNzEyORa <= var3.length) {
            System.arraycopy(this.fEaoKYRiLL, 0, var3, 0, this.fALNzEyORa);
            return this.fALNzEyORa;
         } else {
            return this.fALNzEyORa;
         }
      }

      private int mjVRGcLUyn(int var1, int var2) {
         COGRzFzblz var3 = CtoLeuhcCk.this.terrain;
         int var4 = var3.mMAjtVdJKs();
         int var5 = Math.max(this.originX, Math.min(this.originX + this.width - 1, var1));
         int var6 = Math.max(this.originZ, Math.min(this.originZ + this.width - 1, var2));
         if (var4 != 0 && (var5 != var1 || var6 != var2)) {
            if (this.blocks.length < var4) {
               this.blocks = new BlockState[var4];
               this.fUDNXXCzgh = new byte[var4];
            }

            if (!var3.mfazycAxnM(var1, var2, var5, var6, this.blocks, this.fUDNXXCzgh)) {
               return -1;
            }

            int var7 = var3.minY();
            int var8 = 0;
            int var9 = 0;

            while (var9 < var4) {
               int var10 = this.blocks[var9] == null ? 0 : this.sink.mYcgpIXsau(this.blocks[var9]);
               int var11 = this.fUDNXXCzgh[var9] & 255;
               int var12 = var9 + 1;

               while (
                  var12 < var4
                     && (this.blocks[var12] == null ? 0 : this.sink.mYcgpIXsau(this.blocks[var12])) == var10
                     && (this.fUDNXXCzgh[var12] & 255) == var11
               ) {
                  var12++;
               }

               if (var8 + 4 > this.fEaoKYRiLL.length) {
                  this.fEaoKYRiLL = Arrays.copyOf(this.fEaoKYRiLL, this.fEaoKYRiLL.length * 2);
               }

               this.fEaoKYRiLL[var8++] = var7 + var9;
               this.fEaoKYRiLL[var8++] = var7 + var12;
               this.fEaoKYRiLL[var8++] = var10;
               this.fEaoKYRiLL[var8++] = var11;
               var9 = var12;
            }

            return var8;
         } else {
            return -1;
         }
      }
   }
}
