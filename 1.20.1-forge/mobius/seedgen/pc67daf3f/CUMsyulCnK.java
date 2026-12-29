package mobius.seedgen.pc67daf3f;

import com.mojang.serialization.Codec;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.WeakHashMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;
import java.util.function.Predicate;
import java.util.function.Supplier;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.p548468a6.CHGMGBDNqn;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Aquifer.FluidPicker;
import net.minecraft.world.level.levelgen.Aquifer.FluidStatus;
import net.minecraft.world.level.levelgen.DensityFunctions.BeardifierMarker;
import net.minecraft.world.level.levelgen.GenerationStep.Carving;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.NoiseChunk.NoiseInterpolator;
import net.minecraft.world.level.levelgen.blending.Blender;
import org.apache.commons.lang3.mutable.MutableObject;

public final class CUMsyulCnK extends ChunkGenerator {
   static final boolean ON = !"false".equals(System.getProperty("seedgen.cellheights"));
   private static final int fQSVsqJSxy = Integer.getInteger("seedgen.cellchecks", 64);
   private static final boolean fnuckrxRKf = !"false".equals(System.getProperty("seedgen.cellbound"));
   public static final ThreadLocal<CHGMGBDNqn> SAMPLER = new ThreadLocal<>();
   private static final int fKXYCWIXno = Integer.getInteger("seedgen.cellskept", 32);
   public static final LongAdder MADE = new LongAdder();
   public static final LongAdder ASKED = new LongAdder();
   public static final LongAdder NANOS = new LongAdder();
   private static final int fxbWYzXUdA = Integer.getInteger("seedgen.cellarea", 4);
   private static final boolean flkQWZWWvG = !"false".equals(System.getProperty("seedgen.cellareas"));
   private final NoiseBasedChunkGenerator real;
   private final FluidPicker fluids;
   private final AtomicInteger checked = new AtomicInteger();
   private volatile boolean wrong;
   private final ThreadLocal<CUMsyulCnK.NRZLkODmmS> cells = ThreadLocal.withInitial(CUMsyulCnK.NRZLkODmmS::new);
   private volatile RandomState boundRandom;
   private final ThreadLocal<CHGMGBDNqn> bounds = ThreadLocal.withInitial(this::mUWcdZqqTm);
   private static final Map<NoiseBasedChunkGenerator, CUMsyulCnK> fPdldYJkWQ = Collections.synchronizedMap(new WeakHashMap<>());
   private static final ThreadLocal<Boolean> fadMczZTha = ThreadLocal.withInitial(() -> false);

   private CHGMGBDNqn mUWcdZqqTm() {
      return CHGMGBDNqn.create(this.boundRandom, (NoiseGeneratorSettings)this.real.m_224341_().m_203334_(), this.real.m_62218_());
   }

   private CUMsyulCnK(NoiseBasedChunkGenerator var1) {
      super(new CMIvQVsnCI(var1.m_62218_()));
      this.real = var1;
      this.fluids = mFPhNuaJgP((NoiseGeneratorSettings)var1.m_224341_().m_203334_());
   }

   public static int sharedBaseHeight(NoiseBasedChunkGenerator var0, int var1, int var2, Types var3, LevelHeightAccessor var4, RandomState var5) {
      if (ON && !fadMczZTha.get() && var0.getClass() == NoiseBasedChunkGenerator.class) {
         CUMsyulCnK var6 = fPdldYJkWQ.computeIfAbsent(var0, CUMsyulCnK::new);
         var6.boundRandom = var5;
         fadMczZTha.set(true);

         try {
            boolean var7 = fnuckrxRKf && SAMPLER.get() == null;
            if (var7) {
               SAMPLER.set(var6.bounds.get());
            }

            try {
               return var6.m_214096_(var1, var2, var3, var4, var5);
            } finally {
               if (var7) {
                  SAMPLER.remove();
               }
            }
         } finally {
            fadMczZTha.set(false);
         }
      } else {
         return Integer.MIN_VALUE;
      }
   }

   static ChunkGenerator of(ChunkGenerator var0) {
      return ON && var0.getClass() == NoiseBasedChunkGenerator.class ? new CUMsyulCnK((NoiseBasedChunkGenerator)var0) : var0;
   }

   protected Codec<? extends ChunkGenerator> m_6909_() {
      return NoiseBasedChunkGenerator.f_64314_;
   }

   public void m_213679_(WorldGenRegion var1, long var2, RandomState var4, BiomeManager var5, StructureManager var6, ChunkAccess var7, Carving var8) {
      this.real.m_213679_(var1, var2, var4, var5, var6, var7, var8);
   }

   public void m_214194_(WorldGenRegion var1, StructureManager var2, RandomState var3, ChunkAccess var4) {
      this.real.m_214194_(var1, var2, var3, var4);
   }

   public void m_6929_(WorldGenRegion var1) {
      this.real.m_6929_(var1);
   }

   public int m_6331_() {
      return this.real.m_6331_();
   }

   public CompletableFuture<ChunkAccess> m_213974_(Executor var1, Blender var2, RandomState var3, StructureManager var4, ChunkAccess var5) {
      return this.real.m_213974_(var1, var2, var3, var4, var5);
   }

   public int m_6337_() {
      return this.real.m_6337_();
   }

   public int m_142062_() {
      return this.real.m_142062_();
   }

   public void m_213600_(List<String> var1, RandomState var2, BlockPos var3) {
      this.real.m_213600_(var1, var2, var3);
   }

   private static FluidPicker mFPhNuaJgP(NoiseGeneratorSettings var0) {
      FluidStatus var1 = new FluidStatus(-54, Blocks.f_49991_.m_49966_());
      int var2 = var0.f_64444_();
      FluidStatus var3 = new FluidStatus(var2, var0.f_64441_());
      return (var3x, var4, var5) -> var4 < Math.min(-54, var2) ? var1 : var3;
   }

   public int m_214096_(int var1, int var2, Types var3, LevelHeightAccessor var4, RandomState var5) {
      if (this.wrong) {
         return this.real.m_214096_(var1, var2, var3, var4, var5);
      }

      OptionalInt var6 = this.mIYJzVFubT(var4, var5, var1, var2, null, var3.m_64299_());
      if (var6 == null) {
         return this.real.m_214096_(var1, var2, var3, var4, var5);
      }

      int var7 = var6.orElse(var4.m_141937_());
      if (this.checked.get() < fQSVsqJSxy && this.checked.incrementAndGet() <= fQSVsqJSxy) {
         int var8 = this.real.m_214096_(var1, var2, var3, var4, var5);
         if (var8 != var7) {
            this.wrong = true;
            SeedGenCore.LOGGER.warn("SGVK D0020 {} {} {} {}", new Object[]{var1, var2, var7, var8});
            return var8;
         }
      }

      return var7;
   }

   public NoiseColumn m_214184_(int var1, int var2, LevelHeightAccessor var3, RandomState var4) {
      if (this.wrong) {
         return this.real.m_214184_(var1, var2, var3, var4);
      }

      MutableObject var5 = new MutableObject();
      return this.mIYJzVFubT(var3, var4, var1, var2, var5, null) == null ? this.real.m_214184_(var1, var2, var3, var4) : (NoiseColumn)var5.getValue();
   }

   private OptionalInt mIYJzVFubT(LevelHeightAccessor var1, RandomState var2, int var3, int var4, MutableObject<NoiseColumn> var5, Predicate<BlockState> var6) {
      NoiseGeneratorSettings var7 = (NoiseGeneratorSettings)this.real.m_224341_().m_203334_();
      NoiseSettings var8 = var7.f_64439_().m_224530_(var1);
      int var9 = var8.m_189212_();
      int var10 = var8.f_158688_();
      int var11 = Mth.m_14042_(var10, var9);
      int var12 = Mth.m_14042_(var8.f_64508_(), var9);
      if (var12 <= 0) {
         return OptionalInt.empty();
      }

      BlockState[] var13 = null;
      if (var5 != null) {
         var13 = new BlockState[var8.f_64508_()];
         var5.setValue(new NoiseColumn(var10, var13));
      }

      int var14 = var8.m_189213_();
      int var15 = Math.floorDiv(var3, var14);
      int var16 = Math.floorDiv(var4, var14);
      double var17 = (double)Math.floorMod(var3, var14) / var14;
      double var19 = (double)Math.floorMod(var4, var14) / var14;
      int var21 = flkQWZWWvG ? Math.max(1, Math.min(fxbWYzXUdA, 16 / var14)) : 1;
      int var22 = Math.floorDiv(var15, var21);
      int var23 = Math.floorDiv(var16, var21);
      long var24 = System.nanoTime();
      ASKED.increment();
      CUMsyulCnK.NITcZFvkJa var26 = this.cells.get().mAcFWHpDbd(var22, var23, var10, var8.f_64508_(), var2, () -> {
         MADE.increment();
         return new CUMsyulCnK.NITcZFvkJa(var2, var22 * var21 * var14, var23 * var21 * var14, var21, var8, var7, this.fluids);
      });
      if (var26.f_188719_ == var12 && var26.f_188720_ == var11) {
         int var27 = (var11 + var12) * var9 - 1;
         int var28 = var27;
         CHGMGBDNqn var29 = fnuckrxRKf ? SAMPLER.get() : null;
         if (var29 != null) {
            var28 = Math.min(var27, Math.max(var29.muDqGaFEmM(var3, var4), var26.skipAbove));
         }

         try {
            return this.mtIxteTmgD(var26, var15 - var22 * var21, var16 - var23 * var21, var12, var9, var11, var3, var4, var17, var19, var7, var13, var6, var28);
         } finally {
            NANOS.add(System.nanoTime() - var24);
         }
      } else {
         if (!this.wrong) {
            this.wrong = true;
            SeedGenCore.LOGGER.info("SGVulkanite: A mod shapes this world's noise chunks, structures are laid out with the game's own heights.");
         }

         NANOS.add(System.nanoTime() - var24);
         return null;
      }
   }

   private OptionalInt mtIxteTmgD(
      CUMsyulCnK.NITcZFvkJa var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      double var9,
      double var11,
      NoiseGeneratorSettings var13,
      BlockState[] var14,
      Predicate<BlockState> var15,
      int var16
   ) {
      int var17 = var6 * var5;

      for (int var18 = (var6 + var4) * var5 - 1; var18 > var16; var18--) {
         BlockState var19 = this.fluids.m_183538_(var7, var18, var8).m_188405_(var18);
         if (var14 != null) {
            var14[var18 - var17] = var19;
         }

         if (var15 != null && var15.test(var19)) {
            return OptionalInt.of(var18 + 1);
         }
      }

      if (var16 < var17) {
         return OptionalInt.empty();
      }

      var1.atCellX(var2);
      int var24 = Math.floorDiv(var16 - var17, var5);

      for (int var25 = Math.min(var24, var4 - 1); var25 >= 0; var25--) {
         var1.need(var25);
         var1.m_188810_(var25, var3);

         for (int var20 = var25 == var24 ? var16 - var17 - var25 * var5 : var5 - 1; var20 >= 0; var20--) {
            int var21 = (var6 + var25) * var5 + var20;
            var1.m_209191_(var21, (double)var20 / var5);
            var1.m_209230_(var7, var9);
            var1.m_209241_(var8, var11);
            BlockState var22 = var1.state();
            BlockState var23 = var22 == null ? var13.f_64440_() : var22;
            if (var14 != null) {
               var14[var25 * var5 + var20] = var23;
            }

            if (var15 != null && var15.test(var23)) {
               return OptionalInt.of(var21 + 1);
            }
         }
      }

      return OptionalInt.empty();
   }

   static final class NITcZFvkJa extends NoiseChunk {
      final int skipAbove;
      private int fWBeOxutJR = -1;
      private boolean[] fetSbYoXDn;
      private boolean[] fQkTrNxHOg;

      NITcZFvkJa(RandomState var1, int var2, int var3, int var4, NoiseSettings var5, NoiseGeneratorSettings var6, FluidPicker var7) {
         super(var4, var1, var2, var3, var5, BeardifierMarker.INSTANCE, var6, var7, Blender.m_190153_());
         this.f_209172_ = true;
         this.f_209156_ = 0L;
         this.fetSbYoXDn = new boolean[this.f_188719_ + 1];
         this.fQkTrNxHOg = new boolean[this.f_188719_ + 1];
         this.skipAbove = Integer.MIN_VALUE;
      }

      void atCellX(int var1) {
         if (var1 != this.fWBeOxutJR) {
            if (this.fWBeOxutJR >= 0 && var1 == this.fWBeOxutJR + 1) {
               this.m_188804_();
               boolean[] var2 = this.fetSbYoXDn;
               this.fetSbYoXDn = this.fQkTrNxHOg;
               this.fQkTrNxHOg = var2;
               Arrays.fill(this.fQkTrNxHOg, false);
            } else {
               Arrays.fill(this.fetSbYoXDn, false);
               Arrays.fill(this.fQkTrNxHOg, false);
            }

            this.fWBeOxutJR = var1;
            this.f_209150_ = (this.f_188721_ + var1) * this.f_209170_;
         }
      }

      void need(int var1) {
         if (!this.fetSbYoXDn[var1] || !this.fetSbYoXDn[var1 + 1]) {
            this.mCArOvvrPR(true, this.f_188721_ + this.fWBeOxutJR, var1, this.fetSbYoXDn);
         }

         if (!this.fQkTrNxHOg[var1] || !this.fQkTrNxHOg[var1 + 1]) {
            this.mCArOvvrPR(false, this.f_188721_ + this.fWBeOxutJR + 1, var1, this.fQkTrNxHOg);
         }
      }

      private void mCArOvvrPR(boolean var1, int var2, int var3, boolean[] var4) {
         int var5 = this.f_209150_;
         this.f_209150_ = var2 * this.f_209170_;
         this.f_209153_ = 0;

         for (int var6 = 0; var6 < this.f_188718_ + 1; var6++) {
            this.f_209152_ = (this.f_188722_ + var6) * this.f_209170_;
            this.f_209155_ = 0;
            this.f_209157_++;

            for (int var7 = var3; var7 <= var3 + 1; var7++) {
               if (!var4[var7]) {
                  this.f_209151_ = (var7 + this.f_188720_) * this.f_209171_;
                  this.f_209156_++;
                  this.f_209154_ = 0;
                  this.f_209158_ = var7;

                  for (NoiseInterpolator var9 : this.f_188725_) {
                     (var1 ? var9.f_188828_ : var9.f_188829_)[var6][var7] = var9.m_207056_().m_207386_(this);
                  }
               }
            }
         }

         this.f_209157_++;
         var4[var3] = true;
         var4[var3 + 1] = true;
         this.f_209150_ = var5;
      }

      BlockState state() {
         return this.m_209247_();
      }
   }

   private static final class NRZLkODmmS {
      private final long[] keys = new long[CUMsyulCnK.fKXYCWIXno];
      private final int[] fBNPjgqEtK = new int[CUMsyulCnK.fKXYCWIXno];
      private final CUMsyulCnK.NITcZFvkJa[] fcKSsTvRaN = new CUMsyulCnK.NITcZFvkJa[CUMsyulCnK.fKXYCWIXno];
      private RandomState state;
      private int fUBRKVVEmg;

      CUMsyulCnK.NITcZFvkJa mAcFWHpDbd(int var1, int var2, int var3, int var4, RandomState var5, Supplier<CUMsyulCnK.NITcZFvkJa> var6) {
         if (var5 != this.state) {
            Arrays.fill(this.fcKSsTvRaN, null);
            this.state = var5;
         }

         long var7 = (long)var1 << 32 | var2 & 4294967295L;
         int var9 = var3 * 65536 + var4;

         for (int var10 = 0; var10 < CUMsyulCnK.fKXYCWIXno; var10++) {
            if (this.fcKSsTvRaN[var10] != null && this.keys[var10] == var7 && this.fBNPjgqEtK[var10] == var9) {
               return this.fcKSsTvRaN[var10];
            }
         }

         CUMsyulCnK.NITcZFvkJa var11 = (CUMsyulCnK.NITcZFvkJa)var6.get();
         this.keys[this.fUBRKVVEmg] = var7;
         this.fBNPjgqEtK[this.fUBRKVVEmg] = var9;
         this.fcKSsTvRaN[this.fUBRKVVEmg] = var11;
         this.fUBRKVVEmg = (this.fUBRKVVEmg + 1) % CUMsyulCnK.fKXYCWIXno;
         return var11;
      }
   }
}
