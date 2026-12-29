package mobius.seedgen.p3e22e553;

import com.mojang.serialization.MapCodec;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;
import java.util.function.Predicate;
import java.util.function.Supplier;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p53590c83.CsHtdNXnNq;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Aquifer.FluidPicker;
import net.minecraft.world.level.levelgen.Aquifer.FluidStatus;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.densityfunction.ScopedDensityBuffer;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler.Bound;
import org.apache.commons.lang3.mutable.MutableObject;

public final class CMAbmpcerI extends ChunkGenerator {
   static final boolean ON = !"false".equals(System.getProperty("seedgen.cellheights"));
   private static final int fWmIPfdVKf = Integer.getInteger("seedgen.cellchecks", 64);
   private static final int fKOJwoVQaB = Integer.getInteger("seedgen.cellskept", 8);
   private static final int frUTjnbsdr = Integer.getInteger("seedgen.cellarea", 4);
   public static final ThreadLocal<CsHtdNXnNq> SAMPLER = new ThreadLocal<>();
   public static final LongAdder MADE = new LongAdder();
   public static final LongAdder ASKED = new LongAdder();
   public static final LongAdder NANOS = new LongAdder();
   private final NoiseBasedChunkGenerator real;
   private final FluidPicker fluids;
   private final AtomicInteger checked = new AtomicInteger();
   private volatile boolean wrong;
   private final ThreadLocal<CMAbmpcerI.NwzmFvfDUd> cells = ThreadLocal.withInitial(CMAbmpcerI.NwzmFvfDUd::new);
   private static final Map<NoiseBasedChunkGenerator, CMAbmpcerI> fkPlGktSRL = Collections.synchronizedMap(new WeakHashMap<>());
   private static final ThreadLocal<Boolean> fGpPHzMuTw = ThreadLocal.withInitial(() -> false);

   private CMAbmpcerI(NoiseBasedChunkGenerator var1) {
      super(new CEqftLYeqU(var1.getBiomeSource()));
      this.real = var1;
      this.fluids = mTLryLKDBU((NoiseGeneratorSettings)var1.generatorSettings().value());
   }

   static boolean wraps(ChunkGenerator var0) {
      return var0 instanceof CMAbmpcerI;
   }

   public static int sharedBaseHeight(NoiseBasedChunkGenerator var0, int var1, int var2, Types var3, LevelHeightAccessor var4, RandomState var5) {
      if (ON && !fGpPHzMuTw.get() && var0.getClass() == NoiseBasedChunkGenerator.class) {
         CMAbmpcerI var6 = fkPlGktSRL.computeIfAbsent(var0, CMAbmpcerI::new);
         fGpPHzMuTw.set(true);

         try {
            return var6.getBaseHeight(var1, var2, var3, var4, var5);
         } finally {
            fGpPHzMuTw.set(false);
         }
      } else {
         return Integer.MIN_VALUE;
      }
   }

   static ChunkGenerator of(ChunkGenerator var0) {
      return ON && var0.getClass() == NoiseBasedChunkGenerator.class ? new CMAbmpcerI((NoiseBasedChunkGenerator)var0) : var0;
   }

   protected MapCodec<? extends ChunkGenerator> codec() {
      return NoiseBasedChunkGenerator.CODEC;
   }

   public void spawnOriginalMobs(WorldGenRegion var1) {
      this.real.spawnOriginalMobs(var1);
   }

   public int getGenDepth() {
      return this.real.getGenDepth();
   }

   public CompletableFuture<ChunkAccess> buildTerrain(
      ChunkAccess var1, Blender var2, RandomState var3, StructureManager var4, BiomeManager var5, WorldGenRegion var6, Set<Holder<Biome>> var7
   ) {
      return this.real.buildTerrain(var1, var2, var3, var4, var5, var6, var7);
   }

   public int getSeaLevel() {
      return this.real.getSeaLevel();
   }

   public int getMinY() {
      return this.real.getMinY();
   }

   public ChunkPos getOrigin(RandomState var1) {
      return this.real.getOrigin(var1);
   }

   public void addDebugScreenInfo(List<String> var1, RandomState var2, BlockPos var3, SamplerContext var4) {
      this.real.addDebugScreenInfo(var1, var2, var3, var4);
   }

   private static FluidPicker mTLryLKDBU(NoiseGeneratorSettings var0) {
      FluidStatus var1 = new FluidStatus(-54, Blocks.LAVA.defaultBlockState());
      int var2 = var0.seaLevel();
      FluidStatus var3 = new FluidStatus(var2, var0.defaultFluid());
      return (var3x, var4, var5) -> var4 < Math.min(-54, var2) ? var1 : var3;
   }

   public int getBaseHeight(int var1, int var2, Types var3, LevelHeightAccessor var4, RandomState var5) {
      if (this.wrong) {
         return this.real.getBaseHeight(var1, var2, var3, var4, var5);
      }

      if (!this.cells.get().mRKonDTJTM(this.mAznYQYEtF(var1, var2, var4))) {
         return this.real.getBaseHeight(var1, var2, var3, var4, var5);
      }

      int var6 = this.mVwZaKCBgA(var4, var5, var1, var2, null, var3.isOpaque()).orElse(var4.getMinY());
      if (this.checked.get() < fWmIPfdVKf && this.checked.incrementAndGet() <= fWmIPfdVKf) {
         int var7 = this.real.getBaseHeight(var1, var2, var3, var4, var5);
         if (var7 != var6) {
            this.wrong = true;
            SeedGenCore.LOGGER.warn("SGVK D0021 {} {} {} {}", new Object[]{var1, var2, var6, var7});
            return var7;
         }
      }

      return var6;
   }

   public NoiseColumn getBaseColumn(int var1, int var2, LevelHeightAccessor var3, RandomState var4) {
      if (this.wrong) {
         return this.real.getBaseColumn(var1, var2, var3, var4);
      }

      if (!this.cells.get().mRKonDTJTM(this.mAznYQYEtF(var1, var2, var3))) {
         return this.real.getBaseColumn(var1, var2, var3, var4);
      }

      MutableObject var5 = new MutableObject();
      this.mVwZaKCBgA(var3, var4, var1, var2, var5, null);
      return (NoiseColumn)var5.get();
   }

   private long mAznYQYEtF(int var1, int var2, LevelHeightAccessor var3) {
      return ((long)Math.floorDiv(var1, frUTjnbsdr) << 32 | Math.floorDiv(var2, frUTjnbsdr) & 4294967295L) ^ var3.getMinY() * -7046029254386353131L;
   }

   private OptionalInt mVwZaKCBgA(LevelHeightAccessor var1, RandomState var2, int var3, int var4, MutableObject<NoiseColumn> var5, Predicate<BlockState> var6) {
      NoiseGeneratorSettings var7 = (NoiseGeneratorSettings)this.real.generatorSettings().value();
      NoiseSettings var8 = var7.noiseSettings().clampToHeightAccessor(var1);
      int var9 = var8.height();
      if (var9 <= 0) {
         return OptionalInt.empty();
      }

      int var10 = frUTjnbsdr;
      int var11 = Math.floorDiv(var3, var10) * var10;
      int var12 = Math.floorDiv(var4, var10) * var10;
      long var13 = System.nanoTime();
      ASKED.increment();

      try {
         CMAbmpcerI.NsskriNehQ var15 = this.cells.get().mciEdYNnMC(var11, var12, var8.minY(), var9, var2, this.mAznYQYEtF(var3, var4, var1), () -> {
            MADE.increment();
            return new CMAbmpcerI.NsskriNehQ(var2, var7, this.fluids, new DensityVolume(var10, var9, var10, var11, var8.minY(), var12));
         });
         BlockState[] var16 = null;
         if (var5 != null) {
            var16 = new BlockState[var9];
            var5.setValue(new NoiseColumn(var15.fQcHeqDlvg.minBlockY(), var16));
         }

         int var17 = var3 - var11;
         int var18 = var4 - var12;
         BlockState var19 = var7.defaultBlock();
         Aquifer var20 = var15.fbiENUAKKF.aquifer();

         for (int var21 = var9 - 1; var21 >= 0; var21--) {
            float var22 = var15.density[var15.fQcHeqDlvg.indexUnchecked(var17, var21, var18)];
            int var23 = var15.fQcHeqDlvg.blockY(var21);
            BlockState var24 = var20.computeSubstance(var3, var23, var4, var22);
            BlockState var25 = var24 == null ? var19 : var24;
            if (var16 != null) {
               var16[var21] = var25;
            }

            if (var6 != null && var6.test(var25)) {
               return OptionalInt.of(var23 + 1);
            }
         }

         return OptionalInt.empty();
      } finally {
         NANOS.add(System.nanoTime() - var13);
      }
   }

   private static final class NsskriNehQ {
      final DensityVolume fQcHeqDlvg;
      final NoiseChunk fbiENUAKKF;
      final float[] density;

      NsskriNehQ(RandomState var1, NoiseGeneratorSettings var2, FluidPicker var3, DensityVolume var4) {
         this.fQcHeqDlvg = var4;
         this.fbiENUAKKF = new NoiseChunk(var1, null, var2, var3, Blender.empty(), var4);
         Bound var5 = this.fbiENUAKKF.cachingSamplers().get(var2.noiseRouter().finalDensity());
         this.density = new float[var4.size()];
         ScopedDensityBuffer var6 = var5.sampleVolume(var4);

         try {
            for (int var7 = 0; var7 < this.density.length; var7++) {
               this.density[var7] = var6.get(var7);
            }
         } catch (Throwable var10) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (var6 != null) {
            var6.close();
         }
      }

      void close() {
         this.fbiENUAKKF.close();
      }
   }

   private static final class NwzmFvfDUd {
      private static final int fkNgdlNpgO = 64;
      private final long[] seen = new long[64];
      private int fQnTxAxcUM;
      private final long[] fxtwBOjueb = new long[CMAbmpcerI.fKOJwoVQaB];
      private final long[] keys = new long[CMAbmpcerI.fKOJwoVQaB];
      private final int[] fsXiuGfCri = new int[CMAbmpcerI.fKOJwoVQaB];
      private final CMAbmpcerI.NsskriNehQ[] fdLQUUtQfv = new CMAbmpcerI.NsskriNehQ[CMAbmpcerI.fKOJwoVQaB];
      private RandomState state;
      private int fOSZZqgUdw;

      boolean mRKonDTJTM(long var1) {
         for (int var3 = 0; var3 < CMAbmpcerI.fKOJwoVQaB; var3++) {
            if (this.fdLQUUtQfv[var3] != null && this.fxtwBOjueb[var3] == var1) {
               return true;
            }
         }

         for (int var4 = 0; var4 < 64; var4++) {
            if (this.seen[var4] == var1) {
               return true;
            }
         }

         this.seen[this.fQnTxAxcUM] = var1;
         this.fQnTxAxcUM = (this.fQnTxAxcUM + 1) % 64;
         return false;
      }

      CMAbmpcerI.NsskriNehQ mciEdYNnMC(int var1, int var2, int var3, int var4, RandomState var5, long var6, Supplier<CMAbmpcerI.NsskriNehQ> var8) {
         if (var5 != this.state) {
            for (int var9 = 0; var9 < CMAbmpcerI.fKOJwoVQaB; var9++) {
               if (this.fdLQUUtQfv[var9] != null) {
                  this.fdLQUUtQfv[var9].close();
                  this.fdLQUUtQfv[var9] = null;
               }
            }

            this.state = var5;
         }

         long var13 = (long)var1 << 32 | var2 & 4294967295L;
         int var11 = var3 * 65536 + var4;

         for (int var12 = 0; var12 < CMAbmpcerI.fKOJwoVQaB; var12++) {
            if (this.fdLQUUtQfv[var12] != null && this.keys[var12] == var13 && this.fsXiuGfCri[var12] == var11) {
               return this.fdLQUUtQfv[var12];
            }
         }

         CMAbmpcerI.NsskriNehQ var14 = (CMAbmpcerI.NsskriNehQ)var8.get();
         if (this.fdLQUUtQfv[this.fOSZZqgUdw] != null) {
            this.fdLQUUtQfv[this.fOSZZqgUdw].close();
         }

         this.keys[this.fOSZZqgUdw] = var13;
         this.fsXiuGfCri[this.fOSZZqgUdw] = var11;
         this.fxtwBOjueb[this.fOSZZqgUdw] = var6;
         this.fdLQUUtQfv[this.fOSZZqgUdw] = var14;
         this.fOSZZqgUdw = (this.fOSZZqgUdw + 1) % CMAbmpcerI.fKOJwoVQaB;
         return var14;
      }
   }
}
