package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.AbstractList;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.RandomAccess;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkSource;
import net.minecraft.world.level.chunk.EmptyLevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.LightChunk;
import net.minecraft.world.level.chunk.PalettedContainerFactory;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.XoroshiroRandomSource;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.DiskFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer.FoliageAttachment;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer.FoliageSetter;
import net.minecraft.world.level.levelgen.feature.rootplacers.RootPlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator.Context;
import net.minecraft.world.level.levelgen.placement.FeaturePlacer;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.ticks.BlackholeTickAccess;
import net.minecraft.world.ticks.TickPriority;

final class CnYqTtyctg {
   static final ThreadLocal<CeDDdAFqKG> RUNNING_IN = new ThreadLocal<>();
   private static final Set<String> flyetIvqBa = ConcurrentHashMap.newKeySet();
   private static final BlockState[] fLsPONqMuZ = new BlockState[]{
      Blocks.GRASS_BLOCK.defaultBlockState(),
      Blocks.SAND.defaultBlockState(),
      Blocks.MUD.defaultBlockState(),
      Blocks.MOSS_BLOCK.defaultBlockState(),
      Blocks.NETHERRACK.defaultBlockState(),
      Blocks.CRIMSON_NYLIUM.defaultBlockState(),
      Blocks.WARPED_NYLIUM.defaultBlockState(),
      Blocks.SOUL_SOIL.defaultBlockState(),
      Blocks.END_STONE.defaultBlockState(),
      Blocks.SNOW_BLOCK.defaultBlockState()
   };
   private static final Set<String> foZdzrGFTX = ConcurrentHashMap.newKeySet();
   private static final int fjvZZMfuQw = 5;
   public static final AtomicLong UNDER_NANOS = new AtomicLong();
   private static final boolean fArIHfPHHB = !"false".equals(System.getProperty("seedgen.regionrandom"));
   private static final Identifier fmnucrfZtv = Identifier.withDefaultNamespace("worldgen_region_random");

   static CnYqTtyctg.NqfOJIFrPA floor(final BlockState var0) {
      return new CnYqTtyctg.NqfOJIFrPA() {
         @Override
         public BlockState at(int var1, int var2, int var3) {
            return var2 < 0 ? var0 : Blocks.AIR.defaultBlockState();
         }

         @Override
         public int surface(Types var1, int var2, int var3) {
            return 0;
         }
      };
   }

   private CnYqTtyctg() {
   }

   static CnYqTtyctg.NqMSAOpRZx grow(Feature var0, Holder<Biome> var1, long var2, BlockState var4, CnYqTtyctg.NIENYyMsQF var5) {
      return grow(var0, var1, var2, var4, var5, BlockPos.ZERO);
   }

   static CnYqTtyctg.NqMSAOpRZx grow(Feature var0, Holder<Biome> var1, long var2, BlockState var4, CnYqTtyctg.NIENYyMsQF var5, BlockPos var6) {
      if (var0 instanceof TreeFeature var7) {
         try {
            return msFYHDzeiM(var7, RandomSource.create(var2), var1, var5);
         } catch (StackOverflowError | LinkageError | RuntimeException var13) {
            return null;
         }
      } else {
         if (var4 != null && !var4.isAir()) {
            CnYqTtyctg.NqMSAOpRZx var8 = maomVEWoBe(var0, var1, var4, RandomSource.create(var2), var5, var6);
            if (var8 != null && !var8.isEmpty()) {
               return var8;
            }
         }

         for (BlockState var11 : fLsPONqMuZ) {
            if (var11 != var4) {
               CnYqTtyctg.NqMSAOpRZx var12 = maomVEWoBe(var0, var1, var11, RandomSource.create(var2), var5, var6);
               if (var12 != null && !var12.isEmpty()) {
                  return var12;
               }
            }
         }

         return null;
      }
   }

   private static CnYqTtyctg.NqMSAOpRZx msFYHDzeiM(TreeFeature var0, RandomSource var1, Holder<Biome> var2, CnYqTtyctg.NIENYyMsQF var3) {
      final CnYqTtyctg.NEmfKLveiS var4 = new CnYqTtyctg.NEmfKLveiS(floor(Blocks.GRASS_BLOCK.defaultBlockState()));
      WorldGenLevel var5 = CnYqTtyctg.NxojYhctuF.level(var4, var1, var2, var3);
      int var6 = var0.trunkPlacer().getTreeHeight(var1);
      int var7 = var0.foliagePlacer().foliageHeight(var1, var6, var0);
      int var8 = var0.foliagePlacer().foliageRadius(var1, var6 - var7);
      BlockPos var9 = BlockPos.ZERO;
      BlockPos var10 = var0.rootPlacer().map(var2x -> var2x.getTrunkOrigin(var9, var1)).orElse(var9);
      HashSet var11 = new HashSet();
      HashSet var12 = new HashSet();
      final HashSet var13 = new HashSet();
      BiConsumer var14 = (var2x, var3x) -> {
         var11.add(var2x.immutable());
         var4.mvQIwUrhPV(var2x, var3x);
      };
      BiConsumer var15 = (var2x, var3x) -> {
         var12.add(var2x.immutable());
         var4.mvQIwUrhPV(var2x, var3x);
      };
      FoliageSetter var16 = new FoliageSetter() {
         public void set(BlockPos var1, BlockState var2x) {
            var13.add(var1.immutable());
            var4.mvQIwUrhPV(var1, var2x);
         }

         public boolean isSet(BlockPos var1) {
            return var13.contains(var1);
         }
      };
      if (var0.rootPlacer().isPresent()) {
         try {
            ((RootPlacer)var0.rootPlacer().get()).placeRoots(var5, var14, var1, var9, var10, var0);
         } catch (RuntimeException var22) {
            var11.clear();
         }
      }

      for (FoliageAttachment var18 : var0.trunkPlacer().placeTrunk(var5, var15, var1, var6, var10, var0)) {
         var0.foliagePlacer().createFoliage(var5, var16, var1, var0, var6, var18, var7, var8);
      }

      if (var12.isEmpty() && var13.isEmpty()) {
         return null;
      }

      if (!var0.decorators().isEmpty()) {
         Context var23 = new Context(var5, var4::mvQIwUrhPV, var1, var12, var13, var11);

         for (TreeDecorator var19 : var0.decorators()) {
            try {
               var19.place(var23);
            } catch (RuntimeException var21) {
            }
         }
      }

      return var4.mMbxYrkvsG();
   }

   static WorldGenLevel placementLevel(
      CnYqTtyctg.NqfOJIFrPA var0, CnYqTtyctg.NIENYyMsQF var1, RandomSource var2, Function<BlockPos, Holder<Biome>> var3, long var4
   ) {
      return CnYqTtyctg.NxojYhctuF.level(new CnYqTtyctg.NEmfKLveiS(var0), var2, var3, var1, var4);
   }

   static CnYqTtyctg.NqMSAOpRZx growPlaced(
      PlacedFeature var0,
      int var1,
      int var2,
      CnYqTtyctg.NqfOJIFrPA var3,
      CnYqTtyctg.NIENYyMsQF var4,
      Function<BlockPos, Holder<Biome>> var5,
      long var6,
      int var8,
      int var9
   ) {
      CnYqTtyctg.NEmfKLveiS var10 = new CnYqTtyctg.NEmfKLveiS(var3);
      WorldgenRandom var11 = new WorldgenRandom(new XoroshiroRandomSource(var6));
      BlockPos var12 = new BlockPos(var8 << 4, var4.minY(), var9 << 4);
      long var13 = var11.setDecorationSeed(var6, var12.getX(), var12.getZ());
      var11.setFeatureSeed(var13, var1, var2);
      WorldGenLevel var15 = CnYqTtyctg.NxojYhctuF.level(var10, regionRandom(var4, var8, var9, var11), var5, var4, var6);

      try {
         new FeaturePlacer(var15, var4.generator()).placeWithBiomeCheck(var0, var11, var12);
      } catch (StackOverflowError | LinkageError | RuntimeException var17) {
         return new CnYqTtyctg.NqMSAOpRZx(List.of(), List.of());
      }

      return var10.msUBJKFTWp();
   }

   static CnYqTtyctg.NqMSAOpRZx growChunk(
      List<PlacedFeature> var0,
      int[] var1,
      int[] var2,
      CnYqTtyctg.NqfOJIFrPA var3,
      CnYqTtyctg.NIENYyMsQF var4,
      Function<BlockPos, Holder<Biome>> var5,
      long var6,
      int var8,
      int var9,
      List<CnYqTtyctg.NqMSAOpRZx> var10,
      long[] var11,
      boolean[] var12
   ) {
      CnYqTtyctg.NEmfKLveiS var13 = CnYqTtyctg.NEmfKLveiS.msftmdWwWx(var3);

      try {
         return mipvjQRFwn(var13, var0, var1, var2, var3, var4, var5, var6, var8, var9, var10, var11, var12, null);
      } finally {
         CnYqTtyctg.NEmfKLveiS.msQwBEMEPw(var13);
      }
   }

   static CnYqTtyctg.NqMSAOpRZx growChunkWith(
      List<PlacedFeature> var0,
      int[] var1,
      int[] var2,
      CnYqTtyctg.NqfOJIFrPA var3,
      CnYqTtyctg.NIENYyMsQF var4,
      Function<BlockPos, Holder<Biome>> var5,
      long var6,
      int var8,
      int var9,
      List<CnYqTtyctg.NqMSAOpRZx> var10,
      CnYqTtyctg.NGqtjHCoxj var11,
      boolean var12
   ) {
      CnYqTtyctg.NEmfKLveiS var13 = CnYqTtyctg.NEmfKLveiS.msftmdWwWx(var3);

      try {
         mipvjQRFwn(var13, var0, var1, var2, var3, var4, var5, var6, var8, var9, var10, null, null, var11);
         return var13.mbdnouUbJw(var12);
      } finally {
         CnYqTtyctg.NEmfKLveiS.msQwBEMEPw(var13);
      }
   }

   static CnYqTtyctg.NqMSAOpRZx growChunkThen(
      List<PlacedFeature> var0,
      int[] var1,
      int[] var2,
      CnYqTtyctg.NqfOJIFrPA var3,
      CnYqTtyctg.NIENYyMsQF var4,
      Function<BlockPos, Holder<Biome>> var5,
      long var6,
      int var8,
      int var9,
      Consumer<WorldGenLevel> var10
   ) {
      CnYqTtyctg.NEmfKLveiS var11 = CnYqTtyctg.NEmfKLveiS.msftmdWwWx(var3);

      try {
         if (!var0.isEmpty()) {
            mipvjQRFwn(var11, var0, var1, var2, var3, var4, var5, var6, var8, var9, List.of(), null, null, null);
         }

         if (var10 != null) {
            try {
               var10.accept(CnYqTtyctg.NxojYhctuF.level(var11, RandomSource.create(var6 ^ ((long)var8 << 32 | var9 & 4294967295L)), var5, var4, var6));
            } catch (StackOverflowError | LinkageError | RuntimeException var16) {
               if (foZdzrGFTX.size() < 5 && foZdzrGFTX.add("decoration")) {
                  SeedGenCore.LOGGER.info("SGVK D0074 {}", var16.toString());
               }
            }
         }

         return var11.msUBJKFTWp();
      } finally {
         CnYqTtyctg.NEmfKLveiS.msQwBEMEPw(var11);
      }
   }

   private static CnYqTtyctg.NqMSAOpRZx mipvjQRFwn(
      CnYqTtyctg.NEmfKLveiS var0,
      List<PlacedFeature> var1,
      int[] var2,
      int[] var3,
      CnYqTtyctg.NqfOJIFrPA var4,
      CnYqTtyctg.NIENYyMsQF var5,
      Function<BlockPos, Holder<Biome>> var6,
      long var7,
      int var9,
      int var10,
      List<CnYqTtyctg.NqMSAOpRZx> var11,
      long[] var12,
      boolean[] var13,
      CnYqTtyctg.NGqtjHCoxj var14
   ) {
      long var15 = System.nanoTime();
      int var17 = var9 - 1 << 4;
      int var18 = (var9 + 2 << 4) - 1;
      int var19 = var10 - 1 << 4;
      int var20 = (var10 + 2 << 4) - 1;

      for (CnYqTtyctg.NqMSAOpRZx var22 : var11) {
         List var23 = var22.states();
         if (var22.positions() instanceof CnYqTtyctg.NocTxeMmCY var24) {
            for (int var46 = 0; var46 < var24.size(); var46++) {
               long var48 = var24.packed(var46);
               int var28 = BlockPos.getX(var48);
               int var29 = BlockPos.getZ(var48);
               if (var28 >= var17 && var28 <= var18 && var29 >= var19 && var29 <= var20) {
                  var0.mBlwShUcaj(var48, (BlockState)var23.get(var46));
               }
            }
         } else {
            for (int var45 = 0; var45 < var22.positions().size(); var45++) {
               BlockPos var26 = var22.positions().get(var45);
               if (var26.getX() >= var17 && var26.getX() <= var18 && var26.getZ() >= var19 && var26.getZ() <= var20) {
                  var0.mBlwShUcaj(var26.asLong(), (BlockState)var23.get(var45));
               }
            }
         }
      }

      if (!var11.isEmpty()) {
         UNDER_NANOS.addAndGet(System.nanoTime() - var15);
      }

      WorldgenRandom var42 = new WorldgenRandom(new XoroshiroRandomSource(var7));
      BlockPos var43 = new BlockPos(var9 << 4, var5.minY(), var10 << 4);
      long var44 = var42.setDecorationSeed(var7, var43.getX(), var43.getZ());
      WorldGenLevel var47 = CnYqTtyctg.NxojYhctuF.level(var0, regionRandom(var5, var9, var10, var42), var6, var5, var7);
      if (CNhGsBuggU.TRACE != null
         && var9 == Integer.getInteger("seedgen.tracex", Integer.MIN_VALUE)
         && var10 == Integer.getInteger("seedgen.tracez", Integer.MIN_VALUE)
         && var11.isEmpty()) {
         StringBuilder var49 = new StringBuilder();

         for (int var27 = 0; var27 < 16; var27++) {
            var49.append("\n  ");

            for (int var54 = 0; var54 < 16; var54++) {
               int var56 = (var9 << 4) + var54;
               int var30 = (var10 << 4) + var27;
               int var31 = var4.surface(Types.OCEAN_FLOOR_WG, var56, var30) - 1;
               var49.append(groundLetter(var4.at(var56, var31, var30))).append(var31 % 10);
            }
         }

         SeedGenCore.LOGGER.info("trace chunk {} {} ground (letter, y last digit):{}", new Object[]{var9, var10, var49});
      }

      if (CPwPvXJpSu.anyRun && CPwPvXJpSu.target == ChunkPos.pack(var9, var10)) {
         CPwPvXJpSu.RUN.add("run (" + var11.size() + " chunks under it, " + var1.size() + " features)");
      }

      if (var47 instanceof CeDDdAFqKG var50) {
         var50.center(var9, var10);
      }

      CeDDdAFqKG var51 = RUNNING_IN.get();
      RUNNING_IN.set(var47 instanceof CeDDdAFqKG var52 ? var52 : null);

      try {
         int var53 = 0;

         for (int var55 = 0; var55 < var1.size(); var55++) {
            while (var14 != null && var53 <= var3[var55] && var53 < var14.steps()) {
               var14.place(var47, var42, var44, var53++);
            }

            var42.setFeatureSeed(var44, var2[var55], var3[var55]);
            int var57 = var0.mkAAMPMPuu();
            long var58 = CNhGsBuggU.TIMES == null && var12 == null ? 0L : System.nanoTime();
            var0.fipaqhnvGl = false;

            try {
               new FeaturePlacer(var47, var5.generator()).placeWithBiomeCheck((PlacedFeature)var1.get(var55), var42, var43);
            } catch (StackOverflowError | LinkageError | RuntimeException var40) {
               String var33 = var3[var55] + "/" + var2[var55] + " " + CNhGsBuggU.NAMES.get(var3[var55] + "/" + var2[var55]);
               if (foZdzrGFTX.size() < 20 && foZdzrGFTX.add("grow " + var33)) {
                  SeedGenCore.LOGGER.warn("SGVK D0075 {} {}", new Object[]{var33, var40.toString(), var40});
               }

               if (CNhGsBuggU.TRACE != null) {
                  CNhGsBuggU.TRACE
                     .merge(var3[var55] + "/" + var2[var55] + " " + CNhGsBuggU.NAMES.get(var3[var55] + "/" + var2[var55]) + " threw " + var40, 1, Integer::sum);
               }

               String var34 = String.valueOf(CnYqTtyctg.NsCkxezZGa.maXNIKwPBG((PlacedFeature)var1.get(var55)));
               if (flyetIvqBa.size() < 12 && flyetIvqBa.add(var34)) {
                  SeedGenCore.LOGGER.info("SGVK D0076 {} {}", var34, var40.toString());
               }
            }

            if (var13 != null) {
               var13[var55] = var0.fipaqhnvGl;
            }

            CNhGsBuggU.NjnidhaNfq var32 = CNhGsBuggU.HOOK;
            if (var32 != null && var0.mkAAMPMPuu() > var57) {
               CnYqTtyctg.NqMSAOpRZx var59 = var0.msUBJKFTWp();
               var32.placed(
                  var9,
                  var10,
                  var3[var55] + "/" + var2[var55] + " " + CNhGsBuggU.NAMES.get(var3[var55] + "/" + var2[var55]),
                  var59.positions().subList(Math.min(var57, var59.positions().size()), var59.positions().size()),
                  var59.states().subList(Math.min(var57, var59.states().size()), var59.states().size())
               );
            }

            if (var58 != 0L) {
               long var60 = System.nanoTime() - var58;
               if (var12 != null) {
                  var12[var55] = var60;
               }

               if (CNhGsBuggU.TIMES != null) {
                  CNhGsBuggU.TIMES.merge(var3[var55] + "/" + var2[var55] + " " + CNhGsBuggU.NAMES.get(var3[var55] + "/" + var2[var55]), var60, Long::sum);
               }
            }

            if (CNhGsBuggU.TRACE != null && var0.mkAAMPMPuu() > var57) {
               CNhGsBuggU.TRACE
                  .merge(var3[var55] + "/" + var2[var55] + " " + CNhGsBuggU.NAMES.get(var3[var55] + "/" + var2[var55]) + " grew in chunks", 1, Integer::sum);
               if (var9 == Integer.getInteger("seedgen.tracex", Integer.MIN_VALUE) && var10 == Integer.getInteger("seedgen.tracez", Integer.MIN_VALUE)) {
                  StringBuilder var61 = new StringBuilder();
                  List var62 = var0.msUBJKFTWp().positions();
                  List var35 = var0.msUBJKFTWp().states();

                  for (int var36 = 0; var36 < var62.size(); var36++) {
                     if (((BlockState)var35.get(var36)).is(BlockTags.LOGS)
                        && (
                           var36 == 0
                              || !((BlockState)var35.get(var36 - 1)).is(BlockTags.LOGS)
                              || ((BlockPos)var62.get(var36 - 1)).getY() != ((BlockPos)var62.get(var36)).getY() - 1
                        )) {
                        var61.append(" ")
                           .append(((BlockPos)var62.get(var36)).getX() & 15)
                           .append(",")
                           .append(((BlockPos)var62.get(var36)).getY())
                           .append(",")
                           .append(((BlockPos)var62.get(var36)).getZ() & 15);
                     }
                  }

                  SeedGenCore.LOGGER
                     .info(
                        "trace chunk {} {} under {}: after {} logs at{}",
                        new Object[]{var9, var10, var11.size(), CNhGsBuggU.NAMES.get(var3[var55] + "/" + var2[var55]), var61}
                     );
               }
            }
         }

         while (var14 != null && var53 < var14.steps()) {
            var14.place(var47, var42, var44, var53++);
         }
      } finally {
         RUNNING_IN.set(var51);
      }

      return var0.msUBJKFTWp();
   }

   public static char groundLetter(BlockState var0) {
      String var1 = BuiltInRegistries.BLOCK.getKey(var0.getBlock()).getPath();
      return (char)(var1.equals("grass_block")
         ? 'g'
         : (
            var1.equals("coarse_dirt")
               ? 'c'
               : (
                  var1.equals("dirt")
                     ? 'd'
                     : (
                        var1.endsWith("terracotta")
                           ? 't'
                           : (var1.equals("red_sand") ? 'r' : (var1.equals("sand") ? 's' : (var1.equals("water") ? 'w' : (var1.equals("stone") ? 'S' : '?'))))
                     )
               )
         ));
   }

   static CnYqTtyctg.NqMSAOpRZx paint(
      List<Holder<PlacedFeature>> var0,
      CnYqTtyctg.NqfOJIFrPA var1,
      CnYqTtyctg.NIENYyMsQF var2,
      Function<BlockPos, Holder<Biome>> var3,
      long var4,
      int var6,
      int var7
   ) {
      return paint(var0, null, var1, var2, var3, var4, var6, var7);
   }

   static CnYqTtyctg.NqMSAOpRZx paint(
      List<Holder<PlacedFeature>> var0,
      int[][] var1,
      CnYqTtyctg.NqfOJIFrPA var2,
      CnYqTtyctg.NIENYyMsQF var3,
      Function<BlockPos, Holder<Biome>> var4,
      long var5,
      int var7,
      int var8
   ) {
      CnYqTtyctg.NEmfKLveiS var9 = new CnYqTtyctg.NEmfKLveiS(var2);
      WorldgenRandom var10 = new WorldgenRandom(new XoroshiroRandomSource(var5));
      BlockPos var11 = new BlockPos(var7 << 4, 0, var8 << 4);
      long var12 = var10.setDecorationSeed(var5, var11.getX(), var11.getZ());
      WorldGenLevel var14 = CnYqTtyctg.NxojYhctuF.level(var9, regionRandom(var3, var7, var8, var10), var4, var3, var5);
      int var15 = 0;

      for (Holder var17 : var0) {
         int[] var18 = var1 == null ? null : var1[var15];
         var15++;
         if (var18 != null) {
            var10.setFeatureSeed(var12, var18[1], var18[0]);
         } else {
            var10.setFeatureSeed(var12, var15 - 1, 0);
         }

         try {
            maDQWXezcy((PlacedFeature)var17.value(), var14, var3.generator(), var10, var11, var9);
         } catch (StackOverflowError | LinkageError | RuntimeException var21) {
            String var20 = var17.unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("a feature");
            if (foZdzrGFTX.size() < 5 && foZdzrGFTX.add(var20)) {
               SeedGenCore.LOGGER.info("SGVK D0077 {} {}", var20, var21);
            }
         }
      }

      return var9.msUBJKFTWp();
   }

   private static boolean maDQWXezcy(PlacedFeature var0, WorldGenLevel var1, ChunkGenerator var2, RandomSource var3, BlockPos var4, CnYqTtyctg.NEmfKLveiS var5) {
      if (var0.feature().value() instanceof DiskFeature var6 && !CnYqTtyctg.NfQPooOfnQ.off) {
         PlacementContext var9 = new PlacementContext(var1, var2, Optional.of(var0));
         boolean[] var8 = new boolean[1];
         CawnKHIKZE.mqTzULuybO(var0.placement(), var9, var3, var4, var5x -> {
            if (disk(var6, var1, var3, var5x, var5)) {
               var8[0] = true;
            }
         });
         return var8[0];
      } else {
         return new FeaturePlacer(var1, var2).placeWithBiomeCheck(var0, var3, var4);
      }
   }

   private static boolean disk(DiskFeature var0, WorldGenLevel var1, RandomSource var2, BlockPos var3, CnYqTtyctg.NEmfKLveiS var4) {
      boolean var5 = false;
      int var6 = var3.getY();
      int var7 = var6 + var0.halfHeight();
      int var8 = var6 - var0.halfHeight() - 1;
      int var9 = var0.radius().sample(var2);
      int var10 = CnYqTtyctg.NfQPooOfnQ.reachIfNeverAir(var0.target());
      if (var10 >= 0
         && var4.mWTbWqVrTs(var3.getX() - var9 - var10, var3.getZ() - var9 - var10, var3.getX() + var9 + var10, var3.getZ() + var9 + var10, var8 + 1 - var10)) {
         if (CnYqTtyctg.NfQPooOfnQ.checks.get() < 2000 && CnYqTtyctg.NfQPooOfnQ.checks.incrementAndGet() <= 2000) {
            CnYqTtyctg.NfQPooOfnQ.check(var0, var1, var3, var9, var7, var8);
         }

         return false;
      } else {
         MutableBlockPos var11 = new MutableBlockPos();

         for (BlockPos var13 : BlockPos.betweenClosed(var3.offset(-var9, 0, -var9), var3.offset(var9, 0, var9))) {
            int var14 = var13.getX() - var3.getX();
            int var15 = var13.getZ() - var3.getZ();
            if (var14 * var14 + var15 * var15 <= var9 * var9) {
               var11.set(var13);

               for (int var16 = var7; var16 > var8; var16--) {
                  var11.setY(var16);
                  if (var0.target().test(var1, var11)) {
                     BlockState var17 = ((BlockStateProvider)var0.stateProvider().value()).getOptionalState(var1, var2, var11);
                     if (var17 != null) {
                        var1.setBlock(var11, var17, 2);
                        var5 = true;
                     }
                  }
               }
            }
         }

         return var5;
      }
   }

   static CnYqTtyctg.NqMSAOpRZx build(
      Consumer<WorldGenLevel> var0,
      CnYqTtyctg.NqfOJIFrPA var1,
      CnYqTtyctg.NIENYyMsQF var2,
      Function<BlockPos, Holder<Biome>> var3,
      long var4,
      RandomSource var6,
      String var7
   ) {
      CnYqTtyctg.NEmfKLveiS var8 = new CnYqTtyctg.NEmfKLveiS(var1);

      try {
         var0.accept(CnYqTtyctg.NxojYhctuF.level(var8, var6, var3, var2, var4));
      } catch (StackOverflowError | LinkageError | RuntimeException var10) {
         if (foZdzrGFTX.size() < 5 && foZdzrGFTX.add(var7)) {
            SeedGenCore.LOGGER.info("SGVK D0078 {} {}", var7, var10);
         }

         return new CnYqTtyctg.NqMSAOpRZx(List.of(), List.of());
      }

      return var8.msUBJKFTWp();
   }

   static CnYqTtyctg.NqMSAOpRZx buildKeeping(
      Consumer<WorldGenLevel> var0,
      CnYqTtyctg.NqfOJIFrPA var1,
      CnYqTtyctg.NIENYyMsQF var2,
      Function<BlockPos, Holder<Biome>> var3,
      long var4,
      RandomSource var6,
      String var7
   ) {
      CnYqTtyctg.NEmfKLveiS var8 = new CnYqTtyctg.NEmfKLveiS(var1);

      try {
         var0.accept(CnYqTtyctg.NxojYhctuF.level(var8, var6, var3, var2, var4));
      } catch (StackOverflowError | LinkageError | RuntimeException var10) {
         if (foZdzrGFTX.size() < 5 && foZdzrGFTX.add(var7)) {
            SeedGenCore.LOGGER.info("SGVK D0079 {} {}", var7, var10.toString());
         }
      }

      return var8.msUBJKFTWp();
   }

   static CnYqTtyctg.NqMSAOpRZx growUnderWater(Feature var0, Holder<Biome> var1, long var2, CnYqTtyctg.NIENYyMsQF var4) {
      final BlockState var5 = Blocks.SAND.defaultBlockState();
      final BlockState var6 = Blocks.WATER.defaultBlockState();
      CnYqTtyctg.NqfOJIFrPA var7 = new CnYqTtyctg.NqfOJIFrPA() {
         @Override
         public BlockState at(int var1, int var2x, int var3) {
            return var2x < 0 ? var5 : (var2x < 32 ? var6 : Blocks.AIR.defaultBlockState());
         }

         @Override
         public int surface(Types var1, int var2x, int var3) {
            return var1 != Types.OCEAN_FLOOR && var1 != Types.OCEAN_FLOOR_WG ? 32 : 0;
         }
      };
      return mRuimxcVEw(var0, var1, var7, RandomSource.create(var2), var4, BlockPos.ZERO);
   }

   private static CnYqTtyctg.NqMSAOpRZx maomVEWoBe(
      Feature var0, Holder<Biome> var1, BlockState var2, RandomSource var3, CnYqTtyctg.NIENYyMsQF var4, BlockPos var5
   ) {
      return mRuimxcVEw(var0, var1, floor(var2), var3, var4, var5);
   }

   private static CnYqTtyctg.NqMSAOpRZx mRuimxcVEw(
      Feature var0, Holder<Biome> var1, CnYqTtyctg.NqfOJIFrPA var2, RandomSource var3, CnYqTtyctg.NIENYyMsQF var4, BlockPos var5
   ) {
      CnYqTtyctg.NEmfKLveiS var6 = new CnYqTtyctg.NEmfKLveiS(var2);

      try {
         WorldGenLevel var7 = CnYqTtyctg.NxojYhctuF.level(var6, var3, var1, var4);
         if (!var0.place(var7, var4.generator(), var3, var5)) {
            return null;
         }
      } catch (StackOverflowError | LinkageError | RuntimeException var10) {
         String var8 = String.valueOf(BuiltInRegistries.FEATURE_TYPE.getKey(var0.codec()));
         if (foZdzrGFTX.size() < 5 && foZdzrGFTX.add(var8)) {
            StackTraceElement var9 = var10.getStackTrace().length > 0 ? var10.getStackTrace()[0] : null;
            SeedGenCore.LOGGER.info("SGVK D0080 {} {} {}", new Object[]{var8, var10, var9 == null ? "" : " at " + var9});
         }

         return null;
      }

      return var6.mTgwHqVVsP();
   }

   static List<BlockPos> packed(List<BlockPos> var0) {
      if (var0 instanceof CnYqTtyctg.NPVjHOBzrw) {
         return var0;
      }

      long[] var1 = new long[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = ((BlockPos)var0.get(var2)).asLong();
      }

      return new CnYqTtyctg.NPVjHOBzrw(var1);
   }

   public static boolean isStandIn(Object var0) {
      return var0 instanceof CeDDdAFqKG
         || var0 != null
            && Proxy.isProxyClass(var0.getClass())
            && (Proxy.getInvocationHandler(var0) instanceof CnYqTtyctg.NxojYhctuF || Proxy.getInvocationHandler(var0) instanceof CnYqTtyctg.NrePrzZkvT);
   }

   static RandomSource regionRandom(CnYqTtyctg.NIENYyMsQF var0, int var1, int var2, RandomSource var3) {
      return fArIHfPHHB && var0 != null && var0.randomState() != null
         ? var0.randomState().getOrCreateRandomFactory(fmnucrfZtv).at(new BlockPos(var1 << 4, 0, var2 << 4))
         : var3;
   }

   static final class NEmfKLveiS {
      private CnYqTtyctg.NqfOJIFrPA terrain;
      boolean fipaqhnvGl;
      private final Long2ObjectLinkedOpenHashMap<BlockState> fuQGbZYrvh = new Long2ObjectLinkedOpenHashMap();
      private final Long2IntOpenHashMap fMYXvMfIwp;
      private final Long2IntOpenHashMap fmPWRGmbie;
      private final Long2IntOpenHashMap fAHiUochgb;
      private final Long2IntOpenHashMap fTUxaLUsIR;
      private final Long2ObjectOpenHashMap<BlockState> fpsVCGyNNO;
      private static final ThreadLocal<ArrayDeque<CnYqTtyctg.NEmfKLveiS>> fJRpTAhbuw = ThreadLocal.withInitial(ArrayDeque::new);
      private static volatile byte[] fCbmzjQuud = new byte[0];

      static CnYqTtyctg.NEmfKLveiS msftmdWwWx(CnYqTtyctg.NqfOJIFrPA var0) {
         CnYqTtyctg.NEmfKLveiS var1 = fJRpTAhbuw.get().pollFirst();
         if (var1 == null) {
            return new CnYqTtyctg.NEmfKLveiS(var0);
         }

         var1.terrain = var0;
         return var1;
      }

      static void msQwBEMEPw(CnYqTtyctg.NEmfKLveiS var0) {
         var0.fuQGbZYrvh.clear();
         var0.fpsVCGyNNO.clear();
         var0.fMYXvMfIwp.clear();
         var0.fmPWRGmbie.clear();
         var0.fAHiUochgb.clear();
         var0.fTUxaLUsIR.clear();
         var0.fipaqhnvGl = false;
         var0.terrain = null;
         var0.fuQGbZYrvh.trim(16384);
         var0.fpsVCGyNNO.trim(32768);
         var0.fMYXvMfIwp.trim(4096);
         var0.fmPWRGmbie.trim(4096);
         var0.fAHiUochgb.trim(4096);
         var0.fTUxaLUsIR.trim(4096);
         ArrayDeque var1 = fJRpTAhbuw.get();
         if (var1.size() < 4) {
            var1.addFirst(var0);
         }
      }

      NEmfKLveiS(CnYqTtyctg.NqfOJIFrPA var1) {
         this.terrain = var1;
         this.fpsVCGyNNO = new Long2ObjectOpenHashMap();
         this.fMYXvMfIwp = new Long2IntOpenHashMap();
         this.fmPWRGmbie = new Long2IntOpenHashMap();
         this.fAHiUochgb = new Long2IntOpenHashMap();
         this.fTUxaLUsIR = new Long2IntOpenHashMap();
         this.fMYXvMfIwp.defaultReturnValue(Integer.MIN_VALUE);
         this.fmPWRGmbie.defaultReturnValue(Integer.MIN_VALUE);
         this.fAHiUochgb.defaultReturnValue(Integer.MIN_VALUE);
         this.fTUxaLUsIR.defaultReturnValue(Integer.MIN_VALUE);
      }

      BlockState mfSJiwzczA(BlockPos var1) {
         BlockState var2 = (BlockState)this.fuQGbZYrvh.get(var1.asLong());
         if (var2 == null && !this.fpsVCGyNNO.isEmpty()) {
            var2 = (BlockState)this.fpsVCGyNNO.get(var1.asLong());
         }

         return var2 != null ? var2 : this.terrain.at(var1.getX(), var1.getY(), var1.getZ());
      }

      void mvQIwUrhPV(BlockPos var1, BlockState var2) {
         if (CPwPvXJpSu.ON && var1.asLong() == CPwPvXJpSu.POS) {
            CPwPvXJpSu.atPos("set " + var2, this);
         }

         if (var2.is(BlockTags.LOGS) || var2.is(BlockTags.LEAVES)) {
            this.fipaqhnvGl = true;
         }

         this.fuQGbZYrvh.put(var1.asLong(), var2);
         this.mAneSwSJYp(var1, var2);
      }

      int mkAAMPMPuu() {
         return this.fuQGbZYrvh.size();
      }

      boolean mWTbWqVrTs(int var1, int var2, int var3, int var4, int var5) {
         for (int var6 = var1; var6 <= var3; var6++) {
            for (int var7 = var2; var7 <= var4; var7++) {
               if (this.terrain.airFrom(var6, var7) > var5 || this.fMYXvMfIwp.get(BlockPos.asLong(var6, 0, var7)) >= var5) {
                  return false;
               }
            }
         }

         return true;
      }

      void mdNkcLYVMd(BlockPos var1, BlockState var2) {
         this.mBlwShUcaj(var1.asLong(), var2);
      }

      void mBlwShUcaj(long var1, BlockState var3) {
         if (CPwPvXJpSu.ON && var1 == CPwPvXJpSu.POS) {
            CPwPvXJpSu.atPos("under " + var3, this);
         }

         this.fpsVCGyNNO.put(var1, var3);
         this.msePWwzJvd(var1, var3);
      }

      private void mAneSwSJYp(BlockPos var1, BlockState var2) {
         this.msePWwzJvd(var1.asLong(), var2);
      }

      private void msePWwzJvd(long var1, BlockState var3) {
         int var4 = this.terrain.exactBottom();
         if (var4 != Integer.MIN_VALUE) {
            this.mxSQNPyJQv(var1, var3, var4);
         } else {
            if (!var3.isAir()) {
               int var5 = BlockPos.getY(var1);
               long var6 = BlockPos.asLong(BlockPos.getX(var1), 0, BlockPos.getZ(var1));
               this.fMYXvMfIwp.put(var6, Math.max(this.fMYXvMfIwp.get(var6), var5));
               int var8 = mrEEEAqalt(var3);
               if ((var8 & 1) != 0) {
                  this.fmPWRGmbie.put(var6, Math.max(this.fmPWRGmbie.get(var6), var5));
               }

               if ((var8 & 2) != 0) {
                  this.fAHiUochgb.put(var6, Math.max(this.fAHiUochgb.get(var6), var5));
               }

               if ((var8 & 4) != 0) {
                  this.fTUxaLUsIR.put(var6, Math.max(this.fTUxaLUsIR.get(var6), var5));
               }
            }
         }
      }

      private void mxSQNPyJQv(long var1, BlockState var3, int var4) {
         int var5 = BlockPos.getX(var1);
         int var6 = BlockPos.getY(var1);
         int var7 = BlockPos.getZ(var1);
         long var8 = BlockPos.asLong(var5, 0, var7);
         int var10 = var3.isAir() ? 0 : mrEEEAqalt(var3) | 8;
         this.mfHuZWMHCa(this.fMYXvMfIwp, Types.WORLD_SURFACE, 8, var8, var5, var6, var7, var10, var4);
         this.mfHuZWMHCa(this.fmPWRGmbie, Types.OCEAN_FLOOR, 1, var8, var5, var6, var7, var10, var4);
         this.mfHuZWMHCa(this.fAHiUochgb, Types.MOTION_BLOCKING, 2, var8, var5, var6, var7, var10, var4);
         this.mfHuZWMHCa(this.fTUxaLUsIR, Types.MOTION_BLOCKING_NO_LEAVES, 4, var8, var5, var6, var7, var10, var4);
      }

      private void mfHuZWMHCa(Long2IntOpenHashMap var1, Types var2, int var3, long var4, int var6, int var7, int var8, int var9, int var10) {
         int var11 = var1.get(var4);
         if (var11 == Integer.MIN_VALUE) {
            var11 = this.terrain.surface(var2, var6, var8) - 1;
            var1.put(var4, var11);
         }

         if ((var9 & var3) != 0) {
            if (var7 > var11) {
               var1.put(var4, var7);
            }
         } else if (var7 == var11) {
            MutableBlockPos var12 = new MutableBlockPos(var6, var7, var8);

            int var13;
            for (var13 = var7 - 1; var13 >= var10; var13--) {
               BlockState var14 = this.mfSJiwzczA(var12.setY(var13));
               if (!var14.isAir() && (var3 == 8 || (mrEEEAqalt(var14) & var3) != 0)) {
                  break;
               }
            }

            var1.put(var4, Math.max(var13, var10 - 1));
         }
      }

      private static int mrEEEAqalt(BlockState var0) {
         int var1 = Block.getId(var0);
         byte[] var2 = fCbmzjQuud;
         if (var1 >= 0 && var1 < var2.length && var2[var1] != 0) {
            return var2[var1] & 7;
         }

         int var3 = (Types.OCEAN_FLOOR.isOpaque().test(var0) ? 1 : 0)
            | (Types.MOTION_BLOCKING.isOpaque().test(var0) ? 2 : 0)
            | (Types.MOTION_BLOCKING_NO_LEAVES.isOpaque().test(var0) ? 4 : 0);
         if (var1 >= 0) {
            if (var1 >= var2.length) {
               var2 = Arrays.copyOf(var2, Math.max(var1 + 1, Block.BLOCK_STATE_REGISTRY.size()));
            }

            var2[var1] = (byte)(128 | var3);
            fCbmzjQuud = var2;
         }

         return var3;
      }

      int surface(Types var1, int var2, int var3) {
         if (var1 != Types.WORLD_SURFACE_WG && var1 != Types.OCEAN_FLOOR_WG) {
            Long2IntOpenHashMap var4 = var1 == Types.OCEAN_FLOOR
               ? this.fmPWRGmbie
               : (var1 == Types.MOTION_BLOCKING ? this.fAHiUochgb : (var1 == Types.MOTION_BLOCKING_NO_LEAVES ? this.fTUxaLUsIR : this.fMYXvMfIwp));
            int var5 = var4.get(BlockPos.asLong(var2, 0, var3));
            if (this.terrain.exactBottom() != Integer.MIN_VALUE) {
               return var5 == Integer.MIN_VALUE ? this.terrain.surface(var1, var2, var3) : var5 + 1;
            } else {
               return Math.max(this.terrain.surface(var1, var2, var3), var5 == Integer.MIN_VALUE ? Integer.MIN_VALUE : var5 + 1);
            }
         } else {
            return this.terrain.surface(var1, var2, var3);
         }
      }

      LevelSimulatedReader mYFoCGTbNe() {
         return new LevelSimulatedReader() {
            {
               Objects.requireNonNull(NEmfKLveiS.this);
            }

            public boolean isStateAtPosition(BlockPos var1, Predicate<BlockState> var2) {
               return var2.test(NEmfKLveiS.this.mfSJiwzczA(var1));
            }

            public boolean isFluidAtPosition(BlockPos var1, Predicate<FluidState> var2) {
               return var2.test(NEmfKLveiS.this.mfSJiwzczA(var1).getFluidState());
            }

            public <T extends BlockEntity> Optional<T> getBlockEntity(BlockPos var1, BlockEntityType<T> var2) {
               return Optional.empty();
            }

            public BlockPos getHeightmapPos(Types var1, BlockPos var2) {
               return new BlockPos(var2.getX(), NEmfKLveiS.this.surface(var1, var2.getX(), var2.getZ()), var2.getZ());
            }
         };
      }

      CnYqTtyctg.NqMSAOpRZx msUBJKFTWp() {
         return this.mbdnouUbJw(false);
      }

      CnYqTtyctg.NqMSAOpRZx mbdnouUbJw(boolean var1) {
         int var2 = 0;
         ObjectIterator var3 = this.fuQGbZYrvh.values().iterator();

         while (var3.hasNext()) {
            BlockState var4 = (BlockState)var3.next();
            if (var1 || !var4.isAir()) {
               var2++;
            }
         }

         long[] var8 = new long[var2];
         BlockState[] var9 = new BlockState[var2];
         int var5 = 0;
         ObjectBidirectionalIterator var6 = this.fuQGbZYrvh.long2ObjectEntrySet().fastIterator();

         while (var6.hasNext()) {
            Entry var7 = (Entry)var6.next();
            if (var1 || !((BlockState)var7.getValue()).isAir()) {
               var8[var5] = var7.getLongKey();
               var9[var5++] = (BlockState)var7.getValue();
            }
         }

         return new CnYqTtyctg.NqMSAOpRZx(new CnYqTtyctg.NPVjHOBzrw(var8), Arrays.asList(var9));
      }

      CnYqTtyctg.NqMSAOpRZx mMbxYrkvsG() {
         ArrayList var1 = new ArrayList();
         ArrayList var2 = new ArrayList();
         ObjectBidirectionalIterator var3 = this.fuQGbZYrvh.long2ObjectEntrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            BlockPos var5 = BlockPos.of(var4.getLongKey());
            BlockState var6 = (BlockState)var4.getValue();
            if (!var6.isAir()
               && (
                  var5.getY() >= 0
                     || var5.getY() >= -3 && var6.getFluidState().isEmpty() && var6.isSolidRender() && !var6.is(BlockTags.LOGS) && !var6.is(BlockTags.LEAVES)
               )) {
               var1.add(var5);
               var2.add(var6);
            }
         }

         return new CnYqTtyctg.NqMSAOpRZx(var1, var2);
      }

      CnYqTtyctg.NqMSAOpRZx mTgwHqVVsP() {
         ArrayList var1 = new ArrayList();
         ArrayList var2 = new ArrayList();
         ObjectBidirectionalIterator var3 = this.fuQGbZYrvh.long2ObjectEntrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            BlockPos var5 = BlockPos.of(var4.getLongKey());
            if (var5.getY() >= 0 && !((BlockState)var4.getValue()).isAir()) {
               var1.add(var5);
               var2.add((BlockState)var4.getValue());
            }
         }

         return new CnYqTtyctg.NqMSAOpRZx(var1, var2);
      }
   }

   interface NGqtjHCoxj {
      int steps();

      void place(WorldGenLevel var1, WorldgenRandom var2, long var3, int var5);
   }

   record NIENYyMsQF(
      ChunkGenerator generator, int minY, int height, ServerLevel level, RegistryAccess registries, Level any, RandomState randomState, long seed
   ) {
      NIENYyMsQF(ChunkGenerator var1, int var2, int var3, ServerLevel var4) {
         this(
            var1,
            var2,
            var3,
            var4,
            var4 == null ? null : var4.registryAccess(),
            var4,
            var4 == null ? null : var4.getChunkSource().randomState(),
            var4 == null ? 0L : var4.getSeed()
         );
      }

      static CnYqTtyctg.NIENYyMsQF of(ChunkGenerator var0, int var1, int var2, CeUEiMtqEF var3) {
         return new CnYqTtyctg.NIENYyMsQF(
            var0, var1, var2, var3.level(), var3.registries(), (Level)(var3.level() != null ? var3.level() : var3.anyLevel()), var3.randomState(), var3.seed()
         );
      }
   }

   static final class NPVjHOBzrw extends AbstractList<BlockPos> implements CnYqTtyctg.NocTxeMmCY, RandomAccess {
      private final long[] fYPpMgKyLq;

      NPVjHOBzrw(long[] var1) {
         this.fYPpMgKyLq = var1;
      }

      long[] longs() {
         return this.fYPpMgKyLq;
      }

      public BlockPos get(int var1) {
         return BlockPos.of(this.fYPpMgKyLq[var1]);
      }

      @Override
      public long packed(int var1) {
         return this.fYPpMgKyLq[var1];
      }

      @Override
      public int size() {
         return this.fYPpMgKyLq.length;
      }
   }

   private static final class NfQPooOfnQ {
      static final int CHECKED = 2000;
      static final AtomicInteger checks = new AtomicInteger();
      static volatile boolean off;
      private static final Map<BlockPredicate, Integer> fblluxqmEX = Collections.synchronizedMap(new WeakHashMap<>());

      static int reachIfNeverAir(BlockPredicate var0) {
         Integer var1 = fblluxqmEX.get(var0);
         if (var1 == null) {
            var1 = mVuklEMRSn(var0);
            fblluxqmEX.put(var0, var1);
         }

         return var1;
      }

      private static int mVuklEMRSn(BlockPredicate var0) {
         if (!mtSneTIBnO(var0, 0)) {
            return -1;
         }

         CnYqTtyctg.NrePrzZkvT var1 = new CnYqTtyctg.NrePrzZkvT();
         WorldGenLevel var2 = (WorldGenLevel)Proxy.newProxyInstance(WorldGenLevel.class.getClassLoader(), new Class[]{WorldGenLevel.class}, var1);

         try {
            boolean var3 = var0.test(var2, CnYqTtyctg.NrePrzZkvT.ORIGIN);
            return !var3 && !var1.unknown ? var1.reach : -1;
         } catch (RuntimeException | LinkageError var4) {
            return -1;
         }
      }

      private static boolean mtSneTIBnO(Object var0, int var1) {
         if (var0 instanceof BlockPredicate var2 && var1 <= 16) {
            Identifier var3 = BuiltInRegistries.BLOCK_PREDICATE_TYPE.getKey(var2.type());
            if (var3 != null && "minecraft".equals(var3.getNamespace())) {
               for (Class var4 = var0.getClass(); var4 != null && var4 != Object.class; var4 = var4.getSuperclass()) {
                  for (Field var8 : var4.getDeclaredFields()) {
                     if (!Modifier.isStatic(var8.getModifiers())) {
                        boolean var9 = BlockPredicate.class.isAssignableFrom(var8.getType());
                        boolean var10 = Collection.class.isAssignableFrom(var8.getType());
                        if (var9 || var10) {
                           Object var11;
                           try {
                              var8.setAccessible(true);
                              var11 = var8.get(var0);
                           } catch (ReflectiveOperationException | RuntimeException var14) {
                              return false;
                           }

                           if (var9 && !mtSneTIBnO(var11, var1 + 1)) {
                              return false;
                           }

                           if (var10) {
                              for (Object var13 : (Collection)var11) {
                                 if (var13 instanceof BlockPredicate && !mtSneTIBnO(var13, var1 + 1)) {
                                    return false;
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }

      static void check(DiskFeature var0, WorldGenLevel var1, BlockPos var2, int var3, int var4, int var5) {
         MutableBlockPos var6 = new MutableBlockPos();

         for (BlockPos var8 : BlockPos.betweenClosed(var2.offset(-var3, 0, -var3), var2.offset(var3, 0, var3))) {
            int var9 = var8.getX() - var2.getX();
            int var10 = var8.getZ() - var2.getZ();
            if (var9 * var9 + var10 * var10 <= var3 * var3) {
               var6.set(var8);

               for (int var11 = var4; var11 > var5; var11--) {
                  var6.setY(var11);
                  if (var0.target().test(var1, var6)) {
                     off = true;
                     SeedGenCore.LOGGER.warn("SGVK D0072 {} {}", var2, var6);
                     return;
                  }
               }
            }
         }
      }
   }

   interface NocTxeMmCY {
      long packed(int var1);

      int size();
   }

   record NqMSAOpRZx(List<BlockPos> positions, List<BlockState> states) {
      boolean isEmpty() {
         return this.positions.isEmpty();
      }
   }

   interface NqfOJIFrPA {
      BlockState at(int var1, int var2, int var3);

      int surface(Types var1, int var2, int var3);

      default int airFrom(int var1, int var2) {
         return Integer.MAX_VALUE;
      }

      default int beforeCarvers(int var1, int var2) {
         return Integer.MIN_VALUE;
      }

      default int waterTop(int var1, int var2) {
         return Integer.MIN_VALUE;
      }

      default BlockState caveUnder(int var1, int var2, int var3) {
         return null;
      }

      default int exactBottom() {
         return Integer.MIN_VALUE;
      }
   }

   private static final class NrePrzZkvT implements InvocationHandler {
      static final BlockPos ORIGIN = new BlockPos(0, 128, 0);
      int reach;
      boolean unknown;

      @Override
      public Object invoke(Object var1, Method var2, Object[] var3) {
         Map var4 = CnYqTtyctg.NxojYhctuF.fuzNtjxIiW;
         CnYqTtyctg.NxojYhctuF.Call var5 = var4 == null ? null : (CnYqTtyctg.NxojYhctuF.Call)var4.get(var2);
         if (var5 != CnYqTtyctg.NxojYhctuF.Call.GET_STATE && var5 != CnYqTtyctg.NxojYhctuF.Call.GET_FLUID && var5 != CnYqTtyctg.NxojYhctuF.Call.EMPTY) {
            switch (var2.getName()) {
               case "hashCode":
                  return System.identityHashCode(var1);
               case "equals":
                  return var1 == var3[0];
               case "toString":
                  return "SGVulkanite world of air";
               default:
                  this.unknown = true;
                  return CnYqTtyctg.NxojYhctuF.nothing(var2.getReturnType());
            }
         } else {
            BlockPos var6 = (BlockPos)var3[0];
            this.reach = Math.max(
               this.reach,
               Math.max(Math.abs(var6.getX() - ORIGIN.getX()), Math.max(Math.abs(var6.getY() - ORIGIN.getY()), Math.abs(var6.getZ() - ORIGIN.getZ())))
            );
            return var5 == CnYqTtyctg.NxojYhctuF.Call.GET_STATE
               ? Blocks.AIR.defaultBlockState()
               : (var5 == CnYqTtyctg.NxojYhctuF.Call.EMPTY ? true : Blocks.AIR.defaultBlockState().getFluidState());
         }
      }
   }

   private static final class NsCkxezZGa {
      static Object maXNIKwPBG(PlacedFeature var0) {
         return var0.feature().unwrapKey().map(var0x -> (Holder)var0x).orElse(var0.feature());
      }
   }

   static final class NxojYhctuF implements InvocationHandler {
      private static volatile Map<Method, CnYqTtyctg.NxojYhctuF.Call> fuzNtjxIiW;
      final CnYqTtyctg.NEmfKLveiS space;
      final RandomSource random;
      final Function<BlockPos, Holder<Biome>> biomes;
      final CnYqTtyctg.NIENYyMsQF world;
      final long seed;
      private CnYqTtyctg.NxojYhctuF.Call fuxgEBoczS;
      private final Map<Method, CnYqTtyctg.NxojYhctuF.Call> learned = new HashMap<>();
      private static final Set<String> fVXQLieLSl = ConcurrentHashMap.newKeySet();
      private static final boolean fnbtfiGsav = Boolean.getBoolean("seedgen.proxystandin");
      private static volatile Method fidKZLUvcg;
      private CnYqTtyctg.NxojYhctuF.NoUvyAtnRc fhLYEPuFkY;

      private NxojYhctuF(CnYqTtyctg.NEmfKLveiS var1, RandomSource var2, Function<BlockPos, Holder<Biome>> var3, CnYqTtyctg.NIENYyMsQF var4, long var5) {
         this.space = var1;
         this.random = var2;
         this.biomes = var3;
         this.world = var4;
         this.seed = var5;
      }

      static WorldGenLevel level(CnYqTtyctg.NEmfKLveiS var0, RandomSource var1, Holder<Biome> var2, CnYqTtyctg.NIENYyMsQF var3) {
         return level(var0, var1, var1x -> var2, var3, 0L);
      }

      static WorldGenLevel level(CnYqTtyctg.NEmfKLveiS var0, RandomSource var1, Function<BlockPos, Holder<Biome>> var2, CnYqTtyctg.NIENYyMsQF var3, long var4) {
         CnYqTtyctg.NxojYhctuF var6 = new CnYqTtyctg.NxojYhctuF(var0, var1, var2, var3, var4);
         if (fuzNtjxIiW == null || fnbtfiGsav) {
            WorldGenLevel var7 = (WorldGenLevel)Proxy.newProxyInstance(WorldGenLevel.class.getClassLoader(), new Class[]{WorldGenLevel.class}, var6);
            if (fuzNtjxIiW == null) {
               synchronized (CnYqTtyctg.NxojYhctuF.class) {
                  if (fuzNtjxIiW == null) {
                     fuzNtjxIiW = var6.mLaofydAOh(var7);
                  }
               }
            }

            if (fnbtfiGsav) {
               return var7;
            }
         }

         return CeDDdAFqKG.of(var6);
      }

      ChunkSource chunkSource() {
         return new CnYqTtyctg.NxojYhctuF.NASAKlEstz(this);
      }

      ChunkAccess chunkAt(int var1, int var2) {
         return this.mZVRfTEvIh(var1, var2);
      }

      private Map<Method, CnYqTtyctg.NxojYhctuF.Call> mLaofydAOh(WorldGenLevel var1) {
         BlockPos var2 = BlockPos.ZERO;
         BlockState var3 = Blocks.AIR.defaultBlockState();
         this.learn(CnYqTtyctg.NxojYhctuF.Call.GET_STATE, () -> var1.getBlockState(var2));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.GET_FLUID, () -> var1.getFluidState(var2));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.SET_STATE, () -> var1.setBlock(var2, var3, 3));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.SET_STATE_WITH_LIMIT, () -> var1.setBlock(var2, var3, 3, 512));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.REMOVE, () -> var1.removeBlock(var2, false));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.DESTROY, () -> var1.destroyBlock(var2, false, null, 512));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.STATE_AT, () -> var1.isStateAtPosition(var2, var0x -> true));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.FLUID_AT, () -> var1.isFluidAtPosition(var2, var0x -> true));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.EMPTY, () -> var1.isEmptyBlock(var2));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.RANDOM, var1::getRandom);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.MIN_Y, var1::getMinY);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.HEIGHT, var1::getHeight);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.MAX_Y, var1::getMaxY);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.HEIGHTMAP_POS, () -> var1.getHeightmapPos(Types.WORLD_SURFACE_WG, var2));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.HEIGHTMAP_Y, () -> var1.getHeight(Types.WORLD_SURFACE_WG, 0, 0));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.BLOCK_ENTITY, () -> var1.getBlockEntity(var2));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.TYPED_BLOCK_ENTITY, () -> var1.getBlockEntity(var2, BlockEntityTypes.BEEHIVE));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.CAN_WRITE, () -> var1.ensureCanWrite(var2));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.CLIENT_SIDE, var1::isClientSide);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.SEED, var1::getSeed);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.BLOCK_TICKS, var1::getBlockTicks);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.FLUID_TICKS, var1::getFluidTicks);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.BIOME, () -> var1.getBiome(var2));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.CHUNK, () -> var1.getChunk(0, 0, ChunkStatus.EMPTY, true));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.REGISTRIES, var1::registryAccess);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.SERVER_LEVEL, var1::getLevel);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.CHUNK_SOURCE, var1::getChunkSource);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.DIFFICULTY, () -> var1.getCurrentDifficultyAt(var2));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.SERVER, var1::getServer);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.ENVIRONMENT, var1::environmentAttributes);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.FEATURE_FLAGS, var1::enabledFeatures);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.DIMENSION, var1::dimensionType);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.BIOME_MANAGER, var1::getBiomeManager);
         this.learn(CnYqTtyctg.NxojYhctuF.Call.NOISE_BIOME, () -> var1.getUncachedNoiseBiome(0, 0, 0));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.TICK, () -> var1.scheduleTick(var2, Blocks.AIR, 1));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.TICK, () -> var1.scheduleTick(var2, Blocks.AIR, 1, TickPriority.NORMAL));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.TICK, () -> var1.scheduleTick(var2, Fluids.WATER, 1));
         this.learn(CnYqTtyctg.NxojYhctuF.Call.TICK, () -> var1.scheduleTick(var2, Fluids.WATER, 1, TickPriority.NORMAL));
         this.fuxgEBoczS = null;
         this.learned.forEach((var0, var1x) -> {
            if (var1x == CnYqTtyctg.NxojYhctuF.Call.GET_STATE) {
               fidKZLUvcg = var0;
            }
         });
         return new IdentityHashMap<>(this.learned);
      }

      private void learn(CnYqTtyctg.NxojYhctuF.Call var1, Runnable var2) {
         this.fuxgEBoczS = var1;

         try {
            var2.run();
         } catch (RuntimeException var4) {
         }
      }

      @Override
      public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
         if (var2 == fidKZLUvcg) {
            return this.space.mfSJiwzczA((BlockPos)var3[0]);
         }

         if (this.fuxgEBoczS != null) {
            this.learned.putIfAbsent(var2, this.fuxgEBoczS);
            return nothing(var2.getReturnType());
         }

         CnYqTtyctg.NxojYhctuF.Call var4 = fuzNtjxIiW.get(var2);
         if (var4 != null) {
            return this.mmluGGtsdB(var4, var3);
         }

         String var5 = var2.getName();
         switch (var5) {
            case "hashCode":
               return System.identityHashCode(var1);
            case "equals":
               return var1 == var3[0];
            case "toString":
               return "SGVulkanite stand-in world";
            case "getRawBrightness":
            case "getMaxLocalRawBrightness":
               return var3.length > 1 ? 15 - (Integer)var3[1] : 15;
            case "getBrightness":
               return var3[0] == LightLayer.SKY ? 15 : 0;
            default:
               if (var2.isDefault()) {
                  return InvocationHandler.invokeDefault(var1, var2, var3);
               } else {
                  if (fVXQLieLSl.add(var2.getName())) {
                     SeedGenCore.LOGGER.info("SGVK D0073 {}", var2.getName());
                  }

                  return nothing(var2.getReturnType());
               }
         }
      }

      private CnYqTtyctg.NxojYhctuF.NoUvyAtnRc mZVRfTEvIh(int var1, int var2) {
         if (this.world.any() == null) {
            return null;
         }

         if (this.fhLYEPuFkY == null || this.fhLYEPuFkY.getPos().x() != var1 || this.fhLYEPuFkY.getPos().z() != var2) {
            this.fhLYEPuFkY = new CnYqTtyctg.NxojYhctuF.NoUvyAtnRc(
               this.world.any(), new ChunkPos(var1, var2), this.biomes.apply(new BlockPos(var1 << 4, 0, var2 << 4)), this.space, this.world
            );
         }

         return this.fhLYEPuFkY;
      }

      private static Object msxKIOHxwN(BlockPos var0, BlockState var1) {
         if (var1.getBlock() instanceof EntityBlock var2) {
            try {
               return var2.newBlockEntity(var0.immutable(), var1);
            } catch (RuntimeException | LinkageError var4) {
               return null;
            }
         } else {
            return null;
         }
      }

      private Object mmluGGtsdB(CnYqTtyctg.NxojYhctuF.Call var1, Object[] var2) {
         return switch (var1) {
            case GET_STATE -> this.space.mfSJiwzczA((BlockPos)var2[0]);
            case GET_FLUID -> this.space.mfSJiwzczA((BlockPos)var2[0]).getFluidState();
            case SET_STATE, SET_STATE_WITH_LIMIT -> {
               this.space.mvQIwUrhPV((BlockPos)var2[0], (BlockState)var2[1]);
               yield true;
            }
            case REMOVE, DESTROY -> {
               this.space.mvQIwUrhPV((BlockPos)var2[0], Blocks.AIR.defaultBlockState());
               yield true;
            }
            case STATE_AT -> ((Predicate)var2[1]).test(this.space.mfSJiwzczA((BlockPos)var2[0]));
            case FLUID_AT -> ((Predicate)var2[1]).test(this.space.mfSJiwzczA((BlockPos)var2[0]).getFluidState());
            case EMPTY -> this.space.mfSJiwzczA((BlockPos)var2[0]).isAir();
            case RANDOM -> this.random;
            case MIN_Y -> this.world.minY();
            case HEIGHT -> this.world.height();
            case MAX_Y -> this.world.minY() + this.world.height() - 1;
            case HEIGHTMAP_POS -> {
               BlockPos var3 = (BlockPos)var2[1];
               yield new BlockPos(var3.getX(), this.space.surface((Types)var2[0], var3.getX(), var3.getZ()), var3.getZ());
            }
            case HEIGHTMAP_Y -> this.space.surface((Types)var2[0], (Integer)var2[1], (Integer)var2[2]);
            case BLOCK_ENTITY -> msxKIOHxwN((BlockPos)var2[0], this.space.mfSJiwzczA((BlockPos)var2[0]));
            case TYPED_BLOCK_ENTITY -> Optional.empty();
            case CAN_WRITE -> true;
            case CLIENT_SIDE -> false;
            case SEED -> this.seed;
            case BLOCK_TICKS, FLUID_TICKS -> BlackholeTickAccess.emptyLevelList();
            case BIOME -> (Holder)this.biomes.apply((BlockPos)var2[0]);
            case TICK -> null;
            case CHUNK -> this.mZVRfTEvIh((Integer)var2[0], (Integer)var2[1]);
            case BIOME_MANAGER -> new BiomeManager(
               (var1x, var2x, var3x) -> this.biomes.apply(new BlockPos(QuartPos.toBlock(var1x), QuartPos.toBlock(var2x), QuartPos.toBlock(var3x))), this.seed
            );
            case NOISE_BIOME -> (Holder)this.biomes
               .apply(new BlockPos(QuartPos.toBlock((Integer)var2[0]), QuartPos.toBlock((Integer)var2[1]), QuartPos.toBlock((Integer)var2[2])));
            case REGISTRIES -> this.world.registries();
            case FEATURE_FLAGS -> this.world.any() == null ? FeatureFlags.DEFAULT_FLAGS : this.world.any().enabledFeatures();
            case DIMENSION -> this.world.any() == null ? null : this.world.any().dimensionType();
            case SERVER_LEVEL -> this.world.level();
            case CHUNK_SOURCE -> new CnYqTtyctg.NxojYhctuF.NASAKlEstz(this);
            case DIFFICULTY -> new DifficultyInstance(Difficulty.NORMAL, 0L, 0L, 0.0F);
            case SERVER -> this.world.level() == null ? null : this.world.level().getServer();
            case ENVIRONMENT -> this.world.any() == null ? null : this.world.any().environmentAttributes();
         };
      }

      private static Object nothing(Class<?> var0) {
         if (!var0.isPrimitive() || var0 == void.class) {
            return null;
         } else if (var0 == boolean.class) {
            return false;
         } else if (var0 == long.class) {
            return 0L;
         } else if (var0 == float.class) {
            return 0.0F;
         } else if (var0 == double.class) {
            return 0.0;
         } else if (var0 == char.class) {
            return '\u0000';
         } else if (var0 == byte.class) {
            return (byte)0;
         } else {
            return var0 == short.class ? (short)0 : 0;
         }
      }

      private enum Call {
         GET_STATE,
         GET_FLUID,
         SET_STATE,
         SET_STATE_WITH_LIMIT,
         REMOVE,
         DESTROY,
         STATE_AT,
         FLUID_AT,
         EMPTY,
         RANDOM,
         MIN_Y,
         HEIGHT,
         MAX_Y,
         HEIGHTMAP_POS,
         HEIGHTMAP_Y,
         BLOCK_ENTITY,
         TYPED_BLOCK_ENTITY,
         CAN_WRITE,
         CLIENT_SIDE,
         SEED,
         BLOCK_TICKS,
         FLUID_TICKS,
         BIOME,
         TICK,
         CHUNK,
         BIOME_MANAGER,
         NOISE_BIOME,
         REGISTRIES,
         FEATURE_FLAGS,
         DIMENSION,
         SERVER_LEVEL,
         CHUNK_SOURCE,
         DIFFICULTY,
         SERVER,
         ENVIRONMENT;
      }

      private static final class NASAKlEstz extends ChunkSource {
         private final CnYqTtyctg.NxojYhctuF fprIRJBHOK;

         NASAKlEstz(CnYqTtyctg.NxojYhctuF var1) {
            this.fprIRJBHOK = var1;
         }

         public ChunkAccess getChunk(int var1, int var2, ChunkStatus var3, boolean var4) {
            return var4 ? this.fprIRJBHOK.mZVRfTEvIh(var1, var2) : null;
         }

         public void tick(BooleanSupplier var1, boolean var2) {
         }

         public String gatherStats() {
            return "sgvulkanite stand-in";
         }

         public int getLoadedChunksCount() {
            return 0;
         }

         public LevelLightEngine getLightEngine() {
            return null;
         }

         public LightChunk getChunkForLighting(int var1, int var2) {
            return null;
         }

         public BlockGetter getLevel() {
            return this.fprIRJBHOK.world.level();
         }
      }

      private static final class NRgrxiabBJ extends LevelChunkSection {
         private final CnYqTtyctg.NEmfKLveiS fvoQzwgNKJ;
         private final int fpIhyoHwIF;
         private final int fqywYjOHzl;
         private final int fMggdhtVIn;
         private final MutableBlockPos pos = new MutableBlockPos();

         NRgrxiabBJ(PalettedContainerFactory var1, CnYqTtyctg.NEmfKLveiS var2, int var3, int var4, int var5) {
            super(var1);
            this.fvoQzwgNKJ = var2;
            this.fpIhyoHwIF = var3;
            this.fqywYjOHzl = var4;
            this.fMggdhtVIn = var5;
         }

         public BlockState getBlockState(int var1, int var2, int var3) {
            return this.fvoQzwgNKJ.mfSJiwzczA(this.pos.set(this.fpIhyoHwIF + var1, this.fqywYjOHzl + var2, this.fMggdhtVIn + var3));
         }

         public FluidState getFluidState(int var1, int var2, int var3) {
            return this.getBlockState(var1, var2, var3).getFluidState();
         }

         public BlockState setBlockState(int var1, int var2, int var3, BlockState var4) {
            return this.setBlockState(var1, var2, var3, var4, true);
         }

         public BlockState setBlockState(int var1, int var2, int var3, BlockState var4, boolean var5) {
            BlockState var6 = this.getBlockState(var1, var2, var3);
            this.fvoQzwgNKJ.mvQIwUrhPV(this.pos.set(this.fpIhyoHwIF + var1, this.fqywYjOHzl + var2, this.fMggdhtVIn + var3), var4);
            return var6;
         }

         public void acquire() {
         }

         public void release() {
         }

         public boolean hasOnlyAir() {
            return false;
         }
      }

      private static final class NoUvyAtnRc extends EmptyLevelChunk {
         private final CnYqTtyctg.NEmfKLveiS fidPGVUGDH;
         private final CnYqTtyctg.NIENYyMsQF world;
         private CnYqTtyctg.NxojYhctuF.NRgrxiabBJ[] fsgMmdSNZG;
         private static volatile PalettedContainerFactory fAQTIMNify;
         private static volatile RegistryAccess fuxOxXIxUv;

         NoUvyAtnRc(Level var1, ChunkPos var2, Holder<Biome> var3, CnYqTtyctg.NEmfKLveiS var4, CnYqTtyctg.NIENYyMsQF var5) {
            super(var1, var2, var3);
            this.fidPGVUGDH = var4;
            this.world = var5;
         }

         public void markPosForPostProcessing(BlockPos var1) {
         }

         public BlockState getBlockState(BlockPos var1) {
            return this.fidPGVUGDH == null ? super.getBlockState(var1) : this.fidPGVUGDH.mfSJiwzczA(var1);
         }

         public FluidState getFluidState(BlockPos var1) {
            return this.fidPGVUGDH == null ? super.getFluidState(var1) : this.fidPGVUGDH.mfSJiwzczA(var1).getFluidState();
         }

         public LevelChunkSection getSection(int var1) {
            if (this.fidPGVUGDH != null && this.world.registries() != null && var1 >= 0) {
               if (this.fsgMmdSNZG == null) {
                  this.fsgMmdSNZG = new CnYqTtyctg.NxojYhctuF.NRgrxiabBJ[Math.max(1, this.world.height() >> 4)];
               }

               if (var1 >= this.fsgMmdSNZG.length) {
                  return super.getSection(var1);
               }

               CnYqTtyctg.NxojYhctuF.NRgrxiabBJ var2 = this.fsgMmdSNZG[var1];
               if (var2 == null) {
                  var2 = this.fsgMmdSNZG[var1] = new CnYqTtyctg.NxojYhctuF.NRgrxiabBJ(
                     mDmdZDYTxr(this.world), this.fidPGVUGDH, this.getPos().getMinBlockX(), this.world.minY() + (var1 << 4), this.getPos().getMinBlockZ()
                  );
               }

               return var2;
            } else {
               return super.getSection(var1);
            }
         }

         private static PalettedContainerFactory mDmdZDYTxr(CnYqTtyctg.NIENYyMsQF var0) {
            if (fuxOxXIxUv != var0.registries()) {
               fAQTIMNify = PalettedContainerFactory.create(var0.registries());
               fuxOxXIxUv = var0.registries();
            }

            return fAQTIMNify;
         }
      }
   }
}
