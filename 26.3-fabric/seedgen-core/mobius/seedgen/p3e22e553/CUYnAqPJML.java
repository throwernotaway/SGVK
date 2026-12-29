package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import mobius.seedgen.p53590c83.CwNwAzyQpf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.Aquifer.FluidPicker;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.densityfunction.DensitySamplerSet;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;

final class CUYnAqPJML {
   static final boolean fHCRExJJUP = !"false".equals(System.getProperty("seedgen.carved"));
   private static final int fUsCGaYEUL = 8;
   static final int frcafdwYug = 40;
   private final NoiseBasedChunkGenerator generator;
   private final NoiseGeneratorSettings settings;
   private final LevelHeightAccessor height;
   private final RandomState fhfsIwhGTY;
   private final WorldGenerationContext fkMTNOiKjz;
   private final long seed;
   private final CUYnAqPJML.NzvhvlHYOs fUGYwNTgdO = new CUYnAqPJML.NzvhvlHYOs(1024);
   private volatile List<Holder<WorldCarver>> fHVZNzRxXL;
   private volatile boolean fevZtxCoXv;
   private final Long2ObjectLinkedOpenHashMap<Holder<Biome>> sources = new Long2ObjectLinkedOpenHashMap();
   private final CUYnAqPJML.NnEPGoRVDJ[] flhYOpHAvQ = new CUYnAqPJML.NnEPGoRVDJ[4096];

   private CUYnAqPJML(NoiseBasedChunkGenerator var1, CnYqTtyctg.NIENYyMsQF var2) {
      this.generator = var1;
      this.settings = (NoiseGeneratorSettings)var1.generatorSettings().value();
      this.height = (LevelHeightAccessor)(var2.level() != null ? var2.level() : LevelHeightAccessor.create(var2.minY(), var2.height()));
      this.fhfsIwhGTY = var2.randomState();
      this.fkMTNOiKjz = new WorldGenerationContext(var1, this.height);
      this.seed = var2.seed();
   }

   static CUYnAqPJML mDhsMOtWKI(CnYqTtyctg.NIENYyMsQF var0) {
      return var0.registries() != null && var0.randomState() != null && var0.generator() instanceof NoiseBasedChunkGenerator var1
         ? new CUYnAqPJML(var1, var0)
         : null;
   }

   int mnBLwjiLXD(int var1, int var2, int var3) {
      int[] var4 = this.mnrHETXeGz(var1, var2);
      if (var4 == null) {
         return var3;
      }

      int var5 = var3;
      int var6 = var3 - 40;

      for (int var7 = var4.length - 2; var7 >= 0 && var5 > var6; var7 -= 2) {
         if (var4[var7] <= var5 && var5 < var4[var7 + 1]) {
            var5 = var4[var7] - 1;
         }
      }

      return Math.max(var5, var6);
   }

   int[] mnrHETXeGz(int var1, int var2) {
      long var3 = (long)(var1 >> 4) << 32 | var2 >> 4 & 4294967295L;
      int[][] var5 = this.fUGYwNTgdO.get(var3);
      if (var5 == null) {
         CarvingMask var6;
         try {
            var6 = this.mAGCcTEtsM(var1 >> 4, var2 >> 4);
         } catch (RuntimeException | LinkageError var11) {
            return null;
         }

         int[][] var7 = new int[256][];
         int[] var8 = new int[256];
         var6.visit((var2x, var3x, var4, var5x) -> {
            int var6x = var3x << 4 | var2x;
            int[] var7x = var7[var6x] == null ? (var7[var6x] = new int[8]) : var7[var6x];
            if (var8[var6x] + 2 > var7x.length) {
               var7x = var7[var6x] = Arrays.copyOf(var7x, var7x.length * 2);
            }

            var7x[var8[var6x]++] = var4;
            var7x[var8[var6x]++] = var5x + 1;
         });
         var5 = new int[256][];

         for (int var9 = 0; var9 < 256; var9++) {
            int[] var10 = var7[var9] == null ? new int[0] : Arrays.copyOf(var7[var9], var8[var9]);
            mfDGoMYIyJ(var10);
            var5[var9] = var10;
         }

         this.fUGYwNTgdO.mNMwOVSsEo(var3, var5);
      }

      return var5[(var2 & 15) << 4 | var1 & 15];
   }

   private static void mfDGoMYIyJ(int[] var0) {
      for (byte var1 = 2; var1 < var0.length; var1 += 2) {
         for (byte var2 = var1; var2 > 0 && var0[var2 - 2] > var0[var2]; var2 -= 2) {
            int var3 = var0[var2 - 2];
            int var4 = var0[var2 - 1];
            var0[var2 - 2] = var0[var2];
            var0[var2 - 1] = var0[var2 + 1];
            var0[var2] = var3;
            var0[var2 + 1] = var4;
         }
      }
   }

   private CarvingMask mAGCcTEtsM(int var1, int var2) {
      int var3 = this.fkMTNOiKjz.getMinGenY() + this.fkMTNOiKjz.getGenDepth() - 1 - 7;
      CarvingMask var4 = new CarvingMask(this.fkMTNOiKjz.getMinGenY() + 1, var3);
      ChunkPos var5 = new ChunkPos(var1, var2);
      WorldgenRandom var6 = new WorldgenRandom(new LegacyRandomSource(0L));

      for (int var7 = -8; var7 <= 8; var7++) {
         for (int var8 = -8; var8 <= 8; var8++) {
            int var9 = var1 + var7;
            int var10 = var2 + var8;
            List var11 = this.mttOLHOHxv();
            Iterable var12 = var11 != null ? var11 : this.generator.getBiomeGenerationSettings(this.mloBFGrDCs(var9, var10)).getCarvers();
            ChunkPos var13 = new ChunkPos(var9, var10);
            int var14 = 0;

            for (Holder var16 : var12) {
               WorldCarver var17 = (WorldCarver)var16.value();
               var6.setLargeFeatureSeed(this.seed + var14, var9, var10);
               if (var17.isStartChunk(var6)) {
                  var17.carve(this.fkMTNOiKjz, var6, var5, var13, var4);
               }

               var14++;
            }
         }
      }

      return var4;
   }

   void mwldYBBzHM(ProtoChunk var1) {
      CarvingMask var2 = this.mAGCcTEtsM(var1.getPos().x(), var1.getPos().z());
      if (!var2.isEmpty()) {
         Aquifer var3 = Aquifer.createDisabled((FluidPicker)this.generator.globalFluidPicker.get());
         DensitySamplerSet var4 = var1x -> this.fhfsIwhGTY.getSampler(var1x).bind(SamplerContext.EMPTY_UNCACHED);
         MaterialRule var5 = (MaterialRule)this.settings.materialRule().value();
         Function var6 = var1x -> this.mloBFGrDCs(var1x.getX() >> 4, var1x.getZ() >> 4);
         ChunkPos var7 = var1.getPos();
         MutableBlockPos var8 = new MutableBlockPos();
         MutableBlockPos var9 = new MutableBlockPos();
         var2.visit(
            (var9x, var10, var11, var12) -> {
               boolean var13 = false;
               int var14 = var7.getBlockX(var9x);
               int var15 = var7.getBlockZ(var10);

               for (int var16 = var12; var16 >= var11; var16--) {
                  var8.set(var14, var16, var15);
                  BlockState var17 = var1.getBlockState(var8);
                  if (!var17.is(BlockTags.UNCARVABLE)) {
                     if (var17.is(Blocks.GRASS_BLOCK) || var17.is(Blocks.MYCELIUM)) {
                        var13 = true;
                     }

                     BlockState var18 = var3.computeSubstance(var14, var16, var15, 0.0);
                     if (var18 != null) {
                        var1.setBlockState(var8, var18);
                        if (var13) {
                           var9.setWithOffset(var8, Direction.DOWN);
                           if (var1.getBlockState(var9).is(Blocks.DIRT)) {
                              this.fhfsIwhGTY
                                 .surfaceSystem()
                                 .topMaterial(var5, this.fhfsIwhGTY, this.fkMTNOiKjz, var6, var1, var4, var9, !var18.getFluidState().isEmpty())
                                 .ifPresent(var2xx -> var1.setBlockState(var9, var2xx));
                           }
                        }
                     }
                  }
               }
            }
         );
      }
   }

   void mfgjLFsDkN(ProtoChunk var1, NoiseChunk var2, Function<BlockPos, Holder<Biome>> var3) {
      CarvingMask var4 = this.mAGCcTEtsM(var1.getPos().x(), var1.getPos().z());
      if (!var4.isEmpty()) {
         Function var5 = var3 != null ? var3 : var1x -> this.mloBFGrDCs(var1x.getX() >> 4, var1x.getZ() >> 4);
         this.generator.applyCarvingMask(var1, var4, this.fhfsIwhGTY, (MaterialRule)this.settings.materialRule().value(), this.fkMTNOiKjz, var2, var5, null);
      }
   }

   private List<Holder<WorldCarver>> mttOLHOHxv() {
      if (!this.fevZtxCoXv) {
         ArrayList var1 = null;
         boolean var2 = false;

         for (Holder var4 : this.generator.getBiomeSource().possibleBiomes()) {
            ArrayList var5 = new ArrayList();
            this.generator.getBiomeGenerationSettings(var4).getCarvers().forEach(var5::add);
            if (var1 == null) {
               var1 = var5;
            } else if (!var1.equals(var5)) {
               var2 = true;
               break;
            }
         }

         this.fHVZNzRxXL = !var2 && var1 != null ? List.copyOf(var1) : null;
         this.fevZtxCoXv = true;
      }

      return this.fHVZNzRxXL;
   }

   private final BiomeResolver mKPRHUYEGX() {
      return this.generator.getBiomeSource().createResolver(CwNwAzyQpf.mrkrzahnkA(this.fhfsIwhGTY));
   }

   private static int mHbKRBMVvx(long var0, int var2) {
      long var3 = var0 * -7046029254386353131L;
      return (int)(var3 >>> 40) & var2;
   }

   private Holder<Biome> mloBFGrDCs(int var1, int var2) {
      long var3 = (long)var1 << 32 | var2 & 4294967295L;
      int var5 = mHbKRBMVvx(var3, 4095);
      CUYnAqPJML.NnEPGoRVDJ var6 = this.flhYOpHAvQ[var5];
      if (var6 != null && var6.key == var3) {
         return var6.value;
      }

      Holder var7 = this.moukVXDZfe(var1, var2, var3);
      this.flhYOpHAvQ[var5] = new CUYnAqPJML.NnEPGoRVDJ(var3, var7);
      return var7;
   }

   private Holder<Biome> moukVXDZfe(int var1, int var2, long var3) {
      synchronized (this.sources) {
         Holder var6 = (Holder)this.sources.getAndMoveToLast(var3);
         if (var6 != null) {
            return var6;
         }
      }

      Holder var11 = this.mKPRHUYEGX().getNoiseBiome(QuartPos.fromBlock(var1 << 4), 0, QuartPos.fromBlock(var2 << 4));
      synchronized (this.sources) {
         this.sources.putAndMoveToLast(var3, var11);

         while (this.sources.size() > 65536) {
            this.sources.removeFirst();
         }

         return var11;
      }
   }

   private record NnEPGoRVDJ(long key, Holder<Biome> value) {
   }

   private static final class NzvhvlHYOs {
      private final Long2ObjectLinkedOpenHashMap<int[][]> fZZHNQjxKb = new Long2ObjectLinkedOpenHashMap();
      private final int fScZXnRvKA;
      private final CUYnAqPJML.NzvhvlHYOs.NsdOzgmuBb[] fllyUEvuna = new CUYnAqPJML.NzvhvlHYOs.NsdOzgmuBb[2048];

      NzvhvlHYOs(int var1) {
         this.fScZXnRvKA = var1;
      }

      int[][] get(long var1) {
         int var3 = CUYnAqPJML.mHbKRBMVvx(var1, 2047);
         CUYnAqPJML.NzvhvlHYOs.NsdOzgmuBb var4 = this.fllyUEvuna[var3];
         if (var4 != null && var4.key == var1) {
            return var4.value;
         }

         int[][] var5;
         synchronized (this) {
            var5 = (int[][])this.fZZHNQjxKb.getAndMoveToLast(var1);
         }

         if (var5 != null) {
            this.fllyUEvuna[var3] = new CUYnAqPJML.NzvhvlHYOs.NsdOzgmuBb(var1, var5);
         }

         return var5;
      }

      void mNMwOVSsEo(long var1, int[][] var3) {
         synchronized (this) {
            this.fZZHNQjxKb.putAndMoveToLast(var1, var3);

            while (this.fZZHNQjxKb.size() > this.fScZXnRvKA) {
               this.fZZHNQjxKb.removeFirst();
            }
         }

         this.fllyUEvuna[CUYnAqPJML.mHbKRBMVvx(var1, 2047)] = new CUYnAqPJML.NzvhvlHYOs.NsdOzgmuBb(var1, var3);
      }

      private record NsdOzgmuBb(long key, int[][] value) {
      }
   }
}
