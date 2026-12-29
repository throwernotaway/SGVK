package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Arrays;
import java.util.Set;
import java.util.SplittableRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.PalettedContainerFactory;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.Aquifer.FluidPicker;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import org.jspecify.annotations.Nullable;

public final class CBWzZmDJWu implements CnCVulQCBb.NCOAFSePgb {
   private final NoiseBasedChunkGenerator generator;
   private final NoiseGeneratorSettings settings;
   private final RandomState fIqRzbzgWL;
   private final LevelHeightAccessor fAQTHyUUIX;
   private final PalettedContainerFactory fMQNAWSjQP;
   private final FluidPicker ftcbSvOdiz;
   private final long fvzXEFSZZB;
   private final Set<Holder<Biome>> fNSMLoiobt;
   private final WorldGenerationContext fHyJFcCPHQ;
   private final CUYnAqPJML fFiTpECBue;
   private final NoiseSettings fKBQeCMFAx;
   private final int fsdEoZIHFX;
   private final int ftNDxyHzrP;
   private volatile boolean failed;
   private final ThreadLocal<CBWzZmDJWu.NFcRXUtuVY> fepIxfMume = ThreadLocal.withInitial(() -> new CBWzZmDJWu.NFcRXUtuVY(this.fvzXEFSZZB));
   private static final boolean fFYcoPFBbi = !"false".equals(System.getProperty("seedgen.possiblehere"));
   private static final boolean fdhyOmqaIX = !"false".equals(System.getProperty("seedgen.exactbiomecap"));
   private static final int fPIErGaZHw = 64;
   private final Object fOzxfzzOvH = new Object();
   private final Long2ObjectLinkedOpenHashMap<CBWzZmDJWu.NkRFPZJRmf> fQGrQGIlMJ = new Long2ObjectLinkedOpenHashMap();
   private static final int fJfpOCFAbD = Integer.getInteger("seedgen.exactbiomes", 2048);
   private static final boolean fgbOZvneoU = !"false".equals(System.getProperty("seedgen.exactfastclimate"));
   private @Nullable Supplier<Sampler> fastClimate;
   private long seed;
   private volatile int fHgqUipXho;
   private final AtomicInteger fJXRbsBTFh = new AtomicInteger();
   private static final int fIQrlFElef = 16;

   private CBWzZmDJWu(NoiseBasedChunkGenerator var1, CnYqTtyctg.NIENYyMsQF var2, CUYnAqPJML var3) {
      this.generator = var1;
      this.settings = (NoiseGeneratorSettings)var1.generatorSettings().value();
      this.fIqRzbzgWL = var2.randomState();
      this.fAQTHyUUIX = (LevelHeightAccessor)(var2.level() != null ? var2.level() : LevelHeightAccessor.create(var2.minY(), var2.height()));
      this.fMQNAWSjQP = PalettedContainerFactory.create(var2.registries());
      this.ftcbSvOdiz = (FluidPicker)var1.globalFluidPicker.get();
      this.fKBQeCMFAx = this.settings.noiseSettings().clampToHeightAccessor(this.fAQTHyUUIX);
      BiomeSource var4 = var1.getBiomeSource();
      Sampler var5 = CwNwAzyQpf.mrkrzahnkA(this.fIqRzbzgWL);
      this.fvzXEFSZZB = BiomeManager.obfuscateSeed(var2.seed());
      this.fNSMLoiobt = var4.possibleBiomes();
      this.fHyJFcCPHQ = new WorldGenerationContext(var1, this.fAQTHyUUIX);
      this.fFiTpECBue = var3;
      this.fsdEoZIHFX = QuartPos.fromBlock(this.fAQTHyUUIX.getMinY());
      this.ftNDxyHzrP = QuartPos.fromBlock(this.fAQTHyUUIX.getHeight());
   }

   private Set<Holder<Biome>> mMnfrrWdzJ(int var1, int var2, CBWzZmDJWu.NkRFPZJRmf[] var3, int var4) {
      ReferenceOpenHashSet var5 = new ReferenceOpenHashSet();

      for (int var6 = 0; var6 < 9; var6++) {
         CBWzZmDJWu.NkRFPZJRmf var7 = var3[var6];
         if (var7 == null) {
            var7 = var3[var6] = this.mDcBvmyVuW(var1 + var6 % 3 - 1, var2 + var6 / 3 - 1, var4);
         }

         int var8 = Math.min(var7.at.length, var7.layers << 4);

         for (int var9 = 0; var9 < var8; var9++) {
            if (var7.at[var9] != null) {
               var5.add(var7.at[var9]);
            }
         }
      }

      return var5;
   }

   private NoiseChunk mFqGkspbAR(ProtoChunk var1, Beardifier var2) {
      ChunkPos var3 = var1.getPos();
      return new NoiseChunk(
         this.fIqRzbzgWL,
         var2,
         this.settings,
         this.ftcbSvOdiz,
         Blender.empty(),
         new DensityVolume(16, this.fKBQeCMFAx.height(), 16, var3.getMinBlockX(), this.fKBQeCMFAx.minY(), var3.getMinBlockZ())
      );
   }

   private CBWzZmDJWu.NkRFPZJRmf kept(long var1) {
      synchronized (this.fOzxfzzOvH) {
         return (CBWzZmDJWu.NkRFPZJRmf)this.fQGrQGIlMJ.getAndMoveToLast(var1);
      }
   }

   private void mazENEJyGj(long var1, CBWzZmDJWu.NkRFPZJRmf var3) {
      synchronized (this.fOzxfzzOvH) {
         CBWzZmDJWu.NkRFPZJRmf var5 = (CBWzZmDJWu.NkRFPZJRmf)this.fQGrQGIlMJ.get(var1);
         if (var5 == null || var5.layers < var3.layers) {
            this.fQGrQGIlMJ.putAndMoveToLast(var1, var3);

            while (this.fQGrQGIlMJ.size() > fJfpOCFAbD) {
               this.fQGrQGIlMJ.removeFirst();
            }
         }
      }
   }

   private CBWzZmDJWu.NkRFPZJRmf biomes(int var1, int var2, @Nullable ProtoChunk var3, int var4, boolean var5) {
      int var6 = fdhyOmqaIX ? Math.max(1, Math.min(this.ftNDxyHzrP, var4)) : this.ftNDxyHzrP;
      long var7 = ChunkPos.pack(var1, var2);
      int var9 = var1 << 2;
      int var10 = var2 << 2;
      CBWzZmDJWu.NkRFPZJRmf var11 = this.kept(var7);
      if (var11 == null || var11.layers < var6) {
         BiomeSource var12 = this.generator.getBiomeSource();
         Sampler var13 = this.fast();
         Sampler var14 = CwNwAzyQpf.mrkrzahnkA(this.fIqRzbzgWL);
         BiomeResolver var15 = var12.createResolver(var13 != null ? var13 : var14);
         int var16 = var11 == null ? 0 : var11.layers;
         var6 = Math.min(this.ftNDxyHzrP, Math.max(var6, var16 + 4));
         Holder[] var17 = new Holder[var6 << 4];
         if (var11 != null) {
            System.arraycopy(var11.at, 0, var17, 0, var16 << 4);
         }

         for (int var18 = 0; var18 < 16; var18++) {
            for (int var19 = var16; var19 < var6; var19++) {
               var17[var19 << 4 | var18] = var15.getNoiseBiome(var9 + (var18 & 3), this.fsdEoZIHFX + var19, var10 + (var18 >> 2));
            }
         }

         if (var13 != null && this.fJXRbsBTFh.getAndIncrement() < 16) {
            BiomeResolver var26 = var12.createResolver(var14);
            SplittableRandom var27 = new SplittableRandom(var7);

            for (int var20 = 0; var20 < 32; var20++) {
               int var21 = var27.nextInt(16);
               int var22 = var16 + var27.nextInt(var6 - var16);
               Holder var23 = var26.getNoiseBiome(var9 + (var21 & 3), this.fsdEoZIHFX + var22, var10 + (var21 >> 2));
               if (!var23.equals(var17[var22 << 4 | var21])) {
                  this.fHgqUipXho = -1;
                  SeedGenCore.LOGGER.warn("SGVK D0056 {} {} {}", new Object[]{var9 + (var21 & 3), this.fsdEoZIHFX + var22, var10 + (var21 >> 2)});
                  return this.biomes(var1, var2, var3, var4, var5 && var3 != null);
               }
            }
         }

         var11 = new CBWzZmDJWu.NkRFPZJRmf(var17, var6);
         this.mazENEJyGj(var7, var11);
      }

      if (var5) {
         CBWzZmDJWu.NkRFPZJRmf var25 = var11;
         var3.fillBiomesFromNoise((var4x, var5x, var6x) -> var25.get(var5x - this.fsdEoZIHFX, var6x - var10 << 2 | var4x - var9));
         var3.setPersistedStatus(ChunkStatus.BIOMES);
      }

      return var11;
   }

   @Override
   public Holder<Biome> noiseBiome(int var1, int var2, int var3) {
      int var4 = var2 - this.fsdEoZIHFX;
      return this.mDcBvmyVuW(var1 >> 2, var3 >> 2, var4 + 1).get(var4, (var3 & 3) << 2 | var1 & 3);
   }

   @Override
   public Set<Holder<Biome>> biomesIn(int var1, int var2) {
      CBWzZmDJWu.NkRFPZJRmf var3 = this.kept(ChunkPos.pack(var1, var2));
      return var3 == null ? null : Set.of(Arrays.stream(var3.at).distinct().toArray(Holder[]::new));
   }

   @Override
   public BiomeResolver cursor() {
      return new BiomeResolver() {
         private final long[] keys = new long[]{Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE};
         private final CBWzZmDJWu.NkRFPZJRmf[] kept = new CBWzZmDJWu.NkRFPZJRmf[4];
         private int fdTXFyXOjP;

         public Holder<Biome> getNoiseBiome(int var1, int var2, int var3) {
            int var4 = var2 - CBWzZmDJWu.this.fsdEoZIHFX;
            long var5 = ChunkPos.pack(var1 >> 2, var3 >> 2);
            CBWzZmDJWu.NkRFPZJRmf var7 = null;

            int var8;
            for (var8 = 0; var8 < 4; var8++) {
               if (this.keys[var8] == var5) {
                  var7 = this.kept[var8];
                  break;
               }
            }

            if (var7 == null || var7.layers < var4 + 1 && var7.layers < CBWzZmDJWu.this.ftNDxyHzrP) {
               if (var8 == 4) {
                  var8 = this.fdTXFyXOjP;
                  this.fdTXFyXOjP = this.fdTXFyXOjP + 1 & 3;
               }

               var7 = this.kept[var8] = CBWzZmDJWu.this.mDcBvmyVuW(var1 >> 2, var3 >> 2, var4 + 1);
               this.keys[var8] = var5;
            }

            return var7.get(var4, (var3 & 3) << 2 | var1 & 3);
         }
      };
   }

   private CBWzZmDJWu.NkRFPZJRmf mDcBvmyVuW(int var1, int var2, int var3) {
      CBWzZmDJWu.NkRFPZJRmf var4 = this.kept(ChunkPos.pack(var1, var2));
      return var4 == null || var4.layers < var3 && var4.layers < this.ftNDxyHzrP
         ? this.biomes(var1, var2, null, Math.max(var3, var4 == null ? 0 : var4.layers), false)
         : var4;
   }

   public static CnCVulQCBb of(CnYqTtyctg.NIENYyMsQF var0, @Nullable Supplier<Sampler> var1) {
      if (var0 != null && var0.registries() != null && var0.randomState() != null && var0.generator() instanceof NoiseBasedChunkGenerator var2) {
         CUYnAqPJML var5 = CUYnAqPJML.mDhsMOtWKI(var0);
         CBWzZmDJWu var4 = new CBWzZmDJWu(var2, var0, var5);
         var4.fastClimate = var1;
         var4.seed = var0.seed();
         return CnCVulQCBb.overworld(var0, var4);
      } else {
         return null;
      }
   }

   private @Nullable Sampler fast() {
      if (this.fastClimate != null && fgbOZvneoU && this.fHgqUipXho >= 0) {
         if (this.fHgqUipXho == 0) {
            synchronized (this) {
               if (this.fHgqUipXho == 0) {
                  boolean var2;
                  try {
                     var2 = CEqftLYeqU.same(
                        this.fastClimate.get(), CwNwAzyQpf.mrkrzahnkA(this.fIqRzbzgWL), this.seed, this.fAQTHyUUIX.getMinY(), this.fAQTHyUUIX.getMaxY()
                     );
                  } catch (RuntimeException | LinkageError var5) {
                     var2 = false;
                  }

                  this.fHgqUipXho = var2 ? 1 : -1;
                  SeedGenCore.LOGGER.info("SGVK D0057 {}", var2 ? "SeedGen's compiled climate" : "the game's climate");
               }
            }
         }

         return this.fHgqUipXho > 0 ? this.fastClimate.get() : null;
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
      ProtoChunk var4 = new ProtoChunk(new ChunkPos(var1, var2), UpgradeData.EMPTY, this.fAQTHyUUIX, this.fMQNAWSjQP, null);

      try {
         NoiseChunk var5 = this.mFqGkspbAR(var4, var3);

         try {
            if (this.fKBQeCMFAx.height() > 0) {
               this.generator.doFill(var5, var4);
            }

            int var6 = this.settings.seaLevel();

            for (int var7 = 0; var7 < 256; var7++) {
               var6 = Math.max(var6, var4.getHeight(Types.WORLD_SURFACE_WG, var7 & 15, var7 >> 4));
            }

            int var15 = QuartPos.fromBlock(var6 + 64) - this.fsdEoZIHFX + 2;
            CBWzZmDJWu.NkRFPZJRmf var8 = this.biomes(var1, var2, var4, var15, true);
            CBWzZmDJWu.NkRFPZJRmf[] var9 = new CBWzZmDJWu.NkRFPZJRmf[9];
            var9[4] = var8;
            CBWzZmDJWu.NFcRXUtuVY var10 = this.fepIxfMume.get();
            BiomeManager var11 = var10.of((var5x, var6x, var7x) -> {
               int var8x = (var5x >> 2) - var1;
               int var9x = (var7x >> 2) - var2;
               CBWzZmDJWu.NkRFPZJRmf var10x;
               if (var8x >= -1 && var8x <= 1 && var9x >= -1 && var9x <= 1) {
                  int var11x = (var9x + 1) * 3 + var8x + 1;
                  var10x = var9[var11x];
                  if (var10x == null) {
                     var10x = var9[var11x] = this.mDcBvmyVuW(var5x >> 2, var7x >> 2, var15);
                  }
               } else {
                  var10x = this.mDcBvmyVuW(var5x >> 2, var7x >> 2, var15);
               }

               return var10x.get(var6x - this.fsdEoZIHFX, (var7x & 3) << 2 | var5x & 3);
            });
            this.fIqRzbzgWL
               .surfaceSystem()
               .buildSurface(
                  this.fIqRzbzgWL,
                  var11,
                  this.fHyJFcCPHQ,
                  var4,
                  var5,
                  (MaterialRule)this.settings.materialRule().value(),
                  fFYcoPFBbi ? this.mMnfrrWdzJ(var1, var2, var9, var15) : this.fNSMLoiobt
               );
            if (this.fFiTpECBue != null) {
               this.fFiTpECBue.mfgjLFsDkN(var4, var5, var11::getBiome);
            }

            var4.setPersistedStatus(ChunkStatus.TERRAIN);
         } catch (Throwable var13) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var5 != null) {
            var5.close();
         }
      } catch (RuntimeException | LinkageError var14) {
         if (!this.failed) {
            this.failed = true;
            SeedGenCore.LOGGER.warn("SGVK D0058 {} {}", new Object[]{var1, var2, var14});
         }
      }

      return var4;
   }

   static void emit(
      CuqBXpKLyW var0, BlockState[] var1, int var2, int var3, Holder<Biome> var4, BlockState var5, byte[] var6, int var7, CmcpKDhWuF.NoMJdZqMJx var8, int var9
   ) {
      int var10 = Math.min(var1.length, var3 - var2);
      if (var8 != null) {
         for (CmcpKDhWuF.NKsQsAJLgZ var14 : var8.spans()) {
            for (int var15 = Math.max(var2, var9 + var14.bottom()); var15 < Math.min(var2 + var10, var9 + var14.top()); var15++) {
               var1[var15 - var2] = var14.state();
            }
         }
      }

      int var17 = var3 - var2;
      int var18 = 0;

      while (var18 < var17) {
         BlockState var19 = var18 < var10 ? var1[var18] : null;
         int var20 = mixMSUdGhg(var19, var18 < var10 ? var6[var7 + var18] : 15);

         int var21;
         for (var21 = var18 + 1; var21 < var17; var21++) {
            BlockState var16 = var21 < var10 ? var1[var21] : null;
            if (var16 != var19 || mixMSUdGhg(var16, var21 < var10 ? var6[var7 + var21] : 15) != var20) {
               break;
            }
         }

         var0.mbpLCfUVPZ(var18, var21, var19 == null ? var5 : var19, var4, var20 >> 4 & 15, var20 & 15);
         var18 = var21;
      }
   }

   private static int mixMSUdGhg(BlockState var0, int var1) {
      var1 &= 255;
      if (var0 == null) {
         return var1;
      }

      int var2 = var0.getLightEmission();
      return var0.getLightDampening() >= 15 ? var2 << 4 : Math.max(var2, var1 >> 4 & 15) << 4 | var1 & 15;
   }

   static int groundTop(BlockState[] var0) {
      for (int var1 = var0.length - 1; var1 >= 0; var1--) {
         BlockState var2 = var0[var1];
         if (var2 != null && (var2.is(BlockTags.BLOCKS_MOTION) || !var2.getFluidState().isEmpty())) {
            return var1 + 1;
         }
      }

      return Integer.MIN_VALUE;
   }

   private static final class NFcRXUtuVY implements BiomeResolver {
      private BiomeResolver fmxSkayVpk;
      private final CVrFKJqXKS frsguYiqNA;
      private final BiomeManager fXgjioMrMB;

      NFcRXUtuVY(long var1) {
         this.frsguYiqNA = new CVrFKJqXKS(this, var1, true);
         final CVrFKJqXKS var3 = this.frsguYiqNA;
         this.fXgjioMrMB = new BiomeManager(this, var1) {
            public Holder<Biome> getBiome(BlockPos var1) {
               return var3.getBiome(var1);
            }
         };
      }

      BiomeManager of(BiomeResolver var1) {
         this.fmxSkayVpk = var1;
         return this.fXgjioMrMB;
      }

      public Holder<Biome> getNoiseBiome(int var1, int var2, int var3) {
         return this.fmxSkayVpk.getNoiseBiome(var1, var2, var3);
      }
   }

   private record NkRFPZJRmf(Holder<Biome>[] at, int layers) {
      Holder<Biome> get(int var1, int var2) {
         return this.at[Math.max(0, Math.min(this.layers - 1, var1)) << 4 | var2];
      }
   }
}
