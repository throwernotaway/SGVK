package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.HashCommon;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BooleanSupplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.DeadBushBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.FungusBlock;
import net.minecraft.world.level.block.MushroomBlock;
import net.minecraft.world.level.block.NetherSproutsBlock;
import net.minecraft.world.level.block.RootsBlock;
import net.minecraft.world.level.block.WaterlilyBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public final class CMbyHNvHHS {
   private static final ThreadLocal<RandomSource> RANDOM = ThreadLocal.withInitial(() -> RandomSource.m_216335_(0L));
   private static final ThreadLocal<MutableBlockPos> fGQvVbjLKa = ThreadLocal.withInitial(MutableBlockPos::new);
   static final ThreadLocal<Long2ObjectOpenHashMap<BlockState[]>> EXACT = new ThreadLocal<>();
   static final ThreadLocal<Long2ObjectOpenHashMap<BlockState>> fsDSlYuAUX = new ThreadLocal<>();
   public static final int fhLGOhasTD = Integer.getInteger("seedgen.exactstride", 1);
   public static final int fdtzPLqLtU = 0;
   public static final int ffvQYeOSAr = 1;
   public static final int fgAgHrtzYm = 2;
   private static final int fnIUwxnrCR = Integer.getInteger("seedgen.exactdirectional", 1);
   private static final int fqKVgQEThN = Integer.getInteger("seedgen.exactlevels", 1);
   public static volatile int favoTAlqWK = 1;
   static final ThreadLocal<Boolean> UNDER_WATER = ThreadLocal.withInitial(() -> false);
   private static final Set<CMbyHNvHHS.NPodjheKBF> fCDUeQlkfH = Collections.newSetFromMap(new ConcurrentHashMap<>());

   public static int mArvlaEUxA(int var0) {
      int var1 = Integer.numberOfTrailingZeros(Math.max(1, var0)) - Integer.numberOfTrailingZeros(Math.max(1, favoTAlqWK));
      return var1 < fnIUwxnrCR ? 2 : (var1 < fqKVgQEThN ? 1 : 0);
   }

   private CMbyHNvHHS() {
   }

   public static BlockState[] mCQSnyzPgQ(long var0, int var2, int var3, int var4, BlockState var5, CMbyHNvHHS.NPodjheKBF var6) {
      return mwuKXhXqjD(var0, var2, var3, var4, var5, var6, false);
   }

   public static BlockState[] mwuKXhXqjD(long var0, int var2, int var3, int var4, BlockState var5, CMbyHNvHHS.NPodjheKBF var6, boolean var7) {
      return mMsXEQkMvE(var0, var2, var3, var4, var5, var6, var7, null);
   }

   public static BlockState[] mMsXEQkMvE(
      long var0, int var2, int var3, int var4, BlockState var5, CMbyHNvHHS.NPodjheKBF var6, boolean var7, BooleanSupplier var8
   ) {
      boolean var9 = var5 != null && var5.m_60819_().m_205070_(FluidTags.f_13131_);
      if (var6 == null) {
         return null;
      }

      for (int var10 = 0; var10 < var6.kinds().length; var10++) {
         CMbyHNvHHS.NvqBXuBnof var11 = var6.kinds()[var10];
         if (!var7 || var11.aroundTrees()) {
            long var12 = mPzzgjliCB(var0 ^ var10 * 7146057691288625177L ^ var2 * -7046029254386353131L ^ var4 * -4417276706812531889L);
            if (mrhgkBVIpw(var11, var0, var10, var2, var4, var12)) {
               RandomSource var14 = RANDOM.get();
               var14.m_188584_(var12);
               BlockState var15 = mjRdIkzHYH(var11.provider(), var14, fGQvVbjLKa.get().m_122178_(var2, var3, var4));
               if (mzqQgohlEH(var15) == UNDER_WATER.get()) {
                  CMbyHNvHHS.NQTmNkPkoZ var16 = var11.needs();
                  if (var16 != null) {
                     if (!var15.m_60795_()) {
                        boolean var17 = var16.mhfzzLSVJw(var15, var5) && var8 != null && var8.getAsBoolean();
                        if (var16.mRAXctAViY(var15, var5, var17)) {
                           return var16.mvPdsXWdyT(var15, var12);
                        }
                     }
                  } else if (!var9) {
                     boolean var18 = fCDUeQlkfH.contains(var6);
                     if (var18 ? !var15.m_60795_() && var5 != null && var5.m_280555_() : mGvplzdVjk(var15) && mxOmDNRqtu(var15, var5)) {
                        if (var15.m_60713_(Blocks.f_50575_) || var15.m_60713_(Blocks.f_50576_)) {
                           return mTnTbqQfHb(1 + (int)((var12 >>> 33) % 10L));
                        } else if (var15.m_60713_(Blocks.f_50571_)) {
                           return CDKJhXGusA.mfZiLByfEp(5 + (int)((var12 >>> 33) % 12L));
                        } else {
                           return var15.m_60734_() instanceof DoublePlantBlock
                              ? new BlockState[]{
                                 (BlockState)var15.m_61124_(DoublePlantBlock.f_52858_, DoubleBlockHalf.LOWER),
                                 (BlockState)var15.m_61124_(DoublePlantBlock.f_52858_, DoubleBlockHalf.UPPER)
                              }
                              : new BlockState[]{var15};
                        }
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private static boolean mrhgkBVIpw(CMbyHNvHHS.NvqBXuBnof var0, long var1, int var3, int var4, int var5, long var6) {
      double var8 = (float)(var6 >>> 11) * 1.110223E-16F;
      if (var0.patchSide() <= 0) {
         return var8 < var0.perColumn() * var0.scale(var4, var5);
      }

      int var10 = var0.patchSide();
      int var11 = (var10 - 1) / 2;
      int var12 = Math.floorDiv(var4, var10);
      int var13 = Math.floorDiv(var5, var10);

      for (int var14 = -1; var14 <= 1; var14++) {
         for (int var15 = -1; var15 <= 1; var15++) {
            long var16 = mPzzgjliCB(var1 ^ var3 * 9217519529733652481L ^ (var12 + var15) * -4658895280553007687L ^ (var13 + var14) * -7723592293110705685L);
            int var18 = (var12 + var15) * var10 + (int)(var16 >>> 20 & 65535L) % var10;
            int var19 = (var13 + var14) * var10 + (int)(var16 >>> 36 & 65535L) % var10;
            if (Math.abs(var4 - var18) <= var11
               && Math.abs(var5 - var19) <= var11
               && !((float)(var16 >>> 11) * 1.110223E-16F >= var0.patchChance() * var0.scale(var18, var19))) {
               return var8 < var0.withinPatch();
            }
         }
      }

      return false;
   }

   public static boolean mzqQgohlEH(BlockState var0) {
      return var0.m_60713_(Blocks.f_50575_)
         || var0.m_60713_(Blocks.f_50576_)
         || var0.m_60713_(Blocks.f_50037_)
         || var0.m_60713_(Blocks.f_50038_)
         || var0.m_60713_(Blocks.f_50567_);
   }

   static BlockState[] mTnTbqQfHb(int var0) {
      BlockState[] var1 = new BlockState[var0];

      for (int var2 = 0; var2 < var0 - 1; var2++) {
         var1[var2] = Blocks.f_50576_.m_49966_();
      }

      var1[var0 - 1] = Blocks.f_50575_.m_49966_();
      return var1;
   }

   static boolean mGvplzdVjk(BlockState var0) {
      return mzqQgohlEH(var0) ? true : var0.m_60734_() instanceof BushBlock && !(var0.m_60734_() instanceof WaterlilyBlock) || var0.m_60713_(Blocks.f_50571_);
   }

   static BlockState mjRdIkzHYH(BlockStateProvider var0, RandomSource var1, BlockPos var2) {
      try {
         return var0.m_213972_(var1, var2);
      } catch (LinkageError | RuntimeException var4) {
         return Blocks.f_50016_.m_49966_();
      }
   }

   static void masowlVUDB(CMbyHNvHHS.NPodjheKBF var0) {
      fCDUeQlkfH.add(var0);
   }

   static boolean mxOmDNRqtu(BlockState var0, BlockState var1) {
      if (var1 != null && mzqQgohlEH(var0)) {
         return var1.m_280555_() && !var1.m_60713_(Blocks.f_50450_) && !mzqQgohlEH(var1);
      } else if (var1 == null) {
         return false;
      } else if (var0.m_60713_(Blocks.f_50571_)) {
         return var1.m_204336_(BlockTags.f_13065_);
      } else if (var0.m_60734_() instanceof DeadBushBlock) {
         return var1.m_204336_(BlockTags.f_215831_);
      } else if (var0.m_60734_() instanceof MushroomBlock) {
         return var1.m_60804_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_);
      } else if (!(var0.m_60734_() instanceof RootsBlock) && !(var0.m_60734_() instanceof NetherSproutsBlock)) {
         return !(var0.m_60734_() instanceof FungusBlock)
            ? mUXaoXRYJz(var1)
            : var1.m_204336_(BlockTags.f_13077_) || var1.m_60713_(Blocks.f_50195_) || var1.m_60713_(Blocks.f_50136_) || mUXaoXRYJz(var1);
      } else {
         return var1.m_204336_(BlockTags.f_13077_) || var1.m_60713_(Blocks.f_50136_) || mUXaoXRYJz(var1);
      }
   }

   private static boolean mUXaoXRYJz(BlockState var0) {
      return var0.m_204336_(BlockTags.f_144274_) || var0.m_60713_(Blocks.f_50093_);
   }

   private static long mPzzgjliCB(long var0) {
      long var2 = var0 + -7046029254386353131L;
      var2 = (var2 ^ var2 >>> 30) * -4658895280553007687L;
      var2 = (var2 ^ var2 >>> 27) * -7723592293110705685L;
      return var2 ^ var2 >>> 31;
   }

   public record NPodjheKBF(CMbyHNvHHS.NvqBXuBnof[] kinds, double perColumn) {
      public static CMbyHNvHHS.NPodjheKBF of(List<CMbyHNvHHS.NvqBXuBnof> var0) {
         if (var0.isEmpty()) {
            return null;
         }

         double var1 = 0.0;

         for (CMbyHNvHHS.NvqBXuBnof var4 : var0) {
            var1 += var4.share() - var1 * var4.share();
         }

         return var1 <= 0.0 ? null : new CMbyHNvHHS.NPodjheKBF(var0.toArray(new CMbyHNvHHS.NvqBXuBnof[0]), var1);
      }
   }

   public static final class NQTmNkPkoZ {
      private final BlockPredicate predicate;
      private final Holder<Biome> fWJZSOvGcQ;
      private final CnXxypmTFe.NkTivPtgyD world;
      final int fuWatbFHmv;
      final int fStgXFXsyo;
      private final Map<Block, BlockPredicate> fXfZOSEyIB;
      private final ConcurrentHashMap<Object, Boolean> fXECsVIcla = new ConcurrentHashMap<>();

      public NQTmNkPkoZ(BlockPredicate var1, Holder<Biome> var2, CnXxypmTFe.NkTivPtgyD var3, int var4, int var5) {
         this(var1, var2, var3, var4, var5, Map.of());
      }

      public NQTmNkPkoZ(BlockPredicate var1, Holder<Biome> var2, CnXxypmTFe.NkTivPtgyD var3, int var4, int var5, Map<Block, BlockPredicate> var6) {
         this.fXfZOSEyIB = var6;
         this.predicate = var1;
         this.fWJZSOvGcQ = var2;
         this.world = var3;
         this.fuWatbFHmv = Math.max(1, var4);
         this.fStgXFXsyo = Math.max(this.fuWatbFHmv, var5);
      }

      CMbyHNvHHS.NQTmNkPkoZ mHzluatVSM(List<BlockPredicate> var1) {
         if (var1.isEmpty()) {
            return this;
         }

         ArrayList var2 = new ArrayList(var1);
         if (this.predicate != null) {
            var2.add(this.predicate);
         }

         return new CMbyHNvHHS.NQTmNkPkoZ(
            var2.size() == 1 ? (BlockPredicate)var2.get(0) : BlockPredicate.m_190412_(var2),
            this.fWJZSOvGcQ,
            this.world,
            this.fuWatbFHmv,
            this.fStgXFXsyo,
            this.fXfZOSEyIB
         );
      }

      boolean mRAXctAViY(BlockState var1, BlockState var2, boolean var3) {
         boolean var4 = CMbyHNvHHS.UNDER_WATER.get();
         return this.fXECsVIcla.computeIfAbsent(List.of(var1, var2, var3, var4), var5 -> this.mqPdGFDnBe(var1, var2, var3, var4));
      }

      boolean mhfzzLSVJw(BlockState var1, BlockState var2) {
         return this.mRAXctAViY(var1, var2, true) != this.mRAXctAViY(var1, var2, false);
      }

      private boolean mqPdGFDnBe(BlockState var1, final BlockState var2, final boolean var3, final boolean var4) {
         final BlockState var5 = Blocks.f_49990_.m_49966_();
         CnXxypmTFe.NiUZMBcBMl var6 = new CnXxypmTFe.NiUZMBcBMl() {
            @Override
            public BlockState at(int var1, int var2x, int var3x) {
               if (var2x >= 0) {
                  return var4 ? var5 : Blocks.f_50016_.m_49966_();
               }

               boolean var4x = var1 == 0 && var3x == 0;
               return var2x == -1 && var3 && !var4x && Math.abs(var1) + Math.abs(var3x) == 1 ? var5 : var2;
            }

            @Override
            public int surface(Types var1, int var2x, int var3x) {
               return 0;
            }
         };

         try {
            WorldGenLevel var7 = CnXxypmTFe.NDERFWWGJO.level(new CnXxypmTFe.NmgjSgPyYx(var6), RandomSource.m_216335_(0L), this.fWJZSOvGcQ, this.world);
            BlockPos var8 = BlockPos.f_121853_;
            if (this.predicate != null && !this.predicate.test(var7, var8)) {
               return false;
            }

            BlockPredicate var9 = this.fXfZOSEyIB.get(var1.m_60734_());
            return var9 != null && !var9.test(var7, var8) ? false : var1.m_60710_(var7, var8);
         } catch (LinkageError | RuntimeException var10) {
            return false;
         }
      }

      BlockState[] mvPdsXWdyT(BlockState var1, long var2) {
         if (var1.m_60734_() instanceof DoublePlantBlock && var1.m_61138_(DoublePlantBlock.f_52858_)) {
            return new BlockState[]{
               (BlockState)var1.m_61124_(DoublePlantBlock.f_52858_, DoubleBlockHalf.LOWER),
               (BlockState)var1.m_61124_(DoublePlantBlock.f_52858_, DoubleBlockHalf.UPPER)
            };
         }

         int var4 = this.fuWatbFHmv + (int)((var2 >>> 37) % (this.fStgXFXsyo - this.fuWatbFHmv + 1));
         if (var4 <= 1) {
            return new BlockState[]{var1};
         }

         BlockState[] var5 = new BlockState[var4];
         Arrays.fill(var5, var1);
         return var5;
      }
   }

   public record NeKLDOdVWW(boolean threshold, double level, int below, int above, double ratio, double factor, double offset, double mean) {
      private static final int INFO_SIZE = 16384;
      private static final CMbyHNvHHS.NeKLDOdVWW.NERnTSZNka[] INFO = new CMbyHNvHHS.NeKLDOdVWW.NERnTSZNka[16384];

      double count(int var1, int var2) {
         var1 &= -16;
         var2 &= -16;
         if (this.threshold) {
            double var7 = infoNoise(var1, var2, 200.0);
            return var7 < this.level ? this.below : this.above;
         } else {
            double var3 = infoNoise(var1, var2, this.factor);
            return Math.max(0, (int)Math.ceil((var3 + this.offset) * this.ratio));
         }
      }

      private static double infoNoise(int var0, int var1, double var2) {
         long var4 = (long)(var0 >> 4) << 32 | var1 >> 4 & 4294967295L;
         long var6 = Double.doubleToRawLongBits(var2);
         int var8 = (int)HashCommon.mix(var4 * 31L + var6) & 16383;
         CMbyHNvHHS.NeKLDOdVWW.NERnTSZNka var9 = INFO[var8];
         if (var9 != null && var9.chunk == var4 && var9.divisor == var6) {
            return var9.noise;
         }

         double var10 = Biome.f_47433_.m_75449_(var0 / var2, var1 / var2, false);
         INFO[var8] = new CMbyHNvHHS.NeKLDOdVWW.NERnTSZNka(var4, var6, var10);
         return var10;
      }

      private record NERnTSZNka(long chunk, long divisor, double noise) {
      }
   }

   public record NvqBXuBnof(
      BlockStateProvider provider,
      double perColumn,
      int patchSide,
      double patchChance,
      double withinPatch,
      double share,
      CMbyHNvHHS.NeKLDOdVWW noise,
      boolean aroundTrees,
      CMbyHNvHHS.NQTmNkPkoZ needs
   ) {
      public static CMbyHNvHHS.NvqBXuBnof scattered(BlockStateProvider var0, double var1) {
         return scattered(var0, var1, null);
      }

      public static CMbyHNvHHS.NvqBXuBnof scattered(BlockStateProvider var0, double var1, CMbyHNvHHS.NeKLDOdVWW var3) {
         return new CMbyHNvHHS.NvqBXuBnof(var0, var1, 0, 0.0, 0.0, var1, var3, false, null);
      }

      public static CMbyHNvHHS.NvqBXuBnof patched(BlockStateProvider var0, int var1, double var2, double var4) {
         return patched(var0, var1, var2, var4, null);
      }

      public static CMbyHNvHHS.NvqBXuBnof patched(BlockStateProvider var0, int var1, double var2, double var4, CMbyHNvHHS.NeKLDOdVWW var6) {
         return new CMbyHNvHHS.NvqBXuBnof(var0, 0.0, var1, var2, var4, var2 * var4, var6, false, null);
      }

      public CMbyHNvHHS.NvqBXuBnof fromTrees() {
         return new CMbyHNvHHS.NvqBXuBnof(
            this.provider, this.perColumn, this.patchSide, this.patchChance, this.withinPatch, this.share, this.noise, true, this.needs
         );
      }

      public CMbyHNvHHS.NvqBXuBnof with(CMbyHNvHHS.NQTmNkPkoZ var1) {
         return new CMbyHNvHHS.NvqBXuBnof(
            this.provider, this.perColumn, this.patchSide, this.patchChance, this.withinPatch, this.share, this.noise, this.aroundTrees, var1
         );
      }

      double scale(int var1, int var2) {
         return this.noise == null ? 1.0 : this.noise.count(var1, var2) / Math.max(1.0E-6, this.noise.mean());
      }
   }
}
