package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.HashCommon;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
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
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.DryVegetationBlock;
import net.minecraft.world.level.block.LilyPadBlock;
import net.minecraft.world.level.block.MushroomBlock;
import net.minecraft.world.level.block.NetherFungusBlock;
import net.minecraft.world.level.block.NetherRootsBlock;
import net.minecraft.world.level.block.NetherSproutsBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public final class ClGzyzFDqt {
   private static final ThreadLocal<RandomSource> RANDOM = ThreadLocal.withInitial(() -> RandomSource.create(0L));
   private static final ThreadLocal<MutableBlockPos> fSODcNQbTT = ThreadLocal.withInitial(MutableBlockPos::new);
   static final ThreadLocal<Long2ObjectOpenHashMap<BlockState[]>> EXACT = new ThreadLocal<>();
   static final ThreadLocal<Long2ObjectOpenHashMap<BlockState>> fhEkmzWfYm = new ThreadLocal<>();
   public static final int fCJZctzEtD = Integer.getInteger("seedgen.exactstride", 1);
   public static final int fjzhgdQBPM = 0;
   public static final int fEpjJXETIG = 1;
   public static final int fwYdfntmxx = 2;
   private static final int fKeFvPHQuk = Integer.getInteger("seedgen.exactdirectional", 1);
   private static final int fEwXPgniwv = Integer.getInteger("seedgen.exactlevels", 1);
   public static volatile int fDRVDkdPEr = 1;
   static final ThreadLocal<Boolean> UNDER_WATER = ThreadLocal.withInitial(() -> false);
   private static final Set<ClGzyzFDqt.NyZRFbJxgG> fhfAOSDorO = Collections.newSetFromMap(new ConcurrentHashMap<>());

   public static int mjjrEJeatd(int var0) {
      int var1 = Integer.numberOfTrailingZeros(Math.max(1, var0)) - Integer.numberOfTrailingZeros(Math.max(1, fDRVDkdPEr));
      return var1 < fKeFvPHQuk ? 2 : (var1 < fEwXPgniwv ? 1 : 0);
   }

   private ClGzyzFDqt() {
   }

   public static BlockState[] masZbgTIqB(long var0, int var2, int var3, int var4, BlockState var5, ClGzyzFDqt.NyZRFbJxgG var6) {
      return msakucnMiB(var0, var2, var3, var4, var5, var6, false);
   }

   public static BlockState[] msakucnMiB(long var0, int var2, int var3, int var4, BlockState var5, ClGzyzFDqt.NyZRFbJxgG var6, boolean var7) {
      return mXAvtRwSfm(var0, var2, var3, var4, var5, var6, var7, null);
   }

   public static BlockState[] mXAvtRwSfm(
      long var0, int var2, int var3, int var4, BlockState var5, ClGzyzFDqt.NyZRFbJxgG var6, boolean var7, BooleanSupplier var8
   ) {
      boolean var9 = var5 != null && var5.getFluidState().is(FluidTags.WATER);
      if (var6 == null) {
         return null;
      }

      for (int var10 = 0; var10 < var6.kinds().length; var10++) {
         ClGzyzFDqt.NYweHKnPOd var11 = var6.kinds()[var10];
         if (!var7 || var11.aroundTrees()) {
            long var12 = mHonFzboPQ(var0 ^ var10 * 7146057691288625177L ^ var2 * -7046029254386353131L ^ var4 * -4417276706812531889L);
            if (mQkyxsoVLU(var11, var0, var10, var2, var4, var12)) {
               RandomSource var14 = RANDOM.get();
               var14.setSeed(var12);
               BlockState var15 = mVvDVeUReA(var11.provider(), var14, fSODcNQbTT.get().set(var2, var3, var4));
               if (mwtPKaJyIn(var15) == UNDER_WATER.get()) {
                  ClGzyzFDqt.NMESFIZiPi var16 = var11.needs();
                  if (var16 != null) {
                     if (!var15.isAir()) {
                        boolean var17 = var16.mPrqAhKOnX(var15, var5) && var8 != null && var8.getAsBoolean();
                        if (var16.mwOYATXHai(var15, var5, var17)) {
                           return var16.mffSQoYNyF(var15, var12);
                        }
                     }
                  } else if (!var9) {
                     boolean var18 = fhfAOSDorO.contains(var6);
                     if (var18 ? !var15.isAir() && var5 != null && var5.is(BlockTags.BLOCKS_MOTION) : mCZyTNVkrb(var15) && msycVCKrCQ(var15, var5)) {
                        if (var15.is(Blocks.KELP) || var15.is(Blocks.KELP_PLANT)) {
                           return mayqwfuQFX(1 + (int)((var12 >>> 33) % 10L));
                        } else if (var15.is(Blocks.BAMBOO)) {
                           return CsjusCgOAY.mASmMZtWMF(5 + (int)((var12 >>> 33) % 12L));
                        } else {
                           return var15.getBlock() instanceof DoublePlantBlock
                              ? new BlockState[]{
                                 (BlockState)var15.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER),
                                 (BlockState)var15.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER)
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

   private static boolean mQkyxsoVLU(ClGzyzFDqt.NYweHKnPOd var0, long var1, int var3, int var4, int var5, long var6) {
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
            long var16 = mHonFzboPQ(var1 ^ var3 * 9217519529733652481L ^ (var12 + var15) * -4658895280553007687L ^ (var13 + var14) * -7723592293110705685L);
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

   public static boolean mwtPKaJyIn(BlockState var0) {
      return var0.is(Blocks.KELP) || var0.is(Blocks.KELP_PLANT) || var0.is(Blocks.SEAGRASS) || var0.is(Blocks.TALL_SEAGRASS) || var0.is(Blocks.SEA_PICKLE);
   }

   static BlockState[] mayqwfuQFX(int var0) {
      BlockState[] var1 = new BlockState[var0];

      for (int var2 = 0; var2 < var0 - 1; var2++) {
         var1[var2] = Blocks.KELP_PLANT.defaultBlockState();
      }

      var1[var0 - 1] = Blocks.KELP.defaultBlockState();
      return var1;
   }

   static boolean mCZyTNVkrb(BlockState var0) {
      return mwtPKaJyIn(var0) ? true : var0.getBlock() instanceof VegetationBlock && !(var0.getBlock() instanceof LilyPadBlock) || var0.is(Blocks.BAMBOO);
   }

   static BlockState mVvDVeUReA(BlockStateProvider var0, RandomSource var1, BlockPos var2) {
      try {
         return var0.getState(null, var1, var2);
      } catch (LinkageError | RuntimeException var4) {
         return Blocks.AIR.defaultBlockState();
      }
   }

   static void mbIxSIKYvN(ClGzyzFDqt.NyZRFbJxgG var0) {
      fhfAOSDorO.add(var0);
   }

   static boolean msycVCKrCQ(BlockState var0, BlockState var1) {
      if (var1 != null && mwtPKaJyIn(var0)) {
         return var1.is(BlockTags.BLOCKS_MOTION) && !var1.is(Blocks.MAGMA_BLOCK) && !mwtPKaJyIn(var1);
      } else if (var1 == null) {
         return false;
      } else if (var0.is(Blocks.BAMBOO)) {
         return var1.is(BlockTags.SUPPORTS_BAMBOO);
      } else if (var0.getBlock() instanceof DryVegetationBlock) {
         return var1.is(BlockTags.SUPPORTS_DRY_VEGETATION);
      } else if (var0.getBlock() instanceof MushroomBlock) {
         return var1.isSolidRender();
      } else if (!(var0.getBlock() instanceof NetherRootsBlock) && !(var0.getBlock() instanceof NetherSproutsBlock)) {
         return !(var0.getBlock() instanceof NetherFungusBlock)
            ? mvAuhTlwbf(var1)
            : var1.is(BlockTags.NYLIUM) || var1.is(Blocks.MYCELIUM) || var1.is(Blocks.SOUL_SOIL) || mvAuhTlwbf(var1);
      } else {
         return var1.is(BlockTags.NYLIUM) || var1.is(Blocks.SOUL_SOIL) || mvAuhTlwbf(var1);
      }
   }

   private static boolean mvAuhTlwbf(BlockState var0) {
      return var0.is(BlockTags.SUPPORTS_VEGETATION) || var0.is(BlockTags.DIRT) || var0.is(Blocks.FARMLAND);
   }

   private static long mHonFzboPQ(long var0) {
      long var2 = var0 + -7046029254386353131L;
      var2 = (var2 ^ var2 >>> 30) * -4658895280553007687L;
      var2 = (var2 ^ var2 >>> 27) * -7723592293110705685L;
      return var2 ^ var2 >>> 31;
   }

   public record NLqEeNpTjF(boolean threshold, double level, int below, int above, double ratio, double factor, double offset, double mean) {
      private static final int INFO_SIZE = 16384;
      private static final ClGzyzFDqt.NLqEeNpTjF.NgXZOsXopz[] INFO = new ClGzyzFDqt.NLqEeNpTjF.NgXZOsXopz[16384];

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
         ClGzyzFDqt.NLqEeNpTjF.NgXZOsXopz var9 = INFO[var8];
         if (var9 != null && var9.chunk == var4 && var9.divisor == var6) {
            return var9.noise;
         }

         double var10 = Biome.BIOME_INFO_NOISE.get(var0 / var2, var1 / var2);
         INFO[var8] = new ClGzyzFDqt.NLqEeNpTjF.NgXZOsXopz(var4, var6, var10);
         return var10;
      }

      private record NgXZOsXopz(long chunk, long divisor, double noise) {
      }
   }

   public static final class NMESFIZiPi {
      private final BlockPredicate predicate;
      private final Holder<Biome> fBTLhctQrV;
      private final CnYqTtyctg.NIENYyMsQF world;
      final int fapEqeIfJN;
      final int fqMCoWJqtq;
      private final Map<Block, BlockPredicate> fjPpGMomTd;
      private final ConcurrentHashMap<Object, Boolean> fxAIpDMCIi = new ConcurrentHashMap<>();

      public NMESFIZiPi(BlockPredicate var1, Holder<Biome> var2, CnYqTtyctg.NIENYyMsQF var3, int var4, int var5) {
         this(var1, var2, var3, var4, var5, Map.of());
      }

      public NMESFIZiPi(BlockPredicate var1, Holder<Biome> var2, CnYqTtyctg.NIENYyMsQF var3, int var4, int var5, Map<Block, BlockPredicate> var6) {
         this.fjPpGMomTd = var6;
         this.predicate = var1;
         this.fBTLhctQrV = var2;
         this.world = var3;
         this.fapEqeIfJN = Math.max(1, var4);
         this.fqMCoWJqtq = Math.max(this.fapEqeIfJN, var5);
      }

      boolean mwOYATXHai(BlockState var1, BlockState var2, boolean var3) {
         boolean var4 = ClGzyzFDqt.UNDER_WATER.get();
         return this.fxAIpDMCIi.computeIfAbsent(List.of(var1, var2, var3, var4), var5 -> this.mWnPcVYdDs(var1, var2, var3, var4));
      }

      boolean mPrqAhKOnX(BlockState var1, BlockState var2) {
         return this.mwOYATXHai(var1, var2, true) != this.mwOYATXHai(var1, var2, false);
      }

      private boolean mWnPcVYdDs(BlockState var1, final BlockState var2, final boolean var3, final boolean var4) {
         final BlockState var5 = Blocks.WATER.defaultBlockState();
         CnYqTtyctg.NqfOJIFrPA var6 = new CnYqTtyctg.NqfOJIFrPA() {
            @Override
            public BlockState at(int var1, int var2x, int var3x) {
               if (var2x >= 0) {
                  return var4 ? var5 : Blocks.AIR.defaultBlockState();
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
            WorldGenLevel var7 = CnYqTtyctg.NxojYhctuF.level(new CnYqTtyctg.NEmfKLveiS(var6), RandomSource.create(0L), this.fBTLhctQrV, this.world);
            BlockPos var8 = BlockPos.ZERO;
            if (this.predicate != null && !this.predicate.test(var7, var8)) {
               return false;
            }

            BlockPredicate var9 = this.fjPpGMomTd.get(var1.getBlock());
            return var9 != null && !var9.test(var7, var8) ? false : var1.canSurvive(var7, var8);
         } catch (LinkageError | RuntimeException var10) {
            return false;
         }
      }

      BlockState[] mffSQoYNyF(BlockState var1, long var2) {
         if (var1.getBlock() instanceof DoublePlantBlock && var1.hasProperty(DoublePlantBlock.HALF)) {
            return new BlockState[]{
               (BlockState)var1.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER), (BlockState)var1.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER)
            };
         }

         int var4 = this.fapEqeIfJN + (int)((var2 >>> 37) % (this.fqMCoWJqtq - this.fapEqeIfJN + 1));
         if (var4 <= 1) {
            return new BlockState[]{var1};
         }

         BlockState[] var5 = new BlockState[var4];
         Arrays.fill(var5, var1);
         return var5;
      }
   }

   public record NYweHKnPOd(
      BlockStateProvider provider,
      double perColumn,
      int patchSide,
      double patchChance,
      double withinPatch,
      double share,
      ClGzyzFDqt.NLqEeNpTjF noise,
      boolean aroundTrees,
      ClGzyzFDqt.NMESFIZiPi needs
   ) {
      public static ClGzyzFDqt.NYweHKnPOd scattered(BlockStateProvider var0, double var1) {
         return scattered(var0, var1, null);
      }

      public static ClGzyzFDqt.NYweHKnPOd scattered(BlockStateProvider var0, double var1, ClGzyzFDqt.NLqEeNpTjF var3) {
         return new ClGzyzFDqt.NYweHKnPOd(var0, var1, 0, 0.0, 0.0, var1, var3, false, null);
      }

      public static ClGzyzFDqt.NYweHKnPOd patched(BlockStateProvider var0, int var1, double var2, double var4) {
         return patched(var0, var1, var2, var4, null);
      }

      public static ClGzyzFDqt.NYweHKnPOd patched(BlockStateProvider var0, int var1, double var2, double var4, ClGzyzFDqt.NLqEeNpTjF var6) {
         return new ClGzyzFDqt.NYweHKnPOd(var0, 0.0, var1, var2, var4, var2 * var4, var6, false, null);
      }

      public ClGzyzFDqt.NYweHKnPOd fromTrees() {
         return new ClGzyzFDqt.NYweHKnPOd(
            this.provider, this.perColumn, this.patchSide, this.patchChance, this.withinPatch, this.share, this.noise, true, this.needs
         );
      }

      public ClGzyzFDqt.NYweHKnPOd with(ClGzyzFDqt.NMESFIZiPi var1) {
         return new ClGzyzFDqt.NYweHKnPOd(
            this.provider, this.perColumn, this.patchSide, this.patchChance, this.withinPatch, this.share, this.noise, this.aroundTrees, var1
         );
      }

      double scale(int var1, int var2) {
         return this.noise == null ? 1.0 : this.noise.count(var1, var2) / Math.max(1.0E-6, this.noise.mean());
      }
   }

   public record NyZRFbJxgG(ClGzyzFDqt.NYweHKnPOd[] kinds, double perColumn) {
      public static ClGzyzFDqt.NyZRFbJxgG of(List<ClGzyzFDqt.NYweHKnPOd> var0) {
         if (var0.isEmpty()) {
            return null;
         }

         double var1 = 0.0;

         for (ClGzyzFDqt.NYweHKnPOd var4 : var0) {
            var1 += var4.share() - var1 * var4.share();
         }

         return var1 <= 0.0 ? null : new ClGzyzFDqt.NyZRFbJxgG(var0.toArray(new ClGzyzFDqt.NYweHKnPOd[0]), var1);
      }
   }
}
