package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.longs.Long2IntFunction;
import it.unimi.dsi.fastutil.longs.Long2IntMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import java.util.Arrays;
import java.util.Set;
import java.util.SplittableRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p548468a6.CZJsdmWYOi;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.BiomeManager.NoiseBiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.Aquifer.FluidPicker;
import net.minecraft.world.level.levelgen.DensityFunctions.BeardifierMarker;
import net.minecraft.world.level.levelgen.DensityFunctions.BeardifierOrMarker;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.blending.Blender;
import org.jspecify.annotations.Nullable;

public final class CNtpPwYxDV implements CUsQkopXAk.NOYJpvYbma {
   private final NoiseBasedChunkGenerator generator;
   private final NoiseGeneratorSettings settings;
   private final RandomState fiAcGMmjnt;
   private final LevelHeightAccessor fQhCUcozua;
   private final Registry<Biome> fmbaftReKX;
   private final FluidPicker fuHtXxnwFi;
   private final long fCVKOMXPCe;
   private final Registry<Biome> biomes;
   private final WorldGenerationContext fJBBiekDBo;
   private final CnYSdEHGUl fumogimNuc;
   private final int fWVYBCRLgc;
   private final int fRbfXMhXbs;
   private final int fVDdDhCrfw;
   private final int fXortcvQrO;
   private volatile boolean feTUZBvuiu;
   private final ThreadLocal<CNtpPwYxDV.NUjwdveXGT> fdTrnjttri = ThreadLocal.withInitial(() -> new CNtpPwYxDV.NUjwdveXGT(this.fCVKOMXPCe));
   private static final boolean fPWKNhksJB = !"false".equals(System.getProperty("seedgen.exactsharedsurface"));
   private final CNtpPwYxDV.NzcmWUfgBx fBxukjZjKb = new CNtpPwYxDV.NzcmWUfgBx();
   public static final ThreadLocal<Long2IntMap> NOISE_SURFACE = new ThreadLocal<>();
   private static final boolean fxXyflZxNe = !"false".equals(System.getProperty("seedgen.exactbiomecap"));
   private static final int ffchUORNfu = 64;
   private final Object fomgnIugQO = new Object();
   private final Long2ObjectLinkedOpenHashMap<CNtpPwYxDV.NQeiKiyTjR> fgiJzdxESW = new Long2ObjectLinkedOpenHashMap();
   private static final int fRYYjFhpTJ = Integer.getInteger("seedgen.exactbiomes", 2048);
   private static final boolean fpOTYuRwOk = !"false".equals(System.getProperty("seedgen.exactfastclimate"));
   private @Nullable Supplier<Sampler> fastClimate;
   private long seed;
   private volatile int fzdRWMgBPq;
   private final AtomicInteger fHyBJGYHSz = new AtomicInteger();
   private static final int fjtqJCGPDe = 16;

   private CNtpPwYxDV(NoiseBasedChunkGenerator var1, CnXxypmTFe.NkTivPtgyD var2, CnYSdEHGUl var3) {
      this.generator = var1;
      this.settings = (NoiseGeneratorSettings)var1.m_224341_().m_203334_();
      this.fiAcGMmjnt = var2.randomState();
      this.fQhCUcozua = (LevelHeightAccessor)(var2.level() != null ? var2.level() : LevelHeightAccessor.m_186487_(var2.minY(), var2.height()));
      this.fmbaftReKX = var2.registries().m_175515_(Registries.f_256952_);
      this.fuHtXxnwFi = (FluidPicker)var1.f_188607_.get();
      BiomeSource var4 = var1.m_62218_();
      Sampler var5 = this.fiAcGMmjnt.m_224579_();
      this.fCVKOMXPCe = BiomeManager.m_47877_(var2.seed());
      this.biomes = var2.registries().m_175515_(Registries.f_256952_);
      this.fJBBiekDBo = new WorldGenerationContext(var1, this.fQhCUcozua);
      this.fumogimNuc = var3;
      NoiseSettings var6 = this.settings.f_64439_().m_224530_(this.fQhCUcozua);
      this.fWVYBCRLgc = Math.floorDiv(var6.f_158688_(), var6.m_189212_());
      this.fRbfXMhXbs = Math.floorDiv(var6.f_64508_(), var6.m_189212_());
      this.fVDdDhCrfw = QuartPos.m_175400_(this.fQhCUcozua.m_141937_());
      this.fXortcvQrO = QuartPos.m_175400_(this.fQhCUcozua.m_141928_());
   }

   private NoiseChunk mhNqnHvVvn(ProtoChunk var1, Beardifier var2) {
      return var1.m_223012_(
         var2x -> {
            if (fPWKNhksJB) {
               NOISE_SURFACE.set(this.fBxukjZjKb);
            }

            NoiseChunk var3;
            try {
               var3 = NoiseChunk.m_224352_(
                  var2x,
                  this.fiAcGMmjnt,
                  (BeardifierOrMarker)(var2 != null ? var2 : BeardifierMarker.INSTANCE),
                  this.settings,
                  this.fuHtXxnwFi,
                  Blender.m_190153_()
               );
            } finally {
               NOISE_SURFACE.remove();
            }

            if (fPWKNhksJB) {
               var3.f_198238_ = this.fBxukjZjKb;
            }

            return var3;
         }
      );
   }

   private CNtpPwYxDV.NQeiKiyTjR kept(long var1) {
      synchronized (this.fomgnIugQO) {
         return (CNtpPwYxDV.NQeiKiyTjR)this.fgiJzdxESW.getAndMoveToLast(var1);
      }
   }

   private void mDHhyIAsNb(long var1, CNtpPwYxDV.NQeiKiyTjR var3) {
      synchronized (this.fomgnIugQO) {
         CNtpPwYxDV.NQeiKiyTjR var5 = (CNtpPwYxDV.NQeiKiyTjR)this.fgiJzdxESW.get(var1);
         if (var5 == null || var5.layers < var3.layers) {
            this.fgiJzdxESW.putAndMoveToLast(var1, var3);

            while (this.fgiJzdxESW.size() > fRYYjFhpTJ) {
               this.fgiJzdxESW.removeFirst();
            }
         }
      }
   }

   private CNtpPwYxDV.NQeiKiyTjR biomes(int var1, int var2, @Nullable ProtoChunk var3, @Nullable NoiseChunk var4, int var5, boolean var6) {
      int var7 = fxXyflZxNe ? Math.max(1, Math.min(this.fXortcvQrO, var5)) : this.fXortcvQrO;
      long var8 = ChunkPos.m_45589_(var1, var2);
      int var10 = var1 << 2;
      int var11 = var2 << 2;
      CNtpPwYxDV.NQeiKiyTjR var12 = this.kept(var8);
      if (var12 == null || var12.layers < var7) {
         BiomeSource var13 = this.generator.m_62218_();
         Sampler var14 = this.fast();
         if (var14 == null && var4 == null) {
            var3 = new ProtoChunk(new ChunkPos(var1, var2), UpgradeData.f_63320_, this.fQhCUcozua, this.fmbaftReKX, null);
            var4 = this.mhNqnHvVvn(var3, null);
         }

         Sampler var15 = var14 != null ? var14 : var4.m_224359_(this.fiAcGMmjnt.m_224578_(), this.settings.f_224370_());
         int var16 = var12 == null ? 0 : var12.layers;
         var7 = Math.min(this.fXortcvQrO, Math.max(var7, var16 + 4));
         Holder[] var17 = new Holder[var7 << 4];
         if (var12 != null) {
            System.arraycopy(var12.at, 0, var17, 0, var16 << 4);
         }

         for (int var18 = 0; var18 < 16; var18++) {
            for (int var19 = var16; var19 < var7; var19++) {
               var17[var19 << 4 | var18] = var13.m_203407_(var10 + (var18 & 3), this.fVDdDhCrfw + var19, var11 + (var18 >> 2), var15);
            }
         }

         if (var14 != null && this.fHyBJGYHSz.getAndIncrement() < 16) {
            ProtoChunk var27 = var3 != null ? var3 : new ProtoChunk(new ChunkPos(var1, var2), UpgradeData.f_63320_, this.fQhCUcozua, this.fmbaftReKX, null);
            Sampler var28 = (var4 != null ? var4 : this.mhNqnHvVvn(var27, null)).m_224359_(this.fiAcGMmjnt.m_224578_(), this.settings.f_224370_());
            SplittableRandom var20 = new SplittableRandom(var8);

            for (int var21 = 0; var21 < 32; var21++) {
               int var22 = var20.nextInt(16);
               int var23 = var16 + var20.nextInt(var7 - var16);
               Holder var24 = var13.m_203407_(var10 + (var22 & 3), this.fVDdDhCrfw + var23, var11 + (var22 >> 2), var28);
               if (!var24.equals(var17[var23 << 4 | var22])) {
                  this.fzdRWMgBPq = -1;
                  SeedGenCore.LOGGER.warn("SGVK D0055 {} {} {}", new Object[]{var10 + (var22 & 3), this.fVDdDhCrfw + var23, var11 + (var22 >> 2)});
                  return this.biomes(var1, var2, var27, var4, var5, var6 && var3 != null);
               }
            }
         }

         var12 = new CNtpPwYxDV.NQeiKiyTjR(var17, var7);
         this.mDHhyIAsNb(var8, var12);
      }

      if (var6) {
         CNtpPwYxDV.NQeiKiyTjR var26 = var12;
         var3.m_183442_((var4x, var5x, var6x, var7x) -> var26.get(var5x - this.fVDdDhCrfw, var6x - var11 << 2 | var4x - var10), this.fiAcGMmjnt.m_224579_());
         var3.m_7150_(ChunkStatus.f_62317_);
      }

      return var12;
   }

   @Override
   public Holder<Biome> noiseBiome(int var1, int var2, int var3) {
      int var4 = var2 - this.fVDdDhCrfw;
      return this.mcXsKCxBmr(var1 >> 2, var3 >> 2, var4 + 1).get(var4, (var3 & 3) << 2 | var1 & 3);
   }

   @Override
   public Set<Holder<Biome>> biomesIn(int var1, int var2) {
      CNtpPwYxDV.NQeiKiyTjR var3 = this.kept(ChunkPos.m_45589_(var1, var2));
      return var3 == null ? null : Set.of(Arrays.stream(var3.at).distinct().toArray(Holder[]::new));
   }

   @Override
   public NoiseBiomeSource cursor() {
      return new NoiseBiomeSource() {
         private final long[] keys = new long[]{Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE};
         private final CNtpPwYxDV.NQeiKiyTjR[] kept = new CNtpPwYxDV.NQeiKiyTjR[4];
         private int fBMKmHgtHI;

         public Holder<Biome> m_203495_(int var1, int var2, int var3) {
            int var4 = var2 - CNtpPwYxDV.this.fVDdDhCrfw;
            long var5 = ChunkPos.m_45589_(var1 >> 2, var3 >> 2);
            CNtpPwYxDV.NQeiKiyTjR var7 = null;

            int var8;
            for (var8 = 0; var8 < 4; var8++) {
               if (this.keys[var8] == var5) {
                  var7 = this.kept[var8];
                  break;
               }
            }

            if (var7 == null || var7.layers < var4 + 1 && var7.layers < CNtpPwYxDV.this.fXortcvQrO) {
               if (var8 == 4) {
                  var8 = this.fBMKmHgtHI;
                  this.fBMKmHgtHI = this.fBMKmHgtHI + 1 & 3;
               }

               var7 = this.kept[var8] = CNtpPwYxDV.this.mcXsKCxBmr(var1 >> 2, var3 >> 2, var4 + 1);
               this.keys[var8] = var5;
            }

            return var7.get(var4, (var3 & 3) << 2 | var1 & 3);
         }
      };
   }

   private CNtpPwYxDV.NQeiKiyTjR mcXsKCxBmr(int var1, int var2, int var3) {
      CNtpPwYxDV.NQeiKiyTjR var4 = this.kept(ChunkPos.m_45589_(var1, var2));
      return var4 == null || var4.layers < var3 && var4.layers < this.fXortcvQrO
         ? this.biomes(var1, var2, null, null, Math.max(var3, var4 == null ? 0 : var4.layers), false)
         : var4;
   }

   public static CUsQkopXAk of(CnXxypmTFe.NkTivPtgyD var0, @Nullable Supplier<Sampler> var1) {
      if (var0 != null && var0.registries() != null && var0.randomState() != null && var0.generator() instanceof NoiseBasedChunkGenerator var2) {
         CnYSdEHGUl var5 = CnYSdEHGUl.mepoaxIyjG(var0);
         CNtpPwYxDV var4 = new CNtpPwYxDV(var2, var0, var5);
         var4.fastClimate = var1;
         var4.seed = var0.seed();
         return CUsQkopXAk.mwFYJfKZim(var0, var4);
      } else {
         return null;
      }
   }

   private @Nullable Sampler fast() {
      if (this.fastClimate != null && fpOTYuRwOk && this.fzdRWMgBPq >= 0) {
         if (this.fzdRWMgBPq == 0) {
            synchronized (this) {
               if (this.fzdRWMgBPq == 0) {
                  boolean var2;
                  try {
                     var2 = CMIvQVsnCI.same(
                        this.fastClimate.get(), CZJsdmWYOi.mfAdaGgOdd(this.fiAcGMmjnt), this.seed, this.fQhCUcozua.m_141937_(), this.fQhCUcozua.m_151558_() - 1
                     );
                  } catch (RuntimeException | LinkageError var5) {
                     var2 = false;
                  }

                  this.fzdRWMgBPq = var2 ? 1 : -1;
                  SeedGenCore.LOGGER.info("SGVK D0056 {}", var2 ? "SeedGen's compiled climate" : "the game's climate");
               }
            }
         }

         return this.fzdRWMgBPq > 0 ? this.fastClimate.get() : null;
      } else {
         return null;
      }
   }

   @Override
   public ProtoChunk make(int var1, int var2) {
      return this.make(var1, var2, null);
   }

   @Override
   public ProtoChunk make(int var1, int var2, Beardifier var3) {
      ProtoChunk var4 = new ProtoChunk(new ChunkPos(var1, var2), UpgradeData.f_63320_, this.fQhCUcozua, this.fmbaftReKX, null);

      try {
         NoiseChunk var5 = this.mhNqnHvVvn(var4, var3);
         if (this.fRbfXMhXbs > 0) {
            this.generator.m_224284_(Blender.m_190153_(), null, this.fiAcGMmjnt, var4, this.fWVYBCRLgc, this.fRbfXMhXbs);
         }

         int var6 = this.settings.f_64444_();

         for (int var7 = 0; var7 < 256; var7++) {
            var6 = Math.max(var6, var4.m_5885_(Types.WORLD_SURFACE_WG, var7 & 15, var7 >> 4));
         }

         int var13 = QuartPos.m_175400_(var6 + 64) - this.fVDdDhCrfw + 2;
         CNtpPwYxDV.NQeiKiyTjR var8 = this.biomes(var1, var2, var4, var5, var13, true);
         CNtpPwYxDV.NQeiKiyTjR[] var9 = new CNtpPwYxDV.NQeiKiyTjR[9];
         var9[4] = var8;
         CNtpPwYxDV.NUjwdveXGT var10 = this.fdTrnjttri.get();
         BiomeManager var11 = var10.of((var5x, var6x, var7x) -> {
            int var8x = (var5x >> 2) - var1;
            int var9x = (var7x >> 2) - var2;
            CNtpPwYxDV.NQeiKiyTjR var10x;
            if (var8x >= -1 && var8x <= 1 && var9x >= -1 && var9x <= 1) {
               int var11x = (var9x + 1) * 3 + var8x + 1;
               var10x = var9[var11x];
               if (var10x == null) {
                  var10x = var9[var11x] = this.mcXsKCxBmr(var5x >> 2, var7x >> 2, var13);
               }
            } else {
               var10x = this.mcXsKCxBmr(var5x >> 2, var7x >> 2, var13);
            }

            return var10x.get(var6x - this.fVDdDhCrfw, (var7x & 3) << 2 | var5x & 3);
         });
         var4.m_7150_(ChunkStatus.f_62318_);
         this.generator.m_224261_(var4, this.fJBBiekDBo, this.fiAcGMmjnt, null, var11, this.biomes, Blender.m_190153_());
         var4.m_7150_(ChunkStatus.f_62319_);
         if (this.fumogimNuc != null) {
            this.fumogimNuc.miwnzsbYbj(var4, var5, var5.m_188817_(), var11::m_204214_);
         }

         var4.m_7150_(ChunkStatus.f_62320_);
      } catch (RuntimeException | LinkageError var12) {
         if (!this.feTUZBvuiu) {
            this.feTUZBvuiu = true;
            SeedGenCore.LOGGER.warn("SGVK D0057 {} {}", new Object[]{var1, var2, var12});
         }
      }

      var4.f_187605_ = null;
      return var4;
   }

   static void emit(
      CbtZMaEVcB var0, BlockState[] var1, int var2, int var3, Holder<Biome> var4, BlockState var5, byte[] var6, int var7, CMlVTAbKUC.NhSOjnmmxT var8, int var9
   ) {
      int var10 = Math.min(var1.length, var3 - var2);
      if (var8 != null) {
         for (CMlVTAbKUC.NPFGPetUSB var14 : var8.spans()) {
            for (int var15 = Math.max(var2, var9 + var14.bottom()); var15 < Math.min(var2 + var10, var9 + var14.top()); var15++) {
               var1[var15 - var2] = var14.state();
            }
         }
      }

      int var17 = var3 - var2;
      int var18 = 0;

      while (var18 < var17) {
         BlockState var19 = var18 < var10 ? var1[var18] : null;
         int var20 = mtgvhlKGEM(var19, var18 < var10 ? var6[var7 + var18] : 15);

         int var21;
         for (var21 = var18 + 1; var21 < var17; var21++) {
            BlockState var16 = var21 < var10 ? var1[var21] : null;
            if (var16 != var19 || mtgvhlKGEM(var16, var21 < var10 ? var6[var7 + var21] : 15) != var20) {
               break;
            }
         }

         var0.mbRjKpuDpv(var18, var21, var19 == null ? var5 : var19, var4, var20 >> 4 & 15, var20 & 15);
         var18 = var21;
      }
   }

   private static int mtgvhlKGEM(BlockState var0, int var1) {
      var1 &= 255;
      if (var0 == null) {
         return var1;
      }

      int var2 = var0.m_60791_();
      return var0.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_) >= 15 ? var2 << 4 : Math.max(var2, var1 >> 4 & 15) << 4 | var1 & 15;
   }

   static int groundTop(BlockState[] var0) {
      for (int var1 = var0.length - 1; var1 >= 0; var1--) {
         BlockState var2 = var0[var1];
         if (var2 != null && (var2.m_280555_() || !var2.m_60819_().m_76178_())) {
            return var1 + 1;
         }
      }

      return Integer.MIN_VALUE;
   }

   private record NQeiKiyTjR(Holder<Biome>[] at, int layers) {
      Holder<Biome> get(int var1, int var2) {
         return this.at[Math.max(0, Math.min(this.layers - 1, var1)) << 4 | var2];
      }
   }

   private static final class NUjwdveXGT implements NoiseBiomeSource {
      private NoiseBiomeSource fbIbsqwdvD;
      private final CzYqXsuMFk fEzYWPVFdf;
      private final BiomeManager fmwDcNwdrh;

      NUjwdveXGT(long var1) {
         this.fEzYWPVFdf = new CzYqXsuMFk(this, var1, true);
         final CzYqXsuMFk var3 = this.fEzYWPVFdf;
         this.fmwDcNwdrh = new BiomeManager(this, var1) {
            public Holder<Biome> m_204214_(BlockPos var1) {
               return var3.getBiome(var1);
            }
         };
      }

      BiomeManager of(NoiseBiomeSource var1) {
         this.fbIbsqwdvD = var1;
         return this.fmwDcNwdrh;
      }

      public Holder<Biome> m_203495_(int var1, int var2, int var3) {
         return this.fbIbsqwdvD.m_203495_(var1, var2, var3);
      }
   }

   private static final class NzcmWUfgBx extends Long2IntOpenHashMap {
      private static final int fRlemuzFBm = 1048576;

      public int computeIfAbsent(long var1, Long2IntFunction var3) {
         synchronized (this) {
            if (this.containsKey(var1)) {
               return this.get(var1);
            }
         }

         int var4 = var3.get(var1);
         synchronized (this) {
            if (this.size() >= 1048576) {
               this.clear();
            }

            this.put(var1, var4);
            return var4;
         }
      }
   }
}
